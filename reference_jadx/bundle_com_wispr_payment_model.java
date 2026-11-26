
// ===== FILE: com/wispr/payment/model/GeneratedJsonAdapter.java =====
package com.wispr.payment.model;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import com.wispr.analytics.CustomerIoInteractor;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m14736d2 = {"Lcom/wispr/payment/model/SubscriptionDetailsJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/payment/model/SubscriptionDetails;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/payment/model/SubscriptionDetails;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/payment/model/SubscriptionDetails;)V", "Luw2;", "options", "Luw2;", "nullableStringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "nullableDoubleAdapter", "", "nullableBooleanAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.payment.model.SubscriptionDetailsJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<SubscriptionDetails> {
    private volatile Constructor<SubscriptionDetails> constructorRef;
    private final JsonAdapter<Boolean> nullableBooleanAdapter;
    private final JsonAdapter<Double> nullableDoubleAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final uw2 options;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a("status", CustomerIoInteractor.TRAIT_PLAN, "credits", "is_student", "total_trial_days", "team_trial_given", "desktop_trial_given", "mobile_trial_given", "past_due_at", "created_at", "trial_ends_at", "is_subscribed", "renews_at", "source_of_subscription", ProductResponseJsonKeys.STORE, "cancel_at_period_end", "tier", "team_domain_status");
        EmptySet emptySet = EmptySet.f27313d;
        this.nullableStringAdapter = c1694g.m4971c(String.class, emptySet, "status");
        this.nullableDoubleAdapter = c1694g.m4971c(Double.class, emptySet, "credits");
        this.nullableBooleanAdapter = c1694g.m4971c(Boolean.class, emptySet, "isStudent");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public SubscriptionDetails fromJson(vw2 reader) {
        int i;
        reader.getClass();
        reader.mo14452g();
        int i2 = -1;
        String str = null;
        String str2 = null;
        Double d = null;
        Boolean bool = null;
        Double d2 = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        String str3 = null;
        String str4 = null;
        Double d3 = null;
        Boolean bool5 = null;
        Double d4 = null;
        String str5 = null;
        String str6 = null;
        Boolean bool6 = null;
        String str7 = null;
        String str8 = null;
        while (reader.mo14427D()) {
            switch (reader.mo14429H0(this.options)) {
                case -1:
                    reader.mo14431J0();
                    reader.mo14433K0();
                    continue;
                case 0:
                    str = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -2;
                    continue;
                case 1:
                    str2 = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -3;
                    continue;
                case 2:
                    d = this.nullableDoubleAdapter.fromJson(reader);
                    i2 &= -5;
                    continue;
                case 3:
                    bool = this.nullableBooleanAdapter.fromJson(reader);
                    i2 &= -9;
                    continue;
                case 4:
                    d2 = this.nullableDoubleAdapter.fromJson(reader);
                    i2 &= -17;
                    continue;
                case 5:
                    bool2 = this.nullableBooleanAdapter.fromJson(reader);
                    i2 &= -33;
                    continue;
                case 6:
                    bool3 = this.nullableBooleanAdapter.fromJson(reader);
                    i2 &= -65;
                    continue;
                case 7:
                    bool4 = this.nullableBooleanAdapter.fromJson(reader);
                    i2 &= -129;
                    continue;
                case 8:
                    str3 = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -257;
                    continue;
                case 9:
                    str4 = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -513;
                    continue;
                case 10:
                    d3 = this.nullableDoubleAdapter.fromJson(reader);
                    i2 &= -1025;
                    continue;
                case 11:
                    bool5 = this.nullableBooleanAdapter.fromJson(reader);
                    i2 &= -2049;
                    continue;
                case 12:
                    d4 = this.nullableDoubleAdapter.fromJson(reader);
                    i2 &= -4097;
                    continue;
                case 13:
                    str5 = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -8193;
                    continue;
                case 14:
                    str6 = this.nullableStringAdapter.fromJson(reader);
                    i2 &= -16385;
                    continue;
                case 15:
                    bool6 = this.nullableBooleanAdapter.fromJson(reader);
                    i = -32769;
                    break;
                case 16:
                    str7 = this.nullableStringAdapter.fromJson(reader);
                    i = -65537;
                    break;
                case 17:
                    str8 = this.nullableStringAdapter.fromJson(reader);
                    i = -131073;
                    break;
            }
            i2 &= i;
        }
        reader.mo14455w();
        if (i2 == -262144) {
            String str9 = str3;
            Boolean bool7 = bool4;
            Boolean bool8 = bool3;
            Boolean bool9 = bool2;
            Double d5 = d2;
            Boolean bool10 = bool;
            return new SubscriptionDetails(str, str2, d, bool10, d5, bool9, bool8, bool7, str9, str4, d3, bool5, d4, str5, str6, bool6, str7, str8);
        }
        String str10 = str3;
        Boolean bool11 = bool4;
        Boolean bool12 = bool3;
        Boolean bool13 = bool2;
        Double d6 = d2;
        Boolean bool14 = bool;
        Double d7 = d;
        String str11 = str2;
        String str12 = str;
        Constructor<SubscriptionDetails> constructor = this.constructorRef;
        if (constructor == null) {
            constructor = SubscriptionDetails.class.getDeclaredConstructor(String.class, String.class, Double.class, Boolean.class, Double.class, Boolean.class, Boolean.class, Boolean.class, String.class, String.class, Double.class, Boolean.class, Double.class, String.class, String.class, Boolean.class, String.class, String.class, Integer.TYPE, fl6.f18212c);
            this.constructorRef = constructor;
            constructor.getClass();
        }
        SubscriptionDetails newInstance = constructor.newInstance(str12, str11, d7, bool14, d6, bool13, bool12, bool11, str10, str4, d3, bool5, d4, str5, str6, bool6, str7, str8, Integer.valueOf(i2), null);
        newInstance.getClass();
        return newInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, SubscriptionDetails value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K("status");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getStatus());
        writer.mo4960K(CustomerIoInteractor.TRAIT_PLAN);
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getPlan());
        writer.mo4960K("credits");
        this.nullableDoubleAdapter.toJson(writer, (ox2) value_.getCredits());
        writer.mo4960K("is_student");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.isStudent());
        writer.mo4960K("total_trial_days");
        this.nullableDoubleAdapter.toJson(writer, (ox2) value_.getTotalTrialDays());
        writer.mo4960K("team_trial_given");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.getTeamTrialGiven());
        writer.mo4960K("desktop_trial_given");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.getDesktopTrialGiven());
        writer.mo4960K("mobile_trial_given");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.getMobileTrialGiven());
        writer.mo4960K("past_due_at");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getPastDueAt());
        writer.mo4960K("created_at");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getCreatedAt());
        writer.mo4960K("trial_ends_at");
        this.nullableDoubleAdapter.toJson(writer, (ox2) value_.getTrialEndsAt());
        writer.mo4960K("is_subscribed");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.isSubscribed());
        writer.mo4960K("renews_at");
        this.nullableDoubleAdapter.toJson(writer, (ox2) value_.getRenewsAt());
        writer.mo4960K("source_of_subscription");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getSourceOfSubscription());
        writer.mo4960K(ProductResponseJsonKeys.STORE);
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getStore());
        writer.mo4960K("cancel_at_period_end");
        this.nullableBooleanAdapter.toJson(writer, (ox2) value_.getCancelAtPeriodEnd());
        writer.mo4960K("tier");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getTier());
        writer.mo4960K("team_domain_status");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getTeamDomainStatus());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(41);
        sb.append("GeneratedJsonAdapter(SubscriptionDetails)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/payment/model/SubscriptionDetails.java =====
package com.wispr.payment.model;

import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.xp5;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jæ\u0001\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010PJ\u0014\u0010Q\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010S\u001a\u00020THÖ\u0081\u0004J\n\u0010U\u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR'\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR)\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0005¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR)\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b\u0007\u0010!R)\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(%¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR)\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b('¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b&\u0010!R)\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b()¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b(\u0010!R)\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(+¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b*\u0010!R'\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(-¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR'\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(/¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aR)\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(1¢\u0006\n\n\u0002\u0010 \u001a\u0004\b0\u0010\u001fR)\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(2¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b\u0010\u0010!R)\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(4¢\u0006\n\n\u0002\u0010 \u001a\u0004\b3\u0010\u001fR'\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(6¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001aR'\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001aR)\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(9¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b8\u0010!R'\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001aR'\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(<¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001aÊ\u0001\f\bW\u0012\b\bX\u0012\u0004\b\u0007\u0010\u0002¨\u0006V"}, m14736d2 = {"Lcom/wispr/payment/model/SubscriptionDetails;", "", "status", "", CustomerIoInteractor.TRAIT_PLAN, "credits", "", "isStudent", "", "totalTrialDays", "teamTrialGiven", "desktopTrialGiven", "mobileTrialGiven", "pastDueAt", "createdAt", "trialEndsAt", "isSubscribed", "renewsAt", "sourceOfSubscription", ProductResponseJsonKeys.STORE, "cancelAtPeriodEnd", "tier", "teamDomainStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "Lcom/squareup/moshi/Json;", "name", "getPlan", "getCredits", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "is_student", "getTotalTrialDays", "total_trial_days", "getTeamTrialGiven", "team_trial_given", "getDesktopTrialGiven", "desktop_trial_given", "getMobileTrialGiven", "mobile_trial_given", "getPastDueAt", "past_due_at", "getCreatedAt", "created_at", "getTrialEndsAt", "trial_ends_at", "is_subscribed", "getRenewsAt", "renews_at", "getSourceOfSubscription", "source_of_subscription", "getStore", "getCancelAtPeriodEnd", "cancel_at_period_end", "getTier", "getTeamDomainStatus", "team_domain_status", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/payment/model/SubscriptionDetails;", "equals", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class SubscriptionDetails {

    @yu2(name = "cancel_at_period_end")
    private final Boolean cancelAtPeriodEnd;

    @yu2(name = "created_at")
    private final String createdAt;

    @yu2(name = "credits")
    private final Double credits;

    @yu2(name = "desktop_trial_given")
    private final Boolean desktopTrialGiven;

    @yu2(name = "is_student")
    private final Boolean isStudent;

    @yu2(name = "is_subscribed")
    private final Boolean isSubscribed;

    @yu2(name = "mobile_trial_given")
    private final Boolean mobileTrialGiven;

    @yu2(name = "past_due_at")
    private final String pastDueAt;

    @yu2(name = CustomerIoInteractor.TRAIT_PLAN)
    private final String plan;

    @yu2(name = "renews_at")
    private final Double renewsAt;

    @yu2(name = "source_of_subscription")
    private final String sourceOfSubscription;

    @yu2(name = "status")
    private final String status;

    @yu2(name = ProductResponseJsonKeys.STORE)
    private final String store;

    @yu2(name = "team_domain_status")
    private final String teamDomainStatus;

    @yu2(name = "team_trial_given")
    private final Boolean teamTrialGiven;

    @yu2(name = "tier")
    private final String tier;

    @yu2(name = "total_trial_days")
    private final Double totalTrialDays;

    @yu2(name = "trial_ends_at")
    private final Double trialEndsAt;

    public /* synthetic */ SubscriptionDetails(String str, String str2, Double d, Boolean bool, Double d2, Boolean bool2, Boolean bool3, Boolean bool4, String str3, String str4, Double d3, Boolean bool5, Double d4, String str5, String str6, Boolean bool6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : d, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : bool4, (i & y13.f42929j) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : d3, (i & 2048) != 0 ? null : bool5, (i & 4096) != 0 ? null : d4, (i & 8192) != 0 ? null : str5, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : str6, (i & 32768) != 0 ? null : bool6, (i & ETagPayloadStore.CHUNK_CHARS) != 0 ? null : str7, (i & 131072) != 0 ? null : str8);
    }

    public static /* synthetic */ SubscriptionDetails copy$default(SubscriptionDetails subscriptionDetails, String str, String str2, Double d, Boolean bool, Double d2, Boolean bool2, Boolean bool3, Boolean bool4, String str3, String str4, Double d3, Boolean bool5, Double d4, String str5, String str6, Boolean bool6, String str7, String str8, int i, Object obj) {
        String str9;
        String str10;
        String str11 = (i & 1) != 0 ? subscriptionDetails.status : str;
        String str12 = (i & 2) != 0 ? subscriptionDetails.plan : str2;
        Double d5 = (i & 4) != 0 ? subscriptionDetails.credits : d;
        Boolean bool7 = (i & 8) != 0 ? subscriptionDetails.isStudent : bool;
        Double d6 = (i & 16) != 0 ? subscriptionDetails.totalTrialDays : d2;
        Boolean bool8 = (i & 32) != 0 ? subscriptionDetails.teamTrialGiven : bool2;
        Boolean bool9 = (i & 64) != 0 ? subscriptionDetails.desktopTrialGiven : bool3;
        Boolean bool10 = (i & 128) != 0 ? subscriptionDetails.mobileTrialGiven : bool4;
        String str13 = (i & y13.f42929j) != 0 ? subscriptionDetails.pastDueAt : str3;
        String str14 = (i & 512) != 0 ? subscriptionDetails.createdAt : str4;
        Double d7 = (i & 1024) != 0 ? subscriptionDetails.trialEndsAt : d3;
        Boolean bool11 = (i & 2048) != 0 ? subscriptionDetails.isSubscribed : bool5;
        Double d8 = (i & 4096) != 0 ? subscriptionDetails.renewsAt : d4;
        String str15 = (i & 8192) != 0 ? subscriptionDetails.sourceOfSubscription : str5;
        String str16 = str11;
        String str17 = (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? subscriptionDetails.store : str6;
        Boolean bool12 = (i & 32768) != 0 ? subscriptionDetails.cancelAtPeriodEnd : bool6;
        String str18 = (i & ETagPayloadStore.CHUNK_CHARS) != 0 ? subscriptionDetails.tier : str7;
        if ((i & 131072) != 0) {
            str10 = str18;
            str9 = subscriptionDetails.teamDomainStatus;
        } else {
            str9 = str8;
            str10 = str18;
        }
        return subscriptionDetails.copy(str16, str12, d5, bool7, d6, bool8, bool9, bool10, str13, str14, d7, bool11, d8, str15, str17, bool12, str10, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component11, reason: from getter */
    public final Double getTrialEndsAt() {
        return this.trialEndsAt;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    /* renamed from: component13, reason: from getter */
    public final Double getRenewsAt() {
        return this.renewsAt;
    }

    /* renamed from: component14, reason: from getter */
    public final String getSourceOfSubscription() {
        return this.sourceOfSubscription;
    }

    /* renamed from: component15, reason: from getter */
    public final String getStore() {
        return this.store;
    }

    /* renamed from: component16, reason: from getter */
    public final Boolean getCancelAtPeriodEnd() {
        return this.cancelAtPeriodEnd;
    }

    /* renamed from: component17, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    /* renamed from: component18, reason: from getter */
    public final String getTeamDomainStatus() {
        return this.teamDomainStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPlan() {
        return this.plan;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getCredits() {
        return this.credits;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsStudent() {
        return this.isStudent;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getTotalTrialDays() {
        return this.totalTrialDays;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getTeamTrialGiven() {
        return this.teamTrialGiven;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getDesktopTrialGiven() {
        return this.desktopTrialGiven;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getMobileTrialGiven() {
        return this.mobileTrialGiven;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPastDueAt() {
        return this.pastDueAt;
    }

    public final SubscriptionDetails copy(String status, String plan, Double credits, Boolean isStudent, Double totalTrialDays, Boolean teamTrialGiven, Boolean desktopTrialGiven, Boolean mobileTrialGiven, String pastDueAt, String createdAt, Double trialEndsAt, Boolean isSubscribed, Double renewsAt, String sourceOfSubscription, String store, Boolean cancelAtPeriodEnd, String tier, String teamDomainStatus) {
        return new SubscriptionDetails(status, plan, credits, isStudent, totalTrialDays, teamTrialGiven, desktopTrialGiven, mobileTrialGiven, pastDueAt, createdAt, trialEndsAt, isSubscribed, renewsAt, sourceOfSubscription, store, cancelAtPeriodEnd, tier, teamDomainStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionDetails)) {
            return false;
        }
        SubscriptionDetails subscriptionDetails = (SubscriptionDetails) other;
        return Intrinsics.m14858c(this.status, subscriptionDetails.status) && Intrinsics.m14858c(this.plan, subscriptionDetails.plan) && Intrinsics.m14858c(this.credits, subscriptionDetails.credits) && Intrinsics.m14858c(this.isStudent, subscriptionDetails.isStudent) && Intrinsics.m14858c(this.totalTrialDays, subscriptionDetails.totalTrialDays) && Intrinsics.m14858c(this.teamTrialGiven, subscriptionDetails.teamTrialGiven) && Intrinsics.m14858c(this.desktopTrialGiven, subscriptionDetails.desktopTrialGiven) && Intrinsics.m14858c(this.mobileTrialGiven, subscriptionDetails.mobileTrialGiven) && Intrinsics.m14858c(this.pastDueAt, subscriptionDetails.pastDueAt) && Intrinsics.m14858c(this.createdAt, subscriptionDetails.createdAt) && Intrinsics.m14858c(this.trialEndsAt, subscriptionDetails.trialEndsAt) && Intrinsics.m14858c(this.isSubscribed, subscriptionDetails.isSubscribed) && Intrinsics.m14858c(this.renewsAt, subscriptionDetails.renewsAt) && Intrinsics.m14858c(this.sourceOfSubscription, subscriptionDetails.sourceOfSubscription) && Intrinsics.m14858c(this.store, subscriptionDetails.store) && Intrinsics.m14858c(this.cancelAtPeriodEnd, subscriptionDetails.cancelAtPeriodEnd) && Intrinsics.m14858c(this.tier, subscriptionDetails.tier) && Intrinsics.m14858c(this.teamDomainStatus, subscriptionDetails.teamDomainStatus);
    }

    public final Boolean getCancelAtPeriodEnd() {
        return this.cancelAtPeriodEnd;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final Double getCredits() {
        return this.credits;
    }

    public final Boolean getDesktopTrialGiven() {
        return this.desktopTrialGiven;
    }

    public final Boolean getMobileTrialGiven() {
        return this.mobileTrialGiven;
    }

    public final String getPastDueAt() {
        return this.pastDueAt;
    }

    public final String getPlan() {
        return this.plan;
    }

    public final Double getRenewsAt() {
        return this.renewsAt;
    }

    public final String getSourceOfSubscription() {
        return this.sourceOfSubscription;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStore() {
        return this.store;
    }

    public final String getTeamDomainStatus() {
        return this.teamDomainStatus;
    }

    public final Boolean getTeamTrialGiven() {
        return this.teamTrialGiven;
    }

    public final String getTier() {
        return this.tier;
    }

    public final Double getTotalTrialDays() {
        return this.totalTrialDays;
    }

    public final Double getTrialEndsAt() {
        return this.trialEndsAt;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.plan;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.credits;
        int hashCode3 = (hashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool = this.isStudent;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d2 = this.totalTrialDays;
        int hashCode5 = (hashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool2 = this.teamTrialGiven;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.desktopTrialGiven;
        int hashCode7 = (hashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.mobileTrialGiven;
        int hashCode8 = (hashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str3 = this.pastDueAt;
        int hashCode9 = (hashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.createdAt;
        int hashCode10 = (hashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d3 = this.trialEndsAt;
        int hashCode11 = (hashCode10 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool5 = this.isSubscribed;
        int hashCode12 = (hashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Double d4 = this.renewsAt;
        int hashCode13 = (hashCode12 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str5 = this.sourceOfSubscription;
        int hashCode14 = (hashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.store;
        int hashCode15 = (hashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool6 = this.cancelAtPeriodEnd;
        int hashCode16 = (hashCode15 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str7 = this.tier;
        int hashCode17 = (hashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.teamDomainStatus;
        return hashCode17 + (str8 != null ? str8.hashCode() : 0);
    }

    public final Boolean isStudent() {
        return this.isStudent;
    }

    public final Boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        String str = this.status;
        String str2 = this.plan;
        Double d = this.credits;
        Boolean bool = this.isStudent;
        Double d2 = this.totalTrialDays;
        Boolean bool2 = this.teamTrialGiven;
        Boolean bool3 = this.desktopTrialGiven;
        Boolean bool4 = this.mobileTrialGiven;
        String str3 = this.pastDueAt;
        String str4 = this.createdAt;
        Double d3 = this.trialEndsAt;
        Boolean bool5 = this.isSubscribed;
        Double d4 = this.renewsAt;
        String str5 = this.sourceOfSubscription;
        String str6 = this.store;
        Boolean bool6 = this.cancelAtPeriodEnd;
        String str7 = this.tier;
        String str8 = this.teamDomainStatus;
        StringBuilder m11491m = AbstractC2387g.m11491m("SubscriptionDetails(status=", str, ", plan=", str2, ", credits=");
        m11491m.append(d);
        m11491m.append(", isStudent=");
        m11491m.append(bool);
        m11491m.append(", totalTrialDays=");
        m11491m.append(d2);
        m11491m.append(", teamTrialGiven=");
        m11491m.append(bool2);
        m11491m.append(", desktopTrialGiven=");
        m11491m.append(bool3);
        m11491m.append(", mobileTrialGiven=");
        m11491m.append(bool4);
        m11491m.append(", pastDueAt=");
        xp5.m20992x(m11491m, str3, ", createdAt=", str4, ", trialEndsAt=");
        m11491m.append(d3);
        m11491m.append(", isSubscribed=");
        m11491m.append(bool5);
        m11491m.append(", renewsAt=");
        m11491m.append(d4);
        m11491m.append(", sourceOfSubscription=");
        m11491m.append(str5);
        m11491m.append(", store=");
        m11491m.append(str6);
        m11491m.append(", cancelAtPeriodEnd=");
        m11491m.append(bool6);
        m11491m.append(", tier=");
        return db0.m9166p(m11491m, str7, ", teamDomainStatus=", str8, ")");
    }

    public SubscriptionDetails(String str, String str2, Double d, Boolean bool, Double d2, Boolean bool2, Boolean bool3, Boolean bool4, String str3, String str4, Double d3, Boolean bool5, Double d4, String str5, String str6, Boolean bool6, String str7, String str8) {
        this.status = str;
        this.plan = str2;
        this.credits = d;
        this.isStudent = bool;
        this.totalTrialDays = d2;
        this.teamTrialGiven = bool2;
        this.desktopTrialGiven = bool3;
        this.mobileTrialGiven = bool4;
        this.pastDueAt = str3;
        this.createdAt = str4;
        this.trialEndsAt = d3;
        this.isSubscribed = bool5;
        this.renewsAt = d4;
        this.sourceOfSubscription = str5;
        this.store = str6;
        this.cancelAtPeriodEnd = bool6;
        this.tier = str7;
        this.teamDomainStatus = str8;
    }

    public SubscriptionDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }
}

// ===== FILE: com/wispr/payment/model/SubscriptionStore.java =====
package com.wispr.payment.model;

import com.wispr.payment.subscription.StoreEntitlement;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m14736d2 = {"Lcom/wispr/payment/model/SubscriptionStore;", "", "<init>", "(Ljava/lang/String;I)V", "Play", "AppStore", "Promotional", "Other", "Unknown", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SubscriptionStore {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SubscriptionStore[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SubscriptionStore Play = new SubscriptionStore("Play", 0);
    public static final SubscriptionStore AppStore = new SubscriptionStore("AppStore", 1);
    public static final SubscriptionStore Promotional = new SubscriptionStore("Promotional", 2);
    public static final SubscriptionStore Other = new SubscriptionStore("Other", 3);
    public static final SubscriptionStore Unknown = new SubscriptionStore("Unknown", 4);

    private static final /* synthetic */ SubscriptionStore[] $values() {
        return new SubscriptionStore[]{Play, AppStore, Promotional, Other, Unknown};
    }

    static {
        SubscriptionStore[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private SubscriptionStore(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionStore valueOf(String str) {
        return (SubscriptionStore) Enum.valueOf(SubscriptionStore.class, str);
    }

    public static SubscriptionStore[] values() {
        return (SubscriptionStore[]) $VALUES.clone();
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/payment/model/SubscriptionStore$Companion;", "", "<init>", "()V", "parse", "Lcom/wispr/payment/model/SubscriptionStore;", "raw", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubscriptionStore parse(String raw) {
            String obj;
            if (raw != null && (obj = StringsKt.m15189h0(raw).toString()) != null) {
                if (obj.length() <= 0) {
                    obj = null;
                }
                if (obj != null) {
                    String upperCase = obj.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    int hashCode = upperCase.hashCode();
                    if (hashCode != -1385955346) {
                        if (hashCode != -967790602) {
                            if (hashCode == 1250303235 && upperCase.equals("APP_STORE")) {
                                return SubscriptionStore.AppStore;
                            }
                        } else if (upperCase.equals(StoreEntitlement.STORE_PLAY)) {
                            return SubscriptionStore.Play;
                        }
                    } else if (upperCase.equals("PROMOTIONAL")) {
                        return SubscriptionStore.Promotional;
                    }
                    return SubscriptionStore.Other;
                }
            }
            return SubscriptionStore.Unknown;
        }

        private Companion() {
        }
    }
}
