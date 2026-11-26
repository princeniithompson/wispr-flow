// Package bundle: io.github.jan.supabase.exceptions (6 classes)

// ============================================================
// CLASS: io.github.jan.supabase.exceptions.BadRequestRestException
// ============================================================
package io.github.jan.supabase.exceptions;

public final class BadRequestRestException extends RestException {
}


// ============================================================
// CLASS: io.github.jan.supabase.exceptions.HttpRequestException
// ============================================================
package io.github.jan.supabase.exceptions;

public final class HttpRequestException extends IOException {
}


// ============================================================
// CLASS: io.github.jan.supabase.exceptions.RestException
// ============================================================
package io.github.jan.supabase.exceptions;

public abstract class RestException extends Exception {
    public final int d;

    public RestException(String p0, String p1, a31 p2) {
        p0.getClass();
        p2.getClass();
        new StringBuilder("\n        ");
        new StringBuilder(..).append(p0);
        if (if-eqz(p1)) goto L_19;
        "\n".concat(p1);
      L_19:
      L_1b:
        new StringBuilder(..).append("");
        new StringBuilder(..).append("\n        URL: ");
        p2.L();
        a31.L(..).c();
        a.c(..).getUrl();
        new StringBuilder(..).append(bi2.getUrl(..));
        new StringBuilder(..).append("\n        Headers: ");
        p2.L();
        a31.L(..).c();
        a.c(..).a();
        th2.a(..).d();
        new StringBuilder(..).append(fw5.d(..));
        new StringBuilder(..).append("\n        Http Method: ");
        p2.L();
        a31.L(..).c();
        a.c(..).getMethod();
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        kw5.c(StringBuilder.toString(..));
        new Exception(kw5.c(..));
        p2.e();
        d = d;
        return;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.exceptions.SupabaseEncodingException
// ============================================================
package io.github.jan.supabase.exceptions;

public final class SupabaseEncodingException extends Exception {
}


// ============================================================
// CLASS: io.github.jan.supabase.exceptions.UnauthorizedRestException
// ============================================================
package io.github.jan.supabase.exceptions;

public final class UnauthorizedRestException extends RestException {
}


// ============================================================
// CLASS: io.github.jan.supabase.exceptions.UnknownRestException
// ============================================================
package io.github.jan.supabase.exceptions;

public final class UnknownRestException extends RestException {
}

