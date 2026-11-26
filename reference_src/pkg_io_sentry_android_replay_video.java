// Package bundle: io.sentry.android.replay.video (5 classes)

// ============================================================
// CLASS: io.sentry.android.replay.video.AppClass_287 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.video.AppClass_287
package io.sentry.android.replay.video;

public final class AppClass_287 /* orig: a */ {
    public File a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(a, a);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(b, b)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(c, c)) goto L_25;
        return 0;
      L_25:
        if (if-eq(d, d)) goto L_2c;
        return 0;
      L_2c:
        if (if-eq(e, e)) goto L_33;
        return 0;
      L_33:
        Intrinsics.c(f, f);
        if (if-nez(Intrinsics.c(..))) goto L_3e;
        return 0;
      L_3e:
        return 1;
    }

    public final int hashCode() {
        a.hashCode();
        sx2.a(b, File.hashCode(..), 31);
        sx2.a(c, sx2.a(..), 31);
        sx2.a(d, sx2.a(..), 31);
        sx2.a(e, sx2.a(..), 31);
        f.hashCode();
        return String.hashCode(..);
    }

    public final String toString() {
        new StringBuilder("MuxerConfig(file=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", recordingWidth=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", recordingHeight=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", frameRate=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", bitRate=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", mimeType=");
        sx2.r(new StringBuilder(..), f, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.video.AppClass_288 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.video.AppClass_288
package io.sentry.android.replay.video;

public final class AppClass_288 /* orig: b */ {
    public long a;
    public MediaMuxer b;
    public boolean c;
    public int d;
    public int e;
    public long f;

}


// ============================================================
// CLASS: io.sentry.android.replay.video.AppClass_289 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.video.AppClass_289
package io.sentry.android.replay.video;

public final class AppClass_289 /* orig: c */ {
    public final v5 a;
    public final a b;
    public final MediaCodec c;
    public final y63 d;
    public final MediaCodec$BufferInfo e;
    public final b f;
    public Surface g;

    public c(v5 p0, a p1) {
        p0.getClass();
        new Object();
        a = p0;
        b = p1;
        a.a(LazyThreadSafetyMode.i, SimpleVideoEncoder$hasExynosCodec$2.d);
        a.a(..).getValue();
        y63.getValue(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_25;
        MediaCodec.createByCodecName("c2.android.avc.encoder");
      L_25:
        MediaCodec.createEncoderByType(f);
      L_2b:
        MediaCodec.createEncoderByType(..).getClass();
        c = MediaCodec.createEncoderByType(..);
        new SimpleVideoEncoder$mediaFormat$2(new Object(..));
        a.a(LazyThreadSafetyMode.i, new SimpleVideoEncoder$mediaFormat$2(..));
        d = a.a(..);
        new MediaCodec$BufferInfo();
        e = new MediaCodec$BufferInfo(..);
        a.getAbsolutePath();
        File.getAbsolutePath(..).getClass();
        new Object();
        a = 1232348160;
        new MediaMuxer(File.getAbsolutePath(..), 0);
        b = new MediaMuxer(..);
        VarHandle.storeStoreFence();
        f = new Object(..);
        return;
    }

    public final void a(boolean p0) {
        a.getSessionReplay();
        if (if-eqz(l)) goto L_29;
        a.getLogger();
        new StringBuilder("[Encoder]: drainCodec(");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        r0.f(SentryLevel.DEBUG, StringBuilder.toString(..), 41);
      L_29:
        if (if-eqz(p0)) goto L_45;
        a.getSessionReplay();
        if (if-eqz(l)) goto L_42;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "[Encoder]: sending EOS to encoder", v6);
      L_42:
        c.signalEndOfInputStream();
      L_45:
        c.getOutputBuffers();
      L_49:
        c.dequeueOutputBuffer(e, 100000L, "[Encoder]: sending EOS to encoder");
        if (if-ne(MediaCodec.dequeueOutputBuffer(..), -1)) goto L_6f;
        if (if-nez(p0)) goto L_59;
      L_59:
        a.getSessionReplay();
        if (if-eqz(l)) goto L_49;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "[Encoder]: no output available, spinning to await EOS", v7);
      L_6f:
        if (if-ne(v5.getLogger(..), -3)) goto L_77;
        c.getOutputBuffers();
      L_77:
        if (if-ne(v5.getLogger(..), -2)) goto L_bd;
        if (if-nez(c)) goto L_b7;
        c.getOutputFormat();
        MediaCodec.getOutputFormat(..).getClass();
        a.getSessionReplay();
        if (if-eqz(l)) goto L_a8;
        a.getLogger();
        new StringBuilder("[Encoder]: encoder output format changed: ");
        new StringBuilder(..).append(MediaCodec.getOutputFormat(..));
        new StringBuilder(..).toString();
        r0.f(SentryLevel.DEBUG, StringBuilder.toString(..), "[Encoder]: encoder output format changed: ");
      L_a8:
        b.addTrack(MediaCodec.getOutputFormat(..));
        d = MediaMuxer.addTrack(..);
        b.start();
        c = 1;
      L_b7:
        l61.i("format changed twice");
        return;
      L_bd:
        if (if-gez(1)) goto L_da;
        a.getSessionReplay();
        if (if-eqz(l)) goto L_49;
        a.getLogger();
        xp5.j(1, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: ");
        r0.f(SentryLevel.DEBUG, xp5.j(..), "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: ");
      L_da:
        if (if-eqz(MediaCodec.getOutputBuffers(..))) goto L_172;
        if (if-eqz(v5.getLogger(..))) goto L_172;
        if (if-eqz(flags)) goto L_fd;
        a.getSessionReplay();
        if (if-eqz(l)) goto L_fb;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", v11);
      L_fb:
        size = 0;
      L_fd:
        if (if-eqz(size)) goto L_143;
        if (if-eqz(c)) goto L_13d;
        e = v11;
        f = a;
        presentationTimeUs = a;
        b.writeSampleData(d, v5.getLogger(..), SentryLevel.DEBUG);
        a.getSessionReplay();
        if (if-eqz(l)) goto L_143;
        a.getLogger();
        new StringBuilder("[Encoder]: sent ");
        db0.m(new StringBuilder(..), size, " bytes to muxer");
        r0.f(SentryLevel.DEBUG, db0.m(..), size);
      L_13d:
        l61.i("muxer hasn't started");
        return;
      L_143:
        c.releaseOutputBuffer(xp5.j(..), 0);
        if (if-eqz(flags)) goto L_49;
        a.getSessionReplay();
        if (if-eqz(l)) goto L_171;
        if (if-nez(p0)) goto L_164;
        a.getLogger();
        r0.f(SentryLevel.DEBUG, "[Encoder]: reached end of stream unexpectedly", c);
        return;
      L_164:
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "[Encoder]: end of stream reached", c);
      L_171:
        return;
      L_172:
        sx2.i(flags, "encoderOutputBuffer ", " was null");
        l61.i(sx2.i(..));
        return;
    }

    public final void b(Bitmap p0) {
        Build.MANUFACTURER.getClass();
        StringsKt.F(Build.MANUFACTURER, "xiaomi", 1);
        if (if-nez(StringsKt.F(..))) goto L_3d;
        StringsKt.F(Build.MANUFACTURER, "motorola", 1);
        if (if-nez(StringsKt.F(..))) goto L_3d;
        e.a(SystemProperties$Property.SOC_MANUFACTURER);
        e.a(..).equalsIgnoreCase("spreadtrum");
        if (if-nez(String.equalsIgnoreCase(..))) goto L_3d;
        e.a(SystemProperties$Property.SOC_MANUFACTURER);
        e.a(..).equalsIgnoreCase("unisoc");
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_32;
      L_32:
        if (if-eqz(g)) goto L_3b;
        g.lockHardwareCanvas();
      L_3b:
      L_3d:
        if (if-eqz(g)) goto L_3b;
        g.lockCanvas(0);
      L_45:
        if (if-eqz(Surface.lockCanvas(..))) goto L_4b;
        Surface.lockCanvas(..).drawBitmap(p0, 0, 0, 0);
      L_4b:
        if (if-eqz(g)) goto L_52;
        g.unlockCanvasAndPost(Surface.lockCanvas(..));
      L_52:
        c.a(0);
        return;
    }

    public final void c() {
        c.a(1);
        c.stop();
        c.release();
        if (if-eqz(g)) goto L_16;
        g.release();
      L_16:
        b.stop();
        b.release();
        return;
      L_21:
        a.getLogger();
        r0.d(SentryLevel.DEBUG, "Failed to properly release video encoder", b);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.video.SimpleVideoEncoder$hasExynosCodec$2
// ============================================================
package io.sentry.android.replay.video;

final class SimpleVideoEncoder$hasExynosCodec$2 extends Lambda {
    public static final SimpleVideoEncoder$hasExynosCodec$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        new MediaCodecList(0);
        new MediaCodecList(..).getCodecInfos();
        MediaCodecList.getCodecInfos(..).getClass();
      L_f:
        if (if-ge(0, v1)) goto L_27;
        MediaCodecInfo.getName();
        MediaCodecInfo.getName(..).getClass();
        StringsKt.F(MediaCodecInfo.getName(..), "c2.exynos", 0);
        if (if-eqz(StringsKt.F(..))) goto L_24;
      L_24:
      L_27:
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.video.SimpleVideoEncoder$mediaFormat$2
// ============================================================
package io.sentry.android.replay.video;

final class SimpleVideoEncoder$mediaFormat$2 extends Lambda {
    public final c d;

    public SimpleVideoEncoder$mediaFormat$2(c p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        c.getCodecInfo();
        MediaCodec.getCodecInfo(..).getCapabilitiesForType(f);
        MediaCodecInfo$CodecCapabilities.getVideoCapabilities();
        MediaCodecInfo$VideoCapabilities.getBitrateRange();
        Integer.valueOf(e);
        Range.contains(Integer.valueOf(..));
        if (if-nez(Range.contains(..))) goto L_67;
        a.getLogger();
        new StringBuilder("Encoder doesn't support the provided bitRate: ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", the value will be clamped to the closest one");
        new StringBuilder(..).toString();
        r0.f(SentryLevel.DEBUG, StringBuilder.toString(..), 0);
        MediaCodecInfo$VideoCapabilities.getBitrateRange();
        Integer.valueOf(e);
        Range.clamp(Integer.valueOf(..));
        Range.clamp(..).getClass();
        Range.clamp(..).intValue();
        a.getLogger();
        r0.d(SentryLevel.DEBUG, "Could not retrieve MediaCodec info", Range.clamp(..));
      L_67:
        MediaFormat.createVideoFormat(f, b, c);
        MediaFormat.createVideoFormat(..).getClass();
        MediaFormat.createVideoFormat(..).setInteger("color-format", 0x7F000789);
        MediaFormat.createVideoFormat(..).setInteger("bitrate", Number.intValue(..));
        MediaFormat.createVideoFormat(..).setFloat("frame-rate", d);
        MediaFormat.createVideoFormat(..).setInteger("i-frame-interval", 6);
        return MediaFormat.createVideoFormat(..);
    }

}

