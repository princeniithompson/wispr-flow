// Package bundle: io.sentry.exception (3 classes)

// ============================================================
// CLASS: io.sentry.exception.ExceptionMechanismException
// ============================================================
package io.sentry.exception;

public final class ExceptionMechanismException extends RuntimeException {
    private static final long serialVersionUID = 142345454265713915L;
    public final l d;
    public final Throwable e;
    public final Thread i;
    public final boolean v;

    public ExceptionMechanismException(l p0, Throwable p1, Thread p2, boolean p3) {
        new RuntimeException();
        d = p0;
        a.P(p1, "Throwable is required.");
        e = p1;
        a.P(p2, "Thread is required.");
        i = p2;
        v = p3;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.exception.SentryEnvelopeException
// ============================================================
package io.sentry.exception;

public final class SentryEnvelopeException extends Exception {
    private static final long serialVersionUID = -8307801916948173232L;

}


// ============================================================
// CLASS: io.sentry.exception.SentryHttpClientException
// ============================================================
package io.sentry.exception;

public final class SentryHttpClientException extends Exception {
    private static final long serialVersionUID = 348162238030337390L;

}

