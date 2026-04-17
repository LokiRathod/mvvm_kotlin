package com.kotfow.data.remote;

import java.io.IOException;
import java.util.UUID;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Response;
import okio.Buffer;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a \u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\f\u0010\t\u001a\u00020\u0005*\u00020\u0003H\u0002\u001a\u001a\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002\u00a8\u0006\f"}, d2 = {"successResponse", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "json", "", "errorResponse", "code", "", "readBodyUtf8", "extractJsonString", "key", "app_debug"})
public final class MockApiInterceptorKt {
    
    private static final okhttp3.Response successResponse(okhttp3.Request request, java.lang.String json) {
        return null;
    }
    
    private static final okhttp3.Response errorResponse(okhttp3.Request request, int code, java.lang.String json) {
        return null;
    }
    
    private static final java.lang.String readBodyUtf8(okhttp3.Request $this$readBodyUtf8) {
        return null;
    }
    
    private static final java.lang.String extractJsonString(java.lang.String json, java.lang.String key) {
        return null;
    }
}