// Package bundle: io.customer.messaginginapp.databinding (1 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.databinding.ActivityGistBinding
// ============================================================
package io.customer.messaginginapp.databinding;

public final class ActivityGistBinding {
    public final ModalInAppMessageView gistView;
    public final RelativeLayout modalGistViewLayout;
    private final RelativeLayout rootView;

    private ActivityGistBinding(RelativeLayout p0, ModalInAppMessageView p1, RelativeLayout p2) {
        new Object();
        rootView = p0;
        gistView = p1;
        modalGistViewLayout = p2;
        return;
    }

    public static ActivityGistBinding bind(View p0) {
        if (if-nez(v1)) goto L_9;
      L_7:
      L_9:
        p0.getChildCount();
      L_11:
        if (if-ge(0, ViewGroup.getChildCount(..))) goto L_7;
        p0.getChildAt(0);
        ViewGroup.getChildAt(..).findViewById(R$id.gistView);
        if (if-eqz(View.findViewById(..))) goto L_1e;
      L_1e:
      L_21:
        if (if-eqz(View.findViewById(..))) goto L_2d;
        new ActivityGistBinding(p0, View.findViewById(..), p0);
        return new ActivityGistBinding(..);
      L_2d:
        p0.getResources();
        View.getResources(..).getResourceName(new ActivityGistBinding(..));
        "Missing required view with ID: ".concat(Resources.getResourceName(..));
        jl0.d(String.concat(..));
        return 0;
    }

    public static ActivityGistBinding inflate(LayoutInflater p0) {
        ActivityGistBinding.inflate(p0, 0, 0);
        return ActivityGistBinding.inflate(..);
    }

    public static ActivityGistBinding inflate(LayoutInflater p0, ViewGroup p1, boolean p2) {
        p0.inflate(R$layout.activity_gist, p1, 0);
        if (if-eqz(p2)) goto L_c;
        p1.addView(LayoutInflater.inflate(..));
      L_c:
        ActivityGistBinding.bind(LayoutInflater.inflate(..));
        return ActivityGistBinding.bind(..);
    }

    public View getRoot() {
        ActivityGistBinding.getRoot();
        return ActivityGistBinding.getRoot(..);
    }

    public RelativeLayout getRoot() {
        return rootView;
    }

}

