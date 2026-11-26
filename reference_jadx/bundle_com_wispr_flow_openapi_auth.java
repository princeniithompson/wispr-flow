
// ===== FILE: com/wispr/flow/openapi/auth/ApiKeyAuth.java =====
package com.wispr.flow.openapi.auth;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.a05;
import p000.h45;
import p000.i45;
import p000.mq2;
import p000.o55;
import p000.oq2;
import p000.ti2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flow/openapi/auth/ApiKeyAuth;", "Loq2;", "", "location", "paramName", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lmq2;", "chain", "Lo55;", "intercept", "(Lmq2;)Lo55;", "Ljava/lang/String;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ApiKeyAuth implements oq2 {
    private String apiKey;
    private final String location;
    private final String paramName;

    public /* synthetic */ ApiKeyAuth(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    @Override // p000.oq2
    public o55 intercept(mq2 chain) throws IOException {
        i45 i45Var;
        chain.getClass();
        a05 a05Var = (a05) chain;
        i45 i45Var2 = a05Var.f18e;
        if ("query".equals(this.location)) {
            String query = i45Var2.f21222a.m19829i().getQuery();
            String m11482d = AbstractC2387g.m11482d(this.paramName, "=", this.apiKey);
            if (query != null) {
                m11482d = AbstractC2387g.m11482d(query, "&", m11482d);
            }
            String str = m11482d;
            try {
                URI m19829i = i45Var2.f21222a.m19829i();
                URI uri = new URI(m19829i.getScheme(), m19829i.getAuthority(), m19829i.getPath(), str, m19829i.getFragment());
                h45 m12546b = i45Var2.m12546b();
                URL url = uri.toURL();
                url.getClass();
                String url2 = url.toString();
                url2.getClass();
                ti2 ti2Var = new ti2();
                ti2Var.m19485d(null, url2);
                m12546b.f20134a = ti2Var.m19483b();
                i45Var2 = new i45(m12546b);
            } catch (URISyntaxException e) {
                throw new IOException(e);
            }
        } else {
            if ("header".equals(this.location)) {
                h45 m12546b2 = i45Var2.m12546b();
                m12546b2.m12009a(this.paramName, this.apiKey);
                i45Var = new i45(m12546b2);
            } else if ("cookie".equals(this.location)) {
                h45 m12546b3 = i45Var2.m12546b();
                m12546b3.m12009a("Cookie", this.paramName + "=" + this.apiKey);
                i45Var = new i45(m12546b3);
            }
            i45Var2 = i45Var;
        }
        return a05Var.m17b(i45Var2);
    }

    public ApiKeyAuth(String str, String str2, String str3) {
        xp5.m20991w(str, str2, str3);
        this.location = str;
        this.paramName = str2;
        this.apiKey = str3;
    }

    public ApiKeyAuth() {
        this(null, null, null, 7, null);
    }
}
