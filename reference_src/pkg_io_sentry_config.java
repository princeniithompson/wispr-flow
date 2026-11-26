// Package bundle: io.sentry.config (5 classes)

// ============================================================
// CLASS: io.sentry.config.AppClass_322 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.config.AppClass_322
package io.sentry.config;

public abstract class AppClass_322 /* orig: a */ {
    public static String B(Date p0) {
        new GregorianCalendar(a.a, Locale.US);
        new GregorianCalendar(..).setTime(p0);
        a.a.getRawOffset();
        if (if-nez(TimeZone.getRawOffset(..))) goto L_15;
      L_15:
      L_16:
        new StringBuilder(23);
        new GregorianCalendar(..).get(1);
        a.b(new StringBuilder(..), Calendar.get(..), 4);
        new StringBuilder(..).append(45);
        new GregorianCalendar(..).get(2);
        a.b(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(45);
        new GregorianCalendar(..).get(5);
        a.b(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(84);
        new GregorianCalendar(..).get(11);
        a.b(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(58);
        new GregorianCalendar(..).get(12);
        a.b(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(58);
        new GregorianCalendar(..).get(13);
        a.b(new StringBuilder(..), Calendar.get(..), 2);
        new StringBuilder(..).append(46);
        new GregorianCalendar(..).get(14);
        a.b(new StringBuilder(..), Calendar.get(..), 3);
        new GregorianCalendar(..).getTimeInMillis();
        a.a.getOffset(Calendar.getTimeInMillis(..), 3);
        if (if-eqz(TimeZone.getOffset(..))) goto L_a3;
        Math.abs(Calendar.getTimeInMillis(..));
        Math.abs(60000);
        if (if-gez(TimeZone.getOffset(..))) goto L_94;
      L_94:
      L_96:
        new StringBuilder(..).append(43);
        a.b(new StringBuilder(..), Math.abs(..), 2);
        new StringBuilder(..).append(58);
        a.b(new StringBuilder(..), Math.abs(..), 2);
      L_a3:
        new StringBuilder(..).append(90);
      L_a8:
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public static boolean C(Context p0) {
        a.P(p0, "The application context is required.");
        Process.myPid();
        Process.myUid();
        p0.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(..), Process.myUid(..));
        if (if-nez(Context.checkPermission(..))) goto L_17;
        return 1;
      L_17:
        return 0;
    }

    public static boolean D(f0 p0, Class p1) {
        p0.b("sentry:typeCheckHint");
        p1.isInstance(f0.b(..));
        return Class.isInstance(..);
    }

    public static boolean E(f0 p0) {
        p0.c(Boolean.class, "sentry:isFromHybridSdk");
        Boolean.TRUE.equals(f0.c(..));
        return Boolean.equals(..);
    }

    public static boolean F(q4 p0, v5 p1) {
        p1.getSerializer();
        p1.getLogger();
        c.a(v5.getSerializer(..), v5.getLogger(..), p0);
        if (if-gtz(c.a(..))) goto L_15;
        return 1;
      L_15:
        return 0;
    }

    public static boolean H(Double p0, boolean p1) {
        if (if-nez(p0)) goto L_3;
        return p1;
      L_3:
        p0.isNaN();
        if (if-nez(Double.isNaN(..))) goto L_1f;
        p0.doubleValue();
        if (if-ltz(Double.isNaN(..))) goto L_1f;
        p0.doubleValue();
        if (if-gtz(Double.doubleValue(..))) goto L_1f;
        return 1;
      L_1f:
        return 0;
    }

    public static void I(Class p0, Object p1, r0 p2) {
        if (if-eqz(p1)) goto L_d;
        p1.getClass();
        Object.getClass(..).getCanonicalName();
      L_d:
      L_f:
        p0.getCanonicalName();
        p2.f(SentryLevel.DEBUG, "%s is not %s", v1);
        return;
    }

    public static k J(w0 p0, v5 p1) {
        new b6(9);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p0.J(new b6(..));
        return w0.J(..);
    }

    public static ConcurrentHashMap K(Map p0) {
        if (if-eqz(p0)) goto L_34;
        new ConcurrentHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_f;
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_f;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new ConcurrentHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_33:
        return new ConcurrentHashMap(..);
      L_34:
        return 0;
    }

    public static k L(String p0) {
        new URI(p0);
        new URI(..).isAbsolute();
        if (if-eqz(URI.isAbsolute(..))) goto L_17;
        new URI(..).toURL();
        new k(0, 0, 0, 5);
        return new k(..);
      L_17:
        new URI(..).getScheme();
        if (if-nez(URI.getScheme(..))) goto L_21;
      L_21:
        new StringBuilder();
        new URI(..).getScheme();
        new StringBuilder(..).append(URI.getScheme(..));
        new StringBuilder(..).append("://");
        new StringBuilder(..).toString();
      L_36:
        new URI(..).getRawAuthority();
        if (if-nez(URI.getRawAuthority(..))) goto L_3e;
      L_3e:
        new URI(..).getRawAuthority();
      L_42:
        new URI(..).getRawPath();
        if (if-nez(URI.getRawPath(..))) goto L_49;
      L_49:
        new URI(..).getRawPath();
      L_4d:
        new URI(..).getRawQuery();
        new URI(..).getRawFragment();
        new StringBuilder();
        new StringBuilder(..).append(StringBuilder.toString(..));
        URI.getRawAuthority(..).contains("@");
        if (if-nez(String.contains(..))) goto L_68;
      L_68:
        URI.getRawAuthority(..).startsWith("@");
        if (if-eqz(String.startsWith(..))) goto L_73;
        "[Filtered]".concat(URI.getRawAuthority(..));
      L_73:
        String.concat(..).indexOf(64);
        String.concat(..).substring(0, String.indexOf(..));
        String.substring(..).contains(":");
        if (if-eqz(String.contains(..))) goto L_88;
      L_88:
        String.concat(..).indexOf(64);
        String.concat(..).substring(String.indexOf(..));
        "[Filtered]:[Filtered]".concat(String.substring(..));
      L_94:
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).append(URI.getRawPath(..));
        new StringBuilder(..).toString();
        new k(StringBuilder.toString(..), URI.getRawQuery(..), URI.getRawFragment(..), 5);
        return new k(..);
        new k(0, 0, 0, 5);
        return new k(..);
    }

    public static c M(String p0, String p1, boolean p2, r0 p3) {
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_8;
        return 0;
      L_8:
        if (if-eqz(p1)) goto L_149;
        p1.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).contains("application/x-www-form-urlencoded");
        if (if-eqz(String.contains(..))) goto L_b6;
        new HashMap();
        p0.split("&", -1);
      L_29:
        if (if-ge(0, "&")) goto L_7f;
        String.indexOf("=");
        if (if-lez(String.indexOf(..))) goto L_7c;
        String.substring(0, String.indexOf(..));
        URLDecoder.decode(String.substring(..), "UTF-8");
        String.length();
        if (if-ge(String.indexOf(..), String.length(..))) goto L_52;
        String.substring(String.indexOf(..));
        URLDecoder.decode(String.substring(..), "UTF-8");
      L_52:
      L_54:
        new HashMap(..).containsKey(URLDecoder.decode(..));
        if (if-eqz(HashMap.containsKey(..))) goto L_79;
        new HashMap(..).get(URLDecoder.decode(..));
        if (if-eqz(String.length(..))) goto L_68;
        HashMap.get(..).add("");
      L_68:
        new ArrayList();
        new ArrayList(..).add(HashMap.get(..));
        new ArrayList(..).add("");
        new HashMap(..).put(URLDecoder.decode(..), new ArrayList(..));
      L_79:
        new HashMap(..).put(URLDecoder.decode(..), "");
      L_7c:
      L_7f:
        if (if-eqz(p2)) goto L_88;
        Collections.singletonList(NetworkBody$NetworkBodyWarning.TEXT_TRUNCATED);
      L_88:
      L_89:
        new c(new HashMap(..), 0);
        return new c(..);
      L_8f:
        if (if-eqz(p3)) goto L_aa;
        new StringBuilder("Failed to parse form data: ");
        0.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        p3.f(SentryLevel.WARNING, StringBuilder.toString(..), new StringBuilder(..));
      L_aa:
        Collections.singletonList(NetworkBody$NetworkBodyWarning.BODY_PARSE_ERROR);
        new c(0, Collections.singletonList(..));
        return new c(..);
      L_b6:
        Collections.singletonList(..).contains("application/json");
        if (if-eqz(String.contains(..))) goto L_149;
        new StringReader(new c(..));
        new a(new StringReader(..));
        new d(9);
        new Object();
        b = new Object(..);
        VarHandle.storeStoreFence();
        new d(..).k(new a(..), 0);
        if (if-nez(d.k(..))) goto L_f6;
        if (if-nez(new StringBuilder(..))) goto L_f6;
        if (if-nez(b)) goto L_f6;
        if (if-nez(a)) goto L_f6;
        new c(0, 0);
        new a(..).close();
        return new c(..);
      L_f6:
        if (if-nez(new StringBuilder(..))) goto L_10a;
        if (if-eqz(a)) goto L_fd;
      L_fd:
        if (if-eqz(b)) goto L_108;
        Collections.singletonList(NetworkBody$NetworkBodyWarning.INVALID_JSON);
      L_108:
      L_10a:
        Collections.singletonList(NetworkBody$NetworkBodyWarning.JSON_TRUNCATED);
      L_110:
        new c(new c(..), Collections.singletonList(..));
        new a(..).close();
        return new c(..);
      L_119:
        new a(..).close();
        new c(..).addSuppressed(new a(..));
      L_121:
        throw new c(..);
      L_122:
        if (if-eqz(p3)) goto L_13d;
        new StringBuilder("Failed to parse JSON: ");
        new c(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        p3.f(SentryLevel.WARNING, StringBuilder.toString(..), new StringBuilder(..));
      L_13d:
        Collections.singletonList(NetworkBody$NetworkBodyWarning.INVALID_JSON);
        new c(0, Collections.singletonList(..));
        return new c(..);
      L_149:
        if (if-eqz(new StringBuilder(..))) goto L_151;
        Collections.singletonList(NetworkBody$NetworkBodyWarning.TEXT_TRUNCATED);
      L_151:
        new c(new c(..), Collections.singletonList(..));
        return new c(..);
    }

    public static byte[] N(long p0, String p1) {
        new File(p1);
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_a2;
        new File(..).isFile();
        if (if-eqz(File.isFile(..))) goto L_96;
        new File(..).canRead();
        if (if-eqz(File.canRead(..))) goto L_8a;
        new File(..).length();
        if (if-gtz(File.length(..))) goto L_6e;
        new FileInputStream(p1);
        new BufferedInputStream(new FileInputStream(..));
        new ByteArrayOutputStream();
      L_33:
        new BufferedInputStream(..).read(1024);
        if (if-eq(InputStream.read(..), -1)) goto L_41;
        new ByteArrayOutputStream(..).write(1024, 0, InputStream.read(..));
      L_41:
        new ByteArrayOutputStream(..).toByteArray();
        new ByteArrayOutputStream(..).close();
        new BufferedInputStream(..).close();
        new FileInputStream(..).close();
        return ByteArrayOutputStream.toByteArray(..);
      L_53:
        new ByteArrayOutputStream(..).close();
        Throwable.addSuppressed(new ByteArrayOutputStream(..));
      L_5b:
        throw ByteArrayOutputStream.toByteArray(..);
      L_5c:
        new BufferedInputStream(..).close();
        new ByteArrayOutputStream(..).addSuppressed(new BufferedInputStream(..));
      L_64:
        throw new ByteArrayOutputStream(..);
      L_65:
        new FileInputStream(..).close();
        new BufferedInputStream(..).addSuppressed(new FileInputStream(..));
      L_6d:
        throw new BufferedInputStream(..);
      L_6e:
        File.length();
        Long.valueOf(File.length(..), v3);
        Long.valueOf(new FileInputStream(..), new BufferedInputStream(..));
        String.format("Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", v4);
        new IOException(String.format(..));
        throw new IOException(..);
      L_8a:
        db0.j("Reading the item ", new ByteArrayOutputStream(..), " failed, because can't read the file.");
        z92.g(db0.j(..));
        return File.length(..);
      L_96:
        db0.j("Reading path ", new ByteArrayOutputStream(..), " failed, because it's not a file.");
        z92.g(db0.j(..));
        return File.length(..);
      L_a2:
        Long.valueOf(..).getName();
        db0.j("File '", File.getName(..), "' doesn't exists");
        z92.g(db0.j(..));
        return File.length(..);
    }

    public static String O(File p0) {
        if (if-eqz(p0)) goto L_50;
        p0.exists();
        if (if-eqz(File.exists(..))) goto L_50;
        p0.isFile();
        if (if-eqz(File.isFile(..))) goto L_50;
        p0.canRead();
        if (if-nez(File.canRead(..))) goto L_15;
      L_15:
        new StringBuilder();
        new FileReader(p0);
        new BufferedReader(new FileReader(..));
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_30;
        new StringBuilder(..).append(BufferedReader.readLine(..));
      L_30:
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_3f;
        new StringBuilder(..).append("\n");
        new StringBuilder(..).append(BufferedReader.readLine(..));
      L_3f:
        new BufferedReader(..).close();
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_47:
        new BufferedReader(..).close();
        StringBuilder.toString(..).addSuppressed(new StringBuilder(..));
      L_4f:
        throw StringBuilder.toString(..);
      L_50:
        return 0;
    }

    public static void P(Object p0, String p1) {
        if (if-eqz(p0)) goto L_3;
        return;
      L_3:
        ra0.j(p1);
        return;
    }

    public static void Q(d4 p0, c p1, r0 p2) {
        if (if-eqz(d)) goto L_e;
        p1.q("event_id");
        p1.w(p2, d);
      L_e:
        p1.q("contexts");
        p1.w(p2, e);
        if (if-eqz(i)) goto L_26;
        p1.q("sdk");
        p1.w(p2, i);
      L_26:
        if (if-eqz(v)) goto L_34;
        p1.q("request");
        p1.w(p2, v);
      L_34:
        if (if-eqz(w)) goto L_48;
        w.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_48;
        p1.q("tags");
        p1.w(p2, w);
      L_48:
        if (if-eqz(A)) goto L_56;
        p1.q("release");
        p1.z(A);
      L_56:
        if (if-eqz(B)) goto L_64;
        p1.q("environment");
        p1.z(B);
      L_64:
        if (if-eqz(L)) goto L_72;
        p1.q("platform");
        p1.z(L);
      L_72:
        if (if-eqz(M)) goto L_80;
        p1.q("user");
        p1.w(p2, M);
      L_80:
        if (if-eqz(O)) goto L_8e;
        p1.q("server_name");
        p1.z(O);
      L_8e:
        if (if-eqz(P)) goto L_9c;
        p1.q("dist");
        p1.z(P);
      L_9c:
        if (if-eqz(Q)) goto L_b0;
        Q.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_b0;
        p1.q("breadcrumbs");
        p1.w(p2, Q);
      L_b0:
        if (if-eqz(R)) goto L_be;
        p1.q("debug_meta");
        p1.w(p2, R);
      L_be:
        if (if-eqz(S)) goto L_d2;
        S.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_d2;
        p1.q("extra");
        p1.w(p2, S);
      L_d2:
        return;
    }

    public static boolean R(f0 p0) {
        p0.b("sentry:typeCheckHint");
        d.class.isInstance(f0.b(..));
        if (if-nez(Class.isInstance(..))) goto L_1a;
        p0.b("sentry:typeCheckHint");
        b.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_26;
      L_1a:
        p0.b("sentry:typeCheckHint");
        p0.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_28;
      L_26:
        return 1;
      L_28:
        return 0;
    }

    public static boolean S(v5 p0, v5 p1, boolean p2) {
        if (if-nez(g.a)) goto L_1a;
        p1.getVersionDetector();
        if (if-eqz(v5.getVersionDetector(..))) goto L_1a;
        new s(1);
        b = p1;
        VarHandle.storeStoreFence();
        p1.setVersionDetector(new s(..));
      L_1a:
        p1.getVersionDetector();
        k1.a();
        if (if-eqz(k1.a(..))) goto L_45;
        p1.getLogger();
        r0.f(SentryLevel.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", 1);
        if (if-eqz(g.a)) goto L_37;
      L_37:
      L_39:
        db0.j("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See ", "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions", " for more details.");
        ra0.p(db0.j(..));
        return 0;
      L_45:
        if (if-nez(" for more details.")) goto L_48;
      L_48:
        if (if-nez(db0.j(..))) goto L_4b;
      L_4b:
        v5.isForceInit();
        if (if-eqz(v5.isForceInit(..))) goto L_52;
      L_52:
        db0.j(..).getInitPriority();
        Enum.ordinal();
        v5.getInitPriority();
        Enum.ordinal();
        if (if-gt(Enum.ordinal(..), Enum.ordinal(..))) goto L_65;
      L_64:
        return 1;
      L_65:
        return 0;
    }

    public static k T(y0 p0, String p1, List p2, f1 p3) {
        p0.m();
        y0.m(..).isTraceSampling();
        if (if-eqz(v5.isTraceSampling(..))) goto L_8b;
        y0.m(..).getTracePropagationTargets();
        a.f(p1, v5.getTracePropagationTargets(..));
        if (if-eqz(a.f(..))) goto L_8b;
        p0.m();
        if (if-eqz(p3)) goto L_46;
        p3.l();
        if (if-nez(f1.l(..))) goto L_46;
        p3.b();
        p3.p(p2);
        y0.m(..).isPropagateTraceparent();
        if (if-eqz(v5.isPropagateTraceparent(..))) goto L_40;
        p3.v();
        new k(d, e, c, 2);
      L_40:
        new k(f1.b(..), f1.p(..), new k(..), 4);
        return new k(..);
      L_46:
        new d(8);
        b = new k(..);
        new b6(8);
        i = new d(..);
        e = new k(..);
        VarHandle.storeStoreFence();
        f1.b(..).r(new b6(..));
        if (if-eqz(b)) goto L_8b;
        d.j(d, f1.p(..));
        new z5(b, c, new k(..));
        new k(..).isPropagateTraceparent();
        if (if-eqz(v5.isPropagateTraceparent(..))) goto L_85;
        new k(b, c, new k(..), 2);
      L_85:
        new k(new z5(..), d.j(..), new k(..), 4);
        return new k(..);
      L_8b:
        return new k(..);
    }

    public static final void U(View p0, e p1, v5 p2) {
        p0.getClass();
        if (if-nez(v0)) goto L_8;
      L_8:
        p0.getClass();
        Object.getClass(..).getName();
        StringsKt.F(Class.getName(..), "AndroidComposeView", 0);
        if (if-nez(StringsKt.F(..))) goto L_1c;
      L_1c:
        if (if-eqz(StringsKt.F(..))) goto L_26;
      L_26:
      L_27:
        if (if-eqz(0)) goto L_42;
        0.getRoot();
        if (if-nez(Owner.getRoot(..))) goto L_30;
      L_30:
        a.d(Owner.getRoot(..), p1, 1, p2);
        return;
      L_35:
        p2.getLogger();
        r0.b(SentryLevel.ERROR, Owner.getRoot(..), "Error traversing Compose tree. Most likely you're using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it's a newer\nversion, please open a github issue with the version you're using, so we can add\nsupport for it.", v5);
      L_42:
        p0.getChildCount();
        if (if-nez(ViewGroup.getChildCount(..))) goto L_4b;
      L_4a:
        return;
      L_4b:
        p0.getChildCount();
        new ArrayList(ViewGroup.getChildCount(..));
        p0.getChildCount();
      L_58:
        if (if-ge(0, ViewGroup.getChildCount(..))) goto L_70;
        p0.getChildAt(0);
        if (if-eqz(ViewGroup.getChildAt(..))) goto L_6d;
        p0.indexOfChild(ViewGroup.getChildAt(..));
        a.s(ViewGroup.getChildAt(..), p1, p2);
        new ArrayList(..).add(a.s(..));
        a.U(ViewGroup.getChildAt(..), a.s(..), p2);
      L_6d:
      L_70:
        f = new ArrayList(..);
        return;
    }

    public static void V(q4 p0, v5 p1) {
        p0.d();
        if (if-eqz(q4.d(..))) goto L_20;
        q4.d(..).iterator();
      L_a:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_20;
        ArrayList.iterator(..).next();
        if (if-eqz(w)) goto L_a;
        a.W(w, p0, p1, "Truncated exception stack frames of event %s");
      L_20:
        if (if-eqz(W)) goto L_27;
      L_27:
      L_28:
        if (if-eqz(0)) goto L_44;
        0.iterator();
      L_2e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        ArrayList.iterator(..).next();
        if (if-eqz(M)) goto L_2e;
        a.W(M, p0, p1, "Truncated thread stack frames for event %s");
      L_44:
        return;
    }

    public static void W(z p0, q4 p1, v5 p2, String p3) {
        if (if-eqz(d)) goto L_3c;
        d.size();
        if (if-le(List.size(..), 500)) goto L_3c;
        new ArrayList(500);
        d.subList(0, 250);
        new ArrayList(..).addAll(List.subList(..));
        d.size();
        d.size();
        d.subList(List.size(..), List.size(..));
        new ArrayList(..).addAll(List.subList(..));
        d = new ArrayList(..);
        p2.getLogger();
        r0.f(SentryLevel.DEBUG, p3, v5);
      L_3c:
        return;
    }

    public static CopyOnWriteArrayList X(CopyOnWriteArrayList p0) {
        new ArrayList();
        if (if-eqz(p0)) goto L_17;
        p0.iterator();
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_12;
      L_12:
        sx2.f(CopyOnWriteArrayList.iterator(..));
        throw sx2.f(..);
      L_17:
        new CopyOnWriteArrayList(new ArrayList(..));
        return new CopyOnWriteArrayList(..);
    }

    public static void a(String p0) {
        x4.d();
        x4.d(..).a(p0);
        return;
    }

    public static n6 b(n6 p0) {
        if (if-eqz(c)) goto L_5;
        return p0;
      L_5:
        a.c(0, b, a);
        new n6(a, b, a.c(..), d, e);
        return new n6(..);
    }

    public static Double c(Double p0, Double p1, Boolean p2) {
        if (if-eqz(p0)) goto L_3;
        return p0;
      L_3:
        h.a();
        h.a(..).c();
        if (if-eqz(p1)) goto L_31;
        if (if-eqz(p2)) goto L_31;
        p2.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_1f;
        p1.doubleValue();
        Double.valueOf(Double.doubleValue(..), p1);
        return Double.valueOf(..);
      L_1f:
        p1.doubleValue();
        p1.doubleValue();
        Double.valueOf(Color(0x3FF00000), v5);
        return Double.valueOf(..);
      L_31:
        Double.valueOf(Random.c(..), v1);
        return Double.valueOf(..);
    }

    public static String d(String p0) {
        new StringBuilder("10");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new BigInteger(StringBuilder.toString(..), 16);
        new BigInteger(..).toByteArray();
        ByteBuffer.wrap(BigInteger.toByteArray(..));
        ByteBuffer.wrap(..).get();
        ByteBuffer.wrap(..).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer.order(..).getInt();
        Integer.valueOf(ByteBuffer.getInt(..));
        ByteBuffer.wrap(..).getShort();
        Short.valueOf(ByteBuffer.getShort(..));
        ByteBuffer.wrap(..).getShort();
        Short.valueOf(ByteBuffer.getShort(..));
        ByteBuffer.wrap(..).order(ByteOrder.BIG_ENDIAN);
        ByteBuffer.order(..).getShort();
        Short.valueOf(ByteBuffer.getShort(..));
        ByteBuffer.wrap(..).getShort();
        Short.valueOf(ByteBuffer.getShort(..));
        ByteBuffer.wrap(..).getInt();
        Integer.valueOf(ByteBuffer.getInt(..));
        String.format("%08x-%04x-%04x-%04x-%04x%08x", v8);
        return String.format(..);
        return 0;
    }

    public static ClassLoader e(ClassLoader p0) {
        if (if-nez(p0)) goto L_11;
        Thread.currentThread();
        Thread.currentThread(..).getContextClassLoader();
        if (if-eqz(Thread.getContextClassLoader(..))) goto L_d;
        return Thread.getContextClassLoader(..);
      L_d:
        ClassLoader.getSystemClassLoader();
      L_11:
        return ClassLoader.getSystemClassLoader(..);
    }

    public static boolean f(String p0, List p1) {
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_7;
      L_7:
        p1.iterator();
      L_b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        List.iterator(..).next();
        p0.contains(Iterator.next(..));
        if (if-eqz(String.contains(..))) goto L_1e;
      L_1e:
        p0.matches(Iterator.next(..));
        if (if-eqz(String.matches(..))) goto L_b;
      L_24:
        return 1;
      L_26:
        return 0;
    }

    public static FileInputStream g(FileInputStream p0, File p1) {
        y3.e();
        y3.e(..).m();
        y0.m(..).isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_53;
        if (if-eqz(g.a)) goto L_1d;
        y3.e();
        y3.e(..).n();
      L_1d:
        y3.e();
        y3.e(..).c();
      L_25:
        if (if-eqz(y0.c(..))) goto L_2e;
        y0.c(..).i("file.read");
      L_2e:
      L_2f:
        y3.e();
        y3.e(..).m();
        p0.getFD();
        new FileInputStream(FileInputStream.getFD(..));
        new b(0, p1, y0.m(..));
        e = new b(..);
        d = p0;
        VarHandle.storeStoreFence();
        return new FileInputStream(..);
        new FileNotFoundException("No file descriptor");
        throw new FileNotFoundException(..);
      L_53:
        return new FileNotFoundException(..);
    }

    public static FileInputStream h(FileInputStream p0, FileDescriptor p1) {
        y3.e();
        y3.e(..).m();
        y0.m(..).isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_48;
        if (if-eqz(g.a)) goto L_1d;
        y3.e();
        y3.e(..).n();
      L_1d:
        y3.e();
        y3.e(..).c();
      L_25:
        if (if-eqz(y0.c(..))) goto L_2f;
        y0.c(..).i("file.read");
      L_2f:
      L_30:
        y3.e();
        y3.e(..).m();
        new FileInputStream(p1);
        new b(0, 0, y0.m(..));
        e = new b(..);
        d = p0;
        VarHandle.storeStoreFence();
        return new FileInputStream(..);
      L_48:
        return p0;
    }

    public static FileOutputStream i(File p0, FileOutputStream p1, boolean p2) {
        y3.e();
        y3.e(..).m();
        y0.m(..).isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_18;
        e.e(p0, p1, p2);
        new e(e.e(..));
        return new e(..);
      L_18:
        return p1;
    }

    public static FileOutputStream j(FileOutputStream p0, File p1) {
        y3.e();
        y3.e(..).m();
        y0.m(..).isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_19;
        e.e(p1, p0, 0);
        new e(e.e(..));
        return new e(..);
      L_19:
        return e.e(..);
    }

    public static k k(Object p0, Long p1, boolean p2, b p3, List p4, c p5) {
        if (if-eqz(p2)) goto L_7;
        p3.a(p0);
      L_7:
      L_8:
        p5.a(p0);
        new LinkedHashMap();
        new HashSet();
        p4.iterator();
      L_1a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_1a;
        Iterator.next(..).toLowerCase(Locale.ROOT);
        new HashSet(..).add(String.toLowerCase(..));
      L_32:
        c.a(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_3a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_68;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).toLowerCase(Locale.ROOT);
        new HashSet(..).contains(String.toLowerCase(..));
        if (if-eqz(HashSet.contains(..))) goto L_3a;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_68:
        new k(6);
        b = p1;
        c = 0;
        d = new LinkedHashMap(..);
        VarHandle.storeStoreFence();
        return new k(..);
    }

    public static f0 l(Object p0) {
        new f0();
        new f0(..).d(p0, "sentry:typeCheckHint");
        return new f0(..);
    }

    public static boolean m(File p0) {
        if (if-eqz(p0)) goto L_32;
        p0.exists();
        if (if-nez(File.exists(..))) goto L_a;
      L_a:
        p0.isFile();
        if (if-eqz(File.isFile(..))) goto L_15;
        p0.delete();
        return File.delete(..);
      L_15:
        File.delete(..).listFiles();
        if (if-nez(File.listFiles(..))) goto L_1c;
        return 1;
      L_1c:
      L_1f:
        if (if-ge(0, 1)) goto L_2d;
        a.m(v4);
        if (if-nez(a.m(..))) goto L_2a;
        return 0;
      L_2a:
      L_2d:
        File.delete(..).delete();
        return File.delete(..);
      L_32:
        return 1;
    }

    public static boolean n(d4 p0, String p1, x1 p2, r0 p3) {
        p1.hashCode();
        p1.equals("platform");
        if (if-nez(String.equals(..))) goto L_19;
      L_19:
        String.equals(..).equals("request");
        if (if-nez(String.equals(..))) goto L_27;
      L_27:
        String.equals(..).equals("release");
        if (if-nez(String.equals(..))) goto L_35;
      L_35:
        String.equals(..).equals("event_id");
        if (if-nez(String.equals(..))) goto L_43;
      L_43:
        String.equals(..).equals("extra");
        if (if-nez(String.equals(..))) goto L_51;
      L_51:
        String.equals(..).equals("user");
        if (if-nez(String.equals(..))) goto L_5f;
      L_5f:
        String.equals(..).equals("tags");
        if (if-nez(String.equals(..))) goto L_6b;
      L_6b:
        String.equals(..).equals("dist");
        if (if-nez(String.equals(..))) goto L_76;
      L_76:
        String.equals(..).equals("sdk");
        if (if-nez(String.equals(..))) goto L_81;
      L_81:
        String.equals(..).equals("breadcrumbs");
        if (if-nez(String.equals(..))) goto L_8c;
      L_8c:
        String.equals(..).equals("environment");
        if (if-nez(String.equals(..))) goto L_97;
      L_97:
        String.equals(..).equals("contexts");
        if (if-nez(String.equals(..))) goto L_a2;
      L_a2:
        String.equals(..).equals("server_name");
        if (if-nez(String.equals(..))) goto L_ad;
      L_ad:
        String.equals(..).equals("debug_meta");
        if (if-nez(String.equals(..))) goto L_b8;
      L_b8:
      L_b9:
        return 0;
        p2.L0();
        L = x1.L0(..);
        return 1;
        new a(19);
        p2.J0(p3, new a(..));
        v = x1.J0(..);
        return 1;
        p2.L0();
        A = x1.L0(..);
        return 1;
        new a(23);
        p2.J0(p3, new a(..));
        d = x1.J0(..);
        return 1;
        p2.I0();
        a.K(x1.I0(..));
        S = a.K(..);
        return 1;
        new a0(2);
        p2.J0(p3, new a0(..));
        M = x1.J0(..);
        return 1;
        p2.I0();
        a.K(x1.I0(..));
        w = a.K(..);
        return 1;
        p2.L0();
        P = x1.L0(..);
        return 1;
        new a(21);
        p2.J0(p3, new a(..));
        i = x1.J0(..);
        return 1;
        new e(0);
        p2.f0(p3, new e(..));
        Q = x1.f0(..);
        return 1;
        p2.L0();
        B = x1.L0(..);
        return 1;
        a.c(p2, p3);
        e.l(a.c(..));
        return 1;
        p2.L0();
        O = x1.L0(..);
        return 1;
        new a(8);
        p2.J0(p3, new a(..));
        R = x1.J0(..);
        return 1;
    }

    public static BigDecimal o(Double p0) {
        p0.doubleValue();
        BigDecimal.valueOf(Double.doubleValue(..), v1);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        return BigDecimal.setScale(..);
    }

    public static c p(c p0, Boolean p1, Double p2, Double p3) {
        if (if-nez(p0)) goto L_9;
        new c(i2.d);
      L_9:
        if (if-nez(d)) goto L_1d;
        if (if-nez(c)) goto L_12;
      L_12:
      L_13:
        a.c(p3, c, p1);
        if (if-eqz(f)) goto L_1d;
        d = a.c(..);
      L_1d:
        if (if-eqz(f)) goto L_28;
        if (if-eqz(g)) goto L_28;
        f = 0;
      L_28:
        return new c(..);
    }

    public static boolean q(Object p0, Object p1) {
        if (if-eq(p0, p1)) goto L_d;
        if (if-eqz(p0)) goto L_b;
        p0.equals(p1);
        if (if-eqz(Object.equals(..))) goto L_b;
      L_b:
        return 0;
      L_d:
        return 1;
    }

    public static c r(byte[] p0, String p1, String p2, r0 p3) {
        if (if-nez(v0)) goto L_5;
        return 0;
      L_5:
        if (if-eqz(p1)) goto L_67;
        p1.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).contains("image/");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("video/");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("audio/");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("application/octet-stream");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("application/pdf");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("application/zip");
        if (if-nez(String.contains(..))) goto L_45;
        String.toLowerCase(..).contains("application/gzip");
        if (if-eqz(String.contains(..))) goto L_67;
      L_45:
        new StringBuilder("[Binary data, ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" bytes, type: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("]");
        new StringBuilder(..).toString();
        new c(StringBuilder.toString(..), 0);
        return new c(..);
      L_67:
        Math.min(0, 153600);
        if (if-le(v3, 153600)) goto L_75;
      L_75:
      L_76:
        new String(StringBuilder.toString(..), 0, Math.min(..), new c(..));
        a.M(new String(..), p1, 0, new StringBuilder(..));
        return a.M(..);
        new StringBuilder("Failed to decode bytes: ");
        p1.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        new StringBuilder(..).f(SentryLevel.WARNING, StringBuilder.toString(..), 0);
        new StringBuilder("[Failed to decode bytes, ");
        db0.m(new StringBuilder(..), a.M(..), " bytes]");
        Collections.singletonList(NetworkBody$NetworkBodyWarning.BODY_PARSE_ERROR);
        new c(db0.m(..), Collections.singletonList(..));
        return new c(..);
    }

    public static e s(View p0, e p1, v5 p2) {
        p0.getClass();
        p0.isAttachedToWindow();
        if (if-eqz(View.isAttachedToWindow(..))) goto L_5d;
        p0.getWindowVisibility();
        if (if-eqz(View.getWindowVisibility(..))) goto L_19;
        new Pair(Boolean.FALSE, 0);
      L_19:
      L_1a:
        if (if-eqz(new Pair(..))) goto L_44;
        p0.getTransitionAlpha();
        p0.getAlpha();
        if (if-lez(View.getAlpha(..))) goto L_3c;
        if (if-lez(View.getTransitionAlpha(..))) goto L_3c;
        p0.getVisibility();
        if (if-eqz(View.getVisibility(..))) goto L_37;
      L_37:
        p0.getParent();
      L_3c:
        new Pair(Boolean.FALSE, 0);
      L_44:
        new Rect();
        new Point();
        p0.getGlobalVisibleRect(new Rect(..), new Point(..));
        Boolean.valueOf(View.getGlobalVisibleRect(..));
        new Pair(Boolean.valueOf(..), new Rect(..));
      L_5d:
        new Pair(Boolean.FALSE, 0);
      L_64:
        d.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_12e;
        p0.getTag();
        if (if-eqz(v8)) goto L_80;
      L_80:
      L_81:
        if (if-eqz(0)) goto L_96;
        0.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        StringsKt.F(String.toLowerCase(..), "sentry-unmask", 0);
        if (if-ne(StringsKt.F(..), 1)) goto L_96;
      L_96:
        p0.getTag(0x7F0A015D);
        Intrinsics.c(View.getTag(..), "unmask");
        if (if-eqz(Intrinsics.c(..))) goto L_a7;
      L_a7:
        p0.getTag();
        if (if-eqz("unmask")) goto L_b2;
      L_b2:
      L_b3:
        if (if-eqz(0)) goto L_c7;
        0.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        StringsKt.F(String.toLowerCase(..), "sentry-mask", 0);
        if (if-ne(StringsKt.F(..), 1)) goto L_c7;
      L_c7:
        p0.getTag(0x7F0A015D);
        Intrinsics.c(View.getTag(..), "mask");
        if (if-eqz(Intrinsics.c(..))) goto L_d4;
      L_d4:
        p2.getSessionReplay();
        Object.getClass();
        p0.getParent();
        if (if-eqz(View.getParent(..))) goto L_ef;
        p0.getParent();
        View.getParent(..).getClass();
        p2.getSessionReplay();
        Object.getClass();
      L_ef:
        p0.getClass();
        p2.getSessionReplay();
        d.getClass();
      L_fc:
        if (if-eqz(Object.getClass(..))) goto L_10e;
        Object.getClass(..).getName();
        d.contains(Class.getName(..));
        if (if-eqz(CopyOnWriteArraySet.contains(..))) goto L_109;
      L_109:
        Object.getClass(..).getSuperclass();
      L_10e:
        p0.getClass();
        p2.getSessionReplay();
        c.getClass();
      L_11b:
        if (if-eqz(Object.getClass(..))) goto L_12e;
        Object.getClass(..).getName();
        c.contains(Class.getName(..));
        if (if-eqz(CopyOnWriteArraySet.contains(..))) goto L_129;
      L_127:
      L_129:
        Object.getClass(..).getSuperclass();
      L_12e:
      L_12f:
        if (if-eqz(Class.getSuperclass(..))) goto L_183;
        p0.getLayout();
        if (if-eqz(TextView.getLayout(..))) goto L_147;
        new d(3);
        b = TextView.getLayout(..);
        VarHandle.storeStoreFence();
      L_147:
        p0.getCurrentTextColor();
        p0.getTotalPaddingLeft();
        p0.getTotalPaddingTop();
        p0.getExtendedPaddingTop();
      L_15d:
        p0.getX();
        p0.getY();
        p0.getWidth();
        p0.getHeight();
        if (if-eqz(p1)) goto L_171;
      L_171:
        p0.getElevation();
        Integer.valueOf(TextView.getCurrentTextColor(..));
        new d(new d(..), Integer.valueOf(..), TextView.getTotalPaddingLeft(..), TextView.getExtendedPaddingTop(..), View.getWidth(..), View.getHeight(..), View.getElevation(..), p1, 0, e);
        return new d(..);
      L_183:
        if (if-eqz(new d(..))) goto L_1f3;
        p0.getX();
        p0.getY();
        p0.getWidth();
        p0.getHeight();
        if (if-eqz(p1)) goto L_19d;
      L_19d:
        p0.getElevation();
        if (if-eqz(0)) goto L_1ec;
        p0.getDrawable();
        if (if-eqz(ImageView.getDrawable(..))) goto L_1e8;
        if (if-eqz(View.getElevation(..))) goto L_1b0;
      L_1b0:
      L_1b2:
        if (if-eqz(View.getElevation(..))) goto L_1b6;
      L_1b6:
      L_1b8:
        if (if-eqz(View.getElevation(..))) goto L_1bc;
      L_1bc:
      L_1be:
        if (if-eqz(View.getElevation(..))) goto L_1c2;
      L_1c0:
      L_1c2:
        if (if-eqz(View.getElevation(..))) goto L_1e3;
        View.getWidth(..).getBitmap();
        if (if-nez(BitmapDrawable.getBitmap(..))) goto L_1cf;
      L_1cf:
        BitmapDrawable.getBitmap(..).isRecycled();
        if (if-nez(Bitmap.isRecycled(..))) goto L_1c0;
        BitmapDrawable.getBitmap(..).getHeight();
        if (if-le(Bitmap.getHeight(..), 10)) goto L_1c0;
        BitmapDrawable.getBitmap(..).getWidth();
        if (if-le(Bitmap.getWidth(..), 10)) goto L_1c0;
      L_1e3:
      L_1e4:
        if (if-ne(View.getElevation(..), View.getElevation(..))) goto L_1e8;
      L_1e8:
      L_1e9:
        if (if-eqz(View.getWidth(..))) goto L_1ec;
      L_1ec:
        new e(View.getWidth(..), View.getHeight(..), c, p1, View.getElevation(..), View.getHeight(..));
        return new e(..);
      L_1f3:
        p0.getX();
        p0.getY();
        p0.getWidth();
        p0.getHeight();
        if (if-eqz(p1)) goto L_208;
      L_208:
        p0.getElevation();
        new e(View.getWidth(..), View.getHeight(..), c, p1, 10, View.getHeight(..));
        return new e(..);
    }

    public static String t() {
        h.a();
        h.a(..).b(v2);
      L_2a:
        if (if-ge(0, 8)) goto L_36;
      L_36:
      L_37:
        if (if-ge(8, 16)) goto L_43;
      L_43:
        new UUID(0L, v7, 0L, v4);
        new UUID(..).getMostSignificantBits();
        new UUID(..).getLeastSignificantBits();
        k.a(v7, UUID.getMostSignificantBits(..), v4);
        new String(v7);
        return new String(..);
    }

    public static String u(KeyEvent$Callback p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.getClass();
        Object.getClass(..).getCanonicalName();
        if (if-eqz(Class.getCanonicalName(..))) goto L_f;
        return Class.getCanonicalName(..);
      L_f:
        0.getClass();
        Object.getClass(..).getSimpleName();
        return Class.getSimpleName(..);
    }

    public static Date v() {
        Calendar.getInstance(a.a);
        Calendar.getInstance(..).getTime();
        return Calendar.getTime(..);
    }

    public static Date w(long p0) {
        Calendar.getInstance(a.a);
        Calendar.getInstance(..).setTimeInMillis(p0, v2);
        Calendar.getInstance(..).getTime();
        return Calendar.getTime(..);
    }

    public static Date x(String p0) {
        new ParsePosition(0);
        a.c(p0, new ParsePosition(..));
        return a.c(..);
        db0.i("timestamp is not ISO format ", a.c(..));
        ra0.j(db0.i(..));
        return 0;
    }

    public static Date y(String p0) {
        new BigDecimal(p0);
        new BigDecimal(..).setScale(3, RoundingMode.DOWN);
        BigDecimal.setScale(..).movePointRight(3);
        BigDecimal.movePointRight(..).longValue();
        a.w(BigDecimal.longValue(..), RoundingMode.DOWN);
        return a.w(..);
        db0.i("timestamp is not millis format ", a.w(..));
        ra0.j(db0.i(..));
        return 0;
    }

    public static final Window z(View p0) {
        p0.getClass();
        p0.getRootView();
        View.getRootView(..).getClass();
        w.a.getValue();
        if (if-eqz(y63.getValue(..))) goto L_30;
        y63.getValue(..).isInstance(View.getRootView(..));
        if (if-eqz(Class.isInstance(..))) goto L_30;
        w.b.getValue();
        if (if-eqz(y63.getValue(..))) goto L_30;
        y63.getValue(..).get(View.getRootView(..));
        Field.get(..).getClass();
        return Field.get(..);
      L_30:
        return 0;
    }

    public abstract int A() {
        // native or abstract
    }

    public abstract boolean G() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.config.AppClass_323 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.config.AppClass_323
package io.sentry.config;

public final class AppClass_323 /* orig: b */ {
    public ArrayList a;

    public final Map b() {
        new ConcurrentHashMap();
        a.iterator();
      L_b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        ArrayList.iterator(..).next();
        Iterator.next(..).b();
        new ConcurrentHashMap(..).putAll(d.b(..));
      L_1f:
        return new ConcurrentHashMap(..);
    }

    public final String getProperty(String p0) {
        a.iterator();
      L_6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_19;
        ArrayList.iterator(..).next();
        Iterator.next(..).getProperty(p0);
        if (if-eqz(d.getProperty(..))) goto L_6;
        return d.getProperty(..);
      L_19:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.config.AppClass_324 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.config.AppClass_324
package io.sentry.config;

public final class AppClass_324 /* orig: c */ {
    public static String e(String p0) {
        new StringBuilder("SENTRY_");
        p0.replace(".", "_");
        String.replace(..).replace("-", "_");
        String.replace(..).toUpperCase(Locale.ROOT);
        new StringBuilder(..).append(String.toUpperCase(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final Map b() {
        c.e("tags");
        c.e(..).concat("_");
        new ConcurrentHashMap();
        System.getenv();
        System.getenv(..).entrySet();
        Map.entrySet(..).iterator();
      L_1d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).startsWith(String.concat(..));
        if (if-eqz(String.startsWith(..))) goto L_1d;
        Iterator.next(..).getValue();
        j.d(Map$Entry.getValue(..));
        if (if-eqz(j.d(..))) goto L_1d;
        String.concat(..).length();
        Map$Entry.getKey(..).substring(String.length(..));
        String.substring(..).toLowerCase(Locale.ROOT);
        new ConcurrentHashMap(..).put(String.toLowerCase(..), j.d(..));
      L_53:
        return new ConcurrentHashMap(..);
    }

    public final String getProperty(String p0) {
        c.e(p0);
        System.getenv(c.e(..));
        j.d(System.getenv(..));
        return j.d(..);
    }

}


// ============================================================
// CLASS: io.sentry.config.AppClass_325 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.config.AppClass_325
package io.sentry.config;

public abstract class AppClass_325 /* orig: d */ {
    public Long a(String p0) {
        d.getProperty(p0);
        if (if-eqz(d.getProperty(..))) goto L_c;
        Long.valueOf(d.getProperty(..));
        return Long.valueOf(..);
      L_c:
        return 0;
    }

    public abstract Map b() {
        // native or abstract
    }

    public List c(String p0) {
        d.getProperty(p0);
        if (if-eqz(d.getProperty(..))) goto L_11;
        d.getProperty(..).split(",");
        Arrays.asList(String.split(..));
        return Arrays.asList(..);
      L_11:
        return Collections.EMPTY_LIST;
    }

    public Boolean d(String p0) {
        d.getProperty(p0);
        if (if-eqz(d.getProperty(..))) goto L_b;
        Boolean.valueOf(d.getProperty(..));
        return Boolean.valueOf(..);
      L_b:
        return 0;
    }

    public abstract String getProperty(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.config.AppClass_326 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.config.AppClass_326
package io.sentry.config;

public final class AppClass_326 /* orig: e */ {
    public final String a;
    public final Properties b;

    public e(String p0, Properties p1) {
        new Object();
        a = p0;
        a.P(p1, "properties are required");
        b = p1;
        return;
    }

    public e(Properties p0) {
        new e("", p0);
        return;
    }

    public final Map b() {
        new StringBuilder();
        db0.o(new StringBuilder(..), a, "tags.");
        new HashMap();
        b.entrySet();
        Properties.entrySet(..).iterator();
      L_1c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5a;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_1c;
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_1c;
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).startsWith(db0.o(..));
        if (if-eqz(String.startsWith(..))) goto L_1c;
        Iterator.next(..).getValue();
        j.d(Map$Entry.getValue(..));
        db0.o(..).length();
        Map$Entry.getKey(..).substring(String.length(..));
        new HashMap(..).put(String.substring(..), j.d(..));
      L_5a:
        return new HashMap(..);
    }

    public final String getProperty(String p0) {
        new StringBuilder();
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        b.getProperty(StringBuilder.toString(..));
        j.d(Properties.getProperty(..));
        return j.d(..);
    }

}

