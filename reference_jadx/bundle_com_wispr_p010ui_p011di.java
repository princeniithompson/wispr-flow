
// ===== FILE: com/wispr/p010ui/p011di/DefaultDispatcher.java =====
package com.wispr.p010ui.p011di;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

@Retention(RetentionPolicy.CLASS)
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000Ê\u0001\u000e\b\u0003\u0012\n\b\u0004\u0012\u0006\b\n0\u00058\u0006Ê\u0001\u0002\b\u0007¨\u0006\u0002"}, m14736d2 = {"Lcom/wispr/ui/di/DefaultDispatcher;", "", "ui", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "BINARY", "Ljavax/inject/Qualifier;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public @interface DefaultDispatcher {
}

// ===== FILE: com/wispr/p010ui/p011di/UIAppModule.java =====
package com.wispr.p010ui.p011di;

import android.content.Context;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Random;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import p000.C3233kf;
import p000.C3401ll;
import p000.am5;
import p000.ar0;
import p000.bm5;
import p000.ft5;
import p000.go2;
import p000.ia0;
import p000.ib3;
import p000.ma0;
import p000.n16;
import p000.p54;
import p000.z92;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/di/UIAppModule;", "", "<init>", "()V", "Lkotlinx/coroutines/CoroutineScope;", "provideApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineDispatcher;", "provideDefaultDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "Landroid/content/Context;", "context", "Lbm5;", "provideSimpleCache", "(Landroid/content/Context;)Lbm5;", "cache", "Lma0;", "provideCacheDataSourceFactory", "(Lbm5;)Lma0;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UIAppModule {
    public static final int $stable = 0;
    public static final UIAppModule INSTANCE = new UIAppModule();

    private UIAppModule() {
    }

    public final CoroutineScope provideApplicationScope() {
        return CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
    }

    public final ma0 provideCacheDataSourceFactory(bm5 cache) {
        cache.getClass();
        ma0 ma0Var = new ma0();
        ma0Var.f31109e = new ar0(25);
        ma0Var.f31108d = cache;
        ma0Var.f31110i = new p54(3);
        return ma0Var;
    }

    public final CoroutineDispatcher provideDefaultDispatcher() {
        return Dispatchers.f28594a;
    }

    public final bm5 provideSimpleCache(Context context) {
        boolean add;
        context.getClass();
        File file = new File(context.getCacheDir(), "education_video_cache");
        ib3 ib3Var = new ib3();
        ib3Var.f21423a = new TreeSet(new C3233kf(17));
        VarHandle.storeStoreFence();
        ft5 ft5Var = new ft5(context.getApplicationContext(), "exoplayer_internal.db", null, 1);
        C3401ll c3401ll = new C3401ll();
        c3401ll.f30316a = new HashMap();
        c3401ll.f30317b = new SparseArray();
        c3401ll.f30318c = new SparseBooleanArray();
        c3401ll.f30319d = new SparseBooleanArray();
        n16 n16Var = new n16();
        n16Var.f31834d = ft5Var;
        n16Var.f31835e = new SparseArray();
        VarHandle.storeStoreFence();
        File file2 = new File(file, "cached_content_index.exi");
        ia0 ia0Var = new ia0();
        ia0Var.f21386e = null;
        ia0Var.f21387i = null;
        go2 go2Var = new go2(3);
        go2Var.f19508e = file2;
        go2Var.f19509i = new File(file2.getPath() + ".bak");
        VarHandle.storeStoreFence();
        ia0Var.f21388v = go2Var;
        VarHandle.storeStoreFence();
        c3401ll.f30320e = n16Var;
        c3401ll.f30321f = ia0Var;
        VarHandle.storeStoreFence();
        go2 go2Var2 = new go2(1);
        go2Var2.f19508e = ft5Var;
        VarHandle.storeStoreFence();
        bm5 bm5Var = new bm5();
        synchronized (bm5.class) {
            add = bm5.f7905j.add(file.getAbsoluteFile());
        }
        if (!add) {
            z92.m21532m(file, "Another SimpleCache instance uses the folder: ");
            return null;
        }
        bm5Var.f7906a = file;
        bm5Var.f7907b = ib3Var;
        bm5Var.f7908c = c3401ll;
        bm5Var.f7909d = go2Var2;
        bm5Var.f7910e = new HashMap();
        bm5Var.f7911f = new Random();
        bm5Var.f7912g = true;
        bm5Var.f7913h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new am5(bm5Var, conditionVariable).start();
        conditionVariable.block();
        VarHandle.storeStoreFence();
        return bm5Var;
    }
}

// ===== FILE: com/wispr/p010ui/p011di/UIAppModule_ProvideApplicationScopeFactory.java =====
package com.wispr.p010ui.p011di;

import kotlinx.coroutines.CoroutineScope;
import p000.ph6;
import p000.xw4;
import p000.yd4;

/* loaded from: classes3.dex */
public final class UIAppModule_ProvideApplicationScopeFactory implements xw4 {
    public static UIAppModule_ProvideApplicationScopeFactory create() {
        return ph6.f34632a;
    }

    public static CoroutineScope provideApplicationScope() {
        CoroutineScope provideApplicationScope = UIAppModule.INSTANCE.provideApplicationScope();
        yd4.m21231f(provideApplicationScope);
        return provideApplicationScope;
    }

    @Override // p000.yw4
    public CoroutineScope get() {
        return provideApplicationScope();
    }
}

// ===== FILE: com/wispr/p010ui/p011di/UIAppModule_ProvideCacheDataSourceFactoryFactory.java =====
package com.wispr.p010ui.p011di;

import p000.bm5;
import p000.ma0;
import p000.xw4;
import p000.yd4;

/* loaded from: classes3.dex */
public final class UIAppModule_ProvideCacheDataSourceFactoryFactory implements xw4 {
    private final xw4 cacheProvider;

    private UIAppModule_ProvideCacheDataSourceFactoryFactory(xw4 xw4Var) {
        this.cacheProvider = xw4Var;
    }

    public static UIAppModule_ProvideCacheDataSourceFactoryFactory create(xw4 xw4Var) {
        return new UIAppModule_ProvideCacheDataSourceFactoryFactory(xw4Var);
    }

    public static ma0 provideCacheDataSourceFactory(bm5 bm5Var) {
        ma0 provideCacheDataSourceFactory = UIAppModule.INSTANCE.provideCacheDataSourceFactory(bm5Var);
        yd4.m21231f(provideCacheDataSourceFactory);
        return provideCacheDataSourceFactory;
    }

    @Override // p000.yw4
    public ma0 get() {
        return provideCacheDataSourceFactory((bm5) this.cacheProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/p011di/UIAppModule_ProvideDefaultDispatcherFactory.java =====
package com.wispr.p010ui.p011di;

import kotlinx.coroutines.CoroutineDispatcher;
import p000.qh6;
import p000.xw4;
import p000.yd4;

/* loaded from: classes3.dex */
public final class UIAppModule_ProvideDefaultDispatcherFactory implements xw4 {
    public static UIAppModule_ProvideDefaultDispatcherFactory create() {
        return qh6.f35561a;
    }

    public static CoroutineDispatcher provideDefaultDispatcher() {
        CoroutineDispatcher provideDefaultDispatcher = UIAppModule.INSTANCE.provideDefaultDispatcher();
        yd4.m21231f(provideDefaultDispatcher);
        return provideDefaultDispatcher;
    }

    @Override // p000.yw4
    public CoroutineDispatcher get() {
        return provideDefaultDispatcher();
    }
}

// ===== FILE: com/wispr/p010ui/p011di/UIAppModule_ProvideSimpleCacheFactory.java =====
package com.wispr.p010ui.p011di;

import android.content.Context;
import p000.bm5;
import p000.xw4;
import p000.yd4;

/* loaded from: classes3.dex */
public final class UIAppModule_ProvideSimpleCacheFactory implements xw4 {
    private final xw4 contextProvider;

    private UIAppModule_ProvideSimpleCacheFactory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static UIAppModule_ProvideSimpleCacheFactory create(xw4 xw4Var) {
        return new UIAppModule_ProvideSimpleCacheFactory(xw4Var);
    }

    public static bm5 provideSimpleCache(Context context) {
        bm5 provideSimpleCache = UIAppModule.INSTANCE.provideSimpleCache(context);
        yd4.m21231f(provideSimpleCache);
        return provideSimpleCache;
    }

    @Override // p000.yw4
    public bm5 get() {
        return provideSimpleCache((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/p011di/UIModuleAppScope.java =====
package com.wispr.p010ui.p011di;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

@Retention(RetentionPolicy.CLASS)
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000Ê\u0001\u000e\b\u0003\u0012\n\b\u0004\u0012\u0006\b\n0\u00058\u0006Ê\u0001\u0002\b\u0007¨\u0006\u0002"}, m14736d2 = {"Lcom/wispr/ui/di/UIModuleAppScope;", "", "ui", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "BINARY", "Ljavax/inject/Qualifier;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public @interface UIModuleAppScope {
}

// ===== FILE: com/wispr/p010ui/p011di/VideoCacheEntryPoint.java =====
package com.wispr.p010ui.p011di;

import kotlin.Metadata;
import p000.ma0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/di/VideoCacheEntryPoint;", "", "Lma0;", "cacheDataSourceFactory", "()Lma0;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface VideoCacheEntryPoint {
    ma0 cacheDataSourceFactory();
}
