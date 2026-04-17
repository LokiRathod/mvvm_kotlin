package com.kotfow.data.remote

import java.io.IOException
import java.util.UUID
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import okio.Buffer

class MockApiInterceptor(
    private val simulateNoInternet: () -> Boolean = { false },
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        if (simulateNoInternet()) throw IOException("Simulated offline mode")

        val request = chain.request()
        val path = request.url.encodedPath.trimStart('/')

        Thread.sleep(350)

        return when (path) {
            "login" -> {
                val bodyString = request.readBodyUtf8()
                val identifier = extractJsonString(bodyString, "identifier")
                if (identifier.isNullOrBlank()) {
                    errorResponse(
                        request = request,
                        code = 400,
                        json = """{"message":"identifier is required"}""",
                    )
                } else {
                    val sessionId = UUID.randomUUID().toString()
                    successResponse(
                        request = request,
                        json = """{"otpSessionId":"$sessionId","message":"OTP sent"}""",
                    )
                }
            }

            "verifyOtp" -> {
                val bodyString = request.readBodyUtf8()
                val otp = extractJsonString(bodyString, "otp")
                if (otp != "123456") {
                    errorResponse(
                        request = request,
                        code = 401,
                        json = """{"message":"Invalid OTP"}""",
                    )
                } else {
                    val token = "mock_token_${UUID.randomUUID()}"
                    successResponse(
                        request = request,
                        json = """
                            {
                              "token":"$token",
                              "profile":{
                                "id":"u_1",
                                "name":"Kot Fow",
                                "email":"kot.fow@example.com",
                                "avatarUrl":"https://i.pravatar.cc/150?img=12"
                              }
                            }
                        """.trimIndent(),
                    )
                }
            }

            "users" -> {
                val authHeader = request.header("Authorization").orEmpty()
                if (!authHeader.startsWith("Bearer ")) {
                    errorResponse(
                        request = request,
                        code = 401,
                        json = """{"message":"Missing token"}""",
                    )
                } else {
                    successResponse(
                        request = request,
                        json = """
                            {
                              "users":[
                                {"id":"1","name":"Ada Lovelace","email":"ada@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=1"},
                                {"id":"2","name":"Alan Turing","email":"alan@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=2"},
                                {"id":"3","name":"Grace Hopper","email":"grace@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=3"},
                                {"id":"4","name":"Katherine Johnson","email":"katherine@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=4"},
                                {"id":"5","name":"Edsger Dijkstra","email":"edsger@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=5"},
                                {"id":"6","name":"Barbara Liskov","email":"barbara@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=6"},
                                {"id":"7","name":"Donald Knuth","email":"donald@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=7"},
                                {"id":"8","name":"Linus Torvalds","email":"linus@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=8"},
                                {"id":"9","name":"Margaret Hamilton","email":"margaret@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=9"},
                                {"id":"10","name":"Tim Berners-Lee","email":"tim@kotfow.dev","avatarUrl":"https://i.pravatar.cc/150?img=10"}
                              ]
                            }
                        """.trimIndent(),
                    )
                }
            }

            else -> errorResponse(
                request = request,
                code = 404,
                json = """{"message":"Not found"}""",
            )
        }
    }
}

private fun successResponse(request: okhttp3.Request, json: String): Response {
    return Response.Builder()
        .request(request)
        .protocol(Protocol.HTTP_1_1)
        .code(200)
        .message("OK")
        .body(json.toResponseBody("application/json".toMediaType()))
        .build()
}

private fun errorResponse(request: okhttp3.Request, code: Int, json: String): Response {
    return Response.Builder()
        .request(request)
        .protocol(Protocol.HTTP_1_1)
        .code(code)
        .message("Error")
        .body(json.toResponseBody("application/json".toMediaType()))
        .build()
}

private fun okhttp3.Request.readBodyUtf8(): String {
    val body = this.body ?: return ""
    val buffer = Buffer()
    body.writeTo(buffer)
    return buffer.readUtf8()
}

private fun extractJsonString(json: String, key: String): String? {
    val regex = Regex(""""$key"\s*:\s*"([^"]*)"""")
    return regex.find(json)?.groupValues?.getOrNull(1)
}
