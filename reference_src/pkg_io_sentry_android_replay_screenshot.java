// Package bundle: io.sentry.android.replay.screenshot (13 classes)

// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_274 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_274
package io.sentry.android.replay.screenshot;

public final class AppClass_274 /* orig: a */ {
    public final int d;
    public c e;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        if (if-eqz(e)) goto L_1c;
        e.isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_18;
        e.recycle();
      L_18:
      L_1a:
        throw e;
      L_1c:
        m.release();
        l.release();
        return;
        k.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_41;
        c.getLogger();
        r0.f(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping picture render", 0);
      L_41:
        f.getAndSet(0);
        if (if-nez(AtomicReference.getAndSet(..))) goto L_4e;
      L_4e:
        m.lockHardwareCanvas();
        Surface.lockHardwareCanvas(..).drawColor(0xff000000, PorterDuff$Mode.CLEAR);
        AtomicReference.getAndSet(..).draw(Surface.lockHardwareCanvas(..));
        m.unlockCanvasAndPost(Surface.lockHardwareCanvas(..));
        if (if-nez(e)) goto L_8e;
        g.a();
        if (if-nez(e)) goto L_82;
        Bitmap.createBitmap(a, b, Bitmap$Config.ARGB_8888);
        e = Bitmap.createBitmap(..);
      L_82:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
      L_88:
        throw 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        throw Bitmap.createBitmap(..);
      L_8e:
        k.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_a6;
        c.getLogger();
        r0.f(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", a);
      L_a6:
        e.getClass();
        new Object();
        a = v5.getLogger(..);
        VarHandle.storeStoreFence();
        a.p();
        PixelCopy.request(m, e, new Object(..), v.p(..));
        m.unlockCanvasAndPost(new Object(..));
        throw m;
      L_c8:
        c.getLogger();
        r0.d(SentryLevel.ERROR, "Canvas Strategy: picture render failed", m);
        i.set(0);
      L_da:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_275 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_275
package io.sentry.android.replay.screenshot;

public final class AppClass_275 /* orig: b */ {
    public c a;

    public final void onPixelCopyFinished(int p0) {
        k.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_1b;
        c.getLogger();
        r0.f(SentryLevel.DEBUG, "CanvasStrategy is closed, ignoring capture result", 0);
        return;
      L_1b:
        if (if-nez(SentryLevel.DEBUG)) goto L_33;
        i.set(1);
        if (if-eqz(e)) goto L_32;
        e.isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_32;
        b.Q(e);
      L_32:
        return;
      L_33:
        c.getLogger();
        xp5.j(e, "Canvas Strategy: PixelCopy failed with code ");
        r0.f(SentryLevel.ERROR, xp5.j(..), "Canvas Strategy: PixelCopy failed with code ");
        i.set(0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_276 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_276
package io.sentry.android.replay.screenshot;

public final class AppClass_276 /* orig: c */ {
    public final v a;
    public final ReplayIntegration b;
    public final v5 c;
    public final q d;
    public Bitmap e;
    public final AtomicReference f;
    public final AutoClosableReentrantLock g;
    public final y63 h;
    public final AtomicBoolean i;
    public final g j;
    public final AtomicBoolean k;
    public final SurfaceTexture l;
    public final Surface m;
    public final a n;

    public c(v p0, ReplayIntegration p1, v5 p2, q p3) {
        p0.getClass();
        new Object();
        a = p0;
        b = p1;
        c = p2;
        d = p3;
        new AtomicReference(0);
        f = new AtomicReference(..);
        new ReentrantLock();
        g = new ReentrantLock(..);
        new CanvasStrategy$prescaledMatrix$2(new Object(..));
        a.a(LazyThreadSafetyMode.i, new CanvasStrategy$prescaledMatrix$2(..));
        h = a.a(..);
        new AtomicBoolean(0);
        i = new AtomicBoolean(..);
        new Canvas();
        new Paint();
        b = new Paint(..);
        new Paint();
        c = new Paint(..);
        new Rect();
        d = new Rect(..);
        Bitmap.createBitmap(1, 1, Bitmap$Config.ARGB_8888);
        Bitmap.createBitmap(..).getClass();
        e = Bitmap.createBitmap(..);
        new Canvas(Bitmap.createBitmap(..));
        f = new Canvas(..);
        new Rect(0, 0, 1, 1);
        g = new Rect(..);
        new WeakHashMap();
        h = new WeakHashMap(..);
        VarHandle.storeStoreFence();
        j = new Canvas(..);
        new AtomicBoolean(0);
        k = new AtomicBoolean(..);
        new SurfaceTexture(0);
        new SurfaceTexture(..).setDefaultBufferSize(a, b);
        l = new SurfaceTexture(..);
        new Surface(new SurfaceTexture(..));
        m = new Surface(..);
        a.a("ReplayCanvasStrategy");
        new a(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        n = new a(..);
        return;
    }

    public final boolean a() {
        i.get();
        return AtomicBoolean.get(..);
    }

    public final void b() {
        i.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_17;
        if (if-eqz(e)) goto L_17;
        e.isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_17;
        b.Q(e);
      L_17:
        return;
    }

    public final void c(View p0) {
        k.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_9;
      L_9:
        new Picture();
        new Picture(..).beginRecording(a, b);
        Picture.beginRecording(..).getClass();
        j.getClass();
        a = Picture.beginRecording(..);
        h.getValue();
        j.setMatrix(y63.getValue(..));
        p0.draw(j);
        new Picture(..).endRecording();
        k.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_50;
        f.set(new Picture(..));
        a.p();
        new c(n, "screenshot_recorder.canvas");
        c.d(v.p(..), new c(..));
      L_50:
        return;
    }

    public final void close() {
        k.set(1);
        a.p();
        new a(1);
        e = this;
        VarHandle.storeStoreFence();
        new c(new a(..), "CanvasStrategy.close");
        c.d(v.p(..), new c(..));
        f.getAndSet(0);
        return;
    }

    public final void d(Handler p0, c p1) {
        p0.post(p1);
        return;
        c.getLogger();
        String.concat(d);
        r0.d(SentryLevel.ERROR, String.concat(..), p0);
        return;
    }

    public final void onContentChanged() {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_277 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_277
package io.sentry.android.replay.screenshot;

public final class AppClass_277 /* orig: d */ {
    public e d;
    public e e;
    public View i;

    public final void run() {
        m.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_4d;
        g.isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_18;
      L_18:
        new ArrayList();
        new Canvas(g);
        i.getValue();
        new Canvas(..).setMatrix(y63.getValue(..));
        new PixelCopyStrategy$capture$1$1$1(d, new ArrayList(..), new Canvas(..));
        e.a(new PixelCopyStrategy$capture$1$1$1(..));
        b.getReplayController();
        Object.getClass();
        a.Q(g);
        j.set(1);
        l.set(0);
        return;
      L_4d:
        b.getLogger();
        r0.f(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping masking", b);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_278 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_278
package io.sentry.android.replay.screenshot;

public final class AppClass_278 /* orig: e */ {
    public final ReplayIntegration a;
    public final v5 b;
    public final q c;
    public final b d;
    public final d e;
    public final y63 f;
    public final Bitmap g;
    public final y63 h;
    public final y63 i;
    public final AtomicBoolean j;
    public final y63 k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;

    public e(v p0, ReplayIntegration p1, v5 p2, q p3, a p4) {
        p0.getClass();
        new Object();
        a = p1;
        b = p2;
        c = p3;
        d = w;
        e = v;
        a.a(LazyThreadSafetyMode.i, PixelCopyStrategy$singlePixelBitmap$2.d);
        f = a.a(..);
        Bitmap.createBitmap(a, b, Bitmap$Config.ARGB_8888);
        Bitmap.createBitmap(..).getClass();
        g = Bitmap.createBitmap(..);
        new PixelCopyStrategy$singlePixelBitmapCanvas$2(new Object(..));
        a.a(LazyThreadSafetyMode.i, new PixelCopyStrategy$singlePixelBitmapCanvas$2(..));
        h = a.a(..);
        new PixelCopyStrategy$prescaledMatrix$2(new Object(..));
        a.a(LazyThreadSafetyMode.i, new PixelCopyStrategy$prescaledMatrix$2(..));
        i = a.a(..);
        new AtomicBoolean(0);
        j = new AtomicBoolean(..);
        a.a(LazyThreadSafetyMode.i, PixelCopyStrategy$maskingPaint$2.d);
        k = a.a(..);
        new AtomicBoolean(0);
        l = new AtomicBoolean(..);
        new AtomicBoolean(0);
        m = new AtomicBoolean(..);
        return;
    }

    public final boolean a() {
        j.get();
        return AtomicBoolean.get(..);
    }

    public final void b() {
        j.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_15;
        g.isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_15;
        a.Q(g);
      L_15:
        return;
    }

    public final void c(View p0) {
        a.z(p0);
        if (if-nez(a.z(..))) goto L_17;
        b.getLogger();
        r0.f(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", b);
        return;
      L_17:
        m.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_2d;
        b.getLogger();
        r0.f(SentryLevel.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", b);
        return;
      L_2d:
        l.set(0);
        new i(1);
        b = v5.getLogger(..);
        c = SentryLevel.DEBUG;
        VarHandle.storeStoreFence();
        PixelCopy.request("PixelCopyStrategy is closed, not capturing screenshot", g, new i(..), b);
        return;
        b.getLogger();
        r0.d(SentryLevel.WARNING, "Failed to capture replay recording", b);
        j.set(0);
        return;
    }

    public final void close() {
        m.set(1);
        new a(9);
        e = this;
        VarHandle.storeStoreFence();
        new c(new a(..), "PixelCopyStrategy.close");
        d.submit(new c(..));
        return;
    }

    public final void onContentChanged() {
        l.set(1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_279 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_279
package io.sentry.android.replay.screenshot;

public abstract class AppClass_279 /* orig: f */ {
    public abstract boolean a() {
        // native or abstract
    }

    public abstract void b() {
        // native or abstract
    }

    public abstract void c(View p0) {
        // native or abstract
    }

    public abstract void close() {
        // native or abstract
    }

    public abstract void onContentChanged() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.AppClass_280 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.screenshot.AppClass_280
package io.sentry.android.replay.screenshot;

public final class AppClass_280 /* orig: g */ extends Canvas {
    public Canvas a;
    public Paint b;
    public Paint c;
    public Rect d;
    public Bitmap e;
    public Canvas f;
    public Rect g;
    public WeakHashMap h;

    public static BitmapShader c(Paint p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
        p0.getShader();
        if (if-eqz(v2)) goto L_12;
        p0.setShader(0);
        return Paint.getShader(..);
      L_12:
        return 0;
    }

    public final void a(float p0, float p1, Paint p2) {
        p2.getColorFilter();
        c.setColorFilter(Paint.getColorFilter(..));
        p2.getColor();
        Color.red(Paint.getColor(..));
        Color.green(Paint.getColor(..));
        Color.blue(Paint.getColor(..));
        Color.argb(100, Color.red(..), Color.green(..), Color.blue(..));
        c.setColor(Color.argb(..));
        g.drawRoundRect(Color.green(..), 100, v3, v4, 10.0f, 10.0f, c);
        return;
    }

    public final Canvas b() {
        if (if-eqz(a)) goto L_5;
        return a;
      L_5:
        Intrinsics.i("delegate");
        throw 0;
    }

    public final boolean clipOutPath(Path p0) {
        p0.getClass();
        g.b();
        g.b(..).clipOutPath(p0);
        return Canvas.clipOutPath(..);
    }

    public final boolean clipOutRect(float p0, float p1, float p2, float p3) {
        g.b();
        g.b(..).clipOutRect(p0, p1, p2, p3);
        return Canvas.clipOutRect(..);
    }

    public final boolean clipOutRect(int p0, int p1, int p2, int p3) {
        g.b();
        g.b(..).clipOutRect(p0, p1, p2, p3);
        return Canvas.clipOutRect(..);
    }

    public final boolean clipOutRect(Rect p0) {
        p0.getClass();
        g.b();
        g.b(..).clipOutRect(p0);
        return Canvas.clipOutRect(..);
    }

    public final boolean clipOutRect(RectF p0) {
        p0.getClass();
        g.b();
        g.b(..).clipOutRect(p0);
        return Canvas.clipOutRect(..);
    }

    public final boolean clipPath(Path p0) {
        p0.getClass();
        g.b();
        g.b(..).clipPath(p0);
        return Canvas.clipPath(..);
    }

    public final boolean clipPath(Path p0, Region$Op p1) {
        p0.getClass();
        p1.getClass();
        g.b();
        g.b(..).clipPath(p0, p1);
        return Canvas.clipPath(..);
    }

    public final boolean clipRect(float p0, float p1, float p2, float p3) {
        g.b();
        g.b(..).clipRect(p0, p1, p2, p3);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(float p0, float p1, float p2, float p3, Region$Op p4) {
        p4.getClass();
        g.b();
        g.b(..).clipRect(p0, p1, p2, p3, p4);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(int p0, int p1, int p2, int p3) {
        g.b();
        g.b(..).clipRect(p0, p1, p2, p3);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(Rect p0) {
        p0.getClass();
        g.b();
        g.b(..).clipRect(p0);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(Rect p0, Region$Op p1) {
        p0.getClass();
        p1.getClass();
        g.b();
        g.b(..).clipRect(p0, p1);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(RectF p0) {
        p0.getClass();
        g.b();
        g.b(..).clipRect(p0);
        return Canvas.clipRect(..);
    }

    public final boolean clipRect(RectF p0, Region$Op p1) {
        p0.getClass();
        p1.getClass();
        g.b();
        g.b(..).clipRect(p0, p1);
        return Canvas.clipRect(..);
    }

    public final void concat(Matrix p0) {
        g.b();
        g.b(..).concat(p0);
        return;
    }

    public final int d(Bitmap p0, Paint p1, Rect p2) {
        p0.isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_11;
        return 0xff000000;
      L_11:
        h.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_30;
        d.intValue();
        p0.getGenerationId();
        if (if-ne(Number.intValue(..), Bitmap.getGenerationId(..))) goto L_30;
        e.intValue();
        return Number.intValue(..);
      L_30:
        p0.getConfig();
        if (if-ne(Bitmap.getConfig(..), Bitmap$Config.HARDWARE)) goto L_51;
        g.c(p1);
        p0.asShared();
        f.drawBitmap(Bitmap.asShared(..), p2, g, p1);
        if (if-eqz(g.c(..))) goto L_4c;
        if (if-nez(p1)) goto L_49;
      L_49:
        p1.setShader(g.c(..));
      L_4c:
        e.getPixel(0, 0);
      L_51:
        p0.getConfig();
        if (if-eq(Bitmap.getConfig(..), Bitmap$Config.HARDWARE)) goto L_6a;
        g.c(p1);
        f.drawBitmap(p0, p2, g, p1);
        if (if-eqz(g.c(..))) goto L_66;
        if (if-nez(p1)) goto L_63;
      L_63:
        p1.setShader(g.c(..));
      L_66:
        e.getPixel(0, 0);
      L_6a:
        p0.getGenerationId();
        Integer.valueOf(Bitmap.getGenerationId(..));
        Integer.valueOf(Bitmap.getPixel(..));
        new Pair(Integer.valueOf(..), Integer.valueOf(..));
        Number.intValue(..).put(p0, new Pair(..));
        return Bitmap.getPixel(..);
    }

    public final void disableZ() {
        g.b();
        g.b(..).disableZ();
        return;
    }

    public final void drawARGB(int p0, int p1, int p2, int p3) {
        g.b();
        g.b(..).drawARGB(p0, p1, p2, p3);
        return;
    }

    public final void drawArc(float p0, float p1, float p2, float p3, float p4, float p5, boolean p6, Paint p7) {
        p7.getClass();
        g.c(p7);
        g.b();
        g.b(..).drawArc(p0, p1, p2, p3, p4, p5, p6, p7);
        p7.setShader(g.c(..));
        return;
    }

    public final void drawArc(RectF p0, float p1, float p2, boolean p3, Paint p4) {
        p0.getClass();
        p4.getClass();
        g.c(p4);
        g.b();
        g.b(..).drawArc(p0, p1, p2, p3, p4);
        p4.setShader(g.c(..));
        return;
    }

    public final void drawBitmap(Bitmap p0, float p1, float p2, Paint p3) {
        p0.getClass();
        g.d(p0, p3, 0);
        b.setColor(g.d(..));
        b.setColorFilter(0);
        g.b();
        p0.getWidth();
        p0.getHeight();
        g.b(..).drawRect(p1, p2, v4, v5, b);
        return;
    }

    public final void drawBitmap(Bitmap p0, Matrix p1, Paint p2) {
        p0.getClass();
        p1.getClass();
        g.d(p0, p2, 0);
        b.setColor(g.d(..));
        b.setColorFilter(0);
        g.b();
        g.b(..).save();
        g.b();
        g.b(..).setMatrix(p1);
        g.b();
        p0.getWidth();
        p0.getHeight();
        g.b(..).drawRect(0, 0, v4, v5, b);
        g.b();
        g.b(..).restoreToCount(Canvas.save(..));
        return;
    }

    public final void drawBitmap(Bitmap p0, Rect p1, Rect p2, Paint p3) {
        p0.getClass();
        p2.getClass();
        g.d(p0, p3, p1);
        b.setColor(g.d(..));
        b.setColorFilter(0);
        g.b();
        g.b(..).drawRect(p2, b);
        return;
    }

    public final void drawBitmap(Bitmap p0, Rect p1, RectF p2, Paint p3) {
        p0.getClass();
        p2.getClass();
        g.d(p0, p3, p1);
        b.setColor(g.d(..));
        b.setColorFilter(0);
        g.b();
        g.b(..).drawRect(p2, b);
        return;
    }

    public final void drawBitmap(int[] p0, int p1, int p2, float p3, float p4, int p5, int p6, boolean p7, Paint p8) {
        p0.getClass();
        return;
    }

    public final void drawBitmap(int[] p0, int p1, int p2, int p3, int p4, int p5, int p6, boolean p7, Paint p8) {
        p0.getClass();
        return;
    }

    public final void drawBitmapMesh(Bitmap p0, int p1, int p2, float[] p3, int p4, int[] p5, int p6, Paint p7) {
        p0.getClass();
        p3.getClass();
        return;
    }

    public final void drawCircle(float p0, float p1, float p2, Paint p3) {
        p3.getClass();
        g.c(p3);
        g.b();
        g.b(..).drawCircle(p0, p1, p2, p3);
        p3.setShader(g.c(..));
        return;
    }

    public final void drawColor(int p0) {
        g.b();
        g.b(..).drawColor(p0);
        return;
    }

    public final void drawColor(int p0, BlendMode p1) {
        p1.getClass();
        g.b();
        g.b(..).drawColor(p0, p1);
        return;
    }

    public final void drawColor(int p0, PorterDuff$Mode p1) {
        p1.getClass();
        g.b();
        g.b(..).drawColor(p0, p1);
        return;
    }

    public final void drawColor(long p0) {
        g.b();
        g.b(..).drawColor(p0, v2);
        return;
    }

    public final void drawColor(long p0, BlendMode p1) {
        p1.getClass();
        g.b();
        g.b(..).drawColor(p0, v2, p1);
        return;
    }

    public final void drawDoubleRoundRect(RectF p0, float p1, float p2, RectF p3, float p4, float p5, Paint p6) {
        p0.getClass();
        p3.getClass();
        p6.getClass();
        g.c(p6);
        g.b();
        g.b(..).drawDoubleRoundRect(p0, p1, p2, p3, p4, p5, p6);
        p6.setShader(g.c(..));
        return;
    }

    public final void drawDoubleRoundRect(RectF p0, float[] p1, RectF p2, float[] p3, Paint p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        g.c(p4);
        g.b();
        g.b(..).drawDoubleRoundRect(p0, p1, p2, p3, p4);
        p4.setShader(g.c(..));
        return;
    }

    public final void drawGlyphs(int[] p0, int p1, float[] p2, int p3, int p4, Font p5, Paint p6) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        return;
    }

    public final void drawLine(float p0, float p1, float p2, float p3, Paint p4) {
        p4.getClass();
        g.c(p4);
        g.b();
        g.b(..).drawLine(p0, p1, p2, p3, p4);
        p4.setShader(g.c(..));
        return;
    }

    public final void drawLines(float[] p0, int p1, int p2, Paint p3) {
        p0.getClass();
        p3.getClass();
        g.c(p3);
        g.b();
        g.b(..).drawLines(p0, p1, p2, p3);
        p3.setShader(g.c(..));
        return;
    }

    public final void drawLines(float[] p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawLines(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawMesh(Mesh p0, BlendMode p1, Paint p2) {
        p0.getClass();
        p2.getClass();
        return;
    }

    public final void drawOval(float p0, float p1, float p2, float p3, Paint p4) {
        p4.getClass();
        g.c(p4);
        g.b();
        g.b(..).drawOval(p0, p1, p2, p3, p4);
        p4.setShader(g.c(..));
        return;
    }

    public final void drawOval(RectF p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawOval(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawPaint(Paint p0) {
        p0.getClass();
        g.c(p0);
        g.b();
        g.b(..).drawPaint(p0);
        p0.setShader(g.c(..));
        return;
    }

    public final void drawPatch(NinePatch p0, Rect p1, Paint p2) {
        p0.getClass();
        p1.getClass();
        g.c(p2);
        g.b();
        g.b(..).drawPatch(p0, p1, p2);
        if (if-nez(p2)) goto L_14;
        return;
      L_14:
        p2.setShader(g.c(..));
        return;
    }

    public final void drawPatch(NinePatch p0, RectF p1, Paint p2) {
        p0.getClass();
        p1.getClass();
        g.c(p2);
        g.b();
        g.b(..).drawPatch(p0, p1, p2);
        if (if-nez(p2)) goto L_14;
        return;
      L_14:
        p2.setShader(g.c(..));
        return;
    }

    public final void drawPath(Path p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawPath(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawPicture(Picture p0) {
        p0.getClass();
        b.setColorFilter(0);
        b.setColor(0xff000000);
        g.b();
        p0.getWidth();
        p0.getHeight();
        g.b(..).drawRect(0, 0, v3, v4, b);
        return;
    }

    public final void drawPicture(Picture p0, Rect p1) {
        p0.getClass();
        p1.getClass();
        b.setColorFilter(0);
        b.setColor(0xff000000);
        g.b();
        g.b(..).drawRect(p1, b);
        return;
    }

    public final void drawPicture(Picture p0, RectF p1) {
        p0.getClass();
        p1.getClass();
        b.setColorFilter(0);
        b.setColor(0xff000000);
        g.b();
        g.b(..).drawRect(p1, b);
        return;
    }

    public final void drawPoint(float p0, float p1, Paint p2) {
        p2.getClass();
        g.c(p2);
        g.b();
        g.b(..).drawPoint(p0, p1, p2);
        p2.setShader(g.c(..));
        return;
    }

    public final void drawPoints(float[] p0, int p1, int p2, Paint p3) {
        p3.getClass();
        g.c(p3);
        g.b();
        g.b(..).drawPoints(p0, p1, p2, p3);
        p3.setShader(g.c(..));
        return;
    }

    public final void drawPoints(float[] p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawPoints(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawPosText(String p0, float[] p1, Paint p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        return;
    }

    public final void drawPosText(char[] p0, int p1, int p2, float[] p3, Paint p4) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        return;
    }

    public final void drawRGB(int p0, int p1, int p2) {
        g.b();
        g.b(..).drawRGB(p0, p1, p2);
        return;
    }

    public final void drawRect(float p0, float p1, float p2, float p3, Paint p4) {
        p4.getClass();
        g.c(p4);
        g.b();
        g.b(..).drawRect(p0, p1, p2, p3, p4);
        p4.setShader(g.c(..));
        return;
    }

    public final void drawRect(Rect p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawRect(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawRect(RectF p0, Paint p1) {
        p0.getClass();
        p1.getClass();
        g.c(p1);
        g.b();
        g.b(..).drawRect(p0, p1);
        p1.setShader(g.c(..));
        return;
    }

    public final void drawRenderNode(RenderNode p0) {
        p0.getClass();
        return;
    }

    public final void drawRoundRect(float p0, float p1, float p2, float p3, float p4, float p5, Paint p6) {
        p6.getClass();
        g.c(p6);
        g.b();
        g.b(..).drawRoundRect(p0, p1, p2, p3, p4, p5, p6);
        p6.setShader(g.c(..));
        return;
    }

    public final void drawRoundRect(RectF p0, float p1, float p2, Paint p3) {
        p0.getClass();
        p3.getClass();
        g.c(p3);
        g.b();
        g.b(..).drawRoundRect(p0, p1, p2, p3);
        p3.setShader(g.c(..));
        return;
    }

    public final void drawText(CharSequence p0, int p1, int p2, float p3, float p4, Paint p5) {
        p0.getClass();
        p5.getClass();
        p0.toString();
        p0.length();
        p5.getTextBounds(Object.toString(..), 0, CharSequence.length(..), d);
        g.a(p3, p4, p5);
        return;
    }

    public final void drawText(String p0, float p1, float p2, Paint p3) {
        p0.getClass();
        p3.getClass();
        p0.length();
        p3.getTextBounds(p0, 0, String.length(..), d);
        g.a(p1, p2, p3);
        return;
    }

    public final void drawText(String p0, int p1, int p2, float p3, float p4, Paint p5) {
        p0.getClass();
        p5.getClass();
        p5.getTextBounds(p0, p1, p2, d);
        g.a(p3, p4, p5);
        return;
    }

    public final void drawText(char[] p0, int p1, int p2, float p3, float p4, Paint p5) {
        p0.getClass();
        p5.getClass();
        p5.getTextBounds(p0, p1, p2, d);
        g.a(p3, p4, p5);
        return;
    }

    public final void drawTextOnPath(String p0, Path p1, float p2, float p3, Paint p4) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        return;
    }

    public final void drawTextOnPath(char[] p0, int p1, int p2, Path p3, float p4, float p5, Paint p6) {
        p0.getClass();
        p3.getClass();
        p6.getClass();
        return;
    }

    public final void drawTextRun(MeasuredText p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        p0.getClass();
        p8.getClass();
        p0.toString();
        p8.getTextBounds(Object.toString(..), p1, p2, d);
        g.a(p5, p6, p8);
        return;
    }

    public final void drawTextRun(CharSequence p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        p0.getClass();
        p8.getClass();
        p0.toString();
        p8.getTextBounds(Object.toString(..), p1, p2, d);
        g.a(p5, p6, p8);
        return;
    }

    public final void drawTextRun(char[] p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        p0.getClass();
        p8.getClass();
        p8.getTextBounds(p0, 0, p1, d);
        g.a(p5, p6, p8);
        return;
    }

    public final void drawVertices(Canvas$VertexMode p0, int p1, float[] p2, int p3, float[] p4, int p5, int[] p6, int p7, short[] p8, int p9, int p10, Paint p11) {
        p0.getClass();
        p2.getClass();
        p11.getClass();
        return;
    }

    public final void enableZ() {
        g.b();
        g.b(..).enableZ();
        return;
    }

    public final boolean getClipBounds(Rect p0) {
        p0.getClass();
        g.b();
        g.b(..).getClipBounds(p0);
        return Canvas.getClipBounds(..);
    }

    public final int getDensity() {
        g.b();
        g.b(..).getDensity();
        return Canvas.getDensity(..);
    }

    public final DrawFilter getDrawFilter() {
        g.b();
        g.b(..).getDrawFilter();
        return Canvas.getDrawFilter(..);
    }

    public final int getHeight() {
        g.b();
        g.b(..).getHeight();
        return Canvas.getHeight(..);
    }

    public final void getMatrix(Matrix p0) {
        p0.getClass();
        g.b();
        g.b(..).getMatrix(p0);
        return;
    }

    public final int getMaximumBitmapHeight() {
        g.b();
        g.b(..).getMaximumBitmapHeight();
        return Canvas.getMaximumBitmapHeight(..);
    }

    public final int getMaximumBitmapWidth() {
        g.b();
        g.b(..).getMaximumBitmapWidth();
        return Canvas.getMaximumBitmapWidth(..);
    }

    public final int getSaveCount() {
        g.b();
        g.b(..).getSaveCount();
        return Canvas.getSaveCount(..);
    }

    public final int getWidth() {
        g.b();
        g.b(..).getWidth();
        return Canvas.getWidth(..);
    }

    public final boolean isHardwareAccelerated() {
        return 0;
    }

    public final boolean isOpaque() {
        g.b();
        g.b(..).isOpaque();
        return Canvas.isOpaque(..);
    }

    public final boolean quickReject(float p0, float p1, float p2, float p3) {
        g.b();
        g.b(..).quickReject(p0, p1, p2, p3);
        return Canvas.quickReject(..);
    }

    public final boolean quickReject(float p0, float p1, float p2, float p3, Canvas$EdgeType p4) {
        p4.getClass();
        g.b();
        g.b(..).quickReject(p0, p1, p2, p3, p4);
        return Canvas.quickReject(..);
    }

    public final boolean quickReject(Path p0) {
        p0.getClass();
        g.b();
        g.b(..).quickReject(p0);
        return Canvas.quickReject(..);
    }

    public final boolean quickReject(Path p0, Canvas$EdgeType p1) {
        p0.getClass();
        p1.getClass();
        g.b();
        g.b(..).quickReject(p0, p1);
        return Canvas.quickReject(..);
    }

    public final boolean quickReject(RectF p0) {
        p0.getClass();
        g.b();
        g.b(..).quickReject(p0);
        return Canvas.quickReject(..);
    }

    public final boolean quickReject(RectF p0, Canvas$EdgeType p1) {
        p0.getClass();
        p1.getClass();
        g.b();
        g.b(..).quickReject(p0, p1);
        return Canvas.quickReject(..);
    }

    public final void restore() {
        g.b();
        g.b(..).restore();
        return;
    }

    public final void restoreToCount(int p0) {
        g.b();
        g.b(..).restoreToCount(p0);
        return;
    }

    public final void rotate(float p0) {
        g.b();
        g.b(..).rotate(p0);
        return;
    }

    public final int save() {
        g.b();
        g.b(..).save();
        return Canvas.save(..);
    }

    public final int saveLayer(float p0, float p1, float p2, float p3, Paint p4) {
        g.c(p4);
        g.b();
        g.b(..).saveLayer(p0, p1, p2, p3, p4);
        if (if-nez(p4)) goto L_f;
        return Canvas.saveLayer(..);
      L_f:
        p4.setShader(g.c(..));
        return Canvas.saveLayer(..);
    }

    public final int saveLayer(float p0, float p1, float p2, float p3, Paint p4, int p5) {
        g.c(p4);
        g.b();
        g.b(..).saveLayer(p0, p1, p2, p3, p4, p5);
        if (if-nez(p4)) goto L_f;
        return Canvas.saveLayer(..);
      L_f:
        p4.setShader(g.c(..));
        return Canvas.saveLayer(..);
    }

    public final int saveLayer(RectF p0, Paint p1) {
        g.c(p1);
        g.b();
        g.b(..).saveLayer(p0, p1);
        if (if-nez(p1)) goto L_f;
        return Canvas.saveLayer(..);
      L_f:
        p1.setShader(g.c(..));
        return Canvas.saveLayer(..);
    }

    public final int saveLayer(RectF p0, Paint p1, int p2) {
        g.c(p1);
        g.b();
        g.b(..).saveLayer(p0, p1, p2);
        if (if-nez(p1)) goto L_f;
        return Canvas.saveLayer(..);
      L_f:
        p1.setShader(g.c(..));
        return Canvas.saveLayer(..);
    }

    public final int saveLayerAlpha(float p0, float p1, float p2, float p3, int p4) {
        g.b();
        g.b(..).saveLayerAlpha(p0, p1, p2, p3, p4);
        return Canvas.saveLayerAlpha(..);
    }

    public final int saveLayerAlpha(float p0, float p1, float p2, float p3, int p4, int p5) {
        g.b();
        g.b(..).saveLayerAlpha(p0, p1, p2, p3, p4, p5);
        return Canvas.saveLayerAlpha(..);
    }

    public final int saveLayerAlpha(RectF p0, int p1) {
        g.b();
        g.b(..).saveLayerAlpha(p0, p1);
        return Canvas.saveLayerAlpha(..);
    }

    public final int saveLayerAlpha(RectF p0, int p1, int p2) {
        g.b();
        g.b(..).saveLayerAlpha(p0, p1, p2);
        return Canvas.saveLayerAlpha(..);
    }

    public final void scale(float p0, float p1) {
        g.b();
        g.b(..).scale(p0, p1);
        return;
    }

    public final void setBitmap(Bitmap p0) {
        g.b();
        g.b(..).setBitmap(p0);
        return;
    }

    public final void setDensity(int p0) {
        g.b();
        g.b(..).setDensity(p0);
        return;
    }

    public final void setDrawFilter(DrawFilter p0) {
        g.b();
        g.b(..).setDrawFilter(p0);
        return;
    }

    public final void setMatrix(Matrix p0) {
        g.b();
        g.b(..).setMatrix(p0);
        return;
    }

    public final void skew(float p0, float p1) {
        g.b();
        g.b(..).skew(p0, p1);
        return;
    }

    public final void translate(float p0, float p1) {
        g.b();
        g.b(..).translate(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.CanvasStrategy$prescaledMatrix$2
// ============================================================
package io.sentry.android.replay.screenshot;

final class CanvasStrategy$prescaledMatrix$2 extends Lambda {
    public final c d;

    public CanvasStrategy$prescaledMatrix$2(c p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        new Matrix();
        new Matrix(..).preScale(c, d);
        return new Matrix(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.PixelCopyStrategy$capture$1$1$1
// ============================================================
package io.sentry.android.replay.screenshot;

final class PixelCopyStrategy$capture$1$1$1 extends Lambda {
    public final e d;
    public final Canvas e;

    public PixelCopyStrategy$capture$1$1$1(e p0, ArrayList p1, Canvas p2) {
        d = p0;
        e = p2;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_168;
        if (if-lez(a)) goto L_168;
        if (if-lez(b)) goto L_168;
        if (if-nez(e)) goto L_1c;
        return Boolean.FALSE;
      L_1c:
        if (if-eqz(b)) goto L_87;
        a.c(e);
        m.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_7c;
        g.isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_7c;
        f.getValue();
        y63.getValue(..).isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_49;
      L_49:
        new Rect(e);
        new RectF(new Rect(..));
        i.getValue();
        y63.getValue(..).mapRect(new RectF(..));
        new RectF(..).round(new Rect(..));
        h.getValue();
        new Rect(0, 0, 1, 1);
        y63.getValue(..).drawBitmap(g, new Rect(..), new Rect(..), 0);
        f.getValue();
        y63.getValue(..).getPixel(0, 0);
      L_7c:
        Integer.valueOf(Bitmap.getPixel(..));
        new Pair(a.c(..), Integer.valueOf(..));
      L_87:
        if (if-eqz(Integer.valueOf(..))) goto L_116;
        if (if-eqz(g)) goto L_9c;
        g.e();
        if (if-eqz(f.e(..))) goto L_9c;
      L_97:
        f.e(..).intValue();
      L_9c:
        if (if-eqz(h)) goto L_a1;
      L_a1:
        if (if-nez(g)) goto L_ac;
        a.c(new Pair(..));
      L_ac:
        new ArrayList();
        g.d();
      L_b6:
        if (if-ge(0, f.d(..))) goto L_10b;
        g.c(0);
        g.b(0, f.c(..));
        g.g(0);
        g.f(0);
        if (if-lez(f.g(..))) goto L_cf;
      L_cf:
      L_d0:
        g.b(0, v15);
        if (if-nez(f.b(..))) goto L_e2;
        if (if-lez(f.f(..))) goto L_e2;
        g.b(0, f.f(..));
      L_e2:
        g.a(0);
        g.h(0);
        new Rect();
        left = left;
        right = f.b(..);
        top = top;
        bottom = f.h(..);
        new ArrayList(..).add(new Rect(..));
      L_10b:
      L_10c:
        Integer.valueOf(Integer.intValue(..));
        new Pair(new ArrayList(..), Integer.valueOf(..));
      L_116:
        a.c(new Pair(..));
        Integer.valueOf(Integer.intValue(..));
        new Pair(a.c(..), Integer.valueOf(..));
      L_123:
        e.intValue();
        k.getValue();
        y63.getValue(..).setColor(Number.intValue(..));
        d.iterator();
      L_13e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_15f;
        Iterable.iterator(..).next();
        new RectF(Iterator.next(..));
        k.getValue();
        e.drawRoundRect(new RectF(..), 10.0f, 10.0f, y63.getValue(..));
      L_15f:
        b.getReplayController();
        Object.getClass();
      L_168:
        return Boolean.TRUE;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.PixelCopyStrategy$maskingPaint$2
// ============================================================
package io.sentry.android.replay.screenshot;

final class PixelCopyStrategy$maskingPaint$2 extends Lambda {
    public static final PixelCopyStrategy$maskingPaint$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        new Paint();
        return new Paint(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.PixelCopyStrategy$prescaledMatrix$2
// ============================================================
package io.sentry.android.replay.screenshot;

final class PixelCopyStrategy$prescaledMatrix$2 extends Lambda {
    public final e d;

    public PixelCopyStrategy$prescaledMatrix$2(e p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        new Matrix();
        new Matrix(..).preScale(c, d);
        return new Matrix(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.PixelCopyStrategy$singlePixelBitmap$2
// ============================================================
package io.sentry.android.replay.screenshot;

final class PixelCopyStrategy$singlePixelBitmap$2 extends Lambda {
    public static final PixelCopyStrategy$singlePixelBitmap$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        Bitmap.createBitmap(1, 1, Bitmap$Config.ARGB_8888);
        Bitmap.createBitmap(..).getClass();
        return Bitmap.createBitmap(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.screenshot.PixelCopyStrategy$singlePixelBitmapCanvas$2
// ============================================================
package io.sentry.android.replay.screenshot;

final class PixelCopyStrategy$singlePixelBitmapCanvas$2 extends Lambda {
    public final e d;

    public PixelCopyStrategy$singlePixelBitmapCanvas$2(e p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        f.getValue();
        new Canvas(y63.getValue(..));
        return new Canvas(..);
    }

}

