# Decoded APK XML Layouts, Drawables & Configs

## res/anim/fragment_fast_out_extra_slow_in.xml (restored from `res/anim-v21/fragment_fast_out_extra_slow_in.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<pathInterpolator
  xmlns:android="http://schemas.android.com/apk/res/android" android:pathData="M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1">
</pathInterpolator>
```

## res/animator/fragment_close_enter.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<set
  xmlns:android="http://schemas.android.com/apk/res/android">
  <set android:ordering="1">
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="66"
      android:valueFrom="0.0"
      android:valueTo="0.0"
      android:propertyName="alpha">
    </objectAnimator>
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="0.0"
      android:valueTo="1.0"
      android:propertyName="alpha">
    </objectAnimator>
  </set>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.1"
    android:valueTo="1.0"
    android:propertyName="scaleX">
  </objectAnimator>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.1"
    android:valueTo="1.0"
    android:propertyName="scaleY">
  </objectAnimator>
</set>
```

## res/animator/fragment_close_exit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<set
  xmlns:android="http://schemas.android.com/apk/res/android">
  <set android:ordering="1">
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="66"
      android:valueFrom="1.0"
      android:valueTo="1.0"
      android:propertyName="alpha">
    </objectAnimator>
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="1.0"
      android:valueTo="0.0"
      android:propertyName="alpha">
    </objectAnimator>
  </set>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.0"
    android:valueTo="0.9"
    android:propertyName="scaleX">
  </objectAnimator>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.0"
    android:valueTo="0.9"
    android:propertyName="scaleY">
  </objectAnimator>
</set>
```

## res/animator/fragment_fade_enter.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<objectAnimator
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:interpolator="@0x010a000b"
  android:duration="150"
  android:valueFrom="0.0"
  android:valueTo="1.0"
  android:propertyName="alpha">
</objectAnimator>
```

## res/animator/fragment_fade_exit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<objectAnimator
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:interpolator="@0x010a000b"
  android:duration="150"
  android:valueFrom="1.0"
  android:valueTo="0.0"
  android:propertyName="alpha">
</objectAnimator>
```

## res/animator/fragment_open_enter.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<set
  xmlns:android="http://schemas.android.com/apk/res/android">
  <set android:ordering="1">
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="0.0"
      android:valueTo="0.0"
      android:propertyName="alpha">
    </objectAnimator>
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="0.0"
      android:valueTo="1.0"
      android:propertyName="alpha">
    </objectAnimator>
  </set>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="0.85"
    android:valueTo="1.0"
    android:propertyName="scaleX">
  </objectAnimator>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="0.85"
    android:valueTo="1.0"
    android:propertyName="scaleY">
  </objectAnimator>
</set>
```

## res/animator/fragment_open_exit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<set
  xmlns:android="http://schemas.android.com/apk/res/android">
  <set android:ordering="1">
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="1.0"
      android:valueTo="1.0"
      android:propertyName="alpha">
    </objectAnimator>
    <objectAnimator
      android:interpolator="@0x010a000b"
      android:duration="50"
      android:valueFrom="1.0"
      android:valueTo="0.0"
      android:propertyName="alpha">
    </objectAnimator>
  </set>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.0"
    android:valueTo="1.15"
    android:propertyName="scaleX">
  </objectAnimator>
  <objectAnimator
    android:interpolator="@anim/fragment_fast_out_extra_slow_in"
    android:duration="300"
    android:valueFrom="1.0"
    android:valueTo="1.15"
    android:propertyName="scaleY">
  </objectAnimator>
</set>
```

## res/color/common_google_signin_btn_text_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:color="@color/common_google_signin_btn_text_dark_disabled">
  </item>
  <item
    android:state_pressed="true"
    android:color="@color/common_google_signin_btn_text_dark_pressed">
  </item>
  <item
    android:state_focused="true"
    android:color="@color/common_google_signin_btn_text_dark_focused">
  </item>
  <item android:color="@color/common_google_signin_btn_text_dark_default">
  </item>
</selector>
```

## res/color/common_google_signin_btn_text_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:color="@color/common_google_signin_btn_text_light_disabled">
  </item>
  <item
    android:state_pressed="true"
    android:color="@color/common_google_signin_btn_text_light_pressed">
  </item>
  <item
    android:state_focused="true"
    android:color="@color/common_google_signin_btn_text_light_focused">
  </item>
  <item android:color="@color/common_google_signin_btn_text_light_default">
  </item>
</selector>
```

## res/color/common_google_signin_btn_tint.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_pressed="true"
    android:color="#11000000">
  </item>
  <item android:color="@0x0106000d">
  </item>
</selector>
```

## res/color/switch_thumb_material_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:color="@color/switch_thumb_disabled_material_dark">
  </item>
  <item android:color="@color/switch_thumb_normal_material_dark">
  </item>
</selector>
```

## res/color/switch_thumb_material_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:color="@color/switch_thumb_disabled_material_light">
  </item>
  <item android:color="@color/switch_thumb_normal_material_light">
  </item>
</selector>
```

## res/drawable/add.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M19,13H13V19H11V13H5V11H11V5H13V11H19V13Z">
  </path>
</vector>
```

## res/drawable/android.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <group>
    <clip-path android:pathData="M0,0h24v24h-24z">
    </clip-path>
    <path
      android:fillColor="#FF000000"
      android:pathData="M6,18C6,18.55 6.45,19 7,19H8V22.5C8,23.33 8.67,24 9.5,24C10.33,24 11,23.33 11,22.5V19H13V22.5C13,23.33 13.67,24 14.5,24C15.33,24 16,23.33 16,22.5V19H17C17.55,19 18,18.55 18,18V8H6V18ZM3.5,8C2.67,8 2,8.67 2,9.5V16.5C2,17.33 2.67,18 3.5,18C4.33,18 5,17.33 5,16.5V9.5C5,8.67 4.33,8 3.5,8ZM20.5,8C19.67,8 19,8.67 19,9.5V16.5C19,17.33 19.67,18 20.5,18C21.33,18 22,17.33 22,16.5V9.5C22,8.67 21.33,8 20.5,8ZM15.53,2.16L16.83,0.86C17.03,0.66 17.03,0.35 16.83,0.15C16.63,-0.05 16.32,-0.05 16.12,0.15L14.64,1.63C13.85,1.23 12.95,1 12,1C11.04,1 10.14,1.23 9.34,1.63L7.85,0.15C7.65,-0.05 7.34,-0.05 7.14,0.15C6.94,0.35 6.94,0.66 7.14,0.86L8.45,2.17C6.97,3.26 6,5.01 6,7H18C18,5.01 17.03,3.25 15.53,2.16V2.16ZM10,5H9V4H10V5ZM15,5H14V4H15V5Z">
    </path>
  </group>
</vector>
```

## res/drawable/apple.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M17.359,12.626C17.337,10.097 19.389,8.882 19.482,8.823C18.327,7.104 16.53,6.869 15.889,6.841C14.36,6.683 12.904,7.756 12.129,7.756C11.355,7.756 10.156,6.864 8.889,6.889C7.22,6.914 5.684,7.875 4.825,9.394C3.093,12.45 4.383,16.981 6.069,19.462C6.895,20.675 7.878,22.041 9.17,21.991C10.415,21.941 10.885,21.172 12.388,21.172C13.891,21.172 14.314,21.991 15.63,21.967C16.968,21.941 17.817,20.728 18.636,19.511C19.582,18.103 19.973,16.74 19.996,16.669C19.966,16.656 17.386,15.65 17.359,12.626">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M14.887,5.199C15.573,4.354 16.036,3.179 15.908,2.007C14.92,2.048 13.725,2.678 13.016,3.523C12.381,4.27 11.824,5.466 11.974,6.613C13.076,6.7 14.201,6.043 14.887,5.199">
  </path>
</vector>
```

## res/drawable/attach_money.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12.58,10.9C10.31,10.31 9.58,9.7 9.58,8.75C9.58,7.66 10.59,6.9 12.28,6.9C14.06,6.9 14.72,7.75 14.78,9H16.99C16.92,7.28 15.87,5.7 13.78,5.19V3H10.78V5.16C8.84,5.58 7.28,6.84 7.28,8.77C7.28,11.08 9.19,12.23 11.98,12.9C14.48,13.5 14.98,14.38 14.98,15.31C14.98,16 14.49,17.1 12.28,17.1C10.22,17.1 9.41,16.18 9.3,15H7.1C7.22,17.19 8.86,18.42 10.78,18.83V21H13.78V18.85C15.73,18.48 17.28,17.35 17.28,15.3C17.28,12.46 14.85,11.49 12.58,10.9Z">
  </path>
</vector>
```

## res/drawable/attachment.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M2,12.5C2,9.46 4.46,7 7.5,7H18C20.21,7 22,8.79 22,11C22,13.21 20.21,15 18,15H9.5C8.12,15 7,13.88 7,12.5C7,11.12 8.12,10 9.5,10H17V12H9.41C8.86,12 8.86,13 9.41,13H18C19.1,13 20,12.1 20,11C20,9.9 19.1,9 18,9H7.5C5.57,9 4,10.57 4,12.5C4,14.43 5.57,16 7.5,16H17V18H7.5C4.46,18 2,15.54 2,12.5Z">
  </path>
</vector>
```

## res/drawable/bar_chart.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M5,9.2H8V19H5V9.2ZM10.6,5H13.4V19H10.6V5ZM16.2,13H19V19H16.2V13Z">
  </path>
</vector>
```

## res/drawable/bg_onboarding_visibility_swash.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="293.4dp"
  android:width="506.1dp"
  android:viewportWidth="506.086"
  android:viewportHeight="293.422">
  <group>
    <clip-path android:pathData="M0,0h506.086v293.422h-506.086z">
    </clip-path>
    <path
      android:fillColor="@0x0106000d"
      android:pathData="M9.1073,64.9337C32.0242,47.4506 55.6727,30.0376 83.4963,21.4669C115.498,11.3757 152.867,12.5001 181.741,29.2518C205.067,42.5854 220.714,65.8921 225.716,92.4219C231.22,121.919 226.735,161.048 200.343,178.918C187.967,187.003 170.487,186.144 162.802,172.366C158.556,165.006 159.217,154.65 163.281,146.906C170.315,132.758 186.124,123.734 201.579,120.361C276.974,103.845 385.636,167.495 349.514,254.843C345.533,263.724 340.381,270.697 332.615,275.214C324.373,280.105 313.506,279.492 306.456,272.592C294.975,261.686 296.154,242.516 304.654,229.658C315.927,211.757 337.908,203.323 358.474,201.806C391.048,199.528 430.614,208.332 456.687,228.4C473.829,241.226 483.799,259.996 492.382,279.16"
      android:strokeColor="#FFFFFFEB"
      android:strokeWidth="30.0278"
      android:strokeMiterLimit="10.0">
    </path>
  </group>
</vector>
```

## res/drawable/bg_showreel_fallback_swash.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="287.0dp"
  android:width="441.3dp"
  android:viewportWidth="441.348"
  android:viewportHeight="286.973">
  <path
    android:fillColor="@0x0106000d"
    android:pathData="M1.5815,282.042C56.6314,276.209 101.846,251.634 141.859,212.49C163.875,190.541 185.486,164.343 190.808,132.926C193.203,117.845 190.597,99.5437 178.56,89.5642C173.538,85.3827 166.686,83.5171 160.282,85.0057C147.376,87.7849 137.793,101.678 132.982,113.74C117.163,153.229 124.073,208.902 155.391,238.984C183.179,265.677 222.046,248.526 245.835,225.932C286.73,187.087 314.12,130.159 319.058,73.9849C320.601,56.4219 314.26,15.1177 286.318,27.1863C265.094,36.3544 265.005,70.1835 271.691,88.3503C279.364,109.2 298.227,122.179 319.949,124.786C350.766,128.623 382.474,118.257 406.73,99.0102C415.307,92.2284 422.951,84.3956 430.544,76.5341"
    android:strokeColor="@color/showreel_fallback_swash_stroke"
    android:strokeWidth="30.0278"
    android:strokeMiterLimit="10.0">
  </path>
</vector>
```

## res/drawable/bookmark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M17,3H7C5.9,3 5.01,3.9 5.01,5L5,21L12,18L19,21V5C19,3.9 18.1,3 17,3Z">
  </path>
</vector>
```

## res/drawable/bookmark_no_fill.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M17,3H7C5.9,3 5.01,3.9 5.01,5L5,21L12,18L19,21V5C19,3.9 18.1,3 17,3ZM17,18L12,15.82L7,18V5H17V18Z">
  </path>
</vector>
```

## res/drawable/calendar_today.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,3H19V1H17V3H7V1H5V3H4C2.9,3 2,3.9 2,5V21C2,22.1 2.9,23 4,23H20C21.1,23 22,22.1 22,21V5C22,3.9 21.1,3 20,3ZM20,21H4V8H20V21Z">
  </path>
</vector>
```

## res/drawable/chat_bubble.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,2H4C2.9,2 2,2.9 2,4V22L6,18H20C21.1,18 22,17.1 22,16V4C22,2.9 21.1,2 20,2Z">
  </path>
</vector>
```

## res/drawable/check_circle.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,2C6.48,2 2,6.48 2,12C2,17.52 6.48,22 12,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 12,2ZM10,17L5,12L6.41,10.59L10,14.17L17.59,6.58L19,8L10,17Z">
  </path>
</vector>
```

## res/drawable/close.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M19,6.41L17.59,5L12,10.59L6.41,5L5,6.41L10.59,12L5,17.59L6.41,19L12,13.41L17.59,19L19,17.59L13.41,12L19,6.41Z">
  </path>
</vector>
```

## res/drawable/collapse.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M5.227,17.587L10.471,12.376L5.227,7.165L6.841,5.564L13.712,12.376L6.841,19.188L5.227,17.587Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M12.098,17.587L17.342,12.376L12.098,7.165L13.712,5.564L20.583,12.376L13.712,19.188L12.098,17.587Z">
  </path>
</vector>
```

## res/drawable/common_google_signin_btn_icon_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:drawable="@drawable/common_google_signin_btn_icon_disabled">
  </item>
  <item
    android:state_focused="true"
    android:drawable="@drawable/common_google_signin_btn_icon_dark_focused">
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_icon_dark_normal">
  </item>
</selector>
```

## res/drawable/common_google_signin_btn_icon_dark_focused.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="1dp"
    android:top="1dp"
    android:right="1dp"
    android:bottom="1dp">
    <shape android:shape="0">
      <solid android:color="@0x0106000d">
      </solid>
      <stroke
        android:width="4dp"
        android:color="#FFC6DAFB">
      </stroke>
    </shape>
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_icon_dark_normal">
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_icon_dark_normal.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:drawable="@0x7f08006f">
  </item>
  <item>
    <bitmap
      android:gravity="0x11"
      android:src="@0x7f0800dd">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_icon_disabled.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="3dp"
    android:top="3dp"
    android:right="3dp"
    android:bottom="3dp">
    <shape android:shape="0">
      <solid android:color="#FFEBEBEB">
      </solid>
      <corners android:radius="2dp">
      </corners>
      <padding
        android:left="7dp"
        android:top="7dp"
        android:right="7dp"
        android:bottom="7dp">
      </padding>
    </shape>
  </item>
  <item>
    <bitmap
      android:gravity="0x11"
      android:src="@0x7f0800dc">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_icon_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:drawable="@drawable/common_google_signin_btn_icon_disabled">
  </item>
  <item
    android:state_focused="true"
    android:drawable="@drawable/common_google_signin_btn_icon_light_focused">
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_icon_light_normal">
  </item>
</selector>
```

## res/drawable/common_google_signin_btn_icon_light_focused.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="1dp"
    android:top="1dp"
    android:right="1dp"
    android:bottom="1dp">
    <shape android:shape="0">
      <solid android:color="@0x0106000d">
      </solid>
      <stroke
        android:width="4dp"
        android:color="#4D4284F2">
      </stroke>
    </shape>
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_icon_light_normal">
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_icon_light_normal.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:drawable="@0x7f080074">
  </item>
  <item>
    <bitmap
      android:gravity="0x11"
      android:src="@0x7f0800dd">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_text_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:drawable="@drawable/common_google_signin_btn_text_disabled">
  </item>
  <item
    android:state_focused="true"
    android:drawable="@drawable/common_google_signin_btn_text_dark_focused">
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_text_dark_normal">
  </item>
</selector>
```

## res/drawable/common_google_signin_btn_text_dark_focused.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="1dp"
    android:top="1dp"
    android:right="1dp"
    android:bottom="1dp">
    <shape android:shape="0">
      <solid android:color="@0x0106000d">
      </solid>
      <stroke
        android:width="4dp"
        android:color="#FFC6DAFB">
      </stroke>
    </shape>
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_text_dark_normal">
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_text_dark_normal.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:drawable="@0x7f080078">
  </item>
  <item android:left="-36dp">
    <bitmap
      android:gravity="0x13"
      android:src="@0x7f0800dd">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_text_disabled.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="3dp"
    android:top="3dp"
    android:right="3dp"
    android:bottom="3dp">
    <shape android:shape="0">
      <solid android:color="#FFEBEBEB">
      </solid>
      <corners android:radius="2dp">
      </corners>
      <padding
        android:left="50dp"
        android:top="8dp"
        android:right="11dp"
        android:bottom="7dp">
      </padding>
    </shape>
  </item>
  <item android:left="-36dp">
    <bitmap
      android:gravity="0x13"
      android:src="@0x7f0800dc">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_text_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:state_enabled="false"
    android:drawable="@drawable/common_google_signin_btn_text_disabled">
  </item>
  <item
    android:state_focused="true"
    android:drawable="@drawable/common_google_signin_btn_text_light_focused">
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_text_light_normal">
  </item>
</selector>
```

## res/drawable/common_google_signin_btn_text_light_focused.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item
    android:left="1dp"
    android:top="1dp"
    android:right="1dp"
    android:bottom="1dp">
    <shape android:shape="0">
      <solid android:color="@0x0106000d">
      </solid>
      <stroke
        android:width="4dp"
        android:color="#4D4284F2">
      </stroke>
    </shape>
  </item>
  <item android:drawable="@drawable/common_google_signin_btn_text_light_normal">
  </item>
</layer-list>
```

## res/drawable/common_google_signin_btn_text_light_normal.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list
  xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:drawable="@0x7f08007d">
  </item>
  <item android:left="-36dp">
    <bitmap
      android:gravity="0x13"
      android:src="@0x7f0800dd">
    </bitmap>
  </item>
</layer-list>
```

## res/drawable/compare.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M10,3H5C3.9,3 3,3.9 3,5V19C3,20.1 3.9,21 5,21H10V23H12V1H10V3ZM10,18H5L10,12V18ZM19,3H14V5H19V18L14,12V21H19C20.1,21 21,20.1 21,19V5C21,3.9 20.1,3 19,3Z">
  </path>
</vector>
```

## res/drawable/download.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <group>
    <clip-path android:pathData="M0,0h24v24h-24z">
    </clip-path>
    <path
      android:fillColor="#FF1C1B1F"
      android:pathData="M6,20C5.45,20 4.979,19.804 4.588,19.413C4.196,19.021 4,18.55 4,18V15H6V18H18V15H20V18C20,18.55 19.804,19.021 19.413,19.413C19.021,19.804 18.55,20 18,20H6ZM12,16L7,11L8.4,9.55L11,12.15V4H13V12.15L15.6,9.55L17,11L12,16Z">
    </path>
  </group>
</vector>
```

## res/drawable/edit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M3,17.25V21H6.75L17.81,9.94L14.06,6.19L3,17.25ZM20.71,7.04C21.1,6.65 21.1,6.02 20.71,5.63L18.37,3.29C17.98,2.9 17.35,2.9 16.96,3.29L15.13,5.12L18.88,8.87L20.71,7.04V7.04Z">
  </path>
</vector>
```

## res/drawable/email.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,4H4C2.9,4 2.01,4.9 2.01,6L2,18C2,19.1 2.9,20 4,20H20C21.1,20 22,19.1 22,18V6C22,4.9 21.1,4 20,4ZM20,8L12,13L4,8V6L12,11L20,6V8Z">
  </path>
</vector>
```

## res/drawable/error.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,2C6.48,2 2,6.48 2,12C2,17.52 6.48,22 12,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 12,2ZM13,17H11V15H13V17ZM13,13H11V7H13V13Z">
  </path>
</vector>
```

## res/drawable/exo_rounded_rectangle.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape
  xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="@color/exo_styled_error_message_background">
  </solid>
  <corners android:radius="16dp">
  </corners>
</shape>
```

## res/drawable/experiments.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#00000000"
    android:pathData="M9.697,9.03V4H14.403V9.03C14.403,9.586 14.576,10.128 14.899,10.581L19.596,17.185C20.226,18.072 19.593,19.3 18.505,19.3H5.595C4.507,19.3 3.874,18.072 4.504,17.185L9.201,10.581C9.524,10.128 9.697,9.586 9.697,9.03Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="1.48233">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M16.533,13.807H7.587C7.083,13.807 6.619,14.08 6.373,14.52L5.189,16.645C4.672,17.571 5.342,18.712 6.403,18.712H17.778C18.851,18.712 19.519,17.546 18.976,16.619L17.732,14.495C17.482,14.069 17.026,13.807 16.533,13.807Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="1.33878"
    android:strokeLineCap="1">
  </path>
  <path
    android:fillColor="#00000000"
    android:pathData="M7.885,4H16.027"
    android:strokeColor="#FF000000"
    android:strokeWidth="1.48233"
    android:strokeLineCap="1">
  </path>
</vector>
```

## res/drawable/extension.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20.5,11H19V7C19,5.9 18.1,5 17,5H13V3.5C13,2.12 11.88,1 10.5,1C9.12,1 8,2.12 8,3.5V5H4C2.9,5 2.01,5.9 2.01,7V10.8H3.5C4.99,10.8 6.2,12.01 6.2,13.5C6.2,14.99 4.99,16.2 3.5,16.2H2V20C2,21.1 2.9,22 4,22H7.8V20.5C7.8,19.01 9.01,17.8 10.5,17.8C11.99,17.8 13.2,19.01 13.2,20.5V22H17C18.1,22 19,21.1 19,20V16H20.5C21.88,16 23,14.88 23,13.5C23,12.12 21.88,11 20.5,11Z">
  </path>
</vector>
```

## res/drawable/file_copy.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M16,1H4C2.9,1 2,1.9 2,3V17H4V3H16V1ZM15,5L21,11V21C21,22.1 20.1,23 19,23H7.99C6.89,23 6,22.1 6,21L6.01,7C6.01,5.9 6.9,5 8,5H15ZM14,12H19.5L14,6.5V12Z">
  </path>
</vector>
```

## res/drawable/filter_list.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M10,18H14V16H10V18ZM3,6V8H21V6H3ZM6,13H18V11H6V13Z">
  </path>
</vector>
```

## res/drawable/folder.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M10.2,5H4.8C3.81,5 3.009,5.787 3.009,6.75L3,17.25C3,18.212 3.81,19 4.8,19H19.2C20.19,19 21,18.212 21,17.25V8.5C21,7.537 20.19,6.75 19.2,6.75H12L10.2,5Z">
  </path>
</vector>
```

## res/drawable/globe.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,12C20,11.66 19.96,11.33 19.92,11H19.938C19.574,8.08 17.636,5.649 15,4.582V5C15,5.086 15.001,5.171 15.001,5.254C15.008,6.235 15.014,7 14,7H12V9C12,9.55 11.55,10 11,10H8V12H14C14.55,12 15,12.45 15,13V16H16C16.9,16 17.64,16.58 17.9,17.39C19.2,15.97 20,14.08 20,12ZM4.991,15.86C6.2,18.049 8.406,19.608 11,19.93V18C9.9,18 9,17.1 9,16V15L4.21,10.21C4.08,10.79 4,11.38 4,12C4,13.4 4.36,14.716 4.991,15.86ZM13.483,2.109C18.302,2.825 22,6.981 22,12C22,17.523 17.523,22 12,22C6.477,22 2,17.523 2,12C2,6.477 6.477,2 12,2C12.506,2 13,2.037 13.483,2.109Z"
    android:fillType="1">
  </path>
</vector>
```

## res/drawable/help.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,2C6.48,2 2,6.48 2,12C2,17.52 6.48,22 12,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 12,2ZM13,19H11V17H13V19ZM15.07,11.25L14.17,12.17C13.45,12.9 13,13.5 13,15H11V14.5C11,13.4 11.45,12.4 12.17,11.67L13.41,10.41C13.78,10.05 14,9.55 14,9C14,7.9 13.1,7 12,7C10.9,7 10,7.9 10,9H8C8,6.79 9.79,5 12,5C14.21,5 16,6.79 16,9C16,9.88 15.64,10.68 15.07,11.25Z">
  </path>
</vector>
```

## res/drawable/ic_account.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,2C6.48,2,2,6.48,2,12s4.48,10,10,10s10,-4.48,10,-10S17.52,2,12,2zM12,5c1.66,0,3,1.34,3,3s-1.34,3,-3,3s-3,-1.34,-3,-3S10.34,5,12,5zM12,19.2c-2.5,0,-4.71,-1.28,-6,-3.22c0.03,-1.99,4,-3.08,6,-3.08s5.97,1.09,6,3.08C16.71,17.92,14.5,19.2,12,19.2z">
  </path>
</vector>
```

## res/drawable/ic_alert_triangle.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <path
    android:pathData="M24.0015 17.9999V25.9999M24.0015 33.9999H24.0215M20.5815 7.71992L3.64151 35.9999C3.29224 36.6048 3.10744 37.2905 3.10548 37.989C3.10353 38.6874 3.28449 39.3742 3.63036 39.981C3.97623 40.5878 4.47496 41.0934 5.07692 41.4476C5.67889 41.8018 6.36311 41.9922 7.06151 41.9999H40.9415C41.6399 41.9922 42.3241 41.8018 42.9261 41.4476C43.5281 41.0934 44.0268 40.5878 44.3727 39.981C44.7185 39.3742 44.8995 38.6874 44.8975 37.989C44.8956 37.2905 44.7108 36.6048 44.3615 35.9999L27.4215 7.71992C27.065 7.13213 26.563 6.64616 25.9639 6.30889C25.3648 5.97162 24.689 5.79443 24.0015 5.79443C23.314 5.79443 22.6382 5.97162 22.0391 6.30889C21.4401 6.64616 20.938 7.13213 20.5815 7.71992Z"
    android:strokeColor="#FF6C358C"
    android:strokeWidth="4.0"
    android:strokeLineCap="1"
    android:strokeLineJoin="1">
  </path>
</vector>
```

## res/drawable/ic_arrow_back.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,11H7.83l5.59,-5.59L12,4l-8,8 8,8 1.41,-1.41L7.83,13H20v-2z">
  </path>
</vector>
```

## res/drawable/ic_attach.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M16.5,6v11.5c0,2.21 -1.79,4 -4,4s-4,-1.79 -4,-4V5c0,-1.38 1.12,-2.5 2.5,-2.5s2.5,1.12 2.5,2.5v10.5c0,0.55 -0.45,1 -1,1s-1,-0.45 -1,-1V6H10v9.5c0,1.38 1.12,2.5 2.5,2.5s2.5,-1.12 2.5,-2.5V5c0,-2.21 -1.79,-4 -4,-4S7,2.79 7,5v12.5c0,3.04 2.46,5.5 5.5,5.5s5.5,-2.46 5.5,-5.5V6h-1.5z">
  </path>
</vector>
```

## res/drawable/ic_auth_apple.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="14dp"
  android:width="11dp"
  android:viewportWidth="11.0"
  android:viewportHeight="14.0">
  <path
    android:fillColor="#FFB0ABB2"
    android:pathData="M9.16513,13.4383 C8.45432,14.1771,7.67834,14.0605,6.93131,13.7105 C6.14082,13.3528,5.41551,13.3372,4.5815,13.7105 C3.53713,14.1927,2.98593,14.0527,2.36222,13.4383 C-1.17703,9.52659,-0.654849,3.56956,3.36307,3.3518 C4.34218,3.40624,5.02391,3.92728,5.59687,3.97395 C6.45267,3.78731,7.27217,3.25071,8.18599,3.3207 C9.28111,3.41402,10.108,3.88062,10.6518,4.72053 C8.38908,6.17478,8.92574,9.37105,11,10.2654 C10.5866,11.4319,10.0499,12.5906,9.15784,13.4461 L9.16513,13.4383 Z M5.52434,3.30515 C5.41551,1.57091,6.72822,0.139979,8.2368,0 C8.44711,2.00641,6.53971,3.49956,5.52434,3.30515 Z">
  </path>
</vector>
```

## res/drawable/ic_auth_google.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="32dp"
  android:width="32dp"
  android:viewportWidth="32.0"
  android:viewportHeight="32.0">
  <path
    android:fillColor="#FF4285F4"
    android:pathData="M30.0014,16.3109 C30.0014,15.1598,29.9061,14.3198,29.6998,13.4487 L16.2871,13.4487 L16.2871,18.6442 L24.1601,18.6442 C24.0014,19.9354,23.1442,21.8798,21.2394,23.1864 L21.2127,23.3604 L25.4536,26.58 L25.7474,26.6087 C28.4458,24.1665,30.0014,20.5731,30.0014,16.3109 Z">
  </path>
  <path
    android:fillColor="#FF34A853"
    android:pathData="M16.2863,29.9998 C20.1434,29.9998,23.3814,28.7553,25.7466,26.6086 L21.2386,23.1863 C20.0323,24.0108,18.4132,24.5863,16.2863,24.5863 C12.5086,24.5863,9.30225,22.1441,8.15929,18.7686 L7.99176,18.7825 L3.58208,22.127 L3.52441,22.2841 C5.87359,26.8574,10.699,29.9998,16.2863,29.9998 Z">
  </path>
  <path
    android:fillColor="#FFFBBC05"
    android:pathData="M8.15964,18.769 C7.85806,17.8979,7.68352,16.9645,7.68352,16.0001 C7.68352,15.0356,7.85806,14.1023,8.14377,13.2312 L8.13578,13.0456 L3.67083,9.64746 L3.52475,9.71556 C2.55654,11.6134,2.00098,13.7445,2.00098,16.0001 C2.00098,18.2556,2.55654,20.3867,3.52475,22.2845 L8.15964,18.769 Z">
  </path>
  <path
    android:fillColor="#FFEB4335"
    android:pathData="M16.2864,7.4133 C18.9689,7.4133,20.7784,8.54885,21.8102,9.4978 L25.8419,5.64 C23.3658,3.38445,20.1435,2,16.2864,2 C10.699,2,5.8736,5.1422,3.52441,9.71549 L8.14345,13.2311 C9.30229,9.85555,12.5086,7.4133,16.2864,7.4133 Z">
  </path>
</vector>
```

## res/drawable/ic_background.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M30.9092,18.6514 C30.9092,18.4329,30.8693,18.2224,30.7894,18.02 C30.7095,17.8176,30.5898,17.6395,30.438,17.4857 C30.2863,17.3319,30.1106,17.2105,29.911,17.1295 C29.7113,17.0486,29.5037,17,29.2961,17 L17.6129,17 C17.1817,17,16.7744,17.17,16.471,17.4857 C16.1675,17.7933,15.9998,18.2143,15.9998,18.6514 C15.9998,19.0886,16.1675,19.5096,16.471,19.8172 C16.7744,20.1248,17.1817,20.3029,17.6129,20.3029 L29.2961,20.3029 C29.7273,20.3029,30.1346,20.1329,30.438,19.8172 C30.7415,19.5096,30.9092,19.0886,30.9092,18.6514 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M29.9805 28.6992C29.9805 29.0578 29.8564 29.3604 29.6084 29.6084C29.3604 29.8564 29.0578 29.9805 28.6992 29.9805C28.3407 29.9804 28.038 29.8564 27.79 29.6084L24 25.8184L20.21 29.6084C19.962 29.8564 19.6593 29.9804 19.3008 29.9805C18.9422 29.9805 18.6396 29.8564 18.3916 29.6084C18.1436 29.3604 18.0195 29.0578 18.0195 28.6992C18.0196 28.3407 18.1436 28.038 18.3916 27.79L22.1816 24L18.3916 20.21C18.1436 19.962 18.0196 19.6593 18.0195 19.3008C18.0195 18.9422 18.1436 18.6396 18.3916 18.3916C18.6396 18.1436 18.9422 18.0195 19.3008 18.0195C19.6593 18.0195 19.962 18.1436 20.21 18.3916L24 22.1816L27.79 18.3916C28.038 18.1436 28.3407 18.0196 28.6992 18.0195C29.0578 18.0195 29.3604 18.1436 29.6084 18.3916C29.8564 18.6396 29.9805 18.9422 29.9805 19.3008C29.9804 19.6593 29.8564 19.962 29.6084 20.21L25.8184 24L29.6084 27.79C29.8564 28.038 29.9804 28.3407 29.9805 28.6992Z"
    android:strokeColor="#FFFFFFFF"
    android:strokeWidth="0.0392308">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M30.9092,29.2569 C30.9092,29.0383,30.8693,28.8279,30.7894,28.6255 C30.7095,28.4231,30.5898,28.245,30.438,28.0912 C30.2863,27.9374,30.1106,27.8159,29.911,27.735 C29.7113,27.654,29.5037,27.6055,29.2961,27.6055 L17.6129,27.6055 C17.1817,27.6055,16.7744,27.7755,16.471,28.0912 C16.1675,28.3988,15.9998,28.8198,15.9998,29.2569 C15.9998,29.6941,16.1675,30.115,16.471,30.4226 C16.7744,30.7303,17.1817,30.9084,17.6129,30.9084 L29.2961,30.9084 C29.7273,30.9084,30.1346,30.7384,30.438,30.4226 C30.7415,30.115,30.9092,29.6941,30.9092,29.2569 Z">
  </path>
</vector>
```

## res/drawable/ic_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="76dp"
  android:width="8dp"
  android:viewportWidth="8.0"
  android:viewportHeight="256.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M0,50.1C0,21.7,0,10,4,10s4,11.7,4,40.1v155c0,28.5,0,40.9-4,40.9s-4-12.4-4-40.9V50.1z">
  </path>
  <path
    android:pathData="M0,50.1C0,21.7,0,10,4,10s4,11.7,4,40.1v155c0,28.5,0,40.9-4,40.9s-4-12.4-4-40.9V50.1z"
    android:strokeColor="#FFD3CED6"
    android:strokeWidth="1.0">
  </path>
</vector>
```

## res/drawable/ic_bar_active_paste.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M15.8932,26.0038 L15.8932,24.108 L21.8547,24.108 C22.6898,24.108,23.4129,23.8377,24.0239,23.2971 C24.6348,22.7564,24.9403,22.0843,24.9403,21.2809 C24.9403,20.4775,24.6348,19.8047,24.0239,19.2623 C23.4129,18.7201,22.6898,18.449,21.8547,18.449 L16.7691,18.449 L18.8311,20.5111 L17.5051,21.8371 L13.1641,17.5011 L17.5051,13.165 L18.8311,14.4911 L16.7691,16.5532 L21.8547,16.5532 C23.2219,16.5532,24.3939,17.0064,25.3707,17.913 C26.3477,18.8195,26.8361,19.9405,26.8361,21.2761 C26.8361,22.6115,26.3477,23.7333,25.3707,24.6415 C24.3939,25.5497,23.2219,26.0038,21.8547,26.0038 L15.8932,26.0038 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_active_polish.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M14.0522,25.9081 L14.0522,24.0123 L25.9481,24.0123 L25.9481,25.9081 L14.0522,25.9081 Z M15.6954,22.4252 L19.112,13.2585 L20.9281,13.2585 L24.3447,22.4252 L22.5175,22.4252 L21.7656,20.1817 L18.2714,20.1817 L17.4829,22.4252 L15.6954,22.4252 Z M18.7297,18.7438 L21.2806,18.7438 L20.0468,15.1713 L19.9635,15.1713 L18.7297,18.7438 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_dictation_cancel.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M14.0073,15.3333 L15.3333,14.0073 L20,18.674 L24.6666,14.0073 L25.9927,15.3333 L21.326,20 L25.9927,24.6667 L24.6666,25.9927 L20,21.326 L15.3333,25.9927 L14.0073,24.6667 L18.6739,20 L14.0073,15.3333 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_dictation_done.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M17.959,25 L13.209,20.25 L14.3965,19.0625 L17.959,22.625 L25.6048,14.9792 L26.7923,16.1667 L17.959,25 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_dictation_loader.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <group>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M15.9565,15.9541 C16.3648,15.5578,17.0364,15.5541,17.438,15.9551 L20.6704,19.1777 L20.6704,19.1787 C21.0704,19.5787,21.0801,20.2502,20.6724,20.6699 L20.6685,20.6738 C20.2487,21.0816,19.5773,21.0719,19.1772,20.6719 L19.1763,20.6719 L15.9536,17.4395 C15.5537,17.039,15.5544,16.3563,15.9546,15.9561 L15.9565,15.9541 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M18.4102,22.5186 C18.9751,22.5186,19.4697,22.9848,19.4697,23.5684 C19.4697,24.1632,18.9736,24.6182,18.4102,24.6182 L13.8496,24.6182 C13.2802,24.6182,12.7998,24.1378,12.7998,23.5684 C12.7998,22.9877,13.2817,22.5186,13.8496,22.5186 L18.4102,22.5186 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M19.1772,26.4629 C19.5772,26.0633,20.2488,26.0536,20.6685,26.4609 L20.6724,26.4658 C21.0801,26.8856,21.0704,27.557,20.6704,27.957 L17.438,31.1797 C17.0332,31.5941,16.3615,31.5747,15.9565,31.1816 L15.9517,31.1777 L15.9517,31.1768 C15.5559,30.7683,15.5533,30.0966,15.9546,29.6953 L19.1763,26.4639 L19.1772,26.4629 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M23.5664,27.6709 C24.1472,27.6709,24.6162,28.1528,24.6162,28.7207 L24.6162,33.2812 C24.6162,33.8507,24.1359,34.331,23.5664,34.3311 C22.9858,34.3311,22.5166,33.8492,22.5166,33.2812 L22.5166,28.7207 C22.5167,28.1513,22.9969,27.6709,23.5664,27.6709 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M26.4644,26.4609 C26.884,26.0537,27.5556,26.0632,27.9556,26.4629 L27.9556,26.4639 L31.1782,29.6953 C31.5771,30.0942,31.5898,30.7681,31.1782,31.1797 C30.7805,31.5774,30.0953,31.5933,29.6919,31.1777 L29.6919,31.1768 L26.4624,27.957 L26.4614,27.957 C26.0618,27.5571,26.0522,26.8855,26.4595,26.4658 L26.4644,26.4609 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M33.2832,22.5186 C33.8512,22.5186,34.333,22.9877,34.333,23.5684 C34.333,24.1378,33.8526,24.6182,33.2832,24.6182 L28.7324,24.6182 C28.1607,24.6182,27.6631,24.1646,27.6631,23.5684 C27.6631,22.9834,28.1592,22.5186,28.7324,22.5186 L33.2832,22.5186 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M29.6948,15.9551 C30.0712,15.5794,30.6846,15.5587,31.0962,15.8838 L31.1763,15.9541 L31.1782,15.9561 C31.5751,16.3531,31.5905,17.0348,31.1772,17.4385 L31.1782,17.4395 L27.9556,20.6719 C27.5555,21.0719,26.8841,21.0816,26.4644,20.6738 L26.4595,20.6699 C26.0522,20.2503,26.0618,19.5787,26.4614,19.1787 L26.4624,19.1777 L29.6948,15.9551 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M23.5664,12.7998 C24.1359,12.7998,24.6162,13.2802,24.6162,13.8496 L24.6162,18.4102 C24.6162,18.9781,24.1472,19.46,23.5664,19.46 C22.9969,19.46,22.5166,18.9796,22.5166,18.4102 L22.5166,13.8496 C22.5166,13.2817,22.9858,12.7998,23.5664,12.7998 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
  </group>
</vector>
```

## res/drawable/ic_bar_idle.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M13.9999,13 C13.7353,13,13.4804,13.1048,13.2941,13.2945 C13.1029,13.4841,13,13.7437,13,14.0082 L13,25.9868 C13,26.1216,13.0245,26.2513,13.0735,26.3761 C13.1225,26.5009,13.1961,26.6107,13.2892,26.7055 C13.3823,26.8004,13.4902,26.8752,13.6127,26.9251 C13.7353,26.975,13.8627,27,13.995,27 C14.2597,27,14.5146,26.8952,14.7009,26.7055 C14.8872,26.5159,14.995,26.2613,14.995,25.9918 L14.995,14.0082 C14.995,13.7387,14.8921,13.4841,14.7009,13.2945 C14.5146,13.1048,14.2597,13,13.995,13 L13.9999,13 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M20,15.2908 C19.8676,15.2908,19.7402,15.3158,19.6176,15.3657 C19.4951,15.4156,19.3872,15.4904,19.2941,15.5853 C19.201,15.6801,19.1274,15.7899,19.0784,15.9147 C19.0294,16.0395,19,16.1692,19,16.299 L19,23.601 C19,23.8705,19.1029,24.125,19.2941,24.3147 C19.4804,24.5044,19.7353,24.6092,20,24.6092 C20.2646,24.6092,20.5195,24.5044,20.7058,24.3147 C20.8921,24.125,20.9999,23.8705,20.9999,23.601 L20.9999,16.299 C20.9999,16.0295,20.897,15.7749,20.7058,15.5853 C20.5195,15.3956,20.2646,15.2908,20,15.2908 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M17,19.4135 C16.7353,19.4135,16.4804,19.5184,16.2941,19.708 C16.1078,19.8977,16,20.1522,16,20.4217 L16,24.5843 C16,24.8538,16.1029,25.1084,16.2941,25.298 C16.4804,25.4877,16.7353,25.5925,17,25.5925 C17.2646,25.5925,17.5195,25.4877,17.7058,25.298 C17.8921,25.1084,17.9999,24.8538,17.9999,24.5843 L17.9999,20.4217 C17.9999,20.1522,17.897,19.8977,17.7058,19.708 C17.5195,19.5184,17.2646,19.4135,17,19.4135 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M25.9999,13 C25.8676,13,25.7402,13.025,25.6176,13.0749 C25.4951,13.1248,25.3872,13.1996,25.2941,13.2945 C25.201,13.3893,25.1274,13.4991,25.0784,13.6239 C25.0294,13.7487,25,13.8784,25,14.0082 L25,25.9868 C25,26.2563,25.1029,26.5109,25.2941,26.7005 C25.4804,26.8902,25.7353,26.995,25.9999,26.995 C26.2646,26.995,26.5195,26.8902,26.7058,26.7005 C26.8921,26.5109,26.9999,26.2563,26.9999,25.9868 L26.9999,14.0082 C26.9999,13.7387,26.897,13.4841,26.7058,13.2945 C26.5195,13.1048,26.2646,13,25.9999,13 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M22.999,19.4135 C22.7343,19.4135,22.4794,19.5184,22.2931,19.708 C22.1069,19.8977,21.999,20.1522,21.999,20.4217 L21.999,24.5843 C21.999,24.8538,22.102,25.1084,22.2931,25.298 C22.4794,25.4877,22.7343,25.5925,22.999,25.5925 C23.2637,25.5925,23.5186,25.4877,23.7048,25.298 C23.8911,25.1084,23.9989,24.8538,23.9989,24.5843 L23.9989,20.4217 C23.9989,20.1522,23.896,19.8977,23.7048,19.708 C23.5186,19.5184,23.2637,19.4135,22.999,19.4135 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M20.0023,26.8958 C19.5224,26.8958,19.1118,26.7253,18.7704,26.3844 C18.429,26.0433,18.2583,25.6333,18.2583,25.1544 C18.2583,24.6741,18.4289,24.263,18.77,23.921 C19.1109,23.5791,19.5209,23.4081,19.9998,23.4081 C20.4813,23.4081,20.8919,23.5789,21.2316,23.9204 C21.5714,24.2621,21.7412,24.6727,21.7412,25.1523 C21.7412,25.632,21.5714,26.0425,21.2316,26.3837 C20.8919,26.7251,20.4821,26.8958,20.0023,26.8958 Z M20.0023,21.7414 C19.5224,21.7414,19.1118,21.5709,18.7704,21.2298 C18.429,20.8888,18.2583,20.4789,18.2583,20 C18.2583,19.5185,18.4289,19.1078,18.77,18.7681 C19.1109,18.4284,19.5209,18.2585,19.9998,18.2585 C20.4813,18.2585,20.8919,18.4284,21.2316,18.7681 C21.5714,19.1078,21.7412,19.5176,21.7412,19.9975 C21.7412,20.4773,21.5714,20.888,21.2316,21.2294 C20.8919,21.5708,20.4821,21.7414,20.0023,21.7414 Z M20.0023,16.5919 C19.5224,16.5919,19.1118,16.4208,18.7704,16.0785 C18.429,15.7363,18.2583,15.3249,18.2583,14.8442 C18.2583,14.3635,18.4289,13.9533,18.77,13.6137 C19.1109,13.274,19.5209,13.1042,19.9998,13.1042 C20.4813,13.1042,20.8919,13.274,21.2316,13.6137 C21.5714,13.9533,21.7412,14.3635,21.7412,14.8442 C21.7412,15.3249,21.5714,15.7363,21.2316,16.0785 C20.8919,16.4208,20.4821,16.5919,20.0023,16.5919 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_mic.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M19.9996,21.8958 C19.2524,21.8958,18.6174,21.6344,18.0948,21.1115 C17.5722,20.5886,17.3108,19.9536,17.3108,19.2065 L17.3108,14.2415 C17.3108,13.4944,17.5724,12.8594,18.0954,12.3365 C18.6185,11.8136,19.2536,11.5521,20.0008,11.5521 C20.7481,11.5521,21.383,11.8136,21.9056,12.3365 C22.4283,12.8594,22.6896,13.4944,22.6896,14.2415 L22.6896,19.2065 C22.6896,19.9536,22.4281,20.5886,21.905,21.1115 C21.3819,21.6344,20.7468,21.8958,19.9996,21.8958 Z M19.0921,27.804 L19.0921,25.2215 C17.5913,25.0204,16.352,24.3478,15.3744,23.2038 C14.3966,22.0596,13.9077,20.7272,13.9077,19.2065 L15.729,19.2065 C15.729,20.3892,16.1455,21.3968,16.9785,22.2292 C17.8116,23.0615,18.8192,23.4777,20.0013,23.4777 C21.1832,23.4777,22.1904,23.0613,23.0229,22.2286 C23.8553,21.3956,24.2715,20.3883,24.2715,19.2065 L26.0927,19.2065 C26.0927,20.728,25.6038,22.0606,24.626,23.2042 C23.6484,24.3479,22.4092,25.0204,20.9083,25.2215 L20.9083,27.804 L19.0921,27.804 Z M20.0002,20 C20.2251,20,20.4135,19.924,20.5656,19.7719 C20.7177,19.6198,20.7938,19.4313,20.7938,19.2065 L20.7938,14.2415 C20.7938,14.0166,20.7177,13.8281,20.5656,13.6761 C20.4135,13.524,20.2251,13.4479,20.0002,13.4479 C19.7754,13.4479,19.5869,13.524,19.4348,13.6761 C19.2827,13.8281,19.2067,14.0166,19.2067,14.2415 L19.2067,19.2065 C19.2067,19.4313,19.2827,19.6198,19.4348,19.7719 C19.5869,19.924,19.7754,20,20.0002,20 Z">
  </path>
</vector>
```

## res/drawable/ic_bar_recording.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="@0x0106000d"
    android:pathData="M12,12m-11,0a11,11 0 1,0 22,0a11,11 0 1,0 -22,0"
    android:strokeColor="#FFFFFFFF"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M12,12m-6,0a6,6 0 1,0 12,0a6,6 0 1,0 -12,0">
  </path>
</vector>
```

## res/drawable/ic_bar_wispr.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="28dp"
  android:width="28dp"
  android:viewportWidth="28.0"
  android:viewportHeight="28.0">
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M5.50453,3 C5.10627,3 4.72276,3.15721 4.44251,3.44168 C4.15488,3.72616 4,4.11543 4,4.5122 L4,22.4789 C4,22.681 4.03688,22.8757 4.11063,23.0628 C4.18438,23.25 4.29501,23.4147 4.43513,23.5569 C4.57526,23.6991 4.73751,23.8114 4.92189,23.8863 C5.10627,23.9611 5.29803,23.9986 5.49715,23.9986 C5.89541,23.9986 6.27892,23.8414 6.55918,23.5569 C6.83943,23.2724 7.00168,22.8906 7.00168,22.4864 L7.00168,4.5122 C7.00168,4.10795 6.84681,3.72616 6.55918,3.44168 C6.27892,3.15721 5.89541,3 5.49715,3 L5.50453,3Z">
  </path>
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M14.5014,6.43457 C14.303,6.43457 14.1119,6.47194 13.9282,6.54668 C13.7445,6.62142 13.5828,6.73352 13.4431,6.87553 C13.3035,7.01753 13.1933,7.18196 13.1198,7.3688 C13.0463,7.55565 13.0022,7.74997 13.0022,7.94429 L13.0022,18.8785 C13.0022,19.2821 13.1565,19.6633 13.4431,19.9473 C13.7224,20.2313 14.1046,20.3882 14.5014,20.3882 C14.8983,20.3882 15.2804,20.2313 15.5597,19.9473 C15.839,19.6633 16.0007,19.2821 16.0007,18.8785 L16.0007,7.94429 C16.0007,7.5407 15.8463,7.15953 15.5597,6.87553 C15.2804,6.59152 14.8983,6.43457 14.5014,6.43457Z">
  </path>
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M10.0018,12.644 C9.60494,12.644 9.22278,12.8017 8.94351,13.0869 C8.66425,13.3721 8.50256,13.7549 8.50256,14.1602 L8.50256,20.4201 C8.50256,20.8254 8.6569,21.2082 8.94351,21.4934 C9.22278,21.7786 9.60494,21.9362 10.0018,21.9362 C10.3987,21.9362 10.7808,21.7786 11.0601,21.4934 C11.3393,21.2082 11.501,20.8254 11.501,20.4201 L11.501,14.1602 C11.501,13.7549 11.3467,13.3721 11.0601,13.0869 C10.7808,12.8017 10.3987,12.644 10.0018,12.644Z">
  </path>
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M23.5007,3.00879 C23.3023,3.00879 23.1112,3.04622 22.9275,3.12108 C22.7437,3.19594 22.5821,3.30824 22.4424,3.45047 C22.3028,3.59271 22.1925,3.7574 22.1191,3.94456 C22.0456,4.13171 22.0015,4.32635 22.0015,4.52099 L22.0015,22.4877 C22.0015,22.8919 22.1558,23.2737 22.4424,23.5582 C22.7217,23.8427 23.1038,23.9999 23.5007,23.9999 C23.8976,23.9999 24.2797,23.8427 24.559,23.5582 C24.8382,23.2737 24.9999,22.8919 24.9999,22.4877 L24.9999,4.52099 C24.9999,4.11674 24.8456,3.73494 24.559,3.45047 C24.2797,3.166 23.8976,3.00879 23.5007,3.00879Z">
  </path>
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M19.0011,12.644 C18.6042,12.644 18.222,12.8017 17.9428,13.0869 C17.6635,13.3721 17.5018,13.7549 17.5018,14.1602 L17.5018,20.4201 C17.5018,20.8254 17.6562,21.2082 17.9428,21.4934 C18.222,21.7786 18.6042,21.9362 19.0011,21.9362 C19.3979,21.9362 19.7801,21.7786 20.0593,21.4934 C20.3386,21.2082 20.5003,20.8254 20.5003,20.4201 L20.5003,14.1602 C20.5003,13.7549 20.346,13.3721 20.0593,13.0869 C19.7801,12.8017 19.3979,12.644 19.0011,12.644Z">
  </path>
</vector>
```

## res/drawable/ic_bug.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path android:pathData="M0,0 L24,0 L24,24 L0,24 L0,0 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,8 L17.19,8 C16.74,7.22,16.12,6.55,15.37,6.04 L17,4.41 L15.59,3 L13.42,5.17 C12.96,5.06,12.49,5,12,5 S11.04,5.06,10.59,5.17 L8.41,3 L7,4.41 L8.62,6.04 C7.88,6.55,7.26,7.22,6.81,8 L4,8 L4,10 L6.09,10 C6.04,10.33,6,10.66,6,11 L6,12 L4,12 L4,14 L6,14 L6,15 C6,15.34,6.04,15.67,6.09,16 L4,16 L4,18 L6.81,18 C7.85,19.79,9.78,21,12,21 S16.15,19.79,17.19,18 L20,18 L20,16 L17.91,16 C17.96,15.67,18,15.34,18,15 L18,14 L20,14 L20,12 L18,12 L18,11 C18,10.66,17.96,10.33,17.91,10 L20,10 L20,8 Z M16,12 L16,15 C16,15.22,15.97,15.47,15.93,15.7 L15.83,16.35 L15.46,17 C14.74,18.24,13.42,19,12,19 S9.26,18.23,8.54,17 L8.17,16.36 L8.07,15.71 C8.03,15.48,8,15.23,8,15 L8,11 C8,10.77,8.03,10.52,8.07,10.3 L8.17,9.65 L8.54,9 C8.84,8.48,9.26,8.03,9.75,7.69 L10.32,7.3 L11.06,7.12 C11.37,7.04,11.69,7,12,7 C12.32,7,12.63,7.04,12.95,7.12 L13.63,7.28 L14.24,7.7 C14.74,8.04,15.15,8.48,15.45,9.01 L15.83,9.66 L15.93,10.31 C15.97,10.53,16,10.78,16,11 L16,12 Z M10,14 L14,14 L14,16 L10,16 Z M10,10 L14,10 L14,12 L10,12 Z">
  </path>
</vector>
```

## res/drawable/ic_check.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="28dp"
  android:width="28dp"
  android:viewportWidth="28.0"
  android:viewportHeight="28.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M11.1416,17.4376 L20.9037,7.67556 C21.1695,7.40976 21.4812,7.27686 21.8388,7.27686 C22.1964,7.27686 22.5082,7.40976 22.7742,7.67556 C23.04,7.94156 23.1729,8.25705 23.1729,8.62202 C23.1729,8.98699 23.04,9.30248 22.7742,9.56848 L12.077,20.2878 C11.811,20.5536 11.4992,20.6865 11.1416,20.6865 C10.7841,20.6865 10.4723,20.5536 10.2063,20.2878 L5.2036,15.2851 C4.93779,15.0191 4.80858,14.7037 4.81597,14.3387 C4.82336,13.9737 4.95996,13.6582 5.22577,13.3922 C5.49177,13.1264 5.80725,12.9935 6.17222,12.9935 C6.5372,12.9935 6.85268,13.1264 7.11868,13.3922 L11.1416,17.4376Z">
  </path>
</vector>
```

## res/drawable/ic_chevron_right.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:autoMirrored="true"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="@0x0106000c"
    android:pathData="M9.29,6.71a1,1 0,0 0,0 1.42L13.17,12l-3.88,3.88a1,1 0,1 0,1.42 1.42l4.59,-4.59a1,1 0,0 0,0 -1.42L10.71,6.71a1,1 0,0 0,-1.42 0z">
  </path>
</vector>
```

## res/drawable/ic_clear.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="17dp"
  android:width="17dp"
  android:viewportWidth="17.0"
  android:viewportHeight="17.0">
  <path
    android:pathData="M4.25,4.25 L12.75,12.75 M12.75,4.25 L4.25,12.75"
    android:strokeColor="#FFDFDDE0"
    android:strokeWidth="1.5"
    android:strokeLineCap="1"
    android:strokeLineJoin="1">
  </path>
</vector>
```

## res/drawable/ic_clipboard.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M4,2 L14,2 C15.1,2 16,2.9 16,4 L16,14 C16,15.1 15.1,16 14,16 L4,16 C2.9,16 2,15.1 2,14 L2,4 C2,2.9 2.9,2 4,2 Z M4,4 L4,14 L14,14 L14,4 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,8 L20,20 C20,21.1 19.1,22 18,22 L8,22 C6.9,22 6,21.1 6,20 L6,18 L8,18 L8,20 L18,20 L18,8 L16,8 L16,6 L18,6 C19.1,6 20,6.9 20,8 Z">
  </path>
</vector>
```

## res/drawable/ic_close.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="28dp"
  android:width="28dp"
  android:viewportWidth="28.0"
  android:viewportHeight="28.0">
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M14,15.8567 L8.39499,21.4619 C8.14844,21.7083 7.83898,21.8314 7.46662,21.8314 C7.09426,21.8314 6.7848,21.7083 6.53824,21.4619 C6.29188,21.2153 6.1687,20.9059 6.1687,20.5335 C6.1687,20.1612 6.29188,19.8517 6.53824,19.6052 L12.1435,14.0002 L6.53824,8.39524 C6.29188,8.14868 6.1687,7.83922 6.1687,7.46686 C6.1687,7.0945 6.29188,6.78504 6.53824,6.53849 C6.7848,6.29213 7.09426,6.16895 7.46662,6.16895 C7.83898,6.16895 8.14844,6.29213 8.39499,6.53849 L14,12.1437 L19.6049,6.53849 C19.8515,6.29213 20.1609,6.16895 20.5333,6.16895 C20.9056,6.16895 21.2151,6.29213 21.4617,6.53849 C21.708,6.78504 21.8312,7.0945 21.8312,7.46686 C21.8312,7.83922 21.708,8.14868 21.4617,8.39524 L15.8564,14.0002 L21.4617,19.6052 C21.708,19.8517 21.8312,20.1612 21.8312,20.5335 C21.8312,20.9059 21.708,21.2153 21.4617,21.4619 C21.2151,21.7083 20.9056,21.8314 20.5333,21.8314 C20.1609,21.8314 19.8515,21.7083 19.6049,21.4619 L14,15.8567Z">
  </path>
</vector>
```

## res/drawable/ic_copy.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M16,1H4C2.9,1 2,1.9 2,3V17H4V3H16V1ZM19,5H8C6.9,5 6,5.9 6,7V21C6,22.1 6.9,23 8,23H19C20.1,23 21,22.1 21,21V7C21,5.9 20.1,5 19,5ZM19,21H8V7H19V21Z">
  </path>
</vector>
```

## res/drawable/ic_delete.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="20.0"
  android:viewportHeight="20.0">
  <path
    android:fillColor="#FFEF5DA8"
    android:pathData="M6.5 17C6.0875 17 5.73437 16.8531 5.44062 16.5594C5.14687 16.2656 5 15.9125 5 15.5V5.5H4V4H8V3H12V4H16V5.5H15V15.491C15 15.9137 14.8531 16.2708 14.5594 16.5625C14.2656 16.8542 13.9125 17 13.5 17H6.5ZM13.5 5.5H6.5V15.5H13.5V5.5ZM8 14H9.5V7H8V14ZM10.5 14H12V7H10.5V14Z">
  </path>
</vector>
```

## res/drawable/ic_down.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M23.775 26.475L20.15 22.85C20.1 22.8 20.0625 22.7458 20.0375 22.6875C20.0125 22.6292 20 22.5667 20 22.5C20 22.3667 20.0458 22.25 20.1375 22.15C20.2292 22.05 20.35 22 20.5 22H28.1C28.25 22 28.3708 22.05 28.4625 22.15C28.5542 22.25 28.6 22.3667 28.6 22.5C28.6 22.5333 28.55 22.65 28.45 22.85L24.825 26.475C24.7417 26.5583 24.6583 26.6167 24.575 26.65C24.4917 26.6833 24.4 26.7 24.3 26.7C24.2 26.7 24.1083 26.6833 24.025 26.65C23.9417 26.6167 23.8583 26.5583 23.775 26.475Z">
  </path>
</vector>
```

## res/drawable/ic_exit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M5,21 C4.45,21,3.97917,20.8042,3.5875,20.4125 C3.19583,20.0208,3,19.55,3,19 L3,5 C3,4.45,3.19583,3.97917,3.5875,3.5875 C3.97917,3.19583,4.45,3,5,3 L12,3 L12,5 L5,5 L5,19 L12,19 L12,21 L5,21 Z M16,17 L14.625,15.55 L17.175,13 L9,13 L9,11 L17.175,11 L14.625,8.45 L16,7 L21,12 L16,17 Z">
  </path>
</vector>
```

## res/drawable/ic_external_link.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M19,19H5V5h7V3H5c-1.11,0 -2,0.9 -2,2v14c0,1.1 0.89,2 2,2h14c1.1,0 2,-0.9 2,-2v-7h-2v7zM14,3v2h3.59l-9.83,9.83 1.41,1.41L19,6.41V10h2V3h-7z">
  </path>
</vector>
```

## res/drawable/ic_feedback.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path android:pathData="M0,0 L24,0 L24,24 L0,24 L0,0 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M20,2 L4,2 C2.9,2,2.01,2.9,2.01,4 L2,22 L6,18 L20,18 C21.1,18,22,17.1,22,16 L22,4 C22,2.9,21.1,2,20,2 Z M20,16 L5.17,16 L4.58,16.59 L4,17.17 L4,4 L20,4 L20,16 Z M11,12 L13,12 L13,14 L11,14 Z M11,6 L13,6 L13,10 L11,10 Z">
  </path>
</vector>
```

## res/drawable/ic_font.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M7,20 L7,7 L2,7 L2,4 L15,4 L15,7 L10,7 L10,20 L7,20 Z M16,20 L16,12 L13,12 L13,9 L22,9 L22,12 L19,12 L19,20 L16,20 Z">
  </path>
</vector>
```

## res/drawable/ic_hide_flow_bubble.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FFEBE9EC"
    android:pathData="M10.6667,0 L29.3333,0 Q40,0,40,10.6667 L40,29.3333 Q40,40,29.3333,40 L10.6667,40 Q0,40,0,29.3333 L0,10.6667 Q0,0,10.6667,0 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M24.102,21.3 L22.652,19.85 C22.802,19.0667,22.577,18.3334,21.977,17.65 C21.377,16.9667,20.602,16.7,19.652,16.85 L18.202,15.4 C18.4853,15.2667,18.7728,15.1667,19.0645,15.1 C19.3561,15.0334,19.6686,15,20.002,15 C21.252,15,22.3145,15.4375,23.1895,16.3125 C24.0645,17.1875,24.502,18.25,24.502,19.5 C24.502,19.8334,24.4686,20.1459,24.402,20.4375 C24.3353,20.7292,24.2353,21.0167,24.102,21.3 Z M27.302,24.4501 L25.852,23.05 C26.4853,22.5667,27.0478,22.0375,27.5395,21.4626 C28.0311,20.8875,28.452,20.2334,28.802,19.5 C27.9686,17.8167,26.7728,16.4792,25.2145,15.4875 C23.6561,14.4959,21.9186,14,20.002,14 C19.5186,14,19.0436,14.0334,18.577,14.1 C18.1103,14.1667,17.652,14.2667,17.202,14.4 L15.652,12.85 C16.3353,12.5667,17.0353,12.3542,17.752,12.2125 C18.4686,12.0709,19.2186,12,20.002,12 C22.5186,12,24.7603,12.6959,26.727,14.0875 C28.6936,15.4792,30.1186,17.2834,31.002,19.5 C30.6186,20.4834,30.1145,21.3959,29.4895,22.2375 C28.8645,23.0792,28.1353,23.8167,27.302,24.4501 Z M27.802,30.6 L23.602,26.4501 C23.0186,26.6334,22.4311,26.7709,21.8395,26.8626 C21.2478,26.9542,20.6353,27,20.002,27 C17.4853,27,15.2436,26.3042,13.277,24.9125 C11.3103,23.5209,9.88529,21.7167,9.00195,19.5 C9.35195,18.6167,9.79362,17.7959,10.327,17.0375 C10.8603,16.2792,11.4686,15.6,12.152,15 L9.40195,12.2 L10.802,10.8 L29.202,29.2001 L27.802,30.6 Z M13.552,16.4 C13.0686,16.8334,12.627,17.3084,12.227,17.825 C11.827,18.3417,11.4853,18.9,11.202,19.5 C12.0353,21.1834,13.2311,22.5209,14.7895,23.5126 C16.3478,24.5042,18.0853,25.0001,20.002,25.0001 C20.3353,25.0001,20.6603,24.9792,20.977,24.9376 C21.2936,24.8959,21.6186,24.85,21.952,24.8 L21.052,23.85 C20.8686,23.9001,20.6936,23.9375,20.527,23.9626 C20.3603,23.9875,20.1853,24,20.002,24 C18.752,24,17.6895,23.5625,16.8145,22.6875 C15.9395,21.8125,15.502,20.75,15.502,19.5 C15.502,19.3167,15.5145,19.1417,15.5395,18.975 C15.5645,18.8084,15.602,18.6334,15.652,18.45 L13.552,16.4 Z">
  </path>
</vector>
```

## res/drawable/ic_high_priority.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="22dp"
  android:width="21dp"
  android:viewportWidth="21.0"
  android:viewportHeight="22.0">
  <path
    android:fillColor="#FFEA580C"
    android:pathData="M0 6C0 2.68629 2.68629 0 6 0H15C18.3137 0 21 2.68629 21 6V16C21 19.3137 18.3137 22 15 22H6C2.68629 22 0 19.3137 0 16V6Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M9.6852 12.73L9.5802 5.5H11.4252L11.3202 12.73H9.6852ZM10.4952 16.225C10.2052 16.225 9.9552 16.12 9.7452 15.91C9.5452 15.7 9.4452 15.45 9.4452 15.16C9.4452 14.87 9.5452 14.625 9.7452 14.425C9.9552 14.215 10.2052 14.11 10.4952 14.11C10.7852 14.11 11.0352 14.215 11.2452 14.425C11.4552 14.625 11.5602 14.87 11.5602 15.16C11.5602 15.45 11.4552 15.7 11.2452 15.91C11.0352 16.12 10.7852 16.225 10.4952 16.225Z">
  </path>
</vector>
```

## res/drawable/ic_how_to_use_flow.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FFEBE9EC"
    android:pathData="M10.6667,0 L29.3333,0 Q40,0,40,10.6667 L40,29.3333 Q40,40,29.3333,40 L10.6667,40 Q0,40,0,29.3333 L0,10.6667 Q0,0,10.6667,0 Z">
  </path>
  <path
    android:pathData="M13.1356,9 L26.8683,9 Q31.0019,9,31.0019,13.1337 L31.0019,26.8663 Q31.0019,31,26.8683,31 L13.1356,31 Q9.00195,31,9.00195,26.8663 L9.00195,13.1337 Q9.00195,9,13.1356,9 Z"
    android:strokeColor="#FF49454F"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M14.1784,13.3384 C13.9221,13.3384,13.6752,13.4381,13.4948,13.6185 C13.3097,13.7989,13.21,14.0458,13.21,14.2974 L13.21,25.6913 C13.21,25.8195,13.2337,25.9429,13.2812,26.0616 C13.3286,26.1803,13.3999,26.2847,13.4901,26.3749 C13.5803,26.4651,13.6847,26.5363,13.8034,26.5838 C13.9221,26.6313,14.0455,26.655,14.1737,26.655 C14.4301,26.655,14.6769,26.5553,14.8573,26.3749 C15.0377,26.1945,15.1422,25.9524,15.1422,25.696 L15.1422,14.2974 C15.1422,14.041,15.0425,13.7989,14.8573,13.6185 C14.6769,13.4381,14.4301,13.3384,14.1737,13.3384 L14.1784,13.3384 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M19.989,15.5176 C19.8608,15.5176,19.7374,15.5413,19.6187,15.5888 C19.5,15.6363,19.3956,15.7075,19.3054,15.7977 C19.2152,15.8879,19.1439,15.9923,19.0965,16.111 C19.049,16.2297,19.0205,16.3531,19.0205,16.4766 L19.0205,23.4221 C19.0205,23.6785,19.1202,23.9206,19.3054,24.101 C19.4858,24.2814,19.7326,24.3811,19.989,24.3811 C20.2454,24.3811,20.4922,24.2814,20.6726,24.101 C20.853,23.9206,20.9575,23.6785,20.9575,23.4221 L20.9575,16.4766 C20.9575,16.2202,20.8578,15.9781,20.6726,15.7977 C20.4922,15.6173,20.2454,15.5176,19.989,15.5176 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M17.0827,19.439 C16.8264,19.439,16.5795,19.5387,16.3991,19.7191 C16.2187,19.8995,16.1143,20.1416,16.1143,20.398 L16.1143,24.3573 C16.1143,24.6137,16.214,24.8558,16.3991,25.0362 C16.5795,25.2166,16.8264,25.3163,17.0827,25.3163 C17.3391,25.3163,17.586,25.2166,17.7664,25.0362 C17.9468,24.8558,18.0512,24.6137,18.0512,24.3573 L18.0512,20.398 C18.0512,20.1416,17.9515,19.8995,17.7664,19.7191 C17.586,19.5387,17.3391,19.439,17.0827,19.439 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M25.8005,13.3384 C25.6723,13.3384,25.5489,13.3621,25.4302,13.4096 C25.3115,13.4571,25.2071,13.5283,25.1169,13.6185 C25.0267,13.7087,24.9555,13.8131,24.908,13.9318 C24.8605,14.0505,24.832,14.1739,24.832,14.2974 L24.832,25.6913 C24.832,25.9477,24.9317,26.1898,25.1169,26.3702 C25.2973,26.5506,25.5442,26.6503,25.8005,26.6503 C26.0569,26.6503,26.3037,26.5506,26.4842,26.3702 C26.6646,26.1898,26.769,25.9477,26.769,25.6913 L26.769,14.2974 C26.769,14.041,26.6693,13.7989,26.4842,13.6185 C26.3037,13.4381,26.0569,13.3384,25.8005,13.3384 Z">
  </path>
  <path
    android:fillColor="#FF49454F"
    android:pathData="M22.8943,19.439 C22.6379,19.439,22.391,19.5387,22.2106,19.7191 C22.0302,19.8995,21.9258,20.1416,21.9258,20.398 L21.9258,24.3573 C21.9258,24.6137,22.0255,24.8558,22.2106,25.0362 C22.391,25.2166,22.6379,25.3163,22.8943,25.3163 C23.1506,25.3163,23.3975,25.2166,23.5779,25.0362 C23.7583,24.8558,23.8627,24.6137,23.8627,24.3573 L23.8627,20.398 C23.8627,20.1416,23.7631,19.8995,23.5779,19.7191 C23.3975,19.5387,23.1506,19.439,22.8943,19.439 Z">
  </path>
</vector>
```

## res/drawable/ic_item_selected.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="13dp"
  android:width="18dp"
  android:viewportWidth="18.0"
  android:viewportHeight="13.0">
  <path
    android:pathData="M17,1 L6,12 L1,7"
    android:strokeColor="#FF312D37"
    android:strokeWidth="2.0"
    android:strokeLineCap="1"
    android:strokeLineJoin="1">
  </path>
</vector>
```

## res/drawable/ic_kebab_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  xmlns:aapt="http://schemas.android.com/aapt"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="20.0"
  android:viewportHeight="20.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M11.6667 15C11.6667 15.4583 11.5035 15.8507 11.1771 16.177C10.8507 16.5034 10.4584 16.6666 10 16.6666C9.54171 16.6666 9.14935 16.5034 8.82296 16.177C8.49657 15.8507 8.33337 15.4583 8.33337 15C8.33337 14.5416 8.49657 14.1493 8.82296 13.8229C9.14935 13.4965 9.54171 13.3333 10 13.3333C10.4584 13.3333 10.8507 13.4965 11.1771 13.8229C11.5035 14.1493 11.6667 14.5416 11.6667 15ZM11.6667 9.99996C11.6667 10.4583 11.5035 10.8507 11.1771 11.177C10.8507 11.5034 10.4584 11.6666 10 11.6666C9.54171 11.6666 9.14935 11.5034 8.82296 11.177C8.49657 10.8507 8.33337 10.4583 8.33337 9.99996C8.33337 9.54163 8.49657 9.14927 8.82296 8.82288C9.14935 8.49649 9.54171 8.33329 10 8.33329C10.4584 8.33329 10.8507 8.49649 11.1771 8.82288C11.5035 9.14927 11.6667 9.54163 11.6667 9.99996ZM11.6667 4.99996C11.6667 5.45829 11.5035 5.85066 11.1771 6.17704C10.8507 6.50343 10.4584 6.66663 10 6.66663C9.54171 6.66663 9.14935 6.50343 8.82296 6.17704C8.49657 5.85066 8.33337 5.45829 8.33337 4.99996C8.33337 4.54163 8.49657 4.14927 8.82296 3.82288C9.14935 3.49649 9.54171 3.33329 10 3.33329C10.4584 3.33329 10.8507 3.49649 11.1771 3.82288C11.5035 4.14927 11.6667 4.54163 11.6667 4.99996Z">
  </path>
</vector>
```

## res/drawable/ic_launcher_background.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M0,0h40v40h-40z">
  </path>
</vector>
```

## res/drawable/ic_launcher_foreground.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="108dp"
  android:width="108dp"
  android:viewportWidth="108.0"
  android:viewportHeight="108.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M38.1705,35 C37.4616,35,36.7788,35.2807,36.2799,35.7887 C35.7679,36.2967,35.4922,36.9919,35.4922,37.7004 L35.4922,69.7848 C35.4922,70.1458,35.5578,70.4933,35.6891,70.8275 C35.8204,71.1618,36.0174,71.4559,36.2668,71.7099 C36.5163,71.9639,36.8051,72.1644,37.1333,72.2981 C37.4616,72.4318,37.8029,72.4986,38.1574,72.4986 C38.8664,72.4986,39.5491,72.2179,40.048,71.7099 C40.5469,71.2019,40.8357,70.5201,40.8357,69.7982 L40.8357,37.7004 C40.8357,36.9785,40.56,36.2967,40.048,35.7887 C39.5491,35.2807,38.8664,35,38.1574,35 L38.1705,35 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M54.2408,41.1357 C53.8864,41.1357,53.545,41.2026,53.2168,41.3363 C52.8885,41.47,52.5997,41.6705,52.3502,41.9245 C52.1008,42.1785,51.9039,42.4726,51.7726,42.8068 C51.6413,43.141,51.5625,43.4886,51.5625,43.8362 L51.5625,63.3943 C51.5625,64.1162,51.8382,64.798,52.3502,65.306 C52.8492,65.814,53.5319,66.0947,54.2408,66.0947 C54.9498,66.0947,55.6325,65.814,56.1314,65.306 C56.6303,64.798,56.9192,64.1162,56.9192,63.3943 L56.9192,43.8362 C56.9192,43.1143,56.6435,42.4325,56.1314,41.9245 C55.6325,41.4165,54.9498,41.1357,54.2408,41.1357 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M46.2018,52.1787 C45.4928,52.1787,44.8101,52.4595,44.3112,52.9675 C43.8123,53.4755,43.5234,54.1573,43.5234,54.8791 L43.5234,66.0285 C43.5234,66.7504,43.7991,67.4322,44.3112,67.9402 C44.8101,68.4482,45.4928,68.7289,46.2018,68.7289 C46.9107,68.7289,47.5935,68.4482,48.0924,67.9402 C48.5913,67.4322,48.8801,66.7504,48.8801,66.0285 L48.8801,54.8791 C48.8801,54.1573,48.6044,53.4755,48.0924,52.9675 C47.5935,52.4595,46.9107,52.1787,46.2018,52.1787 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M70.319,35 C69.9645,35,69.6231,35.0668,69.2949,35.2005 C68.9667,35.3342,68.6778,35.5347,68.4284,35.7887 C68.1789,36.0427,67.982,36.3369,67.8507,36.6711 C67.7194,37.0053,67.6406,37.3529,67.6406,37.7004 L67.6406,69.7848 C67.6406,70.5067,67.9163,71.1885,68.4284,71.6965 C68.9273,72.2045,69.61,72.4852,70.319,72.4852 C71.0279,72.4852,71.7106,72.2045,72.2095,71.6965 C72.7085,71.1885,72.9973,70.5067,72.9973,69.7848 L72.9973,37.7004 C72.9973,36.9785,72.7216,36.2967,72.2095,35.7887 C71.7106,35.2807,71.0279,35,70.319,35 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M62.2799,52.1787 C61.5709,52.1787,60.8882,52.4595,60.3893,52.9675 C59.8904,53.4755,59.6016,54.1573,59.6016,54.8791 L59.6016,66.0285 C59.6016,66.7504,59.8773,67.4322,60.3893,67.9402 C60.8882,68.4482,61.5709,68.7289,62.2799,68.7289 C62.9889,68.7289,63.6716,68.4482,64.1705,67.9402 C64.6694,67.4322,64.9582,66.7504,64.9582,66.0285 L64.9582,54.8791 C64.9582,54.1573,64.6825,53.4755,64.1705,52.9675 C63.6716,52.4595,62.9889,52.1787,62.2799,52.1787 Z">
  </path>
</vector>
```

## res/drawable/ic_loader.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <group>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M15.9565,15.9541 C16.3648,15.5578,17.0364,15.5541,17.438,15.9551 L20.6704,19.1777 L20.6704,19.1787 C21.0704,19.5787,21.0801,20.2502,20.6724,20.6699 L20.6685,20.6738 C20.2487,21.0816,19.5773,21.0719,19.1772,20.6719 L19.1763,20.6719 L15.9536,17.4395 C15.5537,17.039,15.5544,16.3563,15.9546,15.9561 L15.9565,15.9541 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M18.4102,22.5186 C18.9751,22.5186,19.4697,22.9848,19.4697,23.5684 C19.4697,24.1632,18.9736,24.6182,18.4102,24.6182 L13.8496,24.6182 C13.2802,24.6182,12.7998,24.1378,12.7998,23.5684 C12.7998,22.9877,13.2817,22.5186,13.8496,22.5186 L18.4102,22.5186 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M19.1772,26.4629 C19.5772,26.0633,20.2488,26.0536,20.6685,26.4609 L20.6724,26.4658 C21.0801,26.8856,21.0704,27.557,20.6704,27.957 L17.438,31.1797 C17.0332,31.5941,16.3615,31.5747,15.9565,31.1816 L15.9517,31.1777 L15.9517,31.1768 C15.5559,30.7683,15.5533,30.0966,15.9546,29.6953 L19.1763,26.4639 L19.1772,26.4629 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M23.5664,27.6709 C24.1472,27.6709,24.6162,28.1528,24.6162,28.7207 L24.6162,33.2812 C24.6162,33.8507,24.1359,34.331,23.5664,34.3311 C22.9858,34.3311,22.5166,33.8492,22.5166,33.2812 L22.5166,28.7207 C22.5167,28.1513,22.9969,27.6709,23.5664,27.6709 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M26.4644,26.4609 C26.884,26.0537,27.5556,26.0632,27.9556,26.4629 L27.9556,26.4639 L31.1782,29.6953 C31.5771,30.0942,31.5898,30.7681,31.1782,31.1797 C30.7805,31.5774,30.0953,31.5933,29.6919,31.1777 L29.6919,31.1768 L26.4624,27.957 L26.4614,27.957 C26.0618,27.5571,26.0522,26.8855,26.4595,26.4658 L26.4644,26.4609 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M33.2832,22.5186 C33.8512,22.5186,34.333,22.9877,34.333,23.5684 C34.333,24.1378,33.8526,24.6182,33.2832,24.6182 L28.7324,24.6182 C28.1607,24.6182,27.6631,24.1646,27.6631,23.5684 C27.6631,22.9834,28.1592,22.5186,28.7324,22.5186 L33.2832,22.5186 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M29.6948,15.9551 C30.0712,15.5794,30.6846,15.5587,31.0962,15.8838 L31.1763,15.9541 L31.1782,15.9561 C31.5751,16.3531,31.5905,17.0348,31.1772,17.4385 L31.1782,17.4395 L27.9556,20.6719 C27.5555,21.0719,26.8841,21.0816,26.4644,20.6738 L26.4595,20.6699 C26.0522,20.2503,26.0618,19.5787,26.4614,19.1787 L26.4624,19.1777 L29.6948,15.9551 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
    <path
      android:fillColor="#FFFFFFFF"
      android:pathData="M23.5664,12.7998 C24.1359,12.7998,24.6162,13.2802,24.6162,13.8496 L24.6162,18.4102 C24.6162,18.9781,24.1472,19.46,23.5664,19.46 C22.9969,19.46,22.5166,18.9796,22.5166,18.4102 L22.5166,13.8496 C22.5166,13.2817,22.9858,12.7998,23.5664,12.7998 Z"
      android:strokeColor="#FFFFFFFF"
      android:strokeWidth="0.4">
    </path>
  </group>
</vector>
```

## res/drawable/ic_lock_privacy.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="20.0"
  android:viewportHeight="20.0">
  <path
    android:fillColor="#FF191521"
    android:pathData="M5.00065,18.333 C4.54232,18.333,4.14996,18.1698,3.82357,17.8434 C3.49718,17.517,3.33398,17.1247,3.33398,16.6663 L3.33398,8.33301 C3.33398,7.87467,3.49718,7.48231,3.82357,7.15592 C4.14996,6.82954,4.54232,6.66634,5.00065,6.66634 L5.83398,6.66634 L5.83398,4.99967 C5.83398,3.8469,6.24023,2.86426,7.05273,2.05176 C7.86523,1.23926,8.84787,0.833008,10.0007,0.833008 C11.1534,0.833008,12.1361,1.23926,12.9486,2.05176 C13.7611,2.86426,14.1673,3.8469,14.1673,4.99967 L14.1673,6.66634 L15.0007,6.66634 C15.459,6.66634,15.8513,6.82954,16.1777,7.15592 C16.5041,7.48231,16.6673,7.87467,16.6673,8.33301 L16.6673,16.6663 C16.6673,17.1247,16.5041,17.517,16.1777,17.8434 C15.8513,18.1698,15.459,18.333,15.0007,18.333 L5.00065,18.333 Z M10.0007,14.1663 C10.459,14.1663,10.8513,14.0031,11.1777,13.6768 C11.5041,13.3504,11.6673,12.958,11.6673,12.4997 C11.6673,12.0413,11.5041,11.649,11.1777,11.3226 C10.8513,10.9962,10.459,10.833,10.0007,10.833 C9.54232,10.833,9.14996,10.9962,8.82357,11.3226 C8.49718,11.649,8.33398,12.0413,8.33398,12.4997 C8.33398,12.958,8.49718,13.3504,8.82357,13.6768 C9.14996,14.0031,9.54232,14.1663,10.0007,14.1663 Z M7.50065,6.66634 L12.5007,6.66634 L12.5007,4.99967 C12.5007,4.30523,12.2576,3.71495,11.7715,3.22884 C11.2854,2.74273,10.6951,2.49967,10.0007,2.49967 C9.30621,2.49967,8.71593,2.74273,8.22982,3.22884 C7.74371,3.71495,7.50065,4.30523,7.50065,4.99967 L7.50065,6.66634 Z">
  </path>
</vector>
```

## res/drawable/ic_log_out.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FFEBE9EC"
    android:pathData="M10.6667,0 L29.3333,0 Q40,0,40,10.6667 L40,29.3333 Q40,40,29.3333,40 L10.6667,40 Q0,40,0,29.3333 L0,10.6667 Q0,0,10.6667,0 Z">
  </path>
  <group>
    <path
      android:fillColor="#FF49454F"
      android:pathData="M13.002,29 C12.452,29,11.9811,28.8042,11.5895,28.4125 C11.1978,28.0208,11.002,27.55,11.002,27 L11.002,13 C11.002,12.45,11.1978,11.9792,11.5895,11.5875 C11.9811,11.1958,12.452,11,13.002,11 L20.002,11 L20.002,13 L13.002,13 L13.002,27 L20.002,27 L20.002,29 L13.002,29 Z M24.002,25 L22.627,23.55 L25.177,21 L17.002,21 L17.002,19 L25.177,19 L22.627,16.45 L24.002,15 L29.002,20 L24.002,25 Z">
    </path>
  </group>
</vector>
```

## res/drawable/ic_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M30.9092,18.6514 C30.9092,18.4329,30.8693,18.2224,30.7894,18.02 C30.7095,17.8176,30.5898,17.6395,30.438,17.4857 C30.2863,17.3319,30.1106,17.2105,29.911,17.1295 C29.7113,17.0486,29.5037,17,29.2961,17 L17.6129,17 C17.1817,17,16.7744,17.17,16.471,17.4857 C16.1675,17.7933,15.9998,18.2143,15.9998,18.6514 C15.9998,19.0886,16.1675,19.5096,16.471,19.8172 C16.7744,20.1248,17.1817,20.3029,17.6129,20.3029 L29.2961,20.3029 C29.7273,20.3029,30.1346,20.1329,30.438,19.8172 C30.7415,19.5096,30.9092,19.0886,30.9092,18.6514 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M30.9092,23.9561 C30.9092,23.7376,30.8693,23.5271,30.7894,23.3247 C30.7095,23.1223,30.5898,22.9442,30.438,22.7904 C30.2863,22.6366,30.1106,22.5152,29.911,22.4342 C29.7113,22.3533,29.5037,22.3047,29.2961,22.3047 L17.6129,22.3047 C17.1817,22.3047,16.7744,22.4747,16.471,22.7904 C16.1675,23.098,15.9998,23.519,15.9998,23.9561 C15.9998,24.3933,16.1675,24.8142,16.471,25.1219 C16.7744,25.4295,17.1817,25.6076,17.6129,25.6076 L29.2961,25.6076 C29.7273,25.6076,30.1346,25.4376,30.438,25.1219 C30.7415,24.8142,30.9092,24.3933,30.9092,23.9561 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M30.9092,29.2569 C30.9092,29.0383,30.8693,28.8279,30.7894,28.6255 C30.7095,28.4231,30.5898,28.245,30.438,28.0912 C30.2863,27.9374,30.1106,27.8159,29.911,27.735 C29.7113,27.654,29.5037,27.6055,29.2961,27.6055 L17.6129,27.6055 C17.1817,27.6055,16.7744,27.7755,16.471,28.0912 C16.1675,28.3988,15.9998,28.8198,15.9998,29.2569 C15.9998,29.6941,16.1675,30.115,16.471,30.4226 C16.7744,30.7303,17.1817,30.9084,17.6129,30.9084 L29.2961,30.9084 C29.7273,30.9084,30.1346,30.7384,30.438,30.4226 C30.7415,30.115,30.9092,29.6941,30.9092,29.2569 Z">
  </path>
</vector>
```

## res/drawable/ic_mic.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="48.0"
  android:viewportHeight="48.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M24,27.1579 C22.9182,27.1579,21.9986,26.7895,21.2413,26.0526 C20.484,25.3158,20.1054,24.4211,20.1054,23.3684 L20.1054,15.7895 C20.1054,14.7368,20.484,13.8421,21.2413,13.1053 C21.9986,12.3684,22.9182,12,24,12 C25.0818,12,26.0014,12.3684,26.7587,13.1053 C27.5159,13.8421,27.8946,14.7368,27.8946,15.7895 L27.8946,23.3684 C27.8946,24.4211,27.5159,25.3158,26.7587,26.0526 C26.0014,26.7895,25.0818,27.1579,24,27.1579 Z M22.7018,34.7368 L22.7018,32.1158 C20.7112,31.8421,19.0074,31.0211,17.5902,29.6526 C16.173,28.2842,15.3129,26.6211,15.01,24.6632 C14.9667,24.3053,15.0641,24,15.3021,23.7474 C15.5401,23.4947,15.843,23.3684,16.2108,23.3684 C16.5786,23.3684,16.887,23.4895,17.1358,23.7316 C17.3846,23.9737,17.5523,24.2737,17.6388,24.6316 C17.9417,26.1053,18.6936,27.3158,19.8945,28.2632 C21.0953,29.2105,22.4638,29.6842,24,29.6842 C25.5578,29.6842,26.9318,29.2053,28.1218,28.2474 C29.3118,27.2895,30.0583,26.0842,30.3612,24.6316 C30.4477,24.2737,30.6154,23.9737,30.8642,23.7316 C31.113,23.4895,31.4214,23.3684,31.7892,23.3684 C32.157,23.3684,32.4599,23.4947,32.6979,23.7474 C32.9359,24,33.0333,24.3053,32.99,24.6632 C32.6871,26.5789,31.8325,28.2316,30.4261,29.6211 C29.0197,31.0105,27.3104,31.8421,25.2982,32.1158 L25.2982,34.7368 C25.2982,35.0947,25.1738,35.3947,24.925,35.6368 C24.6761,35.879,24.3678,36,24,36 C23.6322,36,23.3239,35.879,23.075,35.6368 C22.8262,35.3947,22.7018,35.0947,22.7018,34.7368 Z">
  </path>
</vector>
```

## res/drawable/ic_mic_sm.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M12,14 C11.1667,14,10.4583,13.7083,9.875,13.125 C9.29167,12.5417,9,11.8333,9,11 L9,5 C9,4.16667,9.29167,3.45833,9.875,2.875 C10.4583,2.29167,11.1667,2,12,2 C12.8333,2,13.5417,2.29167,14.125,2.875 C14.7083,3.45833,15,4.16667,15,5 L15,11 C15,11.8333,14.7083,12.5417,14.125,13.125 C13.5417,13.7083,12.8333,14,12,14 Z M11,21 L11,17.925 C9.26667,17.6917,7.83333,16.9167,6.7,15.6 C5.56667,14.2833,5,12.75,5,11 L7,11 C7,12.3833,7.4875,13.5625,8.4625,14.5375 C9.4375,15.5125,10.6167,16,12,16 C13.3833,16,14.5625,15.5125,15.5375,14.5375 C16.5125,13.5625,17,12.3833,17,11 L19,11 C19,12.75,18.4333,14.2833,17.3,15.6 C16.1667,16.9167,14.7333,17.6917,13,17.925 L13,21 L11,21 Z M12,12 C12.2833,12,12.5208,11.9042,12.7125,11.7125 C12.9042,11.5208,13,11.2833,13,11 L13,5 C13,4.71667,12.9042,4.47917,12.7125,4.2875 C12.5208,4.09583,12.2833,4,12,4 C11.7167,4,11.4792,4.09583,11.2875,4.2875 C11.0958,4.47917,11,4.71667,11,5 L11,11 C11,11.2833,11.0958,11.5208,11.2875,11.7125 C11.4792,11.9042,11.7167,12,12,12 Z">
  </path>
</vector>
```

## res/drawable/ic_minimize.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M6,21 L6,18 L3,18 L3,16 L8,16 L8,21 L6,21 Z M16,21 L16,16 L21,16 L21,18 L18,18 L18,21 L16,21 Z M3,8 L3,6 L6,6 L6,3 L8,3 L8,8 L3,8 Z M16,8 L16,3 L18,3 L18,6 L21,6 L21,8 L16,8 Z">
  </path>
</vector>
```

## res/drawable/ic_mood.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF7F7B81"
    android:pathData="M15.5,11 C15.9167,11,16.2708,10.8542,16.5625,10.5625 C16.8542,10.2708,17,9.91667,17,9.5 C17,9.08333,16.8542,8.72917,16.5625,8.4375 C16.2708,8.14583,15.9167,8,15.5,8 C15.0833,8,14.7292,8.14583,14.4375,8.4375 C14.1458,8.72917,14,9.08333,14,9.5 C14,9.91667,14.1458,10.2708,14.4375,10.5625 C14.7292,10.8542,15.0833,11,15.5,11 Z M8.5,11 C8.91667,11,9.27083,10.8542,9.5625,10.5625 C9.85417,10.2708,10,9.91667,10,9.5 C10,9.08333,9.85417,8.72917,9.5625,8.4375 C9.27083,8.14583,8.91667,8,8.5,8 C8.08333,8,7.72917,8.14583,7.4375,8.4375 C7.14583,8.72917,7,9.08333,7,9.5 C7,9.91667,7.14583,10.2708,7.4375,10.5625 C7.72917,10.8542,8.08333,11,8.5,11 Z M12,17.5 C13.1333,17.5,14.1625,17.1792,15.0875,16.5375 C16.0125,15.8958,16.6833,15.05,17.1,14 L6.9,14 C7.31667,15.05,7.9875,15.8958,8.9125,16.5375 C9.8375,17.1792,10.8667,17.5,12,17.5 Z M12,22 C10.6167,22,9.31667,21.7375,8.1,21.2125 C6.88333,20.6875,5.825,19.975,4.925,19.075 C4.025,18.175,3.3125,17.1167,2.7875,15.9 C2.2625,14.6833,2,13.3833,2,12 C2,10.6167,2.2625,9.31667,2.7875,8.1 C3.3125,6.88333,4.025,5.825,4.925,4.925 C5.825,4.025,6.88333,3.3125,8.1,2.7875 C9.31667,2.2625,10.6167,2,12,2 C13.3833,2,14.6833,2.2625,15.9,2.7875 C17.1167,3.3125,18.175,4.025,19.075,4.925 C19.975,5.825,20.6875,6.88333,21.2125,8.1 C21.7375,9.31667,22,10.6167,22,12 C22,13.3833,21.7375,14.6833,21.2125,15.9 C20.6875,17.1167,19.975,18.175,19.075,19.075 C18.175,19.975,17.1167,20.6875,15.9,21.2125 C14.6833,21.7375,13.3833,22,12,22 Z M12,20 C14.2333,20,16.125,19.225,17.675,17.675 C19.225,16.125,20,14.2333,20,12 C20,9.76667,19.225,7.875,17.675,6.325 C16.125,4.775,14.2333,4,12,4 C9.76667,4,7.875,4.775,6.325,6.325 C4.775,7.875,4,9.76667,4,12 C4,14.2333,4.775,16.125,6.325,17.675 C7.875,19.225,9.76667,20,12,20 Z">
  </path>
</vector>
```

## res/drawable/ic_nav_dict.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M12 19C13.1167 19 14.0625 18.6083 14.8375 17.825C15.6125 17.0417 16 16.1 16 15V12C16 11.7167 15.9042 11.4792 15.7125 11.2875C15.5208 11.0958 15.2833 11 15 11C14.7167 11 14.4792 11.0958 14.2875 11.2875C14.0958 11.4792 14 11.7167 14 12V15C14 15.55 13.8083 16.0208 13.425 16.4125C13.0417 16.8042 12.5667 17 12 17C11.45 17 10.9792 16.8042 10.5875 16.4125C10.1958 16.0208 10 15.55 10 15V9.5C10 9.35 10.05 9.22917 10.15 9.1375C10.25 9.04583 10.3667 9 10.5 9C10.65 9 10.7708 9.04583 10.8625 9.1375C10.9542 9.22917 11 9.35 11 9.5V14C11 14.2833 11.0958 14.5208 11.2875 14.7125C11.4792 14.9042 11.7167 15 12 15C12.2833 15 12.5208 14.9042 12.7125 14.7125C12.9042 14.5208 13 14.2833 13 14V9.5C13 8.8 12.7583 8.20833 12.275 7.725C11.7917 7.24167 11.2 7 10.5 7C9.8 7 9.20833 7.24167 8.725 7.725C8.24167 8.20833 8 8.8 8 9.5V15C8 16.1 8.39167 17.0417 9.175 17.825C9.95833 18.6083 10.9 19 12 19ZM6 22C5.45 22 4.97917 21.8042 4.5875 21.4125C4.19583 21.0208 4 20.55 4 20V4C4 3.45 4.19583 2.97917 4.5875 2.5875C4.97917 2.19583 5.45 2 6 2H15L20 7V20C20 20.55 19.8042 21.0208 19.4125 21.4125C19.0208 21.8042 18.55 22 18 22H6ZM6 20H18V8H15C14.7167 8 14.4792 7.90417 14.2875 7.7125C14.0958 7.52083 14 7.28333 14 7V4H6V20Z">
  </path>
</vector>
```

## res/drawable/ic_nav_dict_selected.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <group
    android:translateX="4.0"
    android:translateY="2.0">
    <path
      android:fillColor="#FF49454F"
      android:pathData="M8,17C9.117,17 10.063,16.608 10.837,15.825C11.613,15.042 12,14.1 12,13V10C12,9.717 11.904,9.479 11.712,9.288C11.521,9.096 11.283,9 11,9C10.717,9 10.479,9.096 10.288,9.288C10.096,9.479 10,9.717 10,10V13C10,13.55 9.808,14.021 9.425,14.413C9.042,14.804 8.567,15 8,15C7.45,15 6.979,14.804 6.588,14.413C6.196,14.021 6,13.55 6,13V7.5C6,7.35 6.05,7.229 6.15,7.137C6.25,7.046 6.367,7 6.5,7C6.65,7 6.771,7.046 6.863,7.137C6.954,7.229 7,7.35 7,7.5V12C7,12.283 7.096,12.521 7.287,12.712C7.479,12.904 7.717,13 8,13C8.283,13 8.521,12.904 8.712,12.712C8.904,12.521 9,12.283 9,12V7.5C9,6.8 8.758,6.208 8.275,5.725C7.792,5.242 7.2,5 6.5,5C5.8,5 5.208,5.242 4.725,5.725C4.242,6.208 4,6.8 4,7.5V13C4,14.1 4.392,15.042 5.175,15.825C5.958,16.608 6.9,17 8,17ZM2,20C1.45,20 0.979,19.804 0.587,19.413C0.196,19.021 0,18.55 0,18V2C0,1.45 0.196,0.979 0.587,0.587C0.979,0.196 1.45,0 2,0H11L16,5V18C16,18.55 15.804,19.021 15.413,19.413C15.021,19.804 14.55,20 14,20H2ZM10,2V5C10,5.283 10.096,5.521 10.288,5.713C10.479,5.904 10.717,6 11,6H14L10,2Z">
    </path>
  </group>
</vector>
```

## res/drawable/ic_nav_dictionary.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M6,2 C4.9,2 4,2.9 4,4 L4,20 C4,21.1 4.9,22 6,22 L18,22 C19.1,22 20,21.1 20,20 L20,4 C20,2.9 19.1,2 18,2 Z M18,20 L6,20 L6,4 L18,4 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M15,1 L15,9 L12,7 L9,9 L9,1 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M8,13 L16,13 L16,15 L8,15 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M8,17 L13,17 L13,19 L8,19 Z">
  </path>
</vector>
```

## res/drawable/ic_nav_home.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <group
    android:translateX="3.0"
    android:translateY="2.0">
    <path
      android:fillColor="#FF49454F"
      android:pathData="M2.25,17.778H5.625V11.111H12.375V17.778H15.75V7.778L9,2.778L2.25,7.778V17.778ZM0,20V6.667L9,0L18,6.667V20H10.125V13.333H7.875V20H0Z">
    </path>
  </group>
</vector>
```

## res/drawable/ic_nav_home_selected.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M3 22V8.66667L12 2L21 8.66667V22H14.25V14.2222H9.75V22H3Z">
  </path>
</vector>
```

## res/drawable/ic_nav_icon.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M8 18L12 14.95L16 18L14.5 13.05L18.5 10.2H13.6L12 5L10.4 10.2H5.5L9.5 13.05L8 18ZM12 22C10.6167 22 9.31667 21.7375 8.1 21.2125C6.88333 20.6875 5.825 19.975 4.925 19.075C4.025 18.175 3.3125 17.1167 2.7875 15.9C2.2625 14.6833 2 13.3833 2 12C2 10.6167 2.2625 9.31667 2.7875 8.1C3.3125 6.88333 4.025 5.825 4.925 4.925C5.825 4.025 6.88333 3.3125 8.1 2.7875C9.31667 2.2625 10.6167 2 12 2C13.3833 2 14.6833 2.2625 15.9 2.7875C17.1167 3.3125 18.175 4.025 19.075 4.925C19.975 5.825 20.6875 6.88333 21.2125 8.1C21.7375 9.31667 22 10.6167 22 12C22 13.3833 21.7375 14.6833 21.2125 15.9C20.6875 17.1167 19.975 18.175 19.075 19.075C18.175 19.975 17.1167 20.6875 15.9 21.2125C14.6833 21.7375 13.3833 22 12 22ZM12 20C14.2333 20 16.125 19.225 17.675 17.675C19.225 16.125 20 14.2333 20 12C20 9.76667 19.225 7.875 17.675 6.325C16.125 4.775 14.2333 4 12 4C9.76667 4 7.875 4.775 6.325 6.325C4.775 7.875 4 9.76667 4 12C4 14.2333 4.775 16.125 6.325 17.675C7.875 19.225 9.76667 20 12 20Z">
  </path>
</vector>
```

## res/drawable/ic_nav_icon_selected.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF4A4459"
    android:pathData="M8 18L12 14.95L16 18L14.5 13.05L18.5 10.2H13.6L12 5L10.4 10.2H5.5L9.5 13.05L8 18ZM12 22C10.6167 22 9.31667 21.7375 8.1 21.2125C6.88333 20.6875 5.825 19.975 4.925 19.075C4.025 18.175 3.3125 17.1167 2.7875 15.9C2.2625 14.6833 2 13.3833 2 12C2 10.6167 2.2625 9.31667 2.7875 8.1C3.3125 6.88333 4.025 5.825 4.925 4.925C5.825 4.025 6.88333 3.3125 8.1 2.7875C9.31667 2.2625 10.6167 2 12 2C13.3833 2 14.6833 2.2625 15.9 2.7875C17.1167 3.3125 18.175 4.025 19.075 4.925C19.975 5.825 20.6875 6.88333 21.2125 8.1C21.7375 9.31667 22 10.6167 22 12C22 13.3833 21.7375 14.6833 21.2125 15.9C20.6875 17.1167 19.975 18.175 19.075 19.075C18.175 19.975 17.1167 20.6875 15.9 21.2125C14.6833 21.7375 13.3833 22 12 22Z">
  </path>
</vector>
```

## res/drawable/ic_nav_snippets.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M18.9372 21.0898L11.973 14.1255L9.69475 16.4038C9.81625 16.6498 9.901 16.9095 9.949 17.183C9.997 17.4563 10.021 17.7287 10.021 18C10.021 19.116 9.62533 20.0696 8.834 20.8608C8.04267 21.6521 7.089 22.0478 5.973 22.0478C4.85717 22.0478 3.90458 21.6521 3.11525 20.8608C2.32592 20.0696 1.93125 19.116 1.93125 18C1.93125 16.884 2.32592 15.9304 3.11525 15.1393C3.90458 14.3479 4.85717 13.9523 5.973 13.9523C6.2445 13.9523 6.51692 13.9763 6.79025 14.0243C7.06358 14.0723 7.32325 14.1569 7.56925 14.2783L9.8475 12L7.56925 9.72175C7.32325 9.84309 7.06358 9.92776 6.79025 9.97576C6.51692 10.0238 6.2445 10.0478 5.973 10.0478C4.85717 10.0478 3.90458 9.65209 3.11525 8.86075C2.32592 8.06959 1.93125 7.116 1.93125 6C1.93125 4.884 2.32592 3.93042 3.11525 3.13925C3.90458 2.34792 4.85717 1.95226 5.973 1.95226C7.089 1.95226 8.04267 2.34792 8.834 3.13925C9.62533 3.93042 10.021 4.884 10.021 6C10.021 6.27134 9.997 6.54367 9.949 6.817C9.901 7.0905 9.81625 7.35025 9.69475 7.59625L22.0627 19.9643V21.0898H18.9372ZM15.1045 11L12.973 8.8745L18.9372 2.91025H22.0687V4.03575L15.1045 11ZM7.35575 7.3795C7.73942 6.99784 7.93125 6.538 7.93125 6C7.93125 5.462 7.73942 5.00217 7.35575 4.6205C6.97208 4.23867 6.51117 4.04775 5.973 4.04775C5.435 4.04775 4.97517 4.23867 4.5935 4.6205C4.21183 5.00217 4.021 5.462 4.021 6C4.021 6.538 4.21183 6.99784 4.5935 7.3795C4.97517 7.76134 5.435 7.95226 5.973 7.95226C6.51117 7.95226 6.97208 7.76134 7.35575 7.3795ZM12.4217 12.4488C12.5476 12.3228 12.6105 12.1732 12.6105 12C12.6105 11.8268 12.5476 11.6773 12.4217 11.5513C12.2957 11.4254 12.1462 11.3625 11.973 11.3625C11.7998 11.3625 11.6503 11.4254 11.5245 11.5513C11.3985 11.6773 11.3355 11.8268 11.3355 12C11.3355 12.1732 11.3985 12.3228 11.5245 12.4488C11.6503 12.5746 11.7998 12.6375 11.973 12.6375C12.1462 12.6375 12.2957 12.5746 12.4217 12.4488ZM7.35575 19.3795C7.73942 18.9978 7.93125 18.538 7.93125 18C7.93125 17.462 7.73942 17.0022 7.35575 16.6205C6.97208 16.2387 6.51117 16.0478 5.973 16.0478C5.435 16.0478 4.97517 16.2387 4.5935 16.6205C4.21183 17.0022 4.021 17.462 4.021 18C4.021 18.538 4.21183 18.9978 4.5935 19.3795C4.97517 19.7613 5.435 19.9523 5.973 19.9523C6.51117 19.9523 6.97208 19.7613 7.35575 19.3795Z">
  </path>
</vector>
```

## res/drawable/ic_nav_style.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M6.9999 20V7.00002H1.9999V4.00002H14.9999V7.00002H9.9999V20H6.9999ZM15.9999 20V12H12.9999V9.00002H21.9999V12H18.9999V20H15.9999Z">
  </path>
</vector>
```

## res/drawable/ic_notification.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="72dp"
  android:width="72dp"
  android:viewportWidth="611.999"
  android:viewportHeight="611.999">
  <path
    android:fillColor="#FF000000"
    android:pathData="M570.107,500.254 C505.07,470.883,502.596,344.813,502.548,341.632 L502.548,257.054 C502.548,175.652,452.806,105.655,382.121,75.851 C381.969,34,347.883,0,306.001,0 C264.118,0,230.033,34.002,229.88,75.849 C159.198,105.653,109.455,175.65,109.455,257.052 L109.455,341.63 C109.409,344.811,106.933,470.881,41.894,500.252 C34.485,503.599,30.413,511.664,32.126,519.612 C33.837,527.561,40.866,533.238,48.997,533.238 L213.877,533.238 C217.257,551.832,226.049,569.13,239.496,583.141 C257.356,601.749,280.975,611.997,305.998,611.997 C331.023,611.997,354.642,601.749,372.5,583.141 C385.949,569.129,394.741,551.83,398.119,533.238 L562.999,533.238 C571.13,533.238,578.158,527.562,579.871,519.612 C581.586,511.664,577.516,503.6,570.107,500.254 Z M484.434,439.859 C491.271,460.587,500.952,481.403,514.68,498.725 L97.32,498.725 C111.046,481.405,120.727,460.59,127.564,439.859 L484.434,439.859 Z M306.001,34.515 C324.946,34.515,340.964,47.245,345.976,64.597 C333.064,61.919,319.694,60.507,306.001,60.507 S278.938,61.918,266.026,64.597 C271.039,47.246,287.057,34.515,306.001,34.515 Z M143.97,341.736 L143.97,257.051 C143.97,167.708,216.656,95.022,306.001,95.022 S468.032,167.708,468.032,257.051 L468.032,341.877 C468.055,344.473,468.459,371.756,475.335,405.342 L136.663,405.342 C143.543,371.724,143.949,344.393,143.97,341.736 Z M306.001,577.485 C279.66,577.485,256.671,558.493,249.292,533.239 L362.708,533.239 C355.329,558.493,332.344,577.485,306.001,577.485 Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M306.001,119.235 C231.751,119.235,171.344,179.64,171.344,253.889 C171.344,263.42,179.071,271.147,188.602,271.147 C198.133,271.147,205.86,263.42,205.86,253.889 C205.86,198.672,250.783,153.75,306.002,153.75 C315.533,153.75,323.26,146.023,323.26,136.492 C323.259,126.96,315.532,119.235,306.001,119.235 Z">
  </path>
</vector>
```

## res/drawable/ic_obfuscated.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="33dp"
  android:width="33dp"
  android:viewportWidth="33.0"
  android:viewportHeight="33.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M2.72692,25.9095 L2.72692,23.1823 L29.9996,23.1823 L29.9996,25.9095 L2.72692,25.9095 Z M4.2951,17.6595 L2.52237,16.6368 L3.68146,14.5914 L1.36328,14.5914 L1.36328,12.5459 L3.68146,12.5459 L2.52237,10.5686 L4.2951,9.5459 L5.45419,11.5232 L6.61328,9.5459 L8.38601,10.5686 L7.22692,12.5459 L9.5451,12.5459 L9.5451,14.5914 L7.22692,14.5914 L8.38601,16.6368 L6.61328,17.6595 L5.45419,15.6141 L4.2951,17.6595 Z M15.2042,17.6595 L13.4315,16.6368 L14.5906,14.5914 L12.2724,14.5914 L12.2724,12.5459 L14.5906,12.5459 L13.4315,10.5686 L15.2042,9.5459 L16.3633,11.5232 L17.5224,9.5459 L19.2951,10.5686 L18.136,12.5459 L20.4542,12.5459 L20.4542,14.5914 L18.136,14.5914 L19.2951,16.6368 L17.5224,17.6595 L16.3633,15.6141 L15.2042,17.6595 Z M26.1133,17.6595 L24.3406,16.6368 L25.4996,14.5914 L23.1815,14.5914 L23.1815,12.5459 L25.4996,12.5459 L24.3406,10.5686 L26.1133,9.5459 L27.2724,11.5232 L28.4315,9.5459 L30.2042,10.5686 L29.0451,12.5459 L31.3633,12.5459 L31.3633,14.5914 L29.0451,14.5914 L30.2042,16.6368 L28.4315,17.6595 L27.2724,15.6141 L26.1133,17.6595 Z">
  </path>
</vector>
```

## res/drawable/ic_onboarding_notifications.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="332dp"
  android:width="350dp"
  android:viewportWidth="350.0"
  android:viewportHeight="332.0">
  <group>
    <path
      android:fillColor="#FFFFBCF2"
      android:pathData="M249.897 160.354C262.306 187.479 262.274 219.251 257.687 248.244C252.764 270.366 233.729 285.99 215.794 298.139C212.095 300.69 208.356 303.174 204.489 305.465C201.325 307.009 198.514 309.836 194.983 310.352C190.572 309.592 184.382 291.937 182.61 287.454C174.952 287.174 167.19 287.194 159.704 285.162C151.082 282.723 141.965 279.34 136.122 272.214C126.408 260.349 128.212 244.429 130.435 230.232C125.969 233.288 121.362 236.135 116.691 238.866C110.273 242.797 102.814 245.52 95.1884 244.717C85.7828 243.425 80.2762 237.207 76.0853 229.217C70.4267 218.223 69.7509 205.591 68.2033 193.538C66.6637 178.533 66.2518 163.429 65.9119 148.357C65.7199 141.063 65.7639 133.749 66.3158 126.467C66.4837 124.411 66.7876 122.308 67.6874 120.432C68.4432 118.661 70.0348 117.545 71.6864 116.681C75.7374 114.458 79.8523 112.362 83.9313 110.187C85.3789 109.231 86.8225 108.255 88.3622 107.444C89.6498 106.78 90.9855 106.208 92.2052 105.42C95.7603 103.109 99.2554 101.009 101.459 106.164C102.894 109.363 103.622 112.806 104.346 116.217C106.034 122.628 107.381 129.114 108.537 135.64C109.533 140.387 110.668 145.618 111.68 150.245C112.464 153.804 113.436 157.311 114.372 160.83C115.563 165.217 116.567 169.648 117.595 174.071C123.965 166.417 130.471 158.85 138.321 152.648C146.767 145.326 155.725 138.68 165.706 133.853C169.941 131.869 174.6 130.854 179.275 130.93C184.478 130.254 189.608 129.006 194.575 127.302C194.491 127.047 194.439 126.755 194.431 126.415C194.155 124.371 196.683 121.728 198.534 123.463C211.819 125.263 224.136 131.873 234.649 139.971C240.655 145.946 245.626 153.056 249.901 160.358L249.897 160.354Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M177.263 134.553C175.028 133.893 174.536 131.358 173.812 129.446C172.804 126.491 172.064 123.412 170.757 120.568C168.305 119.841 165.686 119.989 163.231 119.237C160.647 118.489 158.088 117.529 155.817 116.066C151.074 113.146 148.031 108.252 146.099 103.141C144.531 98.1501 144.22 92.8075 144.416 87.6048C144.396 85.3534 144.647 83.1139 144.795 80.8745C144.883 77.8273 145.143 74.812 145.871 71.8448C147.099 64.9425 149.746 58.4122 152.054 51.8259C153.321 47.8669 154.857 43.62 158.492 41.2326C164.402 36.9897 171.813 37.6375 178.679 38.2653C187.944 39.397 198.574 42.4163 205.948 48.2988C210.835 52.0218 210.963 58.5162 210.735 64.1268C214.046 64.9585 217.781 66.5861 218.901 70.1012C220.96 77.1434 216.513 86.0732 209.175 87.7607C205.912 96.7824 199.19 103.841 194.307 111.939C194.995 113.966 195.67 115.994 196.406 118.005C197.754 121.632 200.609 127.491 195.722 129.658C192.387 131.29 188.876 132.525 185.269 133.393C182.654 133.937 179.954 135.277 177.259 134.557L177.263 134.553ZM179.387 129.186C184.213 128.326 189.052 126.975 193.535 124.955C192.343 121.092 190.824 117.705 189.716 113.866C189.004 111.027 190.908 108.523 192.383 106.28C194.955 102.473 197.482 99.2418 199.889 95.5427C202.057 92.4835 203.752 89.1444 205.104 85.6493C205.464 84.6815 205.924 83.7298 206.764 83.0939C208.059 82.1622 209.799 82.3421 211.095 81.3784C213.634 79.5388 215.237 76.1477 214.586 73.0165C214.006 70.901 211.087 70.2052 209.231 69.6134C208.471 69.4374 207.599 69.4494 206.992 68.9015C205.6 67.6738 206.08 65.7063 206.096 64.0748C206.12 61.8193 206.152 59.5319 205.688 57.3125C204.384 50.7821 191.06 46.6792 185.277 45.1516C180.378 44.0159 175.352 43.42 170.321 43.436C166.442 43.2961 162.247 44.1478 159.36 46.8911C158.208 48.0948 157.656 49.6504 157.18 51.206C156.153 54.2493 155.165 57.3085 154.253 60.3877C151.102 71.4409 148.211 82.962 149.306 94.539C149.858 101.865 153.905 109.351 160.851 112.354C162.407 113.014 164.023 113.59 165.67 113.99C167.866 114.458 170.149 114.414 172.308 115.058C174.468 115.59 175.22 117.849 175.88 119.717C177.079 122.788 177.795 126.143 179.095 129.138C179.191 129.162 179.291 129.17 179.391 129.182L179.387 129.186Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M215.363 70.6977C213.18 69.822 214.008 67.2666 214.659 65.611C215.131 64.1754 215.687 62.7758 216.243 61.3681C217.411 58.2529 218.455 55.0817 219.37 51.8825C220.038 49.2312 221.158 41.8371 217.559 41.0253C215.647 40.5974 213.868 41.9331 211.936 41.6931C207.825 41.0773 207.537 36.2945 206.15 33.2193C203.65 29.0403 200.239 36.5824 195.18 33.9431C192.681 32.7194 191.981 29.8041 190.586 27.6367C187.258 24.1496 183.543 29.5762 179.996 29.9241C173.462 30.8199 174.042 24.0656 170.327 25.7212C168.035 26.8689 166.492 29.0603 165.32 31.2678C163.868 33.9791 162.441 36.7104 161.173 39.5177C159.386 43.6126 157.762 47.7716 155.994 51.8745C155.015 54.5858 154.215 57.3611 153.039 59.9965C152.471 61.3161 151.911 62.6518 151.264 63.9395C151.148 64.1754 150.892 64.7752 150.532 64.6393C150.276 64.5473 150.26 64.1994 150.384 63.9714C150.692 62.7798 150.968 61.5801 151.248 60.3804C152.367 55.9615 152.983 51.4266 154.339 47.0637C155.806 40.8773 158.194 34.9828 161.205 29.3922C163.317 25.1413 167.248 19.7347 172.514 19.8987C176.965 20.1426 176.933 24.6575 179.828 24.4095C181.608 24.0336 183.004 22.7219 184.619 21.9461C186.999 20.6585 190.05 20.4505 192.401 21.9141C193.153 22.398 193.773 22.9739 194.309 23.6897C195.572 24.9854 196.324 29.4362 198.556 28.8284C200.043 28.2605 201.279 27.1888 202.802 26.6849C205.598 25.5252 208.673 27.0009 210.077 29.5682C210.848 30.9598 211.264 32.4875 211.728 33.9991C211.968 34.7309 212.172 35.5747 212.84 36.0386C213.844 36.2385 214.911 35.5627 215.927 35.4507C219.45 34.6989 223.005 36.8943 223.973 40.3575C225.877 46.5279 223.993 53.0142 221.954 58.9007C221.106 61.624 219.954 64.2354 219.038 66.9307C218.598 68.6702 217.619 71.2896 215.367 70.7017L215.363 70.6977Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M74.7259 114.022C73.5622 111.179 73.1823 107.928 71.4547 105.336C66.5559 100.162 60.4095 96.3425 55.0349 91.6957C49.7202 87.2329 42.898 83.1099 41.2344 75.8877C40.0307 70.7131 43.3059 67.5699 48.2086 70.3212C48.1806 67.3139 50.4321 64.6426 53.5992 65.5424C55.2348 65.9063 56.6705 66.902 58.0581 67.8018C59.4817 68.7256 60.8934 69.6773 62.2291 70.7251C66.7959 74.5361 71.4227 78.2791 75.9815 82.1062C76.4374 78.927 76.9093 75.7518 77.5811 72.6086C78.289 68.8695 79.4687 62.3872 84.6713 63.7508C89.5661 65.4504 90.5218 71.4809 90.1819 76.0237C90.038 79.1069 89.838 82.1941 89.5981 85.2734C89.5301 86.729 89.4261 88.2046 89.5541 89.6602C89.99 91.5957 90.9897 93.3433 91.8335 95.1228C92.7493 96.9624 93.857 98.7019 94.8487 100.501C95.3726 101.421 96.0044 102.329 95.9645 103.437C96.0644 104.948 94.6248 106.652 93.0452 105.932C92.2374 105.58 91.8295 104.832 91.4216 104.097C90.7498 102.905 90.074 101.717 89.3861 100.533C87.9345 97.9301 86.5509 95.2548 85.5631 92.4395C84.8873 90.564 84.8633 88.5645 84.9473 86.597C85.0832 83.2939 85.4271 79.9987 85.5591 76.6955C85.6311 74.5321 85.999 72.1647 84.8833 70.2012C84.6034 69.7413 83.9235 68.9615 83.3717 69.3974C82.212 71.8688 82.012 74.72 81.4042 77.3674C80.8163 80.2306 80.7123 83.1859 79.8965 85.9972C78.7648 89.5883 76.3535 89.1923 73.9021 87.0369C70.8828 84.5975 67.9756 82.0182 64.9084 79.6308C62.261 77.4753 59.7617 75.1239 56.8544 73.3044C55.5468 72.5086 54.3191 71.4409 52.7995 71.093C53.0074 72.1767 53.7552 73.0485 54.3831 73.9202C55.1269 74.836 55.8547 75.7798 56.7984 76.4956C59.7217 78.9749 62.617 81.4783 65.6402 83.8337C67.0598 84.7895 67.7516 86.753 66.9039 88.3166C66.34 89.5203 64.7204 89.8962 63.7367 88.9684C61.2973 86.8569 58.698 84.9454 56.2426 82.854C52.9674 80.0467 49.7562 76.9715 45.7852 75.1719C47.6848 80.2306 53.1794 83.3858 57.1224 86.789C59.7857 89.0124 62.517 91.1598 65.2723 93.2673C67.8316 95.2588 70.363 97.3023 72.7424 99.5137C74.05 100.765 75.2377 102.161 75.9815 103.829C76.6374 105.304 77.1013 106.868 77.5252 108.423C77.945 110.203 78.7328 112.127 78.129 113.938C77.4892 115.622 75.4977 115.63 74.7299 114.03L74.7259 114.022Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M75.3614 115.093C73.7258 113.334 76.2731 111.714 77.6928 110.942C78.9365 110.207 80.2001 109.507 81.4598 108.795C84.4671 107.147 87.5023 105.556 90.4335 103.78C91.2293 103.216 91.9372 102.429 92.9649 102.325C94.4605 101.981 96.372 103.056 95.9641 104.772C95.6162 106.04 94.3645 106.696 93.3728 107.423C89.2179 109.931 84.859 112.118 80.5601 114.366C79.0244 115.129 76.941 116.401 75.3614 115.093Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M168.404 330.892C166.773 330.204 166.233 328.277 166.429 326.645C163.386 328.432 159.811 327.885 159.819 323.75C155.36 326.369 151.613 322.618 152.932 317.971C153.94 314.792 156.344 312.277 158.227 309.589C159.723 307.742 161.018 305.738 162.626 303.979C164.869 301.547 167.125 299.128 169.28 296.621C171.28 294.621 173.083 292.23 175.703 291.018C176.898 290.598 178.218 290.63 179.47 290.578C181.025 290.578 182.673 290.43 184.156 290.97C185.576 291.766 185.036 293.849 183.845 294.597C183.073 295.129 182.109 295.169 181.209 295.317C179.606 295.593 178.058 295.689 176.494 295.997C175.503 296.665 174.583 297.752 173.895 298.428C172.239 300.124 170.752 301.967 169.156 303.719C167.005 306.022 164.801 308.282 163.006 310.889C161.838 312.397 160.67 313.9 159.575 315.46C158.859 316.563 157.887 317.579 157.483 318.843C157.523 318.959 157.599 319.051 157.683 319.139C161.634 317.663 164.03 313.772 166.853 310.841C167.549 310.057 168.208 309.241 168.872 308.426C169.5 307.658 170.132 306.782 171.096 306.426C172.072 306.026 173.239 306.494 173.639 307.478C174.299 308.901 173.431 310.317 172.591 311.429C169.94 314.896 166.425 317.791 164.761 321.93C167.577 320.287 169.568 317.539 171.7 315.132C172.891 313.868 173.695 312.101 175.331 311.357C177.698 310.573 178.658 313.316 177.634 315.1C175.683 318.587 172.619 321.466 171.412 325.365C175.855 321.942 179.282 316.935 183.101 313.168C185.132 311.129 186.908 308.881 188.975 306.878C190.855 305.098 193.286 306.626 192.646 309.097C192.218 310.769 190.575 311.677 189.587 312.996C188.251 314.492 186.88 315.948 185.748 317.099C182.093 320.399 173.515 333.251 168.4 330.888L168.404 330.892Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M188.564 308.977C186.456 304.634 184.149 300.351 182.673 295.736C182.241 294.5 181.822 292.881 182.673 291.737C183.497 290.673 184.969 291.297 185.485 292.249C186.404 293.537 187.036 294.988 187.668 296.428C189.18 299.831 190.875 303.146 192.527 306.477C193.97 309.593 190.511 312.456 188.568 308.973L188.564 308.977Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M185.023 294.017C184.551 293.373 184.531 292.445 183.963 291.849C183.728 291.749 183.476 291.781 183.248 291.677C182.888 291.557 182.78 290.997 183.208 290.898C184.611 290.618 185.551 292.017 185.919 293.177C186.383 293.977 185.775 294.741 185.027 294.017H185.023Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M180.722 282.211C180.018 282.075 179.598 281.439 179.398 280.808C179.063 279.736 179.57 278.468 180.338 277.736C181.422 276.577 182.55 275.477 183.749 274.437C187.704 270.99 191.599 267.471 195.722 264.22C201.061 259.845 205.824 254.838 211.042 250.323C215.345 246.64 219.1 242.393 222.667 238.011C222.196 235.179 220.632 232.66 219.956 229.873C218.508 223.998 216.145 218.428 214.386 212.653C211.582 202.14 210.219 191.226 209.867 180.357C209.707 173.335 210.111 166.317 210.962 159.347C211.322 157.331 210.986 154.88 212.61 153.36C213.154 152.876 213.834 152.568 214.549 152.86C216.361 153.824 215.985 156.151 215.737 157.843C215.325 161.286 214.933 164.729 214.713 168.188C213.89 180.453 214.985 192.79 217.413 204.827C218.472 210.582 220.692 215.992 222.563 221.507C223.379 224.01 223.983 226.569 224.803 229.069C226.598 233.94 229.35 238.602 224.847 242.961C222.695 245.441 220.604 247.98 218.301 250.319C214.645 253.954 210.638 257.214 206.919 260.781C203.364 264.256 199.637 267.535 195.718 270.59C195.742 270.574 195.762 270.554 195.786 270.538C195.798 270.526 195.81 270.518 195.842 270.494C192.131 273.493 188.596 276.677 185.105 279.416C184.441 279.948 183.789 280.484 183.141 281.032C182.466 281.631 181.734 282.451 180.73 282.211H180.722Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M129.953 227.914C127.594 225.691 131.569 209.923 132.436 206.371C133.168 204.024 133.676 201.557 134.732 199.337C135.564 197.978 137.471 197.486 138.375 199.045C139.299 200.537 138.415 202.236 137.963 203.728C137.631 204.776 137.303 205.832 136.995 206.887C136.343 209.191 135.823 211.526 135.304 213.866C134.784 216.205 134.296 218.548 133.904 220.912C133.708 222.151 133.556 223.387 133.42 224.635C133.3 225.842 133.076 227.234 132.02 227.99C131.381 228.442 130.553 228.446 129.953 227.914Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M188.017 307.853C186.345 309.592 184.817 311.456 183.106 313.171C179.283 316.934 175.86 321.945 171.413 325.368C172.616 321.465 175.684 318.59 177.635 315.103C178.659 313.319 177.699 310.576 175.332 311.36C173.696 312.104 172.892 313.875 171.701 315.135C169.569 317.542 167.578 320.29 164.762 321.933C166.43 317.79 169.941 314.895 172.596 311.432C173.436 310.324 174.304 308.909 173.644 307.481C173.244 306.497 172.077 306.029 171.101 306.429C170.133 306.781 169.505 307.661 168.877 308.429C168.214 309.24 167.554 310.056 166.858 310.844C164.035 313.779 161.635 317.666 157.688 319.142C157.604 319.054 157.528 318.958 157.488 318.846C157.892 317.582 158.864 316.563 159.58 315.463C160.675 313.899 161.839 312.396 163.011 310.892C164.802 308.289 167.01 306.029 169.161 303.722C170.757 301.97 172.245 300.127 173.9 298.431C174.588 297.755 175.504 296.668 176.499 296C178.067 295.692 179.611 295.596 181.214 295.32C181.63 295.252 182.062 295.204 182.482 295.124C182.546 295.336 182.614 295.544 182.682 295.74C184.03 299.955 186.069 303.894 188.021 307.857L188.017 307.853Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M214.586 73.0169C215.234 76.1441 213.635 79.5353 211.095 81.3748C209.8 82.3426 208.06 82.1586 206.764 83.0904C205.925 83.7262 205.465 84.678 205.105 85.6457C203.753 89.1408 202.058 92.48 199.89 95.5392C197.479 99.2383 194.951 102.469 192.384 106.276C190.908 108.52 189.005 111.023 189.717 113.863C190.828 117.702 192.344 121.089 193.536 124.952C189.053 126.971 184.21 128.323 179.387 129.183C179.287 129.171 179.187 129.163 179.091 129.139C177.792 126.143 177.076 122.784 175.876 119.717C175.216 117.85 174.465 115.59 172.305 115.058C170.142 114.41 167.862 114.458 165.667 113.987C164.023 113.587 162.404 113.015 160.848 112.351C153.902 109.352 149.851 101.866 149.303 94.5395C148.207 82.9664 151.099 71.4453 154.25 60.3882C155.162 57.3089 156.149 54.2497 157.177 51.2065C157.653 49.6469 158.209 48.0913 159.356 46.8876C162.248 44.1443 166.443 43.2925 170.322 43.4325C175.352 43.4205 180.379 44.0123 185.278 45.148C191.06 46.6757 204.385 50.7786 205.689 57.3089C206.153 59.5284 206.121 61.8118 206.097 64.0712C206.081 65.7028 205.605 67.6703 206.996 68.898C207.608 69.4459 208.476 69.4339 209.236 69.6098C211.091 70.2017 214.011 70.8935 214.59 73.013L214.586 73.0169Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M91.0016 103.349C90.8137 103.497 90.6257 103.649 90.4378 103.781C87.5065 105.561 84.4713 107.152 81.4641 108.796C80.3484 109.428 79.2246 110.052 78.1169 110.695C77.941 109.92 77.701 109.152 77.5251 108.412C77.1012 106.856 76.6373 105.297 75.9815 103.817C75.2417 102.15 74.05 100.754 72.7423 99.5023C70.3669 97.2908 67.8315 95.2514 65.2722 93.2559C62.5129 91.1484 59.7856 89.0009 57.1223 86.7775C53.1793 83.3744 47.6847 80.2232 45.7852 75.1605C49.7601 76.964 52.9673 80.0352 56.2465 82.8425C58.7019 84.934 61.3012 86.8495 63.7406 88.957C64.7283 89.8847 66.3439 89.5128 66.9078 88.3051C67.7556 86.7415 67.0637 84.778 65.6441 83.8223C62.6209 81.4669 59.7296 78.9635 56.8023 76.4841C55.8546 75.7723 55.1308 74.8246 54.387 73.9088C53.7591 73.037 53.0113 72.1652 52.8034 71.0815C54.323 71.4294 55.5507 72.4971 56.8583 73.2929C59.7656 75.1125 62.265 77.4639 64.9123 79.6193C67.9795 82.0027 70.8828 84.5861 73.906 87.0254C76.3534 89.1849 78.7688 89.5768 79.9005 85.9857C80.7163 83.1744 80.8242 80.2152 81.4081 77.3519C82.0159 74.7006 82.2159 71.8533 83.3756 69.3819C83.9274 68.9461 84.6073 69.7259 84.8872 70.1857C86.0069 72.1492 85.635 74.5206 85.563 76.6801C85.4311 79.9832 85.0911 83.2824 84.9512 86.5816C84.8712 88.5491 84.8952 90.5486 85.567 92.4241C86.5548 95.2434 87.9384 97.9147 89.3901 100.518C89.9379 101.454 90.4738 102.394 91.0096 103.337L91.0016 103.349Z">
    </path>
    <path
      android:fillColor="#FFFFA946"
      android:pathData="M217.56 41.025C221.159 41.8408 220.035 49.2309 219.371 51.8823C218.455 55.0814 217.412 58.2526 216.244 61.3678C215.696 62.7555 215.148 64.1391 214.676 65.5548C213.421 64.9109 212.049 64.459 210.741 64.1311C210.969 58.5166 210.841 52.0262 205.955 48.3032C198.58 42.4167 187.947 39.4014 178.685 38.2697C172.787 37.7299 166.489 37.174 161.086 39.7173C161.114 39.6534 161.142 39.5854 161.17 39.5214C162.438 36.7181 163.861 33.9868 165.317 31.2715C166.493 29.0601 168.032 26.8726 170.324 25.7249C174.043 24.0653 173.459 30.8236 179.993 29.9278C183.544 29.5839 187.259 24.1533 190.582 27.6444C191.978 29.8119 192.682 32.7231 195.177 33.9508C200.236 36.5901 203.651 29.0521 206.146 33.227C207.534 36.3022 207.822 41.085 211.933 41.7008C213.865 41.9408 215.644 40.6051 217.556 41.033L217.56 41.025Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M145.836 98.4536C144.724 97.7378 144.708 94.7186 144.464 93.4309C143.988 88.6321 144.168 83.7934 144.96 79.0386C145.86 70.2328 148.119 61.583 151.067 53.2491C152.75 48.7703 154.238 44.2114 156.417 39.9365C158.273 36.0735 160 32.1265 162.372 28.5674C162.368 28.5754 162.36 28.5834 162.356 28.5914C162.336 28.6234 162.316 28.6514 162.3 28.6834C162.532 28.3115 162.736 27.9876 162.968 27.6237C163.775 26.5919 164.803 27.7396 164.123 28.6834C161.208 33.3262 158.801 38.2809 156.521 43.2317C156.529 43.2197 156.533 43.2037 156.541 43.1917C156.541 43.1837 156.549 43.1757 156.553 43.1677C155.517 45.4351 154.702 47.7945 153.878 50.1459C152.902 52.7773 151.746 55.3446 150.891 58.0239C149.447 62.3148 148.163 66.6657 147.188 71.0886C146.452 74.5037 146.16 78.0148 145.808 81.474C145.452 84.6971 145.284 88.0443 145.372 91.2515C145.424 92.8271 145.528 94.4946 145.752 96.0383C145.892 96.8341 146.156 97.6618 145.836 98.4496V98.4536Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M169.628 90.3127C163.613 87.1415 167.284 78.9076 168.736 73.9889C170.555 68.8582 172.339 63.5955 175.266 58.9727C175.658 58.4728 176.046 57.921 176.626 57.629C177.422 57.2131 178.349 57.817 178.401 58.6928C178.309 61.3241 177.134 63.8035 176.314 66.2748C174.47 71.2136 172.627 76.1683 171.279 81.267C170.779 83.5504 170.915 86.5457 173.895 84.2902C174.482 83.8703 174.942 83.2345 175.674 83.0506C176.922 82.6107 178.194 83.6664 178.218 84.9301C178.281 85.9618 177.914 87.0135 177.146 87.7174C175.27 89.6889 172.379 91.3684 169.628 90.3127Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M166.859 59.8449C164.052 58.5972 160.92 58.4332 157.957 57.8494C157.097 57.5375 156.926 56.4777 157.217 55.7099C158.221 53.6904 160.948 53.4905 162.952 53.5425C164.76 53.5745 166.563 53.8184 168.271 54.4263C168.838 54.6142 169.402 54.8022 169.778 55.31C171.234 57.1856 169.29 60.7447 166.859 59.8409V59.8449Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M194.099 66.0189C191.644 64.7472 188.956 64.0514 186.237 63.5675C185.017 63.2556 183.314 62.9837 183.018 61.5281C182.626 59.6085 184.321 58.1489 186.173 58.4808C189.548 58.6408 193.027 59.0927 196.031 60.7363C198.406 62.1319 196.802 66.4588 194.099 66.0189Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M159.67 64.9152C159.822 63.7994 161.326 63.6515 161.206 64.9472C161.054 66.0629 159.554 66.2108 159.67 64.9152Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M158.534 66.9674C156.782 64.8439 159.889 60.589 162.125 63.0124C163.876 65.1358 160.769 69.3908 158.534 66.9674Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M184.403 72.554C182.615 70.3746 185.791 66.0197 188.082 68.5031C189.87 70.6825 186.694 75.0374 184.403 72.554Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M176.452 104.913C174.232 104.977 173.896 102.246 175.396 101.034C176.232 100.374 177.328 100.195 178.291 99.7826C179.567 99.2907 180.751 98.6789 181.938 98.0151C182.562 97.6312 183.234 97.2193 183.998 97.3872C185.526 97.7071 185.905 99.6306 185.346 100.898C185.05 101.634 184.538 102.182 183.85 102.566C181.579 103.826 179.079 104.873 176.448 104.917L176.452 104.913Z">
    </path>
    <path
      android:fillColor="#FFFF6C4C"
      android:pathData="M333.846 127.103C343.624 121.057 345.503 112.303 343.991 101.502C343.464 98.4468 342.804 95.3396 341.808 92.3643L341.76 92.2244C341.724 92.1284 341.692 92.0324 341.66 91.9325C340.616 88.9252 339.209 86.0659 337.229 83.5506C337.021 83.2986 336.813 83.0507 336.601 82.8028C336.517 82.7068 336.437 82.6108 336.353 82.5189C336.265 82.4189 336.173 82.3149 336.085 82.2149C335.989 82.107 335.893 82.003 335.798 81.895C335.662 81.747 335.526 81.5991 335.386 81.4551C335.33 81.3951 335.27 81.3352 335.214 81.2752C335.138 81.1952 335.062 81.1152 334.986 81.0392C334.886 80.9392 334.79 80.8393 334.686 80.7393C334.622 80.6753 334.558 80.6113 334.49 80.5473C334.378 80.4354 334.266 80.3274 334.15 80.2194C333.874 79.9595 333.598 79.7036 333.314 79.4516C333.17 79.3277 333.03 79.2037 332.886 79.0797C332.75 78.9638 332.614 78.8518 332.474 78.7358C332.454 78.7198 332.438 78.7078 332.422 78.6918C332.334 78.6198 332.242 78.5439 332.15 78.4759C332.086 78.4239 332.026 78.3759 331.962 78.3239C331.962 78.3239 331.959 78.3239 331.955 78.3239C331.827 78.2359 331.699 78.148 331.567 78.064C331.495 78.016 331.427 77.972 331.355 77.928C331.283 77.88 331.211 77.836 331.139 77.7921C331.059 77.7441 330.979 77.6921 330.899 77.6441C330.391 77.3362 329.867 77.0562 329.327 76.8083C329.131 76.7203 328.935 76.6323 328.735 76.5524C328.539 76.4684 328.343 76.3924 328.143 76.3164C328.043 76.2764 327.944 76.2404 327.844 76.2005C327.544 76.0885 327.244 75.9845 326.944 75.8845C326.736 75.7966 326.524 75.7126 326.312 75.6366C326.24 75.6086 326.164 75.5806 326.092 75.5526C325.944 75.5006 325.796 75.4486 325.648 75.4007C325.572 75.3727 325.496 75.3527 325.424 75.3247C325.212 75.2527 325 75.1807 324.788 75.1087C324.716 75.0847 324.644 75.0607 324.572 75.0368C324.504 75.0168 324.436 74.9928 324.368 74.9728C324.3 74.9528 324.232 74.9288 324.16 74.9088C324.096 74.8888 324.033 74.8688 323.965 74.8488H323.961C323.905 74.8328 323.845 74.8128 323.785 74.8008C323.769 74.7968 323.757 74.7928 323.745 74.7888C323.677 74.7688 323.609 74.7528 323.541 74.7328C323.541 74.7328 323.533 74.7328 323.529 74.7328C323.497 74.7248 323.465 74.7168 323.433 74.7088C323.397 74.7008 323.361 74.6928 323.325 74.6808C323.285 74.6728 323.249 74.6608 323.209 74.6528C323.197 74.6528 323.181 74.6449 323.169 74.6449L323.105 74.6289C323.037 74.6129 322.973 74.5969 322.905 74.5849C322.369 74.4729 321.829 74.3769 321.289 74.2769C320.689 74.165 320.09 74.073 319.49 73.981C318.854 73.885 318.222 73.7931 317.582 73.7331C316.926 73.6731 316.27 73.6091 315.615 73.5611C315.295 73.5371 314.975 73.5211 314.655 73.5011C314.311 73.4772 313.975 73.4532 313.631 73.4292C313.003 73.3932 312.375 73.3532 311.748 73.3172C310.396 73.2372 309.04 73.1852 307.689 73.1252C307.157 73.1012 306.625 73.0852 306.093 73.0693C305.565 73.0493 305.037 73.0173 304.509 73.0053C303.33 72.9773 302.154 72.9813 300.974 72.9773C300.291 72.9733 299.611 72.9613 298.927 72.9493C298.279 72.9333 297.627 72.9253 296.979 72.9253C296.388 72.9253 295.8 72.9173 295.212 72.9093C295.056 72.9093 294.9 72.9093 294.744 72.9093C294.588 72.9093 294.428 72.9093 294.272 72.9053C293.988 72.9053 293.708 72.9013 293.428 72.8973H293.376C293.044 72.8973 292.708 72.8813 292.377 72.8733C292.209 72.8733 292.045 72.8733 291.877 72.8693C291.709 72.8653 291.545 72.8693 291.377 72.8613C291.301 72.8613 291.225 72.8613 291.149 72.8613C291.109 72.8613 291.069 72.8613 291.029 72.8613C290.937 72.8613 290.845 72.8613 290.753 72.8573C290.325 72.8493 289.897 72.8413 289.469 72.8413C289.037 72.8413 288.606 72.8493 288.174 72.8613C288.042 72.8613 287.914 72.8693 287.782 72.8693C287.67 72.8693 287.554 72.8613 287.442 72.8613C287.086 72.8493 286.73 72.8373 286.378 72.8253C284.191 72.7893 281.999 72.7453 279.812 72.7093C279.496 72.7014 279.18 72.6973 278.86 72.6933H278.788C277.144 72.7213 275.501 72.7093 273.861 72.6254C273.841 72.6254 273.821 72.6254 273.805 72.6254H273.789C273.725 72.6254 273.661 72.6254 273.601 72.6254C273.273 72.6214 272.95 72.6174 272.622 72.6174C272.074 72.6134 271.526 72.6094 270.978 72.6054C270.282 72.6014 269.582 72.5974 268.887 72.5974C267.927 72.5974 266.967 72.5974 266.011 72.6094C265.395 72.6134 264.78 72.6214 264.164 72.6294H264.14C263.52 72.6374 262.904 72.6494 262.288 72.6614C261.344 72.6814 260.401 72.7053 259.457 72.7333C258.521 72.7613 257.589 72.7973 256.658 72.8413C255.718 72.8853 254.778 72.9333 253.842 72.9853C253.155 73.0293 252.467 73.0852 251.779 73.1612C251.263 73.2172 250.747 73.2812 250.231 73.3572C249.376 73.4811 248.516 73.6331 247.668 73.8171C247.328 73.889 246.988 73.969 246.652 74.049C246.316 74.129 245.98 74.221 245.644 74.3129C245.477 74.3609 245.309 74.4049 245.145 74.4569C244.481 74.6529 243.821 74.8688 243.169 75.1047C241.382 75.7566 239.654 76.5724 238.038 77.5801C237.722 77.7961 237.419 78.016 237.115 78.2439C236.811 78.4719 236.515 78.7038 236.219 78.9438C234.459 80.3834 232.872 82.031 231.428 83.7865C227.405 88.9052 225.754 95.4316 224.666 101.738C223.438 110.508 224.446 117.926 230.1 123.644C230.276 123.82 230.452 123.996 230.636 124.168C230.82 124.34 231.008 124.512 231.2 124.684C231.488 124.94 231.788 125.192 232.1 125.44C232.308 125.604 232.516 125.768 232.736 125.932C233.06 126.176 233.392 126.416 233.739 126.648C234.083 126.884 234.443 127.115 234.811 127.343C235.219 127.555 235.631 127.759 236.043 127.951C236.179 128.019 236.319 128.083 236.459 128.143C236.595 128.207 236.735 128.271 236.875 128.331C237.015 128.395 237.155 128.455 237.291 128.515C237.543 128.623 237.794 128.731 238.05 128.831C238.218 128.899 238.386 128.967 238.554 129.031C238.678 129.079 238.802 129.127 238.926 129.175C239.09 129.239 239.254 129.299 239.418 129.359C239.554 129.407 239.69 129.459 239.83 129.507C240.114 129.607 240.402 129.707 240.686 129.799C241.026 129.911 241.366 130.019 241.705 130.123C241.853 130.167 242.001 130.211 242.149 130.255C242.269 130.291 242.389 130.327 242.505 130.359C242.621 130.391 242.737 130.423 242.853 130.455C242.997 130.495 243.145 130.535 243.289 130.575C243.581 130.655 243.873 130.727 244.165 130.799C244.625 130.915 245.089 131.019 245.553 131.122C245.676 131.15 245.804 131.178 245.932 131.202C247.128 131.454 248.336 131.666 249.547 131.846C249.687 131.866 249.823 131.886 249.963 131.906C250.147 131.934 250.331 131.958 250.515 131.982C250.783 132.018 251.051 132.054 251.323 132.086C251.407 132.098 251.495 132.106 251.579 132.118C251.707 132.134 251.831 132.146 251.959 132.162C252.503 132.226 253.047 132.282 253.594 132.334C253.898 132.362 254.202 132.39 254.506 132.414C254.534 132.414 254.566 132.418 254.598 132.422C254.858 132.442 255.118 132.462 255.378 132.482C256.174 132.542 256.974 132.59 257.773 132.634C257.949 132.642 258.125 132.654 258.301 132.662C258.405 132.67 258.509 132.674 258.617 132.678C258.769 132.686 258.921 132.694 259.073 132.698C259.377 132.714 259.681 132.722 259.985 132.734C260.137 132.742 260.289 132.746 260.441 132.75C260.609 132.758 260.777 132.762 260.945 132.766C261.233 132.774 261.52 132.782 261.808 132.79C261.872 132.79 261.936 132.79 262 132.794C262.392 132.802 262.784 132.81 263.172 132.818C263.172 132.818 263.172 132.818 263.176 132.818C263.368 132.81 263.56 132.802 263.756 132.798C264.536 132.77 265.315 132.754 266.099 132.77C269.686 132.838 273.273 132.802 276.861 132.81C276.988 132.802 277.252 132.802 277.612 132.81C277.656 132.81 277.7 132.81 277.744 132.814C277.888 132.818 278.048 132.826 278.216 132.834C278.264 132.834 278.316 132.838 278.368 132.842C278.432 132.842 278.496 132.85 278.564 132.854C278.624 132.854 278.684 132.862 278.748 132.866C278.82 132.87 278.888 132.874 278.964 132.882C279.056 132.89 279.148 132.894 279.24 132.902C279.748 132.938 280.296 132.99 280.847 133.054C280.911 133.062 280.975 133.07 281.039 133.078C281.111 133.086 281.183 133.094 281.259 133.106C281.403 133.126 281.551 133.146 281.695 133.166C281.911 133.198 282.127 133.23 282.335 133.266C282.407 133.278 282.475 133.29 282.543 133.302C282.683 133.326 282.815 133.354 282.951 133.382C283.019 133.398 283.083 133.41 283.147 133.426C283.159 133.426 283.167 133.426 283.179 133.434C283.187 133.434 283.195 133.434 283.199 133.438C283.323 133.458 283.443 133.486 283.567 133.514C283.615 133.526 283.663 133.534 283.711 133.55C283.851 133.582 283.991 133.618 284.127 133.658C284.179 133.674 284.235 133.69 284.287 133.706C284.331 133.718 284.371 133.734 284.411 133.746C284.459 133.762 284.511 133.778 284.559 133.794C284.567 133.794 284.575 133.798 284.579 133.802C284.651 133.826 284.723 133.854 284.791 133.882C284.85 133.902 284.906 133.926 284.966 133.954C284.998 133.966 285.034 133.982 285.066 133.998C285.122 134.022 285.178 134.046 285.23 134.074C285.286 134.102 285.346 134.126 285.402 134.158C285.438 134.178 285.478 134.194 285.514 134.214C285.63 134.274 285.746 134.338 285.862 134.406C285.922 134.442 285.982 134.478 286.042 134.518C286.126 134.574 286.206 134.63 286.29 134.69C286.342 134.726 286.394 134.766 286.446 134.806L286.49 134.838C286.542 134.878 286.59 134.922 286.642 134.961C286.702 135.013 286.762 135.065 286.822 135.121C286.882 135.177 286.942 135.233 286.998 135.289C287.058 135.345 287.114 135.405 287.17 135.469C287.222 135.525 287.27 135.581 287.322 135.637C287.33 135.645 287.338 135.653 287.342 135.661C287.39 135.717 287.434 135.773 287.478 135.829C287.542 135.909 287.606 135.993 287.67 136.081C287.714 136.141 287.754 136.201 287.798 136.265C287.798 136.269 287.806 136.273 287.806 136.281C287.854 136.353 287.898 136.425 287.946 136.501C287.99 136.577 288.038 136.657 288.082 136.737C288.174 136.897 288.258 137.065 288.338 137.241C288.418 137.417 288.494 137.597 288.566 137.789C288.602 137.881 288.634 137.977 288.67 138.073C288.67 138.073 288.67 138.077 288.67 138.081C288.701 138.181 288.734 138.281 288.766 138.381C288.797 138.481 288.825 138.589 288.857 138.697C289.073 139.816 289.213 140.952 289.313 142.088C289.313 142.116 289.321 142.14 289.321 142.168C289.389 142.979 289.437 143.791 289.473 144.607C289.489 144.939 289.501 145.271 289.517 145.599C289.533 145.927 289.545 146.263 289.557 146.591C289.577 147.086 289.601 147.582 289.625 148.078C289.641 148.41 289.661 148.742 289.681 149.07C289.713 149.566 289.749 150.058 289.797 150.554C289.813 150.717 289.829 150.881 289.845 151.045C289.877 151.373 289.917 151.701 289.961 152.029C290.069 152.845 290.209 153.657 290.397 154.465C291.981 152.317 293.46 150.094 294.948 147.874C295.164 147.558 295.376 147.238 295.588 146.922C296.016 146.287 296.444 145.659 296.875 145.027C297.203 144.555 297.527 144.087 297.859 143.623C298.079 143.311 298.303 143.003 298.527 142.692C299.315 141.612 300.127 140.552 300.974 139.52C301.022 139.456 301.074 139.392 301.122 139.328C301.17 139.264 301.222 139.2 301.27 139.136C301.566 138.757 301.858 138.393 302.154 138.041C302.502 137.633 302.85 137.241 303.206 136.869C303.306 136.765 303.41 136.661 303.514 136.557C303.722 136.353 303.93 136.153 304.138 135.961C304.246 135.865 304.35 135.773 304.457 135.677C304.565 135.585 304.673 135.493 304.777 135.405C304.941 135.273 305.105 135.141 305.269 135.017C305.325 134.973 305.381 134.934 305.437 134.894C305.473 134.866 305.509 134.842 305.545 134.814C305.685 134.714 305.825 134.618 305.965 134.526C306.077 134.454 306.185 134.382 306.301 134.31C306.357 134.274 306.417 134.238 306.477 134.202C306.537 134.166 306.597 134.13 306.657 134.094C306.717 134.062 306.777 134.026 306.837 133.994C306.957 133.93 307.077 133.866 307.197 133.802C307.325 133.738 307.449 133.674 307.581 133.614C307.645 133.586 307.709 133.554 307.773 133.526L307.965 133.442C308.029 133.414 308.093 133.386 308.161 133.358C308.229 133.33 308.293 133.306 308.361 133.278C308.42 133.254 308.48 133.23 308.544 133.206C308.616 133.178 308.688 133.15 308.76 133.126C308.808 133.11 308.856 133.09 308.908 133.074C308.948 133.058 308.988 133.046 309.028 133.034C309.128 132.998 309.232 132.97 309.336 132.934C309.372 132.922 309.408 132.914 309.448 132.902C309.496 132.886 309.548 132.874 309.596 132.858C309.672 132.838 309.748 132.814 309.824 132.794C309.892 132.774 309.96 132.758 310.028 132.742C310.32 132.67 310.62 132.606 310.924 132.55C311.012 132.534 311.104 132.518 311.192 132.502C311.192 132.466 311.192 132.43 311.192 132.394C311.484 132.378 311.772 132.362 312.064 132.342C312.263 132.33 312.463 132.318 312.663 132.302C312.755 132.298 312.843 132.29 312.935 132.282H312.943C313.099 132.262 313.259 132.238 313.415 132.218C313.947 132.146 314.479 132.074 315.007 132.002C315.351 131.954 315.699 131.91 316.043 131.858C316.306 131.822 316.57 131.786 316.834 131.746C317.262 131.686 317.686 131.626 318.114 131.558C318.286 131.534 318.458 131.506 318.63 131.478C318.802 131.45 318.974 131.426 319.146 131.398C319.338 131.37 319.53 131.338 319.722 131.306C319.874 131.282 320.026 131.258 320.177 131.23C320.693 131.146 321.205 131.05 321.721 130.955C321.893 130.923 322.065 130.891 322.233 130.855C322.573 130.791 322.917 130.719 323.253 130.647C323.593 130.575 323.933 130.503 324.272 130.423C325.288 130.191 326.3 129.927 327.304 129.623C327.972 129.423 328.635 129.207 329.295 128.971C329.723 128.827 330.155 128.691 330.587 128.559C330.731 128.515 330.875 128.471 331.019 128.427C331.087 128.407 331.151 128.387 331.219 128.367C331.219 128.367 331.223 128.367 331.227 128.367C331.899 128.083 332.566 127.779 333.226 127.451C333.446 127.343 333.666 127.231 333.886 127.119L333.846 127.103ZM347.075 92.0764C349.782 101.07 351.042 111.348 346.727 120.041C342.252 128.151 334.302 132.574 325.488 134.49C321.725 135.569 317.814 135.961 313.955 136.533C311.64 136.877 309.124 136.933 307.277 138.573C303.942 141.968 301.29 145.963 298.615 149.886C296.056 153.161 294.36 158.02 290.065 159.327C285.574 160.175 285.166 154.521 285.01 151.353C284.791 148.47 284.691 145.575 284.439 142.692C284.307 136.009 279.296 137.937 274.641 137.865C269.862 137.969 265.559 137.629 260.609 137.469C257.309 137.361 253.626 136.813 250.275 136.097C250.059 136.057 249.819 136.029 249.575 135.985C247.488 135.681 245.413 135.281 243.357 134.754C234.459 132.862 226.425 128.435 221.915 120.261C217.6 111.571 218.863 101.29 221.567 92.2964C222.538 89.0812 223.826 85.926 225.71 83.1307C228.609 78.9798 232.356 75.2567 236.863 72.8973C240.078 71.3337 243.517 70.246 247.012 69.5262C257.897 67.9106 268.975 68.4784 279.96 68.5904H279.98C281.863 68.5304 283.747 68.4504 285.63 68.3864C297.611 68.3784 309.732 67.5387 321.621 69.3022C325.116 70.018 328.555 71.1098 331.771 72.6734C336.281 75.0368 340.024 78.7598 342.924 82.9068C344.807 85.702 346.091 88.8612 347.067 92.0764H347.075Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M343.989 101.502C345.505 112.303 343.621 121.057 333.844 127.103C333.624 127.219 333.408 127.327 333.188 127.439C333.064 127.499 332.94 127.559 332.812 127.619C332.716 127.667 332.62 127.711 332.52 127.755C332.3 127.859 332.076 127.963 331.852 128.063C331.628 128.163 331.404 128.259 331.18 128.355C331.18 128.355 331.18 128.355 331.176 128.355C331.113 128.375 331.049 128.395 330.985 128.415C330.841 128.459 330.697 128.503 330.553 128.547C330.337 128.611 330.121 128.679 329.905 128.747C329.689 128.815 329.473 128.883 329.261 128.955C328.601 129.191 327.937 129.407 327.269 129.607C327.102 129.655 326.934 129.707 326.766 129.755C326.098 129.947 325.422 130.122 324.746 130.286C324.574 130.326 324.406 130.366 324.238 130.406C323.898 130.486 323.558 130.558 323.218 130.63C322.879 130.702 322.539 130.774 322.199 130.838C322.027 130.87 321.855 130.902 321.687 130.938C321.343 131.002 321.003 131.066 320.659 131.122C319.631 131.302 318.596 131.466 317.564 131.614C317.392 131.638 317.22 131.666 317.048 131.69C316.704 131.738 316.356 131.79 316.012 131.838C315.668 131.886 315.321 131.934 314.977 131.982C314.393 132.062 313.813 132.138 313.233 132.222C313.125 132.238 313.013 132.25 312.905 132.266C312.613 132.286 312.325 132.306 312.033 132.322C311.741 132.338 311.453 132.358 311.162 132.37C311.162 132.406 311.162 132.442 311.162 132.478C311.074 132.494 310.982 132.506 310.898 132.526C310.59 132.582 310.29 132.646 310.002 132.718C309.934 132.734 309.866 132.75 309.798 132.77C309.722 132.79 309.646 132.81 309.57 132.834C309.53 132.842 309.49 132.854 309.45 132.87C309.394 132.886 309.334 132.902 309.278 132.922C309.186 132.95 309.098 132.978 309.006 133.01C308.966 133.022 308.926 133.034 308.886 133.05C308.838 133.066 308.786 133.082 308.738 133.102C308.666 133.126 308.594 133.15 308.522 133.182C308.458 133.202 308.398 133.226 308.338 133.254C308.27 133.278 308.206 133.306 308.138 133.334C308.074 133.358 308.006 133.386 307.942 133.418C307.878 133.446 307.814 133.474 307.75 133.502C307.686 133.53 307.622 133.558 307.558 133.59C307.419 133.654 307.279 133.722 307.143 133.794C307.035 133.85 306.923 133.91 306.815 133.969C306.755 134.001 306.695 134.033 306.635 134.069C306.575 134.105 306.515 134.141 306.455 134.177C306.395 134.209 306.335 134.245 306.279 134.285C306.223 134.317 306.167 134.353 306.111 134.389C306.055 134.425 305.999 134.461 305.943 134.497C305.807 134.585 305.675 134.677 305.543 134.769C305.531 134.777 305.523 134.785 305.511 134.793C305.479 134.813 305.447 134.837 305.419 134.861C305.363 134.901 305.307 134.941 305.251 134.985C305.167 135.045 305.087 135.109 305.003 135.177C304.919 135.241 304.839 135.305 304.759 135.373C304.651 135.461 304.543 135.553 304.439 135.645C304.331 135.737 304.223 135.829 304.119 135.929C303.907 136.121 303.699 136.317 303.496 136.525C303.392 136.625 303.288 136.733 303.188 136.837C303.096 136.929 303.008 137.025 302.924 137.121C302.656 137.405 302.396 137.701 302.14 138.008C302.064 138.096 301.988 138.184 301.92 138.272C301.844 138.36 301.768 138.452 301.7 138.544C301.548 138.728 301.404 138.912 301.256 139.104C301.204 139.168 301.156 139.232 301.108 139.296C301.056 139.36 301.008 139.424 300.96 139.488C300.112 140.52 299.297 141.58 298.513 142.659C298.289 142.967 298.065 143.279 297.845 143.587C297.513 144.055 297.185 144.523 296.861 144.995C295.833 146.486 294.83 147.998 293.818 149.502C293.674 149.721 293.526 149.937 293.382 150.153C292.774 151.053 292.158 151.953 291.535 152.837C291.379 153.057 291.219 153.281 291.063 153.501C291.015 153.569 290.963 153.636 290.915 153.704C290.743 153.944 290.563 154.188 290.387 154.424C290.347 154.244 290.307 154.068 290.271 153.888C290.239 153.744 290.211 153.597 290.187 153.453C290.155 153.289 290.127 153.129 290.103 152.965C290.079 152.813 290.055 152.665 290.031 152.517C289.931 151.853 289.851 151.181 289.791 150.509C289.771 150.261 289.747 150.017 289.727 149.769C289.707 149.522 289.691 149.274 289.675 149.026C289.655 148.698 289.635 148.366 289.619 148.034C289.607 147.786 289.595 147.538 289.583 147.29C289.527 146.046 289.487 144.807 289.415 143.567C289.407 143.427 289.399 143.287 289.391 143.151C289.347 142.487 289.295 141.831 289.227 141.172C289.215 141.068 289.207 140.964 289.191 140.86C289.171 140.66 289.147 140.464 289.119 140.268C289.111 140.188 289.099 140.108 289.087 140.028C289.075 139.94 289.063 139.852 289.047 139.764C289.035 139.68 289.023 139.592 289.007 139.508C288.987 139.384 288.967 139.26 288.943 139.136C288.915 138.972 288.887 138.812 288.855 138.648C288.767 138.328 288.671 138.024 288.563 137.741C288.491 137.549 288.415 137.369 288.335 137.193C288.255 137.017 288.171 136.849 288.079 136.689C288.035 136.609 287.987 136.529 287.943 136.453C287.843 136.289 287.744 136.137 287.636 135.989C287.604 135.945 287.572 135.901 287.536 135.857C287.516 135.829 287.496 135.805 287.476 135.777C287.376 135.653 287.276 135.533 287.168 135.417C287.112 135.357 287.056 135.297 286.996 135.237C286.772 135.017 286.536 134.813 286.288 134.637C286.264 134.617 286.24 134.601 286.212 134.581C286.168 134.553 286.128 134.525 286.084 134.493C286.012 134.445 285.936 134.397 285.86 134.353C285.792 134.309 285.724 134.273 285.652 134.233C285.604 134.205 285.552 134.177 285.5 134.153C285.468 134.133 285.436 134.117 285.4 134.101C285.084 133.942 284.752 133.81 284.408 133.694C284.368 133.678 284.324 133.666 284.284 133.654C284.096 133.594 283.905 133.542 283.709 133.498C283.661 133.486 283.613 133.474 283.565 133.462C283.425 133.43 283.285 133.402 283.145 133.378C282.809 133.302 282.449 133.238 282.081 133.178C282.025 133.17 281.965 133.158 281.909 133.15C281.121 133.03 280.293 132.942 279.538 132.878C279.47 132.87 279.402 132.866 279.334 132.862C278.134 132.77 277.15 132.746 276.862 132.766C273.275 132.758 269.688 132.794 266.101 132.726C265.601 132.714 265.105 132.718 264.609 132.726C264.465 132.726 264.325 132.734 264.186 132.738C263.85 132.746 263.514 132.758 263.182 132.774H263.178C261.558 132.746 259.931 132.698 258.299 132.622C258.123 132.614 257.947 132.606 257.771 132.594C257.435 132.578 257.099 132.558 256.759 132.538C256.615 132.53 256.475 132.518 256.332 132.51C255.724 132.47 255.116 132.426 254.508 132.374C254.204 132.346 253.9 132.322 253.596 132.294C253.324 132.266 253.052 132.242 252.78 132.214C252.748 132.214 252.72 132.206 252.688 132.206C252.445 132.182 252.205 132.154 251.965 132.126C251.753 132.102 251.541 132.078 251.329 132.05C251.097 132.022 250.861 131.99 250.629 131.958C250.593 131.958 250.557 131.95 250.521 131.942C250.337 131.918 250.153 131.894 249.969 131.866C248.25 131.622 246.546 131.31 244.862 130.918C244.635 130.866 244.403 130.81 244.175 130.754C243.883 130.682 243.591 130.606 243.299 130.53C243.151 130.49 243.007 130.45 242.863 130.41C242.627 130.346 242.391 130.278 242.159 130.21C242.043 130.174 241.923 130.138 241.807 130.106C241.703 130.074 241.603 130.042 241.499 130.014C241.375 129.975 241.251 129.935 241.127 129.899C240.983 129.855 240.839 129.807 240.7 129.759C240.412 129.663 240.128 129.567 239.844 129.467C239.708 129.419 239.572 129.371 239.432 129.319C239.144 129.211 238.852 129.103 238.568 128.991C238.428 128.935 238.288 128.879 238.148 128.823C238.004 128.767 237.864 128.707 237.724 128.651C237.584 128.595 237.444 128.535 237.304 128.475C237.024 128.355 236.749 128.231 236.473 128.103C236.333 128.039 236.197 127.975 236.057 127.911C235.641 127.715 235.233 127.511 234.825 127.303C234.701 127.227 234.581 127.151 234.461 127.075C234.341 126.999 234.221 126.923 234.105 126.843C233.989 126.767 233.873 126.687 233.757 126.611C233.529 126.455 233.305 126.299 233.085 126.139C232.973 126.06 232.862 125.976 232.754 125.896C232.538 125.732 232.326 125.568 232.118 125.404C231.91 125.24 231.71 125.072 231.51 124.904C231.41 124.82 231.314 124.736 231.218 124.652C231.026 124.48 230.838 124.308 230.654 124.136C230.47 123.964 230.29 123.788 230.118 123.612C229.506 122.992 228.95 122.356 228.443 121.697C228.371 121.605 228.299 121.509 228.227 121.413C228.167 121.329 228.107 121.249 228.047 121.165C227.831 120.865 227.627 120.565 227.431 120.257C227.371 120.157 227.311 120.061 227.251 119.965C227.191 119.869 227.131 119.765 227.075 119.669C227.015 119.569 226.959 119.469 226.903 119.369C226.851 119.277 226.799 119.181 226.747 119.085C226.687 118.973 226.631 118.865 226.571 118.753C226.523 118.653 226.471 118.553 226.423 118.457C226.371 118.353 226.323 118.25 226.275 118.15C226.215 118.022 226.155 117.894 226.099 117.766C225.971 117.478 225.851 117.186 225.739 116.894C225.659 116.678 225.579 116.466 225.503 116.25C225.467 116.142 225.431 116.034 225.395 115.93V115.922C225.359 115.814 225.327 115.71 225.295 115.602C225.259 115.494 225.227 115.382 225.195 115.274C225.163 115.162 225.131 115.054 225.099 114.942C225.071 114.83 225.039 114.714 225.007 114.598C224.952 114.378 224.9 114.155 224.848 113.935C224.776 113.607 224.708 113.279 224.648 112.951C224.6 112.691 224.56 112.427 224.52 112.159C224.508 112.075 224.496 111.987 224.484 111.903C224.448 111.643 224.416 111.379 224.388 111.111C224.376 111.007 224.368 110.899 224.356 110.795C224.344 110.679 224.336 110.563 224.324 110.447C224.316 110.324 224.304 110.2 224.296 110.076C224.288 109.968 224.28 109.86 224.276 109.748C224.268 109.616 224.26 109.48 224.256 109.348C224.252 109.228 224.244 109.104 224.24 108.98C224.232 108.788 224.228 108.592 224.224 108.396C224.224 108.316 224.224 108.232 224.224 108.152C224.208 106.101 224.376 103.953 224.688 101.718C225.775 95.4113 227.427 88.885 231.45 83.7663C231.538 83.6583 231.63 83.5463 231.722 83.4384C231.814 83.3304 231.906 83.2224 231.998 83.1144C232.09 83.0065 232.182 82.8985 232.278 82.7945C232.462 82.5786 232.654 82.3666 232.85 82.1547C232.929 82.0667 233.009 81.9787 233.093 81.8908C233.125 81.8548 233.157 81.8188 233.193 81.7828C233.265 81.7028 233.341 81.6268 233.417 81.5468C233.421 81.5388 233.425 81.5348 233.433 81.5308C233.657 81.2989 233.881 81.071 234.113 80.843C234.133 80.823 234.153 80.803 234.173 80.787C234.293 80.6671 234.417 80.5511 234.541 80.4311C234.541 80.4311 234.545 80.4271 234.549 80.4231C234.685 80.2952 234.821 80.1632 234.961 80.0392C235.077 79.9352 235.189 79.8313 235.305 79.7313C235.385 79.6593 235.465 79.5873 235.545 79.5194C235.641 79.4354 235.737 79.3514 235.833 79.2714C235.969 79.1554 236.109 79.0395 236.249 78.9235C236.541 78.6836 236.84 78.4516 237.144 78.2237C237.448 77.9957 237.756 77.7758 238.068 77.5599C238.2 77.4759 238.332 77.3959 238.468 77.3159C238.76 77.144 239.052 76.972 239.348 76.812C239.412 76.7761 239.472 76.7441 239.536 76.7121C239.812 76.5641 240.092 76.4201 240.372 76.2842C240.496 76.2202 240.62 76.1642 240.743 76.1042C240.939 76.0122 241.139 75.9203 241.339 75.8323C241.467 75.7763 241.595 75.7203 241.723 75.6643C241.895 75.5924 242.063 75.5204 242.235 75.4524C242.375 75.3964 242.515 75.3404 242.655 75.2884C242.687 75.2764 242.719 75.2604 242.755 75.2484C242.899 75.1925 243.047 75.1365 243.195 75.0845C243.519 74.9645 243.847 74.8525 244.175 74.7446C244.667 74.5846 245.166 74.4327 245.666 74.2967C246.002 74.2047 246.338 74.1167 246.674 74.0328C247.01 73.9488 247.35 73.8728 247.69 73.8008C247.894 73.7568 248.098 73.7168 248.298 73.6768C248.338 73.6688 248.378 73.6608 248.418 73.6528C248.57 73.6249 248.717 73.5969 248.865 73.5689C248.925 73.5569 248.985 73.5489 249.045 73.5369C249.193 73.5089 249.341 73.4849 249.489 73.4609C249.741 73.4169 249.993 73.3809 250.245 73.3409C250.401 73.3169 250.561 73.2969 250.717 73.2769C250.817 73.261 250.917 73.249 251.017 73.237C251.145 73.221 251.273 73.205 251.405 73.189C252.221 73.093 253.04 73.021 253.852 72.969C254.268 72.945 254.688 72.921 255.104 72.897C255.204 72.893 255.304 72.889 255.404 72.881C255.824 72.8611 256.24 72.8371 256.659 72.8211H256.667C257.603 72.7771 258.535 72.7411 259.467 72.7131C259.939 72.6971 260.41 72.6851 260.882 72.6731C261.346 72.6611 261.81 72.6491 262.278 72.6411C263.526 72.6131 264.777 72.5971 266.025 72.5891C266.505 72.5851 266.981 72.5811 267.461 72.5811C269.58 72.5731 271.7 72.5811 273.815 72.6051C273.835 72.6051 273.851 72.6051 273.871 72.6051C274.291 72.6251 274.715 72.6451 275.135 72.6531C276.366 72.6891 277.602 72.6891 278.838 72.6691C280.097 72.6891 281.353 72.7131 282.613 72.7331C283.869 72.7531 285.128 72.7771 286.384 72.7971C286.708 72.8091 287.036 72.8211 287.364 72.8291C287.508 72.8331 287.648 72.8371 287.792 72.8411C287.919 72.8411 288.051 72.8371 288.183 72.8331C288.383 72.8291 288.587 72.8251 288.787 72.8211C289.015 72.8171 289.247 72.8131 289.479 72.8131C289.695 72.8131 289.907 72.8131 290.123 72.8211C290.479 72.8251 290.839 72.8331 291.195 72.8411C291.259 72.8411 291.323 72.8411 291.391 72.8411C291.723 72.8491 292.058 72.8491 292.39 72.8531C292.722 72.8611 293.058 72.8731 293.39 72.8771H293.406C293.698 72.8771 293.994 72.881 294.29 72.885C294.602 72.885 294.918 72.889 295.23 72.893C295.817 72.901 296.409 72.909 296.997 72.909C297.645 72.909 298.297 72.917 298.945 72.933C299.629 72.949 300.308 72.957 300.992 72.961C302.172 72.961 303.348 72.961 304.527 72.989C305.055 73.001 305.583 73.033 306.111 73.053C306.643 73.069 307.175 73.085 307.706 73.109C309.058 73.169 310.414 73.225 311.765 73.3009C312.393 73.3369 313.021 73.3769 313.649 73.4129C313.993 73.4329 314.329 73.4609 314.673 73.4849C314.993 73.5049 315.313 73.5209 315.632 73.5449C316.288 73.5929 316.944 73.6608 317.6 73.7168C318.24 73.7768 318.872 73.8688 319.507 73.9648C320.107 74.0568 320.707 74.1487 321.307 74.2607C321.843 74.3607 322.387 74.4566 322.923 74.5686C323.015 74.5886 323.103 74.6086 323.195 74.6286C323.278 74.6486 323.366 74.6686 323.454 74.6926C323.494 74.7046 323.538 74.7126 323.578 74.7246C323.642 74.7406 323.702 74.7566 323.766 74.7726C323.838 74.7926 323.91 74.8126 323.986 74.8326C324.19 74.8925 324.394 74.9525 324.594 75.0165C324.666 75.0405 324.738 75.0645 324.81 75.0885C325.022 75.1605 325.234 75.2324 325.446 75.3044L325.558 75.3404C325.594 75.3524 325.634 75.3644 325.67 75.3764C325.894 75.4484 326.114 75.5284 326.334 75.6124C326.546 75.6923 326.758 75.7763 326.966 75.8643C327.118 75.9123 327.269 75.9643 327.417 76.0162C327.569 76.0682 327.717 76.1242 327.865 76.1762C328.365 76.3602 328.857 76.5641 329.345 76.7841C329.481 76.848 329.613 76.912 329.745 76.98C329.881 77.044 330.009 77.116 330.141 77.184C330.249 77.2399 330.353 77.2999 330.461 77.3599C330.509 77.3839 330.553 77.4079 330.601 77.4399C330.705 77.4999 330.809 77.5599 330.913 77.6238C330.913 77.6238 330.921 77.6238 330.921 77.6278C330.989 77.6678 331.057 77.7078 331.12 77.7518C331.408 77.9278 331.692 78.1157 331.972 78.3037C332.156 78.4476 332.344 78.5956 332.524 78.7476C332.652 78.8515 332.772 78.9555 332.896 79.0595C333.04 79.1794 333.184 79.3074 333.324 79.4314C333.608 79.6833 333.888 79.9393 334.16 80.1992C334.364 80.3911 334.568 80.5911 334.764 80.791C334.844 80.867 334.92 80.947 334.996 81.023C335.783 81.8268 336.531 82.6666 337.243 83.5383C337.371 83.7023 337.495 83.8663 337.619 84.0302C337.795 84.2662 337.963 84.5021 338.131 84.746C338.307 85.002 338.479 85.2619 338.643 85.5218C338.751 85.6938 338.859 85.8657 338.962 86.0377C339.066 86.2097 339.17 86.3856 339.27 86.5576C339.318 86.6415 339.37 86.7335 339.418 86.8215C339.466 86.9095 339.514 86.9975 339.562 87.0854C339.658 87.2614 339.754 87.4413 339.846 87.6213C339.89 87.7093 339.938 87.8012 339.982 87.8892C340.07 88.0692 340.162 88.2491 340.246 88.4331C340.33 88.613 340.418 88.797 340.502 88.9809C340.542 89.0729 340.586 89.1649 340.626 89.2569C340.706 89.4408 340.786 89.6248 340.866 89.8127C341.158 90.5086 341.43 91.2164 341.678 91.9322C341.706 92.0162 341.734 92.0962 341.762 92.1761C341.914 92.624 342.058 93.0719 342.198 93.5238C342.246 93.6837 342.294 93.8477 342.342 94.0077C342.382 94.1436 342.422 94.2796 342.462 94.4196C342.542 94.7035 342.618 94.9914 342.698 95.2793C342.981 96.3591 343.229 97.4468 343.453 98.5345C343.473 98.6345 343.497 98.7345 343.513 98.8304C343.553 99.0304 343.593 99.2263 343.633 99.4263C343.657 99.5423 343.677 99.6622 343.701 99.7782C343.733 99.9582 343.769 100.134 343.801 100.314C343.873 100.71 343.945 101.106 344.013 101.498L343.989 101.502Z">
    </path>
    <path
      android:fillColor="#FFFFA946"
      android:pathData="M59.5177 17.016C57.5902 23.4184 56.6904 30.7405 59.7657 36.9309C62.9529 42.7055 68.6114 45.8567 74.8898 47.2203C77.5691 47.9921 80.3524 48.268 83.1037 48.6759C84.7553 48.9199 86.5428 48.9639 87.8585 50.1276C90.2339 52.543 92.1214 55.3902 94.0249 58.1855C95.8485 60.5169 97.0522 63.976 100.111 64.9078C103.311 65.5156 103.603 61.4847 103.71 59.2293C103.87 57.1738 103.938 55.1143 104.118 53.0588C104.214 48.3 107.781 49.6717 111.097 49.6237C114.5 49.6997 117.567 49.4557 121.09 49.3438C123.437 49.2678 126.061 48.8759 128.448 48.368C128.604 48.336 128.776 48.32 128.944 48.288C130.432 48.0721 131.911 47.7882 133.375 47.4123C139.709 46.0646 145.432 42.9094 148.647 37.0909C151.718 30.9005 150.822 23.5823 148.895 17.176C148.203 14.8885 147.287 12.6371 145.948 10.6456C143.88 7.69037 141.217 5.03905 138.006 3.35547C135.718 2.24376 133.267 1.46796 130.776 0.956085C123.034 -0.191622 115.156 0.208276 107.342 0.292254C105.986 0.248266 104.63 0.19228 103.275 0.144292C94.7448 0.136294 86.111 -0.459554 77.6411 0.796126C75.1497 1.308 72.7024 2.0838 70.411 3.19552C67.1998 4.87909 64.5325 7.53041 62.469 10.4857C61.1293 12.4772 60.2136 14.7246 59.5217 17.016H59.5177Z">
    </path>
    <path
      android:fillColor="#FFFF6C4C"
      android:pathData="M271.075 97.1921C271.531 95.2007 269.976 95.1927 268.992 96.5243C267.412 98.3479 267.384 100.879 267.828 103.135C269.192 101.343 270.463 99.3756 271.075 97.1921ZM288.411 97.628C288.835 96.2284 288.167 94.3809 286.747 96.0764C284.968 98.2639 284.764 101.319 285.124 104.018C286.615 102.135 287.839 99.9754 288.411 97.628ZM302.339 98.7118C302.575 97.1881 301.915 96.8242 300.668 97.684C300.024 98.1879 299.54 98.8677 299.152 99.5795C298.228 101.575 298.284 103.946 299.08 105.978C300.692 103.862 301.999 101.379 302.339 98.7158V98.7118ZM314.228 105.57C315.16 105.758 315.52 106.77 315.384 107.625C315.256 108.593 314.54 109.269 313.784 109.813C312.249 111.033 310.565 112.092 308.69 112.696C305.287 113.636 301.248 113.584 298.296 111.449C296.197 112.868 293.718 113.804 291.162 113.788C288.335 113.72 285.748 112.068 283.824 110.101C278.505 114.208 270.731 115.555 266.277 109.517C261.614 112.9 255.835 114.6 250.581 111.461C249.761 110.989 249.017 110.405 248.281 109.817C247.973 109.577 247.681 109.341 247.553 108.945C247.289 108.129 247.533 107.158 248.217 106.614C249.169 105.798 250.109 106.414 250.976 106.994C251.444 107.274 251.908 107.566 252.384 107.825C253.548 108.441 254.811 108.825 256.111 109.005C259.234 109.333 262.23 107.877 264.729 106.138C263.429 101.851 263.801 96.8682 266.988 93.4931C270.092 89.846 275.126 91.2857 274.678 96.3604C274.303 100.103 271.711 103.982 269.304 106.786C272.643 110.921 278.202 109.737 282.001 106.922C280.449 101.867 281.917 92.7573 287.835 91.2697C289.591 90.9697 291.21 92.2774 291.762 93.885C293.114 98.2399 289.699 104.082 286.899 107.302C289.651 109.865 292.634 110.357 295.957 108.529C293.586 103.231 295.301 95.2566 301.248 93.2332C305.139 92.3174 306.406 96.0045 305.778 99.1956C305.223 102.587 303.619 105.746 301.552 108.449C303.819 109.405 306.502 109.285 308.814 108.525C309.761 108.153 310.625 107.602 311.449 107.014C312.313 106.442 313.073 105.366 314.224 105.578L314.228 105.57Z">
    </path>
    <path
      android:fillColor="#FF034F46"
      android:pathData="M91.1382 155.628C93.0657 162.034 93.9655 169.353 90.8902 175.543C87.6791 181.362 81.9565 184.517 75.6181 185.864C74.1545 186.24 72.6749 186.524 71.1872 186.74C71.0153 186.772 70.8433 186.788 70.6914 186.82C68.308 187.328 65.6807 187.72 63.3333 187.796C59.8061 187.912 56.7429 188.152 53.3358 188.076C50.0206 188.124 46.4535 186.756 46.3576 191.511C46.1776 193.562 46.1096 195.626 45.9497 197.681C45.8377 199.937 45.5498 203.964 42.3506 203.36C39.2954 202.428 38.0877 198.969 36.2641 196.638C34.3566 193.846 32.4731 190.995 30.0977 188.58C28.782 187.416 26.9905 187.372 25.3429 187.128C22.5916 186.72 19.8083 186.444 17.129 185.672C10.8506 184.309 5.19206 181.158 2.00487 175.383C-1.06635 169.193 -0.16658 161.871 1.75693 155.468C2.45275 153.177 3.36452 150.929 4.70818 148.938C6.77565 145.983 9.44297 143.331 12.6542 141.648C14.9416 140.536 17.3929 139.76 19.8803 139.248C28.3502 137.993 36.98 138.588 45.5138 138.596C46.8694 138.644 48.2251 138.7 49.5808 138.744C57.3948 138.66 65.2728 138.261 73.0148 139.408C75.5062 139.916 77.9535 140.696 80.2409 141.808C83.4521 143.487 86.1195 146.143 88.1869 149.098C89.5266 151.089 90.4423 153.337 91.1382 155.624V155.628Z">
    </path>
    <path
      android:fillColor="#FF1A1A1A"
      android:pathData="M91.2719 26.8497C89.2764 26.8337 87.2809 26.8218 85.2894 26.7698C84.3097 26.7418 83.3299 26.7098 82.3462 26.6698C81.9063 26.6538 81.4664 26.6338 81.0265 26.5938C80.5466 26.5498 80.0668 26.3859 79.7428 26.01C79.027 25.1822 79.4509 23.8465 80.2027 23.2027C80.8026 22.6868 81.5384 22.6028 82.2862 22.5508C83.03 22.4949 83.7778 22.4629 84.5216 22.4229C85.9373 22.3469 87.3489 22.2949 88.7645 22.2509C91.9277 22.1509 95.0949 22.079 98.2581 22.031C104.021 21.943 109.783 21.895 115.542 21.823C117.033 21.803 118.525 21.787 120.021 21.775C120.876 21.767 121.736 21.759 122.592 21.751C122.752 21.751 122.912 21.751 123.076 21.751C123.368 21.751 123.668 21.759 123.96 21.743C124.04 21.731 124.12 21.7271 124.188 21.7271C124.707 21.7271 125.191 21.927 125.531 22.3229C125.955 22.8188 126.071 23.5146 125.975 24.1464C125.795 25.3541 124.755 26.6538 123.44 26.6538C123.384 26.6538 123.332 26.6538 123.284 26.6458C122.972 26.6378 122.66 26.6498 122.348 26.6538C121.708 26.6578 121.068 26.6658 120.432 26.6738C119.321 26.6858 118.209 26.6938 117.097 26.7058C114.422 26.7298 111.751 26.7498 109.079 26.7738C104.401 26.8138 99.7218 26.8617 95.0429 26.8617C93.7833 26.8617 92.5236 26.8617 91.2639 26.8497H91.2719ZM123.144 26.6338C123.168 26.6338 123.192 26.6338 123.216 26.6378C122.996 26.6098 122.796 26.5378 122.576 26.4419C122.668 26.4858 122.764 26.5258 122.856 26.5658C122.952 26.5898 123.052 26.6098 123.148 26.6338H123.144Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M23.8706 165.146C21.9991 163.035 25.2463 158.8 27.5377 161.031C29.0173 162.699 27.2978 165.694 25.3822 165.774C24.8744 165.794 24.3505 165.61 23.8706 165.142V165.146Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M36.9358 165.946C35.0563 163.83 38.3155 159.583 40.6069 161.823C42.0905 163.494 40.3709 166.498 38.4514 166.578C37.9436 166.598 37.4197 166.414 36.9358 165.946Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M49.8108 166.426C47.9313 164.306 51.1904 160.059 53.4858 162.299C54.9735 163.974 53.2499 166.978 51.3264 167.058C50.8145 167.078 50.2907 166.894 49.8108 166.426Z">
    </path>
    <path
      android:fillColor="#FFFFFFEB"
      android:pathData="M63.0478 167.178C61.1603 165.055 64.4315 160.796 66.7309 163.039C68.2225 164.719 66.4909 167.73 64.5634 167.81C64.0515 167.83 63.5277 167.646 63.0438 167.178H63.0478Z">
    </path>
  </group>
</vector>
```

## res/drawable/ic_overflow.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="48dp"
  android:width="48dp"
  android:viewportWidth="56.0"
  android:viewportHeight="56.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M28,26 L28,26 Q30,26,30,28 L30,28 Q30,30,28,30 L28,30 Q26,30,26,28 L26,28 Q26,26,28,26 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M22,26 L22,26 Q24,26,24,28 L24,28 Q24,30,22,30 L22,30 Q20,30,20,28 L20,28 Q20,26,22,26 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M34,26 L34,26 Q36,26,36,28 L36,28 Q36,30,34,30 L34,30 Q32,30,32,28 L32,28 Q32,26,34,26 Z">
  </path>
</vector>
```

## res/drawable/ic_privacy_lock.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="29dp"
  android:width="22dp"
  android:viewportWidth="22.0"
  android:viewportHeight="29.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M9.54545,24.5455 L12.2727,24.5455 L12.2727,20.4545 L16.3636,20.4545 L16.3636,17.7273 L12.2727,17.7273 L12.2727,13.6364 L9.54545,13.6364 L9.54545,17.7273 L5.45455,17.7273 L5.45455,20.4545 L9.54545,20.4545 L9.54545,24.5455 Z M2.72727,28.6364 C1.97727,28.6364,1.33523,28.3693,0.801136,27.8352 C0.267045,27.3011,0,26.6591,0,25.9091 L0,12.2727 C0,11.5227,0.267045,10.8807,0.801136,10.3466 C1.33523,9.8125,1.97727,9.54545,2.72727,9.54545 L4.09091,9.54545 L4.09091,6.81818 C4.09091,4.93182,4.75568,3.32386,6.08523,1.99432 C7.41477,0.664773,9.02273,0,10.9091,0 C12.7955,0,14.4034,0.664773,15.733,1.99432 C17.0625,3.32386,17.7273,4.93182,17.7273,6.81818 L17.7273,9.54545 L19.0909,9.54545 C19.8409,9.54545,20.483,9.8125,21.017,10.3466 C21.5511,10.8807,21.8182,11.5227,21.8182,12.2727 L21.8182,25.9091 C21.8182,26.6591,21.5511,27.3011,21.017,27.8352 C20.483,28.3693,19.8409,28.6364,19.0909,28.6364 L2.72727,28.6364 Z M2.72727,25.9091 L19.0909,25.9091 L19.0909,12.2727 L2.72727,12.2727 L2.72727,25.9091 Z M6.81818,9.54545 L15,9.54545 L15,6.81818 C15,5.68182,14.6023,4.71591,13.8068,3.92045 C13.0114,3.125,12.0455,2.72727,10.9091,2.72727 C9.77273,2.72727,8.80682,3.125,8.01136,3.92045 C7.21591,4.71591,6.81818,5.68182,6.81818,6.81818 L6.81818,9.54545 Z">
  </path>
</vector>
```

## res/drawable/ic_report.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="20.0"
  android:viewportHeight="20.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M4.16669 17.5V3.33337H11.6667L12 5.00004H16.6667V13.3334H10.8334L10.5 11.6667H5.83335V17.5H4.16669ZM12.2084 11.6667H15V6.66671H10.625L10.2917 5.00004H5.83335V10H11.875L12.2084 11.6667Z">
  </path>
</vector>
```

## res/drawable/ic_restart_onboarding.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="40dp"
  android:width="40dp"
  android:viewportWidth="40.0"
  android:viewportHeight="40.0">
  <path
    android:fillColor="#FFEBE9EC"
    android:pathData="M10.6667,0 L29.3333,0 Q40,0,40,10.6667 L40,29.3333 Q40,40,29.3333,40 L10.6667,40 Q0,40,0,29.3333 L0,10.6667 Q0,0,10.6667,0 Z">
  </path>
  <path
    android:fillColor="#FF1D1B20"
    android:pathData="         M20,28.3333 C20.4722,28.3333,20.8681,28.1736,21.1875,27.8542 C21.5069,27.5347,21.6667,27.1389,21.6667,26.6667 C21.6667,26.1944,21.5069,25.7986,21.1875,25.4792 C20.8681,25.1597,20.4722,25,20,25 C19.5278,25,19.1319,25.1597,18.8125,25.4792 C18.4931,25.7986,18.3333,26.1944,18.3333,26.6667 C18.3333,27.1389,18.4931,27.5347,18.8125,27.8542 C19.1319,28.1736,19.5278,28.3333,20,28.3333 Z         M18.3333,21.6667 L21.6667,21.6667 L21.6667,11.6667 L18.3333,11.6667 L18.3333,21.6667 Z">
  </path>
</vector>
```

## res/drawable/ic_retry.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="20dp"
  android:width="20dp"
  android:viewportWidth="20.0"
  android:viewportHeight="20.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M10 16.6667C8.13893 16.6667 6.56254 16.0209 5.27087 14.7292C3.97921 13.4375 3.33337 11.8612 3.33337 10C3.33337 8.13893 3.97921 6.56254 5.27087 5.27087C6.56254 3.97921 8.13893 3.33337 10 3.33337C10.9584 3.33337 11.875 3.53129 12.75 3.92712C13.625 4.32296 14.375 4.88893 15 5.62504V3.33337H16.6667V9.16671H10.8334V7.50004H14.3334C13.8889 6.72226 13.2813 6.11115 12.5105 5.66671C11.7396 5.22226 10.9028 5.00004 10 5.00004C8.61115 5.00004 7.4306 5.48615 6.45837 6.45837C5.48615 7.4306 5.00004 8.61115 5.00004 10C5.00004 11.3889 5.48615 12.5695 6.45837 13.5417C7.4306 14.5139 8.61115 15 10 15C11.0695 15 12.0348 14.6945 12.8959 14.0834C13.757 13.4723 14.3612 12.6667 14.7084 11.6667H16.4584C16.0695 13.1389 15.2778 14.3403 14.0834 15.2709C12.8889 16.2014 11.5278 16.6667 10 16.6667Z">
  </path>
</vector>
```

## res/drawable/ic_retry_bubble.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="19dp"
  android:width="19dp"
  android:viewportWidth="19.0"
  android:viewportHeight="19.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M9.33366 18.6667C11.9392 18.6667 14.1462 17.7625 15.9545 15.9542C17.7628 14.1458 18.667 11.9389 18.667 9.33333C18.667 6.72778 17.7628 4.52083 15.9545 2.7125C14.1462 0.904167 11.9392 0 9.33366 0C7.99199 0 6.70866 0.277083 5.48366 0.83125C4.25866 1.38542 3.20866 2.17778 2.33366 3.20833V0H0.000324249V8.16667H8.16699V5.83333H3.26699C3.88921 4.74444 4.73991 3.88889 5.81907 3.26667C6.89824 2.64444 8.06977 2.33333 9.33366 2.33333C11.2781 2.33333 12.9309 3.01389 14.292 4.375C15.6531 5.73611 16.3337 7.38889 16.3337 9.33333C16.3337 11.2778 15.6531 12.9306 14.292 14.2917C12.9309 15.6528 11.2781 16.3333 9.33366 16.3333C7.83644 16.3333 6.48505 15.9056 5.27949 15.05C4.07394 14.1944 3.2281 13.0667 2.74199 11.6667H0.29199C0.836435 13.7278 1.94477 15.4097 3.61699 16.7125C5.28921 18.0153 7.19477 18.6667 9.33366 18.6667Z">
  </path>
</vector>
```

## res/drawable/ic_sb_account.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M5.85,17.1C6.7,16.45 7.65,15.938 8.7,15.563C9.75,15.188 10.85,15 12,15C13.15,15 14.25,15.188 15.3,15.563C16.35,15.938 17.3,16.45 18.15,17.1C18.733,16.417 19.188,15.642 19.513,14.775C19.837,13.908 20,12.983 20,12C20,9.783 19.221,7.896 17.663,6.338C16.104,4.779 14.217,4 12,4C9.783,4 7.896,4.779 6.338,6.338C4.779,7.896 4,9.783 4,12C4,12.983 4.162,13.908 4.488,14.775C4.813,15.642 5.267,16.417 5.85,17.1ZM12,13C11.017,13 10.188,12.663 9.512,11.988C8.837,11.313 8.5,10.483 8.5,9.5C8.5,8.517 8.837,7.688 9.512,7.012C10.188,6.338 11.017,6 12,6C12.983,6 13.813,6.338 14.488,7.012C15.163,7.688 15.5,8.517 15.5,9.5C15.5,10.483 15.163,11.313 14.488,11.988C13.813,12.663 12.983,13 12,13ZM12,22C10.617,22 9.317,21.737 8.1,21.212C6.883,20.688 5.825,19.975 4.925,19.075C4.025,18.175 3.313,17.117 2.787,15.9C2.263,14.683 2,13.383 2,12C2,10.617 2.263,9.317 2.787,8.1C3.313,6.883 4.025,5.825 4.925,4.925C5.825,4.025 6.883,3.313 8.1,2.787C9.317,2.263 10.617,2 12,2C13.383,2 14.683,2.263 15.9,2.787C17.117,3.313 18.175,4.025 19.075,4.925C19.975,5.825 20.688,6.883 21.212,8.1C21.737,9.317 22,10.617 22,12C22,13.383 21.737,14.683 21.212,15.9C20.688,17.117 19.975,18.175 19.075,19.075C18.175,19.975 17.117,20.688 15.9,21.212C14.683,21.737 13.383,22 12,22Z">
  </path>
</vector>
```

## res/drawable/ic_sb_feedback.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454D"
    android:pathData="M6,14H14V12H6V14ZM6,11H18V9H6V11ZM6,8H18V6H6V8ZM12,22L9.325,18H4C3.45,18 2.979,17.804 2.588,17.413C2.196,17.021 2,16.55 2,16V4C2,3.45 2.196,2.979 2.588,2.588C2.979,2.196 3.45,2 4,2H20C20.55,2 21.021,2.196 21.413,2.588C21.804,2.979 22,3.45 22,4V16C22,16.55 21.804,17.021 21.413,17.413C21.021,17.804 20.55,18 20,18H14.675L12,22ZM12,18.4L13.6,16H20V4H4V16H10.4L12,18.4Z">
  </path>
</vector>
```

## res/drawable/ic_sb_report.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454D"
    android:pathData="M12,22L9.325,18H4C3.45,18 2.979,17.804 2.588,17.413C2.196,17.021 2,16.55 2,16V4C2,3.45 2.196,2.979 2.588,2.588C2.979,2.196 3.45,2 4,2H20C20.55,2 21.021,2.196 21.413,2.588C21.804,2.979 22,3.45 22,4V16C22,16.55 21.804,17.021 21.413,17.413C21.021,17.804 20.55,18 20,18H14.675L12,22ZM12,18.4L13.6,16H20V4H4V16H10.4L12,18.4Z">
  </path>
  <path
    android:fillColor="#FF49454D"
    android:pathData="M12.712,14.713C12.521,14.904 12.283,15 12,15C11.717,15 11.479,14.904 11.288,14.713C11.096,14.521 11,14.283 11,14C11,13.717 11.096,13.479 11.288,13.288C11.479,13.096 11.717,13 12,13C12.283,13 12.521,13.096 12.712,13.288C12.904,13.479 13,13.717 13,14C13,14.283 12.904,14.521 12.712,14.713Z">
  </path>
  <path
    android:fillColor="#FF49454D"
    android:pathData="M13,11H11V5H13V11Z">
  </path>
</vector>
```

## res/drawable/ic_sb_settings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M10.125,22C9.875,22 9.658,21.917 9.475,21.75C9.292,21.583 9.183,21.375 9.15,21.125L8.85,18.8C8.633,18.717 8.429,18.617 8.238,18.5C8.046,18.383 7.858,18.258 7.675,18.125L5.5,19.025C5.267,19.125 5.033,19.137 4.8,19.062C4.567,18.987 4.383,18.842 4.25,18.625L2.4,15.4C2.267,15.183 2.225,14.95 2.275,14.7C2.325,14.45 2.45,14.25 2.65,14.1L4.525,12.675C4.508,12.558 4.5,12.446 4.5,12.337V11.662C4.5,11.554 4.508,11.442 4.525,11.325L2.65,9.9C2.45,9.75 2.325,9.55 2.275,9.3C2.225,9.05 2.267,8.817 2.4,8.6L4.25,5.375C4.383,5.158 4.567,5.012 4.8,4.937C5.033,4.862 5.267,4.875 5.5,4.975L7.675,5.875C7.858,5.742 8.05,5.617 8.25,5.5C8.45,5.383 8.65,5.283 8.85,5.2L9.15,2.875C9.183,2.625 9.292,2.417 9.475,2.25C9.658,2.083 9.875,2 10.125,2H13.875C14.125,2 14.342,2.083 14.525,2.25C14.708,2.417 14.817,2.625 14.85,2.875L15.15,5.2C15.367,5.283 15.571,5.383 15.763,5.5C15.954,5.617 16.142,5.742 16.325,5.875L18.5,4.975C18.733,4.875 18.967,4.862 19.2,4.937C19.433,5.012 19.617,5.158 19.75,5.375L21.6,8.6C21.733,8.817 21.775,9.05 21.725,9.3C21.675,9.55 21.55,9.75 21.35,9.9L19.475,11.325C19.492,11.442 19.5,11.554 19.5,11.662V12.337C19.5,12.446 19.483,12.558 19.45,12.675L21.325,14.1C21.525,14.25 21.65,14.45 21.7,14.7C21.75,14.95 21.708,15.183 21.575,15.4L19.725,18.6C19.592,18.817 19.404,18.967 19.163,19.05C18.921,19.133 18.683,19.125 18.45,19.025L16.325,18.125C16.142,18.258 15.95,18.383 15.75,18.5C15.55,18.617 15.35,18.717 15.15,18.8L14.85,21.125C14.817,21.375 14.708,21.583 14.525,21.75C14.342,21.917 14.125,22 13.875,22H10.125ZM11,20H12.975L13.325,17.35C13.842,17.217 14.321,17.021 14.763,16.762C15.204,16.504 15.608,16.192 15.975,15.825L18.45,16.85L19.425,15.15L17.275,13.525C17.358,13.292 17.417,13.046 17.45,12.787C17.483,12.529 17.5,12.267 17.5,12C17.5,11.733 17.483,11.471 17.45,11.212C17.417,10.954 17.358,10.708 17.275,10.475L19.425,8.85L18.45,7.15L15.975,8.2C15.608,7.817 15.204,7.496 14.763,7.237C14.321,6.979 13.842,6.783 13.325,6.65L13,4H11.025L10.675,6.65C10.158,6.783 9.679,6.979 9.238,7.237C8.796,7.496 8.392,7.808 8.025,8.175L5.55,7.15L4.575,8.85L6.725,10.45C6.642,10.7 6.583,10.95 6.55,11.2C6.517,11.45 6.5,11.717 6.5,12C6.5,12.267 6.517,12.525 6.55,12.775C6.583,13.025 6.642,13.275 6.725,13.525L4.575,15.15L5.55,16.85L8.025,15.8C8.392,16.183 8.796,16.504 9.238,16.762C9.679,17.021 10.158,17.217 10.675,17.35L11,20ZM12.05,15.5C13.017,15.5 13.842,15.158 14.525,14.475C15.208,13.792 15.55,12.967 15.55,12C15.55,11.033 15.208,10.208 14.525,9.525C13.842,8.842 13.017,8.5 12.05,8.5C11.067,8.5 10.238,8.842 9.563,9.525C8.888,10.208 8.55,11.033 8.55,12C8.55,12.967 8.888,13.792 9.563,14.475C10.238,15.158 11.067,15.5 12.05,15.5Z">
  </path>
</vector>
```

## res/drawable/ic_search.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="17dp"
  android:width="17dp"
  android:viewportWidth="17.0"
  android:viewportHeight="17.0">
  <path
    android:pathData="M15.75,15.75 L12.1667,12.1667 M14.0833,7.41667 C14.0833,11.0986,11.0986,14.0833,7.41667,14.0833 C3.73477,14.0833,0.75,11.0986,0.75,7.41667 C0.75,3.73477,3.73477,0.75,7.41667,0.75 C11.0986,0.75,14.0833,3.73477,14.0833,7.41667 Z"
    android:strokeColor="#FFDFDDE0"
    android:strokeWidth="1.5"
    android:strokeLineCap="1"
    android:strokeLineJoin="1">
  </path>
</vector>
```

## res/drawable/ic_send.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF7F7B81"
    android:pathData="M3,20 L3,4 L22,12 L3,20 Z M5,17 L16.85,12 L5,7 L5,10.5 L11,12 L5,13.5 L5,17 Z M5,17 L5,12 L5,7 L5,10.5 L5,13.5 L5,17 Z">
  </path>
</vector>
```

## res/drawable/ic_settings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M10.125,22.0004 C9.875,22.0004,9.65833,21.917,9.475,21.7504 C9.29167,21.5837,9.18333,21.3754,9.15,21.1254 L8.85,18.8004 C8.63333,18.717,8.42917,18.617,8.2375,18.5004 C8.04583,18.3837,7.85833,18.2587,7.675,18.1254 L5.5,19.0254 C5.26667,19.1254,5.03334,19.1379,4.8,19.0629 C4.56667,18.9879,4.38334,18.842,4.25,18.6254 L2.4,15.4004 C2.26667,15.1837,2.225,14.9504,2.275,14.7004 C2.325,14.4504,2.45,14.2504,2.65,14.1004 L4.525,12.6754 C4.50834,12.5587,4.5,12.4462,4.5,12.3379 L4.5,11.6629 C4.5,11.5545,4.50834,11.442,4.525,11.3254 L2.65,9.90037 C2.45,9.75037,2.325,9.55037,2.275,9.30037 C2.225,9.05037,2.26667,8.81703,2.4,8.60037 L4.25,5.37537 C4.38334,5.1587,4.56667,5.01287,4.8,4.93787 C5.03334,4.86287,5.26667,4.87537,5.5,4.97537 L7.675,5.87537 C7.85833,5.74203,8.05,5.61703,8.25,5.50037 C8.45,5.3837,8.65,5.2837,8.85,5.20037 L9.15,2.87537 C9.18333,2.62537,9.29167,2.41703,9.475,2.25037 C9.65833,2.0837,9.875,2.00037,10.125,2.00037 L13.875,2.00037 C14.125,2.00037,14.3417,2.0837,14.525,2.25037 C14.7083,2.41703,14.8167,2.62537,14.85,2.87537 L15.15,5.20037 C15.3667,5.2837,15.5708,5.3837,15.7625,5.50037 C15.9542,5.61703,16.1417,5.74203,16.325,5.87537 L18.5,4.97537 C18.7333,4.87537,18.9667,4.86287,19.2,4.93787 C19.4333,5.01287,19.6167,5.1587,19.75,5.37537 L21.6,8.60037 C21.7333,8.81703,21.775,9.05037,21.725,9.30037 C21.675,9.55037,21.55,9.75037,21.35,9.90037 L19.475,11.3254 C19.4917,11.442,19.5,11.5545,19.5,11.6629 L19.5,12.3379 C19.5,12.4462,19.4833,12.5587,19.45,12.6754 L21.325,14.1004 C21.525,14.2504,21.65,14.4504,21.7,14.7004 C21.75,14.9504,21.7083,15.1837,21.575,15.4004 L19.725,18.6004 C19.5917,18.817,19.4042,18.967,19.1625,19.0504 C18.9208,19.1337,18.6833,19.1254,18.45,19.0254 L16.325,18.1254 C16.1417,18.2587,15.95,18.3837,15.75,18.5004 C15.55,18.617,15.35,18.717,15.15,18.8004 L14.85,21.1254 C14.8167,21.3754,14.7083,21.5837,14.525,21.7504 C14.3417,21.917,14.125,22.0004,13.875,22.0004 L10.125,22.0004 Z M11,20.0004 L12.975,20.0004 L13.325,17.3504 C13.8417,17.217,14.3208,17.0212,14.7625,16.7629 C15.2042,16.5045,15.6083,16.192,15.975,15.8254 L18.45,16.8504 L19.425,15.1504 L17.275,13.5254 C17.3583,13.292,17.4167,13.0462,17.45,12.7879 C17.4833,12.5295,17.5,12.267,17.5,12.0004 C17.5,11.7337,17.4833,11.4712,17.45,11.2129 C17.4167,10.9545,17.3583,10.7087,17.275,10.4754 L19.425,8.85037 L18.45,7.15037 L15.975,8.20037 C15.6083,7.81703,15.2042,7.4962,14.7625,7.23787 C14.3208,6.97953,13.8417,6.7837,13.325,6.65037 L13,4.00037 L11.025,4.00037 L10.675,6.65037 C10.1583,6.7837,9.67917,6.97953,9.2375,7.23787 C8.79583,7.4962,8.39167,7.8087,8.025,8.17537 L5.55,7.15037 L4.575,8.85037 L6.725,10.4504 C6.64167,10.7004,6.58333,10.9504,6.55,11.2004 C6.51667,11.4504,6.5,11.717,6.5,12.0004 C6.5,12.267,6.51667,12.5254,6.55,12.7754 C6.58333,13.0254,6.64167,13.2754,6.725,13.5254 L4.575,15.1504 L5.55,16.8504 L8.025,15.8004 C8.39167,16.1837,8.79583,16.5045,9.2375,16.7629 C9.67917,17.0212,10.1583,17.217,10.675,17.3504 L11,20.0004 Z M12.05,15.5004 C13.0167,15.5004,13.8417,15.1587,14.525,14.4754 C15.2083,13.792,15.55,12.967,15.55,12.0004 C15.55,11.0337,15.2083,10.2087,14.525,9.52537 C13.8417,8.84203,13.0167,8.50037,12.05,8.50037 C11.0667,8.50037,10.2375,8.84203,9.5625,9.52537 C8.8875,10.2087,8.55,11.0337,8.55,12.0004 C8.55,12.967,8.8875,13.792,9.5625,14.4754 C10.2375,15.1587,11.0667,15.5004,12.05,15.5004 Z">
  </path>
</vector>
```

## res/drawable/ic_snooze.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="60dp"
  android:width="60dp"
  android:viewportWidth="60.0"
  android:viewportHeight="60.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M23.9375,39.3125H36V36.1875H28.25L36,27.4375V24.375H23.9375V27.5H31.8125L23.9375,36.375V39.3125ZM29.9375,54.875C26.8542,54.875 23.9479,54.2917 21.2188,53.125C18.4896,51.9583 16.1146,50.3646 14.0938,48.3438C12.0729,46.3229 10.4688,43.9479 9.28125,41.2188C8.09375,38.4896 7.5,35.5681 7.5,32.4544C7.5,29.3402 8.09375,26.4235 9.28125,23.7044C10.4688,20.9848 12.0729,18.6042 14.0938,16.5625C16.1146,14.5208 18.4896,12.9167 21.2188,11.75C23.9479,10.5833 26.8542,10 29.9375,10C33.0208,10 35.9271,10.5833 38.6562,11.75C41.3854,12.9167 43.7708,14.5208 45.8125,16.5625C47.8542,18.6042 49.4583,20.9848 50.625,23.7044C51.7917,26.4235 52.375,29.3402 52.375,32.4544C52.375,35.5681 51.7917,38.4896 50.625,41.2188C49.4583,43.9479 47.8542,46.3229 45.8125,48.3438C43.7708,50.3646 41.3854,51.9583 38.6562,53.125C35.9271,54.2917 33.0208,54.875 29.9375,54.875ZM13.375,5.8125L16,8.4375L5.75,18.3125L3.125,15.6875L13.375,5.8125ZM46.5,5.8125L56.75,15.6875L54.125,18.3125L43.875,8.4375L46.5,5.8125ZM29.94,51.125C35.1467,51.125 39.5625,49.3117 43.1875,45.685C46.8125,42.0579 48.625,37.6413 48.625,32.435C48.625,27.2283 46.8117,22.8125 43.185,19.1875C39.5579,15.5625 35.1413,13.75 29.935,13.75C24.7283,13.75 20.3125,15.5633 16.6875,19.19C13.0625,22.8171 11.25,27.2337 11.25,32.44C11.25,37.6467 13.0633,42.0625 16.69,45.6875C20.3171,49.3125 24.7337,51.125 29.94,51.125Z">
  </path>
</vector>
```

## res/drawable/ic_social_discord.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M17.5447,6.5109C16.5249,6.0429 15.4313,5.6982 14.2879,5.5007C14.2671,5.4969 14.2463,5.5065 14.2356,5.5255C14.0949,5.7756 13.9392,6.102 13.8301,6.3585C12.6003,6.1744 11.3768,6.1744 10.1722,6.3585C10.0631,6.0963 9.9017,5.7756 9.7604,5.5255C9.7497,5.5071 9.7289,5.4976 9.708,5.5007C8.5653,5.6976 7.4717,6.0423 6.4513,6.5109C6.4425,6.5147 6.4349,6.521 6.4299,6.5293C4.3556,9.6282 3.7874,12.6509 4.0661,15.6362C4.0674,15.6508 4.0756,15.6647 4.0869,15.6736C5.4555,16.6786 6.7811,17.2888 8.0822,17.6932C8.103,17.6996 8.1251,17.6919 8.1383,17.6748C8.4461,17.2545 8.7204,16.8114 8.9557,16.3453C8.9695,16.318 8.9563,16.2857 8.9279,16.2749C8.4928,16.1098 8.0784,15.9085 7.6798,15.68C7.6483,15.6616 7.6458,15.6165 7.6748,15.5949C7.7587,15.532 7.8426,15.4666 7.9226,15.4006C7.9371,15.3886 7.9573,15.386 7.9744,15.3936C10.5929,16.5891 13.4277,16.5891 16.0153,15.3936C16.0323,15.3854 16.0525,15.3879 16.0677,15.4C16.1478,15.466 16.2316,15.532 16.3161,15.5949C16.3451,15.6165 16.3433,15.6616 16.3117,15.68C15.9131,15.913 15.4988,16.1098 15.063,16.2742C15.0346,16.285 15.022,16.318 15.0359,16.3453C15.2762,16.8107 15.5505,17.2539 15.8526,17.6742C15.8652,17.6919 15.8879,17.6996 15.9087,17.6932C17.2161,17.2888 18.5417,16.6786 19.9103,15.6736C19.9223,15.6647 19.9298,15.6514 19.9311,15.6368C20.2647,12.1855 19.3723,9.1876 17.5655,6.5299C17.5611,6.521 17.5535,6.5147 17.5447,6.5109ZM9.3467,13.8185C8.5583,13.8185 7.9088,13.0947 7.9088,12.2058C7.9088,11.317 8.5457,10.5932 9.3467,10.5932C10.1539,10.5932 10.7972,11.3233 10.7846,12.2058C10.7846,13.0947 10.1476,13.8185 9.3467,13.8185ZM14.6632,13.8185C13.8748,13.8185 13.2253,13.0947 13.2253,12.2058C13.2253,11.317 13.8622,10.5932 14.6632,10.5932C15.4704,10.5932 16.1137,11.3233 16.1011,12.2058C16.1011,13.0947 15.4704,13.8185 14.6632,13.8185Z">
  </path>
</vector>
```

## res/drawable/ic_social_facebook.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M11.9999,4.5019C7.5817,4.5019 3.9999,8.0837 3.9999,12.5019C3.9999,16.2536 6.583,19.4018 10.0675,20.2664V14.9467H8.4179V12.5019H10.0675V11.4485C10.0675,8.7256 11.2998,7.4635 13.9731,7.4635C14.4799,7.4635 15.3545,7.563 15.7123,7.6622V9.8782C15.5235,9.8584 15.1955,9.8485 14.7881,9.8485C13.4764,9.8485 12.9695,10.3454 12.9695,11.6373V12.5019H15.5827L15.1337,14.9467H12.9695V20.4434C16.9308,19.965 19.9999,16.5922 19.9999,12.5019C19.9999,8.0837 16.4182,4.5019 11.9999,4.5019Z">
  </path>
</vector>
```

## res/drawable/ic_social_instagram.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="16.0"
  android:viewportHeight="16.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M8,1.4406C10.1375,1.4406 10.3906,1.45 11.2313,1.4875C12.0125,1.5219 12.4344,1.6531 12.7156,1.7625C13.0875,1.9063 13.3563,2.0813 13.6344,2.3594C13.9156,2.6406 14.0875,2.9063 14.2313,3.2781C14.3406,3.5594 14.4719,3.9844 14.5063,4.7625C14.5438,5.6063 14.5531,5.8594 14.5531,7.9938C14.5531,10.1313 14.5438,10.3844 14.5063,11.225C14.4719,12.0063 14.3406,12.4281 14.2313,12.7094C14.0875,13.0813 13.9125,13.35 13.6344,13.6281C13.3531,13.9094 13.0875,14.0813 12.7156,14.225C12.4344,14.3344 12.0094,14.4656 11.2313,14.5C10.3875,14.5375 10.1344,14.5469 8,14.5469C5.8625,14.5469 5.6094,14.5375 4.7688,14.5C3.9875,14.4656 3.5656,14.3344 3.2844,14.225C2.9125,14.0813 2.6438,13.9063 2.3656,13.6281C2.0844,13.3469 1.9125,13.0813 1.7688,12.7094C1.6594,12.4281 1.5281,12.0031 1.4938,11.225C1.4563,10.3813 1.4469,10.1281 1.4469,7.9938C1.4469,5.8563 1.4563,5.6031 1.4938,4.7625C1.5281,3.9813 1.6594,3.5594 1.7688,3.2781C1.9125,2.9063 2.0875,2.6375 2.3656,2.3594C2.6469,2.0781 2.9125,1.9063 3.2844,1.7625C3.5656,1.6531 3.9906,1.5219 4.7688,1.4875C5.6094,1.45 5.8625,1.4406 8,1.4406ZM8,0C5.8281,0 5.5563,0.0094 4.7031,0.0469C3.8531,0.0844 3.2688,0.2219 2.7625,0.4188C2.2344,0.625 1.7875,0.8969 1.3438,1.3438C0.8969,1.7875 0.625,2.2344 0.4188,2.7594C0.2219,3.2688 0.0844,3.85 0.0469,4.7C0.0094,5.5563 0,5.8281 0,8C0,10.1719 0.0094,10.4438 0.0469,11.2969C0.0844,12.1469 0.2219,12.7313 0.4188,13.2375C0.625,13.7656 0.8969,14.2125 1.3438,14.6563C1.7875,15.1 2.2344,15.375 2.7594,15.5781C3.2688,15.775 3.85,15.9125 4.7,15.95C5.5531,15.9875 5.825,15.9969 7.9969,15.9969C10.1688,15.9969 10.4406,15.9875 11.2938,15.95C12.1438,15.9125 12.7281,15.775 13.2344,15.5781C13.7594,15.375 14.2063,15.1 14.65,14.6563C15.0938,14.2125 15.3688,13.7656 15.5719,13.2406C15.7688,12.7313 15.9063,12.15 15.9438,11.3C15.9813,10.4469 15.9906,10.175 15.9906,8.0031C15.9906,5.8313 15.9813,5.5594 15.9438,4.7063C15.9063,3.8563 15.7688,3.2719 15.5719,2.7656C15.375,2.2344 15.1031,1.7875 14.6563,1.3438C14.2125,0.9 13.7656,0.625 13.2406,0.4219C12.7313,0.225 12.15,0.0875 11.3,0.05C10.4438,0.0094 10.1719,0 8,0Z">
  </path>
  <path
    android:fillColor="#FF312D37"
    android:pathData="M8,3.8906C5.7313,3.8906 3.8906,5.7313 3.8906,8C3.8906,10.2688 5.7313,12.1094 8,12.1094C10.2688,12.1094 12.1094,10.2688 12.1094,8C12.1094,5.7313 10.2688,3.8906 8,3.8906ZM8,10.6656C6.5281,10.6656 5.3344,9.4719 5.3344,8C5.3344,6.5281 6.5281,5.3344 8,5.3344C9.4719,5.3344 10.6656,6.5281 10.6656,8C10.6656,9.4719 9.4719,10.6656 8,10.6656Z">
  </path>
  <path
    android:fillColor="#FF312D37"
    android:pathData="M13.2312,3.7283C13.2312,4.2595 12.8,4.6876 12.2719,4.6876C11.7406,4.6876 11.3125,4.2564 11.3125,3.7283C11.3125,3.197 11.7438,2.7689 12.2719,2.7689C12.8,2.7689 13.2312,3.2001 13.2312,3.7283Z">
  </path>
</vector>
```

## res/drawable/ic_social_linkedin.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M18.8156,3.4981H5.1812C4.528,3.4981 3.9999,4.0137 3.9999,4.6512V18.3418C3.9999,18.9793 4.528,19.4981 5.1812,19.4981H18.8156C19.4687,19.4981 19.9999,18.9793 19.9999,18.3449V4.6512C19.9999,4.0137 19.4687,3.4981 18.8156,3.4981ZM8.7468,17.1324H6.3718V9.4949H8.7468V17.1324ZM7.5593,8.4543C6.7968,8.4543 6.1812,7.8387 6.1812,7.0793C6.1812,6.3199 6.7968,5.7043 7.5593,5.7043C8.3187,5.7043 8.9343,6.3199 8.9343,7.0793C8.9343,7.8356 8.3187,8.4543 7.5593,8.4543ZM17.6343,17.1324H15.2624V13.4199C15.2624,12.5356 15.2468,11.3949 14.0281,11.3949C12.7937,11.3949 12.6062,12.3606 12.6062,13.3574V17.1324H10.2374V9.4949H12.5124V10.5387H12.5437C12.8593,9.9387 13.6343,9.3043 14.7874,9.3043C17.1906,9.3043 17.6343,10.8856 17.6343,12.9418V17.1324Z">
  </path>
</vector>
```

## res/drawable/ic_social_reddit.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M14.0313,8.141C14.1701,8.7291 14.6982,9.1672 15.3288,9.1672C16.0651,9.1672 16.6619,8.5703 16.6619,7.8341C16.6619,7.0978 16.0651,6.501 15.3288,6.501C14.6851,6.501 14.1482,6.9572 14.0232,7.5641C12.9451,7.6797 12.1032,8.5941 12.1032,9.7022C12.1032,9.7047 12.1032,9.7066 12.1032,9.7091C10.9307,9.7584 9.8601,10.0922 9.0101,10.6191C8.6944,10.3747 8.2982,10.2291 7.8682,10.2291C6.8363,10.2291 6.0001,11.0653 6.0001,12.0972C6.0001,12.8459 6.4401,13.4909 7.0757,13.7891C7.1376,15.9578 9.5007,17.7022 12.4076,17.7022C15.3144,17.7022 17.6807,15.9559 17.7394,13.7853C18.3701,13.4853 18.8063,12.8422 18.8063,12.0978C18.8063,11.0659 17.9701,10.2297 16.9382,10.2297C16.5101,10.2297 16.1157,10.3741 15.8007,10.6166C14.9432,10.0859 13.8607,9.7522 12.6763,9.7078C12.6763,9.7059 12.6763,9.7047 12.6763,9.7028C12.6763,8.9091 13.2663,8.2503 14.0313,8.1422V8.141ZM8.9351,13.2828C8.9663,12.6053 9.4163,12.0853 9.9394,12.0853C10.4626,12.0853 10.8626,12.6347 10.8313,13.3122C10.8001,13.9897 10.4094,14.2359 9.8857,14.2359C9.3619,14.2359 8.9038,13.9603 8.9351,13.2828ZM14.8763,12.0853C15.4001,12.0853 15.8501,12.6053 15.8807,13.2828C15.9119,13.9603 15.4532,14.2359 14.9301,14.2359C14.4069,14.2359 14.0157,13.9903 13.9844,13.3122C13.9532,12.6347 14.3526,12.0853 14.8763,12.0853ZM14.2538,14.8503C14.3519,14.8603 14.4144,14.9622 14.3763,15.0534C14.0544,15.8228 13.2944,16.3634 12.4076,16.3634C11.5207,16.3634 10.7613,15.8228 10.4388,15.0534C10.4007,14.9622 10.4632,14.8603 10.5613,14.8503C11.1363,14.7922 11.7582,14.7603 12.4076,14.7603C13.0569,14.7603 13.6782,14.7922 14.2538,14.8503Z">
  </path>
</vector>
```

## res/drawable/ic_social_threads.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M15.7114,10.9157C15.6425,10.8827 15.5725,10.8509 15.5016,10.8204C15.3781,8.5449 14.1347,7.2421 12.0468,7.2288C12.0374,7.2287 12.028,7.2287 12.0185,7.2287C10.7697,7.2287 9.7311,7.7617 9.0918,8.7317L10.2401,9.5194C10.7176,8.7949 11.4671,8.6404 12.0191,8.6404C12.0254,8.6404 12.0318,8.6404 12.0381,8.6405C12.7256,8.6448 13.2443,8.8447 13.5801,9.2345C13.8244,9.5183 13.9878,9.9104 14.0688,10.4053C13.4592,10.3017 12.8001,10.2699 12.0954,10.3103C10.1104,10.4246 8.8343,11.5823 8.92,13.191C8.9635,14.007 9.37,14.709 10.0646,15.1676C10.6519,15.5553 11.4083,15.7448 12.1944,15.7019C13.2325,15.645 14.0469,15.2489 14.6151,14.5247C15.0466,13.9747 15.3195,13.2619 15.44,12.3638C15.9348,12.6624 16.3014,13.0553 16.5039,13.5277C16.8483,14.3306 16.8683,15.65 15.7918,16.7257C14.8485,17.668 13.7147,18.0757 12.0011,18.0883C10.1003,18.0742 8.6628,17.4646 7.7282,16.2764C6.853,15.1638 6.4006,13.5568 6.3838,11.5C6.4006,9.4432 6.853,7.8361 7.7282,6.7236C8.6628,5.5354 10.1003,4.9258 12.0011,4.9117C13.9157,4.9259 15.3783,5.5385 16.3487,6.7323C16.8245,7.3178 17.1833,8.0541 17.4198,8.9125L18.7653,8.5535C18.4787,7.4969 18.0276,6.5863 17.4138,5.8312C16.1697,4.3006 14.3502,3.5163 12.0058,3.5H11.9964C9.6568,3.5162 7.8577,4.3035 6.649,5.8399C5.5735,7.2072 5.0187,9.1096 5.0001,11.4944L5,11.5L5.0001,11.5056C5.0187,13.8903 5.5735,15.7928 6.649,17.1601C7.8577,18.6965 9.6568,19.4838 11.9964,19.5H12.0058C14.0858,19.4856 15.552,18.941 16.7598,17.7343C18.3401,16.1555 18.2925,14.1766 17.7717,12.9618C17.398,12.0906 16.6856,11.383 15.7114,10.9157ZM12.12,14.2923C11.25,14.3413 10.3462,13.9508 10.3016,13.1143C10.2686,12.4942 10.743,11.8022 12.1734,11.7197C12.3373,11.7103 12.498,11.7057 12.6559,11.7057C13.1755,11.7057 13.6616,11.7561 14.1035,11.8528C13.9387,13.9113 12.9718,14.2455 12.12,14.2923Z">
  </path>
</vector>
```

## res/drawable/ic_social_tiktok.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="16.0"
  android:viewportHeight="16.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M11.3817,0H8.6852V10.8985C8.6852,12.1971 7.6481,13.2638 6.3575,13.2638C5.0669,13.2638 4.0298,12.1971 4.0298,10.8985C4.0298,9.6232 5.0439,8.5797 6.2884,8.5333V5.7971C3.5458,5.8435 1.3333,8.0928 1.3333,10.8985C1.3333,13.7276 3.5919,16 6.3806,16C9.1692,16 11.4278,13.7044 11.4278,10.8985V5.3101C12.4418,6.0522 13.6863,6.4928 15,6.516V3.7797C12.9719,3.7102 11.3817,2.0406 11.3817,0Z">
  </path>
</vector>
```

## res/drawable/ic_social_twitter.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M16.5509,5.5H18.7998L13.8865,11.1157L19.6667,18.7573H15.1408L11.596,14.1227L7.54,18.7573H5.2896L10.545,12.7507L5,5.5H9.6407L13.0949,9.7362L16.5509,5.5ZM15.7615,17.4112H16.9577L8.9636,6.7754H7.6263L15.7615,17.4112Z">
  </path>
</vector>
```

## res/drawable/ic_star_burst.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="4dp"
  android:width="12dp"
  android:viewportWidth="12.0"
  android:viewportHeight="4.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M2,2 L10,2"
    android:strokeColor="#FFFFA946"
    android:strokeWidth="4.0"
    android:strokeLineCap="1">
  </path>
</vector>
```

## res/drawable/ic_star_burst2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="10dp"
  android:width="10dp"
  android:viewportWidth="10.0"
  android:viewportHeight="10.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M2 2L7.65685 7.65685"
    android:strokeColor="#FFFFA946"
    android:strokeWidth="4.0"
    android:strokeLineCap="1">
  </path>
</vector>
```

## res/drawable/ic_star_burst3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="12dp"
  android:width="5dp"
  android:viewportWidth="5.0"
  android:viewportHeight="12.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M2 9.99902L2.13335 2.00013"
    android:strokeColor="#FFFFA946"
    android:strokeWidth="4.0"
    android:strokeLineCap="1">
  </path>
</vector>
```

## res/drawable/ic_star_burst4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="10dp"
  android:width="10dp"
  android:viewportWidth="10.0"
  android:viewportHeight="10.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M2 7.65674L7.65685 1.99988"
    android:strokeColor="#FFFFA946"
    android:strokeWidth="4.0"
    android:strokeLineCap="1">
  </path>
</vector>
```

## res/drawable/ic_tap.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M10.4738,22 C10.0072,22,9.56966,21.9,9.16133,21.7 C8.753,21.5,8.40716,21.2167,8.12383,20.85 L2.67383,13.925 L3.14883,13.425 C3.48216,13.075,3.88216,12.8667,4.34883,12.8 C4.81549,12.7333,5.24883,12.825,5.64883,13.075 L7.49883,14.2 L7.49883,6 C7.49883,5.71667,7.59466,5.47917,7.78633,5.2875 C7.97799,5.09583,8.2155,5,8.49883,5 C8.78216,5,9.02383,5.09583,9.22383,5.2875 C9.42383,5.47917,9.52383,5.71667,9.52383,6 L9.52383,17.8 L7.09883,16.3 L9.69883,19.625 C9.79883,19.7417,9.91549,19.8333,10.0488,19.9 C10.1822,19.9667,10.3238,20,10.4738,20 L15.9988,20 C16.5488,20,17.0197,19.8042,17.4113,19.4125 C17.803,19.0208,17.9988,18.55,17.9988,18 L17.9988,14 C17.9988,13.7167,17.903,13.4792,17.7113,13.2875 C17.5197,13.0958,17.2822,13,16.9988,13 L11.5238,13 L11.5238,11 L16.9988,11 C17.8322,11,18.5405,11.2917,19.1238,11.875 C19.7072,12.4583,19.9988,13.1667,19.9988,14 L19.9988,18 C19.9988,19.1,19.6072,20.0417,18.8238,20.825 C18.0405,21.6083,17.0988,22,15.9988,22 L10.4738,22 Z M4.17383,8.5 C3.95716,8.13333,3.79049,7.7375,3.67383,7.3125 C3.55716,6.8875,3.49883,6.45,3.49883,6 C3.49883,4.61667,3.98633,3.4375,4.96133,2.4625 C5.93633,1.4875,7.11549,1,8.49883,1 C9.88216,1,11.0613,1.4875,12.0363,2.4625 C13.0113,3.4375,13.4988,4.61667,13.4988,6 C13.4988,6.45,13.4405,6.8875,13.3238,7.3125 C13.2072,7.7375,13.0405,8.13333,12.8238,8.5 L11.0988,7.5 C11.2322,7.26667,11.3322,7.02917,11.3988,6.7875 C11.4655,6.54583,11.4988,6.28333,11.4988,6 C11.4988,5.16667,11.2072,4.45833,10.6238,3.875 C10.0405,3.29167,9.33216,3,8.49883,3 C7.66549,3,6.95716,3.29167,6.37383,3.875 C5.79049,4.45833,5.49883,5.16667,5.49883,6 C5.49883,6.28333,5.53216,6.54583,5.59883,6.7875 C5.66549,7.02917,5.76549,7.26667,5.89883,7.5 L4.17383,8.5 Z">
  </path>
</vector>
```

## res/drawable/ic_test.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="19dp"
  android:width="19dp"
  android:viewportWidth="19.0"
  android:viewportHeight="19.0">
  <path
    android:fillColor="#FF49454F"
    android:pathData="M9.33366 18.6667C11.9392 18.6667 14.1462 17.7625 15.9545 15.9542C17.7628 14.1458 18.667 11.9389 18.667 9.33333C18.667 6.72778 17.7628 4.52083 15.9545 2.7125C14.1462 0.904167 11.9392 0 9.33366 0C7.99199 0 6.70866 0.277083 5.48366 0.83125C4.25866 1.38542 3.20866 2.17778 2.33366 3.20833V0H0.000324249V8.16667H8.16699V5.83333H3.26699C3.88921 4.74444 4.73991 3.88889 5.81907 3.26667C6.89824 2.64444 8.06977 2.33333 9.33366 2.33333C11.2781 2.33333 12.9309 3.01389 14.292 4.375C15.6531 5.73611 16.3337 7.38889 16.3337 9.33333C16.3337 11.2778 15.6531 12.9306 14.292 14.2917C12.9309 15.6528 11.2781 16.3333 9.33366 16.3333C7.83644 16.3333 6.48505 15.9056 5.27949 15.05C4.07394 14.1944 3.2281 13.0667 2.74199 11.6667H0.29199C0.836435 13.7278 1.94477 15.4097 3.61699 16.7125C5.28921 18.0153 7.19477 18.6667 9.33366 18.6667Z">
  </path>
</vector>
```

## res/drawable/ic_waveform.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="18dp"
  android:width="49dp"
  android:viewportWidth="49.0"
  android:viewportHeight="18.0">
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 5.125 7.375 L 5.125 7.375 Q 6.25 7.375 6.25 8.5 L 6.25 9.5 Q 6.25 10.625 5.125 10.625 L 5.125 10.625 Q 4 10.625 4 9.5 L 4 8.5 Q 4 7.375 5.125 7.375 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 9.375 4.875 L 9.375 4.875 Q 10.5 4.875 10.5 6 L 10.5 12 Q 10.5 13.125 9.375 13.125 L 9.375 13.125 Q 8.25 13.125 8.25 12 L 8.25 6 Q 8.25 4.875 9.375 4.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 13.625 5.875 L 13.625 5.875 Q 14.75 5.875 14.75 7 L 14.75 11 Q 14.75 12.125 13.625 12.125 L 13.625 12.125 Q 12.5 12.125 12.5 11 L 12.5 7 Q 12.5 5.875 13.625 5.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 17.875 3.875 L 17.875 3.875 Q 19 3.875 19 5 L 19 13 Q 19 14.125 17.875 14.125 L 17.875 14.125 Q 16.75 14.125 16.75 13 L 16.75 5 Q 16.75 3.875 17.875 3.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 22.125 4.875 L 22.125 4.875 Q 23.25 4.875 23.25 6 L 23.25 12 Q 23.25 13.125 22.125 13.125 L 22.125 13.125 Q 21 13.125 21 12 L 21 6 Q 21 4.875 22.125 4.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 26.375 1.875 L 26.375 1.875 Q 27.5 1.875 27.5 3 L 27.5 15 Q 27.5 16.125 26.375 16.125 L 26.375 16.125 Q 25.25 16.125 25.25 15 L 25.25 3 Q 25.25 1.875 26.375 1.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 30.625 3.875 L 30.625 3.875 Q 31.75 3.875 31.75 5 L 31.75 13 Q 31.75 14.125 30.625 14.125 L 30.625 14.125 Q 29.5 14.125 29.5 13 L 29.5 5 Q 29.5 3.875 30.625 3.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 34.875 6.375 L 34.875 6.375 Q 36 6.375 36 7.5 L 36 10.5 Q 36 11.625 34.875 11.625 L 34.875 11.625 Q 33.75 11.625 33.75 10.5 L 33.75 7.5 Q 33.75 6.375 34.875 6.375 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 39.125 5.875 L 39.125 5.875 Q 40.25 5.875 40.25 7 L 40.25 11 Q 40.25 12.125 39.125 12.125 L 39.125 12.125 Q 38 12.125 38 11 L 38 7 Q 38 5.875 39.125 5.875 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M 43.375 7.875 L 43.375 7.875 Q 44.5 7.875 44.5 9 L 44.5 9 Q 44.5 10.125 43.375 10.125 L 43.375 10.125 Q 42.25 10.125 42.25 9 L 42.25 9 Q 42.25 7.875 43.375 7.875 Z">
  </path>
</vector>
```

## res/drawable/ic_wispr_medium.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="66dp"
  android:width="66dp"
  android:viewportWidth="66.0"
  android:viewportHeight="66.0">
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M11.5716,8 C10.6263,8,9.71598,8.37433,9.05075,9.0517 C8.36801,9.72906,8.00038,10.656,8.00038,11.6007 L8.00038,54.3815 C8.00038,54.8628,8.08791,55.3262,8.26298,55.7718 C8.43804,56.2175,8.70063,56.6096,9.03325,56.9483 C9.36586,57.287,9.751,57.5544,10.1886,57.7326 C10.6263,57.9109,11.0815,58,11.5541,58 C12.4995,58,13.4098,57.6257,14.075,56.9483 C14.7402,56.271,15.1254,55.3619,15.1254,54.3993 L15.1254,11.6007 C15.1254,10.6381,14.7577,9.72906,14.075,9.0517 C13.4098,8.37433,12.4995,8,11.5541,8 L11.5716,8 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M32.9996,16.1816 C32.5269,16.1816,32.0718,16.2708,31.6341,16.449 C31.1965,16.6273,30.8113,16.8947,30.4787,17.2333 C30.1461,17.572,29.8835,17.9642,29.7084,18.4098 C29.5334,18.8554,29.4283,19.3189,29.4283,19.7824 L29.4283,45.8608 C29.4283,46.8234,29.796,47.7324,30.4787,48.4098 C31.1439,49.0872,32.0543,49.4615,32.9996,49.4615 C33.9449,49.4615,34.8552,49.0872,35.5205,48.4098 C36.1857,47.7324,36.5708,46.8234,36.5708,45.8608 L36.5708,19.7824 C36.5708,18.8198,36.2032,17.9107,35.5205,17.2333 C34.8552,16.556,33.9449,16.1816,32.9996,16.1816 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M22.2856,30.9055 C21.3403,30.9055,20.43,31.2799,19.7647,31.9572 C19.0995,32.6346,18.7144,33.5437,18.7144,34.5062 L18.7144,49.3725 C18.7144,50.3351,19.082,51.2442,19.7647,51.9216 C20.43,52.5989,21.3403,52.9733,22.2856,52.9733 C23.2309,52.9733,24.1413,52.5989,24.8065,51.9216 C25.4717,51.2442,25.8569,50.3351,25.8569,49.3725 L25.8569,34.5062 C25.8569,33.5437,25.4892,32.6346,24.8065,31.9572 C24.1413,31.2799,23.2309,30.9055,22.2856,30.9055 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M54.4291,8 C53.9565,8,53.5013,8.08913,53.0637,8.26738 C52.626,8.44564,52.2409,8.71302,51.9083,9.0517 C51.5756,9.39038,51.3131,9.78253,51.138,10.2282 C50.9629,10.6738,50.8579,11.1373,50.8579,11.6007 L50.8579,54.3815 C50.8579,55.344,51.2255,56.2531,51.9083,56.9305 C52.5735,57.6078,53.4838,57.9822,54.4291,57.9822 C55.3745,57.9822,56.2848,57.6078,56.95,56.9305 C57.6153,56.2531,58.0004,55.344,58.0004,54.3815 L58.0004,11.6007 C58.0004,10.6381,57.6328,9.72906,56.95,9.0517 C56.2848,8.37433,55.3745,8,54.4291,8 Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M43.7104,30.9055 C42.765,30.9055,41.8547,31.2799,41.1895,31.9572 C40.5242,32.6346,40.1391,33.5437,40.1391,34.5062 L40.1391,49.3725 C40.1391,50.3351,40.5067,51.2442,41.1895,51.9216 C41.8547,52.5989,42.765,52.9733,43.7104,52.9733 C44.6557,52.9733,45.566,52.5989,46.2312,51.9216 C46.8965,51.2442,47.2816,50.3351,47.2816,49.3725 L47.2816,34.5062 C47.2816,33.5437,46.914,32.6346,46.2312,31.9572 C45.566,31.2799,44.6557,30.9055,43.7104,30.9055 Z">
  </path>
</vector>
```

## res/drawable/img_playstore_review_nudge.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="203dp"
  android:width="286dp"
  android:viewportWidth="286.0"
  android:viewportHeight="203.0">
  <path
    android:fillColor="#FF829583"
    android:pathData="M81.14,186.13C81.1,185.23 81.32,184.42 82.05,183.86C81.69,184.87 81.63,185.13 81.14,186.13Z">
  </path>
  <path
    android:fillColor="#FF101911"
    android:pathData="M129.3,112.02C129.25,111.22 126.97,108.53 126.36,107.02C124.86,103.26 124.9,99.13 122.23,95.68C119.95,92.73 114.58,90.6 111.63,88.11C108.46,85.45 106.33,81.09 106.32,76.99C106.93,76.15 110.47,76.69 111.77,76.51C114.13,76.2 117.14,75.04 119.61,74.9C120.72,74.83 122.15,75.48 123.4,75.18C122.34,71.89 124.4,68.54 124.73,65.37C125.15,61.28 124.9,57.31 123.49,53.49C121.6,48.4 117.59,43.61 116.65,38.23C117.36,34.09 124.52,37.43 126.98,38.63C134.07,42.1 140.16,51.61 140.68,59.47C140.94,63.32 139.84,67.03 140.26,70.81C140.39,72.04 141.92,78.73 143.88,76.27C144.37,75.66 147.02,68.58 147.26,67.48C149.63,57.09 143.9,49.54 145.3,40.51C145.87,36.9 150.72,29.85 153.18,27.03C154.17,25.9 155.32,24.09 157.01,24.93C158.82,25.82 159.63,35.13 160.23,37.64C162.56,47.4 167.88,56.89 165.65,67.45C166.7,67.71 166.4,67.25 166.69,66.88C167.73,65.54 172.25,58.16 173.54,58.4C173.78,58.44 174.74,59.42 174.74,59.5V70.41C174.74,70.52 175.16,71.08 175.65,70.87C176.26,70.61 177.91,68.23 178.74,67.49C183.01,63.69 186.69,62.49 191.33,59.72C193.12,58.64 199.76,53.6 200.97,53.41C202.06,53.24 202.71,53.96 202.9,54.95C203.71,59.17 202.83,65.3 200.65,69.04C196.88,75.51 188.92,78.18 184.82,84.12C182.06,88.1 181.67,93.83 179.37,98.22C176.29,104.12 170.58,106.44 166.57,111.33L168.39,112C167.99,113.63 166.54,114.23 164.03,113.79C155.48,114.79 146.95,115.11 138.34,114.88C137.72,114.86 129.26,114.16 128.9,113.86C127.69,112.9 127.91,112.27 129.31,112L129.3,112.02Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M200.19,57L191.79,62.46C188.99,63.99 186.15,64.85 183.83,67C177.26,70 175.83,76.18 173.7,82.09C171.3,88.71 165.18,89.67 164.36,97.3C163.87,101.87 164.92,106.63 163.4,111.11C164.78,110.43 165.14,108.78 166.17,107.75C169.01,104.91 172.72,103.11 175.4,99.71C179.55,94.43 179.14,88.71 182.32,83.44C183.67,81.2 185.48,79.93 187.02,77.93C188.81,76.51 190.4,75.52 192.02,73.83C198.27,70.98 201.68,63.65 200.2,57.01L200.19,57Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M141.96,79.58C141.84,78.95 140.26,77.94 139.76,77.23C135.99,71.74 139.38,62.41 137.46,55.89C136.62,53.05 134.3,48.91 132.49,46.55C130.97,44.58 129.41,42.91 127.04,42C125.31,40.23 121.78,38.93 119.31,39.04C122.67,47.33 128.14,53.64 127.48,63.13C127.36,64.8 126.74,66.65 126.58,68.36C126.56,68.51 126.6,68.66 126.58,68.82C125.81,69.83 125.65,71.43 125.64,72.67C125.6,78.14 128.84,78.32 131.77,82.05C134.57,85.62 135.71,90.24 138.84,93.38C137.5,90.72 142.15,80.6 141.96,79.58ZM122.66,45.13C122.7,45.18 122.73,45.22 122.77,45.27C122.74,45.24 122.71,45.23 122.7,45.21C122.69,45.19 122.68,45.15 122.67,45.13H122.66Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M161.11,49.27C160.08,45.62 158.31,41.75 157.48,38.36C157.17,37.08 157.56,34.99 156.57,33.81C156.57,33.51 156.57,33.2 156.57,32.9C156.54,31.89 157.02,27.96 155.43,28.35C154.88,28.49 149.26,36.42 149.3,37.89C144.78,43.57 149.52,50.27 150.16,56.36C152.18,75.61 137.11,83.09 142.93,103.83C143.21,104.8 146.45,114.46 148.39,112.46C147.91,107.37 146.35,102.36 146.55,97.21C146.7,93.73 147.81,89.85 148.84,86.54C150.18,84.76 151.2,82.77 152.7,81.08C155.09,78.39 158.27,76.53 160.66,73.81C160.79,73.66 160.99,73.52 161.11,73.36C165.94,66.27 163.25,56.77 161.11,49.26V49.27Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M136.13,95.19C134.71,91.2 128.89,81.59 125.38,79.35C120.76,76.41 115.98,77.91 111.14,79.27C110.67,79.41 109.87,79.17 109.31,79.27C109.78,82.89 112.11,84.97 114.76,87.01C118.09,89.56 123.04,91.84 125.21,95.42C128.37,100.64 126.93,106.71 132.49,110.65C133.19,111.15 133.52,111.81 134.55,112C135.75,112.21 142.79,112.54 143.38,112.02C140.6,106.53 139.94,100.17 136.12,95.2L136.13,95.19Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M171.19,65.03C167.27,69.61 164.41,75.25 159.3,78.83C158.47,79.35 158.44,79.67 157.93,80.2C147.32,86.75 147.95,101.71 151.54,112.29C155.63,112.36 158.95,113.91 161.11,109.75C163.79,104.61 161.62,98.1 162.93,92.48C165,87.84 168.47,86.92 170.45,82.95C171.33,81.18 172.47,76.86 172.47,74.97V64.29C171.63,64.1 171.59,64.57 171.19,65.04V65.03Z">
  </path>
  <path
    android:fillColor="#FF20130F"
    android:pathData="M168.39,112.02C169.82,111.33 173.9,111.28 175.3,112.03C177.32,113.13 177.41,120.31 176.6,122.29C175.95,123.89 174.48,123.92 173.8,124.95C173.07,126.09 172.35,137.79 171.96,140.38C171.4,144.23 170.48,151.99 169.15,155.31C168.74,156.37 167.7,157.84 166.58,158.2C163.89,159.06 156.57,160.02 153.6,160.21C149.13,160.51 139.62,160.62 135.57,159.17C131.3,157.64 130.34,148.16 129.42,143.95C128.18,138.18 127.72,132.16 126.47,126.44C126.02,124.42 124.97,125.12 123.86,124.51C122.24,123.63 121.9,117.94 122.03,116.11C123.41,113.21 125.22,112.14 127.48,112.92C126.22,112.91 125.77,112.61 126.12,112.02C127.17,111.93 128.26,112.09 129.31,112.02C129.32,112.17 128.72,112.79 128.85,112.92C129.06,113.14 132.81,113.32 133.57,113.43C143.54,114.99 153.58,113.77 163.61,112.93C166.46,112.7 164.94,113.69 168.38,112.02H168.39Z">
  </path>
  <path
    android:fillColor="#FF101911"
    android:pathData="M126.12,112.02L127.48,112.93C126.64,113.03 125.47,113.15 124.77,113.63C123.65,114.39 123.69,117.15 122.03,116.11C122.26,112.8 122.88,112.31 126.12,112.02Z">
  </path>
  <path
    android:fillColor="#FFF26B4F"
    android:pathData="M172.69,113.85L155.91,115.22L125.54,114.38C123.37,115.02 124.25,122.63 126.83,122.92C140.77,123.46 156.94,125.71 170.66,122.93C171.7,122.72 172.45,122.59 173.38,122.01C175.62,120.67 175.54,114.39 172.69,113.85V113.85Z">
  </path>
  <path
    android:fillColor="#FFF26B4F"
    android:pathData="M162.27,126.59C152.41,127.21 142.49,126.26 132.72,125.67C131.15,125.58 128.79,125.11 128.95,127.11C129.51,133.7 131.98,146.77 133.98,153.04C135.05,156.38 135.93,157.12 139.54,157.49C145.73,158.11 156.93,157.71 163.04,156.47C168.14,155.42 166.78,153.7 167.58,149.64C167.71,148.94 168.14,148.31 168.28,147.6C169.6,140.37 170.06,132.94 171.12,125.66C168,125.14 165.25,126.4 162.27,126.59Z">
  </path>
  <path
    android:fillColor="#FF131510"
    android:pathData="M245.79,86.76C246.26,86.1 249.37,82.05 249.74,81.85C250.42,81.52 251.01,82.74 251.7,83.15C256.25,85.92 263.53,85.01 268.23,83.01C276.42,79.54 281.77,70.73 283.8,62.36C284.69,58.66 286.58,51.33 281.1,50.79C278.08,50.5 272.43,51.71 269.46,52.57C268.94,52.95 268.31,53.07 267.69,53.16C256.1,57.25 248.96,66.88 249.16,79.25C249.19,80.77 246.76,82.81 245.79,84.12C244.77,85.47 243.78,87.12 242.76,88.43C242.57,88.66 242.76,88.97 242.09,88.8L241.84,81.04C247.46,78.19 246.77,69.22 245.54,64C242.91,52.95 232.38,45.33 221.79,42.71C220.58,42.41 214.94,41.27 214.13,41.51C210.91,42.47 210.1,51.68 210.32,54.5C211.32,67.35 222.81,78.49 235.21,80.83C236.24,81.03 239.58,80.94 240.07,81.56L240.89,95.09L240.19,95.58C239.33,94.2 236.64,93.38 235.79,92.32C235.11,91.48 235,89.56 233.86,88.07C225.94,77.75 206.41,77.47 195.54,82.7C190.18,85.28 189.03,87.12 192.83,92.31C196.26,96.99 202.57,100.19 208.18,101.39C215.06,102.87 228.9,102.37 233.87,96.61C234.38,96.01 235.07,94.41 235.2,94.38C236.3,94.11 239.76,97.13 240.26,98.15C240.91,99.44 240.32,99.88 240.32,101.01C240.32,101.84 240.56,105.11 240.06,105.46C239.62,105.76 238.7,105.48 238.14,105.6C237.61,105.72 236.53,106.13 235.93,106.33C234.44,106.82 231.24,109 230.46,109.12C229.37,109.3 228.43,108.59 227.51,108.56C222.05,108.38 215.09,110.61 211.67,115.04C207.88,119.93 206.72,129.4 209.31,135.01C210.01,136.51 211.49,138.21 213.18,138.51C214.08,138.67 215.88,138.31 216.35,138.87C217.91,143.76 218.5,154.91 222.87,157.97C228.12,161.64 244.03,161.66 249.76,158.77C257.37,154.93 258.76,140.15 261.45,132.77L264.01,119.43C264.47,118.74 266.19,119.43 266.96,119.45C269.09,119.52 276.56,119.72 277.92,118.46C279.99,116.54 278.31,110.31 277.42,107.95L276.83,106.77L276.24,105.59C270.4,97 254.66,91.43 245.63,97.51C245.05,97.9 245.25,98.55 244.25,98.75C241.43,99.32 241.97,97.37 242.1,95.14C242.32,91.44 243.77,89.66 245.8,86.77L245.79,86.76ZM240.04,108.38C239.93,109.93 239.52,111.47 239.73,113.09C239.74,113.32 239.45,113.83 239.29,113.83C238.11,113.83 234.81,114.06 233.99,113.83C233.61,113.72 231.93,110.44 232.21,110C232.81,109.07 238.35,107.05 239.59,107.04C240.31,107.04 240.08,107.8 240.05,108.38H240.04ZM243.26,100.28V105.73C243.26,108.12 246.54,111.26 247.83,112.94C248.06,113.24 248.4,113.32 248.27,113.83H241.65C241.41,113.83 241.11,113.11 241.19,112.8C241.49,109.56 241.82,106.31 242.09,103.07C242.21,101.6 241.4,99.81 243.26,100.27V100.28Z"
    android:strokeColor="#FF151713"
    android:strokeWidth="0.911673">
  </path>
  <path
    android:fillColor="#FF8E8F89"
    android:pathData="M276.81,106.76C276.67,106.45 276.13,106.16 276.22,105.58C276.68,106.26 276.56,106.28 276.81,106.76Z">
  </path>
  <path
    android:fillColor="#FF888F86"
    android:pathData="M277.41,107.94C276.88,107.69 276.99,107.1 276.82,106.76C277.04,107.22 277.13,107.2 277.41,107.94Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M262.1,106.76C262.55,105.37 260.52,104.12 259.42,103.41C255.93,101.16 251.19,99.7 247.09,99.1C246.4,98.45 249.42,97.56 249.73,97.47C259.07,94.92 272.25,99.49 275.98,108.91C276.67,110.64 277.77,115.16 276.97,116.77C276.42,117.88 270.64,117.99 269.3,117.96C260.85,117.73 247.53,115.24 245.13,105.64C244.85,104.54 244.24,101.36 245.34,100.7C245.93,100.34 251.17,101.73 252.23,102.07C254.78,102.89 257.1,104.15 259.38,105.5C260.33,106.07 260.66,107.13 262.11,106.75L262.1,106.76Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M224.37,110.37C225.18,110.29 226.77,110.12 227.48,110.33C229.01,110.81 226.21,112.5 225.79,112.97C224.07,114.84 221.96,117.94 221.05,120.3C220.75,121.08 219.8,123.58 221.08,123.81C221.92,123.96 222.93,120.45 223.35,119.64C224.12,118.14 228.81,111.23 230.43,111.49C231.22,111.62 231.83,113.67 231.96,114.39C233.61,123.68 229.11,132.02 220.37,135.51C217.35,136.71 213,138.16 211.09,134.69C208.38,129.74 209.6,120 213.25,115.72C215.73,112.83 220.64,110.74 224.38,110.36L224.37,110.37Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M241.4,115.34C243.65,114.59 248.5,116.05 251.05,115.61L256.5,117.8C256.51,118.19 254.18,118.49 253.71,118.53C250.87,118.85 246.77,119.17 244,119.15C243.53,119.15 241.67,119.1 241.35,119.02C240.68,118.87 240.63,115.6 241.4,115.34Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M237.32,115.09C240.78,114.94 238.99,116.17 239.01,118.85C238.93,118.95 238.84,119.03 238.72,119.05C238.55,119.08 235.9,118.89 235.46,118.83C234.46,118.72 233.97,118.58 233.83,117.52C233.77,117.09 233.76,115.87 233.98,115.57C234.15,115.31 236.76,115.11 237.32,115.08V115.09Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M262.12,118.97C261.42,118.52 256.7,119.81 255.43,119.97C248.35,120.89 240.97,120.71 233.86,120.33C233.47,127.23 228.96,132.81 223.24,136.21L217.92,138.15C218.76,142.05 219.35,146.23 220.45,150.05C221.02,152.05 221.37,153.15 222.47,154.78C222.53,154.89 222.6,154.98 222.65,155.05C223.02,155.56 222.91,155.94 223.69,156.52C224.36,157.02 225.95,157.6 226.77,157.85C232.98,159.65 245.39,160.33 250.68,156.22C254.71,153.07 258.4,138.36 259.67,133.04L262.37,119.54C262.4,119.31 262.31,119.1 262.11,118.97H262.12Z">
  </path>
  <path
    android:fillColor="#FF5C6A61"
    android:pathData="M269.46,52.57C269.07,53.16 268.33,53.2 267.69,53.16C268.35,52.93 268.74,52.78 269.46,52.57Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M214.63,43.19C215.23,43.01 220.62,44.08 221.61,44.34C234.73,47.73 246.15,58.53 244.73,73.03C244.6,74.34 243.31,78.76 241.93,79.06C241.22,79.22 240.53,75.72 240.21,74.9C239.14,72.15 237.25,69.06 235.43,66.72C234.65,65.71 228.03,58.57 227.46,58.48C226.9,58.39 226.31,59.25 226.62,59.92C227,60.74 231.77,65.15 232.81,66.4C235.01,69.02 237.14,72.02 238.44,75.19C238.72,75.88 239.58,78.11 239.67,78.69C239.83,79.66 239.24,79.68 238.44,79.63C226.55,78.85 213.15,67.51 212.06,55.35C211.87,53.26 212.22,43.88 214.62,43.17L214.63,43.19Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M233.5,93.27C232.42,91.39 216.17,90.79 213.52,89.49C213.46,89.19 213.63,88.45 213.84,88.21C217.55,88.48 221.2,89.14 224.88,89.68C227.34,90.04 229.89,90 232.38,90.86C233.5,91.55 233.87,91.12 233.26,89.98C232.39,88.67 230.35,86.61 228.85,86.15C220.52,79.14 203.25,79.53 194.26,85.26C191.27,87.18 192.18,88.86 194.13,91.3C201.41,100.43 216.87,102.56 227.38,98.67C228.79,98.15 234.55,95.1 233.5,93.27Z">
  </path>
  <path
    android:fillColor="#FF025047"
    android:pathData="M277.55,52.58C268.13,53.33 258.42,57.81 254.03,66.45C252.26,69.93 250.73,74.29 250.61,78.19C250.96,78.58 253.18,76 253.55,75.68C256.21,73.36 260.58,69.75 263.58,68.05C265.14,67.18 266.36,67.72 265.19,69.36C261.55,71.53 258.02,74.01 255.02,77.01C253.98,77.41 251.19,79.91 251.51,80.95C251.68,81.46 252.17,81.31 252.37,81.43C260.04,85.98 270.64,81.46 275.91,75.09C279.75,70.45 282.62,62.19 283.24,56.22C283.69,51.95 280.98,52.3 277.54,52.57L277.55,52.58Z">
  </path>
  <path
    android:fillColor="#FF131510"
    android:pathData="M233.25,89.97C233.56,90.42 234.02,90.69 233.84,91.44C233,91.83 232.47,90.89 232.37,90.85C233.32,90.93 233.34,90.93 233.25,89.97Z">
  </path>
  <path
    android:fillColor="#FF131510"
    android:pathData="M239.63,112.36L239.2,119.55H241.9L241.37,111.83L239.63,112.36Z"
    android:strokeColor="#FF151713"
    android:strokeWidth="0.838739">
  </path>
  <path
    android:fillColor="#FF141914"
    android:pathData="M72.13,64.99C76.22,58.5 90.62,58.36 95.03,64.69C101.9,74.54 86.41,80.63 78.83,76.38L78.23,76.58L70.57,88.92C71.01,91.57 72.01,93.28 70.72,95.96C68.94,99.67 65.43,98.6 64.37,99.78C64.04,100.13 60.17,107.86 60.02,108.46C59.86,109.05 59.87,109.6 59.91,110.18C62.75,109.93 61.95,108.11 62.55,106.51C63.86,103.05 66.47,100.41 70.34,100.01C71.31,99.91 72.18,100.42 72.96,100.23C74.57,99.86 78.29,96.49 80.2,95.87C80.83,94.81 78.88,92.8 78.67,91.64C77.92,87.5 80.14,84.16 83.53,82.09L85.16,81.28C92.47,78.72 100.89,79.64 103.69,87.8C107.07,97.68 97.68,105.15 88.36,101.49C85.97,100.55 84.18,98.93 82.09,97.54L76.21,101.03L82.12,105.7C83.21,106.38 84.15,110 84.75,110.4C85.96,111.19 87.68,110.15 88.33,113.33C88.97,116.52 85.32,129.95 84.23,133.89C82.6,139.82 78.46,155.23 73.02,158.1C71.31,159 67.44,159.33 65.42,159.45C60.27,159.76 46.49,159.69 42.27,157.35C33.54,152.51 28.87,135.93 25.74,127.06C25.05,126.27 22.08,126.35 20.67,126.02C6.28,122.57 11.46,100.12 24.76,99.21C28.82,98.94 30.68,102.87 32.11,103.2C32.75,103.34 33.92,102.77 34.88,102.81C39.18,103.04 43.61,104.33 47.3,106.51C48.09,106.81 48.41,106.5 48.11,105.7C42.25,98.75 33.1,92.03 24.09,90.23C23.52,95.36 14.07,99.93 9.61,100.01C5.54,100.09 0.86,96.93 0.16,92.79C-1.15,85.07 5.93,79.15 12.99,78.12C21.4,76.89 21.92,81.54 24.51,87.97C32.28,89.27 38.47,94.28 44.64,98.79L51.78,106.11C49.56,97.27 45.09,89.36 39.79,82.06C38.92,81.22 37.87,82.06 36.91,82.08C30.32,82.21 21.94,81.42 20.22,73.54C17.08,59.2 45.84,56.65 44.45,73.33C44.17,76.58 42.92,77.6 41.6,80.05C41.55,81.01 41.96,81.82 42.82,82.49C44.41,85.12 46.29,87.62 47.92,90.22L50.43,87.85C52.91,86.25 56.1,86.98 55.85,82.92C50.9,82.33 45.19,78.15 46.18,72.62C47.39,65.9 58.16,67.74 62.84,69.2C75,72.97 67.97,83.17 58.29,83.09C55.61,86.78 61.54,85.67 64.1,86.27C65.21,86.52 68.06,88.17 68.83,87.73C69.44,85.22 75.91,77.72 76.17,76.12C76.34,75.11 73.6,74.32 72.77,73.54C70.73,71.63 70.65,69.17 71.34,66.62L72.15,64.99H72.13Z">
  </path>
  <path
    android:fillColor="#FF141914"
    android:pathData="M42.81,82.5C41.68,81.69 40.84,81.44 41.58,80.06C41.87,80.81 42.4,81.83 42.81,82.5Z">
  </path>
  <path
    android:fillColor="#FF696B68"
    android:pathData="M71.31,66.62C71.67,65.28 71.63,65.77 72.12,64.99L71.31,66.62Z">
  </path>
  <path
    android:fillColor="#FF7D8980"
    android:pathData="M85.15,81.28L83.52,82.09C84.33,81.6 84,81.68 85.15,81.28Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M91.6,82.19C96.05,82.06 99.03,83.59 101.04,87.58C102.71,90.88 102.76,93.41 100.56,96.48C96.21,102.55 87.49,100.26 83.32,95.13C77.36,87.79 84,82.42 91.6,82.19Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M15.05,80.16C20.03,79.88 23.1,87.75 21.42,91.45C20.42,93.66 12.92,97.31 10.43,97.56C4.37,98.18 0.48,92.89 3,87.29C4.83,83.25 10.82,80.4 15.05,80.16Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M29.67,64.28C36.82,63.06 43.24,66.48 41.89,74.46C41.66,75.86 40.02,78.86 38.72,79.44C37.79,79.86 30.94,79.79 29.66,79.56C20.49,77.84 19.49,66.03 29.66,64.28H29.67Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M79.77,62.66C83.28,62.03 88.63,62.4 91.63,64.43C95.46,67.01 95.04,72.17 90.89,74.18C86.02,76.54 80.26,75.25 75.73,72.59C71.76,70.26 72.88,65.85 76.54,63.9C77.05,63.63 79.32,62.75 79.77,62.66Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M53.29,69.98C55.92,69.68 65.73,71.57 66.66,74.33C68.88,80.97 53.15,82.98 49.39,76.93C46.88,72.9 49.11,70.47 53.29,69.98Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M58.2,87.88C60.37,87.74 68.35,89.16 68.85,91.66C69.22,93.51 68.81,96.32 66.61,96.74C63.76,97.29 51.65,95.9 50.33,93.08C50.17,92.76 50.05,92.46 50.11,92.08C50.35,89.62 56.17,88.01 58.2,87.88Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M55.83,109.78V98.99C57.13,97.79 60.51,98.56 61.92,99.43C62.03,99.95 57.87,108.52 57.41,109.12C56.88,109.81 56.76,109.91 55.83,109.79V109.78Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M53.79,103.67L50.95,96.75C55.22,96.87 54.5,100.53 53.79,103.67Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M33.7,123.47C35.65,121.48 36.39,118.83 37.31,116.28C39.07,117.28 40.76,116.9 42.55,117.14C50.02,118.14 57.79,119.21 65.32,117.98C70.07,122.53 77.02,125.31 82.09,119.55C84.16,117.2 84.03,115.2 85.35,112.63C87.21,112.65 85.32,120.35 85.04,121.68C83.33,129.6 80.5,140.04 77.48,147.5C76.02,151.09 73.72,156.38 69.43,156.97C64.97,157.58 48.74,157.4 44.74,156.07C39.11,154.2 33.97,143.28 31.84,138.02C31.22,136.48 27.88,127.52 28.16,126.72C30.05,125.71 32.02,125.18 33.69,123.47H33.7Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M59.44,135.16C57.64,134.38 58.43,130.78 60.53,131.5C62.33,132.28 61.54,135.88 59.44,135.16Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M54.58,135.16C52.78,134.38 53.57,130.78 55.67,131.5C57.47,132.28 56.68,135.88 54.58,135.16Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M23.55,101.74C25.23,101.41 27,101.78 28.35,102.86C29.29,103.61 34.3,109.53 34.56,110.49C35.4,113.68 34.63,118.3 32.61,120.96C30.05,124.33 27.05,124.39 23.03,124.05C8.97,122.82 13.87,103.62 23.55,101.74Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M69.16,102.55C72.39,101.72 75.8,103.53 78.23,105.49C80.67,107.46 82.25,109.19 82.33,112.41C82.47,117.79 78.13,121.46 72.84,120.25C70.79,119.78 66.92,116.42 65.85,114.6C63.68,110.94 64.44,103.74 69.16,102.53V102.55Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M39.03,111.51C41.17,111.11 42.45,111.84 44.23,111.85C46.39,111.86 47.78,110.87 50.33,111.82C51.7,112.33 56.48,116.61 52.38,116.32L38.2,114.58C36.24,113.32 36.8,111.93 39.03,111.51Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M46.87,109.78H36.9L33.85,105.5C33.85,104.35 39.15,105.57 40.04,105.82C41.39,106.2 45.28,107.74 46.26,108.56C46.69,108.92 47,109.15 46.87,109.78Z">
  </path>
  <path
    android:fillColor="#FFFEFDED"
    android:pathData="M63.98,116.29H57.46L59.89,113.64L62.11,112.22C62.71,112.35 63.77,115.5 63.97,116.29H63.98Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M57.06,144.3C54.34,144.02 50.42,142.46 50.3,139.3C50.39,138.49 50.98,137.58 51.9,137.67C52.72,137.82 53.02,138.52 53.6,138.99C54.73,139.91 56.17,140.37 57.61,140.44C59.82,140.71 59.26,144.64 57.06,144.3L57.06,144.3Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M153.34,136.99C151.54,136.21 152.33,132.6 154.43,133.32C156.23,134.1 155.44,137.7 153.34,136.99Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M148.48,136.99C146.68,136.21 147.47,132.6 149.57,133.32C151.37,134.1 150.58,137.7 148.48,136.99Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M243.6,136.99C241.79,136.21 242.59,132.6 244.68,133.32C246.48,134.1 245.7,137.7 243.6,136.99Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M238.74,136.99C236.94,136.21 237.73,132.6 239.83,133.32C241.63,134.1 240.84,137.7 238.74,136.99Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M241.45,145.73C244.19,145.86 248.3,144.91 248.9,141.81C248.93,141 248.49,140.01 247.56,139.96C246.73,139.98 246.32,140.63 245.68,141.01C244.42,141.73 242.93,141.98 241.5,141.82C239.27,141.76 239.22,145.73 241.45,145.73L241.45,145.73Z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M149.1,147.08C143.83,144.41 148.49,138.1 153.17,140.02C158.73,142.47 153.89,149.14 149.1,147.08ZM151.48,143.65C151.51,143.65 151.54,143.65 151.57,143.64C151.4,143.6 151.23,143.6 151.05,143.62C151.19,143.64 151.34,143.65 151.48,143.65H151.48Z">
  </path>
  <path
    android:fillColor="#FFFFA946"
    android:pathData="M227.31,11.84C228.64,16.29 229.26,21.38 227.14,25.68C224.94,29.7 221.03,31.89 216.7,32.84C214.85,33.38 212.93,33.57 211.03,33.85C209.89,34.02 208.66,34.05 207.75,34.86C206.11,36.54 204.81,38.52 203.49,40.46C202.23,42.08 201.4,44.49 199.29,45.14C197.08,45.56 196.88,42.76 196.8,41.19C196.7,39.76 196.65,38.33 196.52,36.9C196.46,33.59 193.99,34.55 191.71,34.51C189.36,34.56 187.24,34.39 184.81,34.31C183.19,34.26 181.37,33.99 179.73,33.63C179.62,33.61 179.5,33.6 179.38,33.58C178.36,33.43 177.34,33.23 176.33,32.97C171.95,32.03 168,29.84 165.79,25.79C163.66,21.49 164.29,16.4 165.61,11.95C166.09,10.35 166.73,8.79 167.65,7.4C169.08,5.35 170.92,3.51 173.13,2.34C174.71,1.57 176.4,1.03 178.12,0.67C183.47,-0.13 188.9,0.15 194.3,0.21C195.24,0.18 196.17,0.14 197.11,0.1C203,0.1 208.96,-0.32 214.8,0.56C216.52,0.91 218.21,1.45 219.79,2.22C222.01,3.4 223.85,5.24 225.27,7.29C226.2,8.68 226.83,10.24 227.31,11.83L227.31,11.84Z">
  </path>
  <path
    android:fillColor="#FF1A1A1A"
    android:pathData="M201.92,23.48C200.24,23.44 198.71,22.46 197.56,21.29C194.4,23.73 189.79,24.53 187.14,20.94C184.37,22.95 180.95,23.96 177.82,22.1C177.34,21.82 176.9,21.47 176.46,21.12C176.28,20.98 176.1,20.84 176.03,20.61C175.87,20.13 176.02,19.55 176.43,19.22C176.99,18.74 177.55,19.1 178.06,19.45C178.34,19.62 178.62,19.79 178.9,19.94C179.59,20.31 180.34,20.54 181.11,20.64C182.96,20.84 184.74,19.97 186.23,18.94C185.46,16.4 185.67,13.44 187.57,11.44C189.41,9.27 192.4,10.13 192.13,13.14C191.91,15.36 190.37,17.66 188.94,19.32C190.92,21.78 194.22,21.07 196.48,19.4C195.56,16.41 196.43,11 199.94,10.12C200.98,9.94 201.94,10.71 202.27,11.67C203.07,14.25 201.05,17.72 199.39,19.63C201.02,21.15 202.79,21.44 204.76,20.36C203.36,17.21 204.38,12.48 207.9,11.28C210.21,10.74 210.97,12.93 210.6,14.82C210.26,16.83 209.31,18.71 208.09,20.31C209.43,20.88 211.02,20.81 212.39,20.35C212.96,20.13 213.47,19.81 213.96,19.46C214.47,19.12 214.92,18.48 215.61,18.6C216.16,18.72 216.37,19.32 216.29,19.82C216.22,20.4 215.79,20.8 215.35,21.12C214.43,21.84 213.43,22.47 212.32,22.83C210.3,23.39 207.9,23.36 206.15,22.09C204.9,22.93 203.43,23.49 201.91,23.48H201.92ZM206.62,18.84C207.57,17.59 208.35,16.11 208.55,14.53C208.69,13.63 208.3,13.41 207.56,13.92C207.18,14.22 206.89,14.62 206.66,15.05C206.11,16.23 206.14,17.64 206.62,18.84ZM198.33,17.68C199.22,16.56 199.94,15.28 200.28,13.89C200.54,13.06 200.14,11.96 199.3,12.97C198.24,14.27 198.12,16.08 198.33,17.68H198.33ZM188.06,17.16C188.88,16.1 189.63,14.93 189.99,13.63C190.26,12.45 189.34,12.44 188.76,13.23C187.82,14.32 187.8,15.82 188.06,17.16Z">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M80.91,185.34L74.12,185.93C73.77,185.96 73.44,185.75 73.33,185.43C72.86,184.04 71.96,181.68 71,180.18C69.97,178.55 68.18,183.18 67.28,186.12C67.19,186.42 66.9,186.62 66.56,186.63C65.27,186.67 62.94,186.83 60.76,187.27C57.57,187.91 62.81,190.71 64.63,192.43C66.45,194.15 61.21,198.66 62.35,201.24C63.49,203.82 68.95,197.37 70.32,196.51C71.69,195.65 76.7,201.02 78.75,201.24C80.8,201.45 77.61,194.36 76.7,192.43C76.14,191.23 78.97,188.6 81.48,186.64C82.05,186.19 81.66,185.28 80.91,185.34Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M117.41,185.34L110.62,185.93C110.27,185.96 109.94,185.75 109.83,185.43C109.36,184.04 108.46,181.68 107.5,180.18C106.47,178.55 104.68,183.18 103.79,186.12C103.69,186.42 103.4,186.62 103.07,186.63C101.77,186.67 99.43,186.83 97.26,187.27C94.07,187.91 99.31,190.71 101.13,192.43C102.95,194.15 97.71,198.66 98.85,201.24C99.99,203.82 105.46,197.37 106.82,196.51C108.19,195.65 113.2,201.02 115.25,201.24C117.3,201.45 114.11,194.36 113.2,192.43C112.64,191.23 115.47,188.6 117.98,186.64C118.55,186.19 118.16,185.28 117.41,185.34Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M153.91,185.34L147.12,185.93C146.77,185.96 146.44,185.75 146.33,185.43C145.86,184.04 144.96,181.68 144,180.18C142.97,178.55 141.18,183.18 140.29,186.12C140.19,186.42 139.9,186.62 139.57,186.63C138.27,186.67 135.93,186.83 133.76,187.27C130.57,187.91 135.81,190.71 137.63,192.43C139.45,194.15 134.21,198.66 135.35,201.24C136.49,203.82 141.96,197.37 143.32,196.51C144.69,195.65 149.7,201.02 151.75,201.24C153.8,201.45 150.61,194.36 149.7,192.43C149.13,191.23 151.97,188.6 154.48,186.64C155.05,186.19 154.66,185.28 153.91,185.34Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M189.09,185.34L182.3,185.93C181.94,185.96 181.61,185.75 181.51,185.43C181.04,184.04 180.13,181.68 179.18,180.18C178.15,178.55 176.36,183.18 175.46,186.12C175.37,186.42 175.07,186.62 174.74,186.63C173.44,186.67 171.11,186.83 168.93,187.27C165.74,187.91 170.98,190.71 172.8,192.43C174.62,194.15 169.39,198.66 170.52,201.24C171.66,203.82 177.13,197.37 178.49,196.51C179.86,195.65 184.87,201.02 186.92,201.24C188.97,201.45 185.78,194.36 184.87,192.43C184.31,191.23 187.14,188.6 189.65,186.64C190.22,186.19 189.83,185.28 189.09,185.34Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="2.0">
  </path>
  <path
    android:fillColor="#FFFAA848"
    android:pathData="M224.26,185.34L217.47,185.93C217.11,185.96 216.79,185.75 216.68,185.43C216.21,184.04 215.3,181.68 214.35,180.18C213.32,178.55 211.53,183.18 210.63,186.12C210.54,186.42 210.25,186.62 209.91,186.63C208.62,186.67 206.28,186.83 204.1,187.27C200.92,187.91 206.15,190.71 207.98,192.43C209.8,194.15 204.56,198.66 205.7,201.24C206.84,203.82 212.3,197.37 213.67,196.51C215.04,195.65 220.04,201.02 222.1,201.24C224.14,201.45 220.96,194.36 220.04,192.43C219.48,191.23 222.32,188.6 224.82,186.64C225.4,186.19 225.01,185.28 224.26,185.34Z"
    android:strokeColor="#FF000000"
    android:strokeWidth="2.0">
  </path>
</vector>
```

## res/drawable/insert_drive_file.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M6,2C4.9,2 4.01,2.9 4.01,4L4,20C4,21.1 4.89,22 5.99,22H18C19.1,22 20,21.1 20,20V8L14,2H6ZM13,9V3.5L18.5,9H13Z">
  </path>
</vector>
```

## res/drawable/launch.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M19,19H5V5H12V3H5C3.89,3 3,3.9 3,5V19C3,20.1 3.89,21 5,21H19C20.1,21 21,20.1 21,19V12H19V19ZM14,3V5H17.59L7.76,14.83L9.17,16.24L19,6.41V10H21V3H14Z">
  </path>
</vector>
```

## res/drawable/layers.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M11.99,18.54L4.62,12.81L3,14.07L12,21.07L21,14.07L19.37,12.8L11.99,18.54V18.54ZM12,16L19.36,10.27L21,9L12,2L3,9L4.63,10.27L12,16Z">
  </path>
</vector>
```

## res/drawable/line_chart.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M3.5,18.49L9.5,12.481L13.5,16.48L22,6.92L20.59,5.51L13.5,13.481L9.5,9.48L2,16.99L3.5,18.49Z">
  </path>
</vector>
```

## res/drawable/lock.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M18,8H17V6C17,3.24 14.76,1 12,1C9.24,1 7,3.24 7,6V8H6C4.9,8 4,8.9 4,10V20C4,21.1 4.9,22 6,22H18C19.1,22 20,21.1 20,20V10C20,8.9 19.1,8 18,8ZM12,17C10.9,17 10,16.1 10,15C10,13.9 10.9,13 12,13C13.1,13 14,13.9 14,15C14,16.1 13.1,17 12,17ZM15.1,8H8.9V6C8.9,4.29 10.29,2.9 12,2.9C13.71,2.9 15.1,4.29 15.1,6V8Z">
  </path>
</vector>
```

## res/drawable/notifications.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,22C13.1,22 14,21.1 14,20H10C10,21.1 10.89,22 12,22ZM18,16V11C18,7.93 16.36,5.36 13.5,4.68V4C13.5,3.17 12.83,2.5 12,2.5C11.17,2.5 10.5,3.17 10.5,4V4.68C7.63,5.36 6,7.92 6,11V16L4,18V19H20V18L18,16Z">
  </path>
</vector>
```

## res/drawable/person.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,12C14.21,12 16,10.21 16,8C16,5.79 14.21,4 12,4C9.79,4 8,5.79 8,8C8,10.21 9.79,12 12,12ZM12,14C9.33,14 4,15.34 4,18V20H20V18C20,15.34 14.67,14 12,14Z">
  </path>
</vector>
```

## res/drawable/phone.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M6.62,10.79C8.06,13.62 10.38,15.93 13.21,17.38L15.41,15.18C15.68,14.91 16.08,14.82 16.43,14.94C17.55,15.31 18.76,15.51 20,15.51C20.55,15.51 21,15.96 21,16.51V20C21,20.55 20.55,21 20,21C10.61,21 3,13.39 3,4C3,3.45 3.45,3 4,3H7.5C8.05,3 8.5,3.45 8.5,4C8.5,5.25 8.7,6.45 9.07,7.57C9.18,7.92 9.1,8.31 8.82,8.59L6.62,10.79Z">
  </path>
</vector>
```

## res/drawable/pip_accessibility_guide.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="192dp"
  android:width="286dp"
  android:viewportWidth="286.0"
  android:viewportHeight="192.0">
  <path
    android:fillColor="#FF312D37"
    android:pathData="M 16 0 L 270 0 Q 286 0 286 16 L 286 176 Q 286 192 270 192 L 16 192 Q 0 192 0 176 L 0 16 Q 0 0 16 0 Z">
  </path>
  <path
    android:fillColor="#FFFFFFFF"
    android:pathData="M33.6918 45.5L33.311 42.4538C33.0432 42.3641 32.7685 42.2385 32.487 42.077C32.2057 41.9153 31.9541 41.7423 31.7323 41.5577L28.911 42.75L26.6035 38.75L29.0438 36.9058C29.0208 36.7571 29.0044 36.6077 28.9948 36.4578C28.9851 36.3077 28.9803 36.1583 28.9803 36.0095C28.9803 35.8673 28.9851 35.7228 28.9948 35.576C29.0044 35.4292 29.0208 35.2686 29.0438 35.0943L26.6035 33.25L28.911 29.2693L31.7225 30.452C31.9637 30.261 32.2211 30.0863 32.4948 29.928C32.7684 29.7697 33.0373 29.6424 33.3015 29.5462L33.6918 26.5H38.3073L38.688 29.5557C38.988 29.6647 39.2594 29.792 39.5023 29.9375C39.7453 30.083 39.9905 30.2545 40.238 30.452L43.088 29.2693L45.3955 33.25L42.9168 35.123C42.9526 35.2845 42.9722 35.4355 42.9755 35.576C42.9787 35.7163 42.9803 35.8577 42.9803 36C42.9803 36.1358 42.977 36.274 42.9705 36.4145C42.9642 36.5548 42.9412 36.7154 42.9015 36.8963L45.361 38.75L43.0533 42.75L40.238 41.548C39.9905 41.7455 39.7379 41.9202 39.4803 42.072C39.2226 42.224 38.9585 42.3481 38.688 42.4443L38.3073 45.5H33.6918ZM34.9995 44H36.965L37.3245 41.3212C37.8348 41.1879 38.3012 40.9985 38.7235 40.753C39.146 40.5073 39.5534 40.1916 39.9458 39.8057L42.4303 40.85L43.415 39.15L41.2458 37.5155C41.3291 37.2565 41.3858 37.0026 41.4158 36.7537C41.4459 36.5051 41.461 36.2538 41.461 36C41.461 35.7397 41.4459 35.4884 41.4158 35.2463C41.3858 35.0039 41.3291 34.7564 41.2458 34.5038L43.434 32.85L42.4495 31.15L39.936 32.2095C39.6014 31.8518 39.2004 31.5358 38.7333 31.2615C38.2659 30.9872 37.7932 30.7929 37.315 30.6788L36.9995 28H35.015L34.684 30.6693C34.1738 30.7898 33.7028 30.9743 33.2708 31.223C32.8386 31.4718 32.4263 31.7923 32.034 32.1845L29.5495 31.15L28.565 32.85L30.7245 34.4595C30.6412 34.6968 30.5828 34.9437 30.5495 35.2C30.5162 35.4563 30.4995 35.7262 30.4995 36.0095C30.4995 36.2698 30.5162 36.525 30.5495 36.775C30.5828 37.025 30.638 37.2718 30.715 37.5155L28.565 39.15L29.5495 40.85L32.0245 39.8C32.404 40.1897 32.8098 40.5089 33.2418 40.7578C33.6739 41.0064 34.1515 41.1974 34.6745 41.3307L34.9995 44ZM36.011 39C36.843 39 37.551 38.708 38.135 38.124C38.719 37.54 39.011 36.832 39.011 36C39.011 35.168 38.719 34.46 38.135 33.876C37.551 33.292 36.843 33 36.011 33C35.1687 33 34.4581 33.292 33.8793 33.876C33.3004 34.46 33.011 35.168 33.011 36C33.011 36.832 33.3004 37.54 33.8793 38.124C34.4581 38.708 35.1687 39 36.011 39Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M58.272 42.192C57.184 42.192 56.2187 41.9467 55.376 41.456C54.5333 40.9653 53.872 40.2827 53.392 39.408C52.9227 38.5333 52.688 37.5307 52.688 36.4C52.688 35.2693 52.9227 34.272 53.392 33.408C53.872 32.5333 54.528 31.8507 55.36 31.36C56.192 30.8587 57.152 30.608 58.24 30.608C59.328 30.608 60.288 30.8587 61.12 31.36C61.952 31.8507 62.6027 32.5333 63.072 33.408C63.5413 34.272 63.776 35.2693 63.776 36.4C63.776 37.5307 63.5413 38.5333 63.072 39.408C62.6027 40.2827 61.952 40.9653 61.12 41.456C60.2987 41.9467 59.3493 42.192 58.272 42.192ZM58.272 40.752C59.04 40.752 59.7173 40.5653 60.304 40.192C60.8907 39.8187 61.3493 39.3067 61.68 38.656C62.0107 38.0053 62.176 37.2533 62.176 36.4C62.176 35.5573 62.0053 34.8107 61.664 34.16C61.3333 33.4987 60.8693 32.9813 60.272 32.608C59.6853 32.2347 59.008 32.048 58.24 32.048C57.472 32.048 56.7893 32.2347 56.192 32.608C55.5947 32.9813 55.1253 33.4987 54.784 34.16C54.4533 34.8107 54.288 35.5573 54.288 36.4C54.288 37.2533 54.4587 38.0053 54.8 38.656C55.1413 39.3067 55.6107 39.8187 56.208 40.192C56.816 40.5653 57.504 40.752 58.272 40.752ZM65.6048 45.2V34H67.0288L67.1248 35.472V45.2H65.6048ZM69.7488 42.192C69.0768 42.192 68.4901 42.016 67.9888 41.664C67.4981 41.312 67.1194 40.8213 66.8528 40.192C66.5861 39.5627 66.4528 38.832 66.4528 38C66.4528 37.1573 66.5861 36.4267 66.8528 35.808C67.1194 35.1787 67.4981 34.688 67.9888 34.336C68.4901 33.984 69.0768 33.808 69.7488 33.808C70.4634 33.808 71.0928 33.984 71.6368 34.336C72.1808 34.688 72.6021 35.1787 72.9008 35.808C73.2101 36.4267 73.3648 37.1573 73.3648 38C73.3648 38.832 73.2101 39.5627 72.9008 40.192C72.6021 40.8213 72.1808 41.312 71.6368 41.664C71.0928 42.016 70.4634 42.192 69.7488 42.192ZM69.3808 40.816C69.8608 40.816 70.2821 40.6987 70.6448 40.464C71.0074 40.2187 71.2901 39.888 71.4928 39.472C71.7061 39.0453 71.8128 38.5547 71.8128 38C71.8128 37.4453 71.7114 36.96 71.5088 36.544C71.3061 36.1173 71.0234 35.7867 70.6608 35.552C70.2981 35.3067 69.8768 35.184 69.3968 35.184C68.9594 35.184 68.5648 35.3067 68.2128 35.552C67.8714 35.7867 67.6048 36.1173 67.4128 36.544C67.2208 36.9707 67.1248 37.456 67.1248 38C67.1248 38.5547 67.2208 39.0453 67.4128 39.472C67.6048 39.888 67.8714 40.2187 68.2128 40.464C68.5541 40.6987 68.9434 40.816 69.3808 40.816ZM78.5608 42.192C77.7821 42.192 77.0941 42.016 76.4968 41.664C75.8994 41.3013 75.4301 40.8053 75.0888 40.176C74.7474 39.5467 74.5768 38.8213 74.5768 38C74.5768 37.1787 74.7474 36.4533 75.0888 35.824C75.4301 35.1947 75.8994 34.704 76.4968 34.352C77.1048 33.9893 77.7981 33.808 78.5768 33.808C79.3128 33.808 79.9581 33.9947 80.5128 34.368C81.0674 34.7307 81.4994 35.2533 81.8088 35.936C82.1288 36.608 82.2888 37.4027 82.2888 38.32H75.8248L76.1128 38.08C76.1128 38.6453 76.2248 39.136 76.4488 39.552C76.6728 39.968 76.9768 40.288 77.3608 40.512C77.7448 40.7253 78.1821 40.832 78.6727 40.832C79.2061 40.832 79.6488 40.7093 80.0008 40.464C80.3634 40.208 80.6461 39.888 80.8488 39.504L82.1608 40.112C81.9474 40.528 81.6701 40.896 81.3288 41.216C80.9874 41.5253 80.5821 41.7653 80.1128 41.936C79.6541 42.1067 79.1368 42.192 78.5608 42.192ZM76.2088 37.36L75.9048 37.12H80.9608L80.6728 37.36C80.6728 36.8907 80.5768 36.4907 80.3848 36.16C80.1928 35.8187 79.9368 35.5627 79.6168 35.392C79.2968 35.2107 78.9394 35.12 78.5448 35.12C78.1608 35.12 77.7874 35.2107 77.4248 35.392C77.0728 35.5627 76.7794 35.8133 76.5448 36.144C76.3208 36.4747 76.2088 36.88 76.2088 37.36ZM83.7904 42V34H85.2144L85.3104 35.472V42H83.7904ZM89.3264 42V37.904H90.8464V42H89.3264ZM89.3264 37.904C89.3264 37.1787 89.241 36.6293 89.0704 36.256C88.9104 35.872 88.681 35.6053 88.3824 35.456C88.0944 35.3067 87.7584 35.2267 87.3744 35.216C86.7237 35.216 86.217 35.4453 85.8544 35.904C85.4917 36.3627 85.3104 37.008 85.3104 37.84H84.6544C84.6544 36.9973 84.777 36.2773 85.0224 35.68C85.2784 35.072 85.6357 34.608 86.0944 34.288C86.5637 33.968 87.1184 33.808 87.7584 33.808C88.3877 33.808 88.9317 33.936 89.3904 34.192C89.8597 34.448 90.217 34.848 90.4624 35.392C90.7184 35.9253 90.8464 36.6293 90.8464 37.504V37.904H89.3264Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M97.216 42V30.8H100.8C101.941 30.8 102.949 31.04 103.824 31.52C104.709 32 105.397 32.6613 105.888 33.504C106.389 34.336 106.64 35.3013 106.64 36.4C106.64 37.488 106.389 38.4533 105.888 39.296C105.397 40.1387 104.709 40.8 103.824 41.28C102.949 41.76 101.941 42 100.8 42H97.216ZM99.408 39.952H100.8C101.312 39.952 101.787 39.8613 102.224 39.68C102.661 39.4987 103.04 39.248 103.36 38.928C103.691 38.608 103.947 38.2347 104.128 37.808C104.309 37.3707 104.4 36.9013 104.4 36.4C104.4 35.8987 104.309 35.4347 104.128 35.008C103.947 34.5707 103.691 34.192 103.36 33.872C103.04 33.552 102.661 33.3013 102.224 33.12C101.787 32.9387 101.312 32.848 100.8 32.848H99.408V39.952ZM111.875 42.192C111.064 42.192 110.339 42.016 109.699 41.664C109.07 41.3013 108.574 40.8053 108.211 40.176C107.859 39.5467 107.683 38.8213 107.683 38C107.683 37.1787 107.859 36.4533 108.211 35.824C108.563 35.1947 109.054 34.704 109.683 34.352C110.312 33.9893 111.032 33.808 111.843 33.808C112.664 33.808 113.39 33.9893 114.019 34.352C114.648 34.704 115.139 35.1947 115.491 35.824C115.843 36.4533 116.019 37.1787 116.019 38C116.019 38.8213 115.843 39.5467 115.491 40.176C115.139 40.8053 114.648 41.3013 114.019 41.664C113.4 42.016 112.686 42.192 111.875 42.192ZM111.875 40.24C112.27 40.24 112.616 40.144 112.915 39.952C113.214 39.76 113.443 39.4987 113.603 39.168C113.774 38.8267 113.859 38.4373 113.859 38C113.859 37.5627 113.774 37.1787 113.603 36.848C113.432 36.5067 113.192 36.24 112.883 36.048C112.584 35.856 112.238 35.76 111.843 35.76C111.459 35.76 111.112 35.856 110.803 36.048C110.504 36.24 110.27 36.5067 110.099 36.848C109.928 37.1787 109.843 37.5627 109.843 38C109.843 38.4373 109.928 38.8267 110.099 39.168C110.27 39.4987 110.51 39.76 110.819 39.952C111.128 40.144 111.48 40.24 111.875 40.24ZM124.556 42L127.212 34H129.356L126.636 42H124.556ZM119.244 42L121.804 34H123.644L121.116 42H119.244ZM119.036 42L116.316 34H118.46L121.004 42H119.036ZM124.556 42L122.06 34H123.884L126.428 42H124.556ZM130.428 42V34H132.412L132.54 35.472V42H130.428ZM135.724 42V37.904H137.836V42H135.724ZM135.724 37.904C135.724 37.36 135.66 36.9387 135.532 36.64C135.414 36.3413 135.244 36.128 135.02 36C134.796 35.8613 134.534 35.792 134.236 35.792C133.692 35.7813 133.27 35.9467 132.972 36.288C132.684 36.6293 132.54 37.136 132.54 37.808H131.836C131.836 36.9547 131.958 36.2347 132.204 35.648C132.46 35.0507 132.812 34.5973 133.26 34.288C133.718 33.968 134.252 33.808 134.86 33.808C135.489 33.808 136.028 33.936 136.476 34.192C136.924 34.448 137.265 34.848 137.5 35.392C137.734 35.9253 137.846 36.6187 137.836 37.472V37.904H135.724ZM139.521 42V30.8H141.633V42H139.521ZM147.219 42.192C146.408 42.192 145.683 42.016 145.043 41.664C144.414 41.3013 143.918 40.8053 143.555 40.176C143.203 39.5467 143.027 38.8213 143.027 38C143.027 37.1787 143.203 36.4533 143.555 35.824C143.907 35.1947 144.398 34.704 145.027 34.352C145.656 33.9893 146.376 33.808 147.187 33.808C148.008 33.808 148.734 33.9893 149.363 34.352C149.992 34.704 150.483 35.1947 150.835 35.824C151.187 36.4533 151.363 37.1787 151.363 38C151.363 38.8213 151.187 39.5467 150.835 40.176C150.483 40.8053 149.992 41.3013 149.363 41.664C148.744 42.016 148.03 42.192 147.219 42.192ZM147.219 40.24C147.614 40.24 147.96 40.144 148.259 39.952C148.558 39.76 148.787 39.4987 148.947 39.168C149.118 38.8267 149.203 38.4373 149.203 38C149.203 37.5627 149.118 37.1787 148.947 36.848C148.776 36.5067 148.536 36.24 148.227 36.048C147.928 35.856 147.582 35.76 147.187 35.76C146.803 35.76 146.456 35.856 146.147 36.048C145.848 36.24 145.614 36.5067 145.443 36.848C145.272 37.1787 145.187 37.5627 145.187 38C145.187 38.4373 145.272 38.8267 145.443 39.168C145.614 39.4987 145.854 39.76 146.163 39.952C146.472 40.144 146.824 40.24 147.219 40.24ZM157.588 42L157.524 40.384V37.952C157.524 37.472 157.47 37.0613 157.364 36.72C157.268 36.3787 157.108 36.1173 156.884 35.936C156.67 35.744 156.377 35.648 156.004 35.648C155.662 35.648 155.353 35.7227 155.076 35.872C154.798 36.0213 154.564 36.2507 154.372 36.56L152.516 35.92C152.665 35.5787 152.884 35.248 153.172 34.928C153.46 34.5973 153.833 34.3307 154.292 34.128C154.761 33.9147 155.332 33.808 156.004 33.808C156.814 33.808 157.486 33.9627 158.02 34.272C158.564 34.5813 158.964 35.0187 159.22 35.584C159.486 36.1387 159.614 36.8 159.604 37.568L159.556 42H157.588ZM155.348 42.192C154.388 42.192 153.641 41.9787 153.108 41.552C152.585 41.1253 152.324 40.5227 152.324 39.744C152.324 38.8907 152.606 38.2507 153.172 37.824C153.748 37.3867 154.553 37.168 155.588 37.168H157.62V38.736H156.324C155.63 38.736 155.15 38.8213 154.884 38.992C154.617 39.152 154.484 39.3813 154.484 39.68C154.484 39.9147 154.59 40.1013 154.804 40.24C155.017 40.368 155.316 40.432 155.7 40.432C156.052 40.432 156.361 40.352 156.628 40.192C156.905 40.0213 157.124 39.808 157.284 39.552C157.444 39.2853 157.524 39.0133 157.524 38.736H158.036C158.036 39.824 157.828 40.672 157.412 41.28C157.006 41.888 156.318 42.192 155.348 42.192ZM166.983 42L166.871 40.512V30.8H168.983V42H166.983ZM164.471 42.192C163.735 42.192 163.095 42.0213 162.551 41.68C162.018 41.3387 161.602 40.8533 161.303 40.224C161.004 39.5947 160.855 38.8533 160.855 38C160.855 37.136 161.004 36.3947 161.303 35.776C161.602 35.1467 162.018 34.6613 162.551 34.32C163.095 33.9787 163.735 33.808 164.471 33.808C165.143 33.808 165.708 33.9787 166.167 34.32C166.636 34.6613 166.994 35.1467 167.239 35.776C167.484 36.3947 167.607 37.136 167.607 38C167.607 38.8533 167.484 39.5947 167.239 40.224C166.994 40.8533 166.636 41.3387 166.167 41.68C165.708 42.0213 165.143 42.192 164.471 42.192ZM165.015 40.256C165.378 40.256 165.698 40.16 165.975 39.968C166.263 39.776 166.487 39.5093 166.647 39.168C166.807 38.8267 166.887 38.4373 166.887 38C166.887 37.5627 166.807 37.1733 166.647 36.832C166.487 36.4907 166.263 36.2293 165.975 36.048C165.698 35.856 165.372 35.76 164.999 35.76C164.615 35.76 164.279 35.856 163.991 36.048C163.703 36.2293 163.474 36.4907 163.303 36.832C163.132 37.1733 163.047 37.5627 163.047 38C163.047 38.4373 163.132 38.8267 163.303 39.168C163.474 39.5093 163.703 39.776 163.991 39.968C164.29 40.16 164.631 40.256 165.015 40.256ZM174.419 42.192C173.629 42.192 172.931 42.016 172.323 41.664C171.715 41.3013 171.235 40.8053 170.883 40.176C170.541 39.5467 170.371 38.8213 170.371 38C170.371 37.1787 170.547 36.4533 170.899 35.824C171.261 35.1947 171.752 34.704 172.371 34.352C173 33.9893 173.72 33.808 174.531 33.808C175.235 33.808 175.88 33.9947 176.467 34.368C177.064 34.7307 177.539 35.2693 177.891 35.984C178.253 36.688 178.435 37.5467 178.435 38.56H172.371L172.563 38.368C172.563 38.7627 172.659 39.1093 172.851 39.408C173.053 39.696 173.309 39.92 173.619 40.08C173.939 40.2293 174.28 40.304 174.643 40.304C175.08 40.304 175.437 40.2133 175.715 40.032C175.992 39.84 176.205 39.5947 176.355 39.296L178.243 40.032C178.019 40.48 177.725 40.8693 177.363 41.2C177.011 41.52 176.589 41.7653 176.099 41.936C175.608 42.1067 175.048 42.192 174.419 42.192ZM172.675 37.184L172.483 36.992H176.339L176.163 37.184C176.163 36.8 176.072 36.496 175.891 36.272C175.709 36.0373 175.485 35.8667 175.219 35.76C174.963 35.6533 174.712 35.6 174.467 35.6C174.221 35.6 173.96 35.6533 173.683 35.76C173.405 35.8667 173.165 36.0373 172.963 36.272C172.771 36.496 172.675 36.8 172.675 37.184ZM185.358 42L185.246 40.512V30.8H187.358V42H185.358ZM182.846 42.192C182.11 42.192 181.47 42.0213 180.926 41.68C180.393 41.3387 179.977 40.8533 179.678 40.224C179.379 39.5947 179.23 38.8533 179.23 38C179.23 37.136 179.379 36.3947 179.678 35.776C179.977 35.1467 180.393 34.6613 180.926 34.32C181.47 33.9787 182.11 33.808 182.846 33.808C183.518 33.808 184.083 33.9787 184.542 34.32C185.011 34.6613 185.369 35.1467 185.614 35.776C185.859 36.3947 185.982 37.136 185.982 38C185.982 38.8533 185.859 39.5947 185.614 40.224C185.369 40.8533 185.011 41.3387 184.542 41.68C184.083 42.0213 183.518 42.192 182.846 42.192ZM183.39 40.256C183.753 40.256 184.073 40.16 184.35 39.968C184.638 39.776 184.862 39.5093 185.022 39.168C185.182 38.8267 185.262 38.4373 185.262 38C185.262 37.5627 185.182 37.1733 185.022 36.832C184.862 36.4907 184.638 36.2293 184.35 36.048C184.073 35.856 183.747 35.76 183.374 35.76C182.99 35.76 182.654 35.856 182.366 36.048C182.078 36.2293 181.849 36.4907 181.678 36.832C181.507 37.1733 181.422 37.5627 181.422 38C181.422 38.4373 181.507 38.8267 181.678 39.168C181.849 39.5093 182.078 39.776 182.366 39.968C182.665 40.16 183.006 40.256 183.39 40.256ZM197.822 42L197.758 40.384V37.952C197.758 37.472 197.705 37.0613 197.598 36.72C197.502 36.3787 197.342 36.1173 197.118 35.936C196.905 35.744 196.611 35.648 196.238 35.648C195.897 35.648 195.587 35.7227 195.31 35.872C195.033 36.0213 194.798 36.2507 194.606 36.56L192.75 35.92C192.899 35.5787 193.118 35.248 193.406 34.928C193.694 34.5973 194.067 34.3307 194.526 34.128C194.995 33.9147 195.566 33.808 196.238 33.808C197.049 33.808 197.721 33.9627 198.254 34.272C198.798 34.5813 199.198 35.0187 199.454 35.584C199.721 36.1387 199.849 36.8 199.838 37.568L199.79 42H197.822ZM195.582 42.192C194.622 42.192 193.875 41.9787 193.342 41.552C192.819 41.1253 192.558 40.5227 192.558 39.744C192.558 38.8907 192.841 38.2507 193.406 37.824C193.982 37.3867 194.787 37.168 195.822 37.168H197.854V38.736H196.558C195.865 38.736 195.385 38.8213 195.118 38.992C194.851 39.152 194.718 39.3813 194.718 39.68C194.718 39.9147 194.825 40.1013 195.038 40.24C195.251 40.368 195.55 40.432 195.934 40.432C196.286 40.432 196.595 40.352 196.862 40.192C197.139 40.0213 197.358 39.808 197.518 39.552C197.678 39.2853 197.758 39.0133 197.758 38.736H198.27C198.27 39.824 198.062 40.672 197.646 41.28C197.241 41.888 196.553 42.192 195.582 42.192ZM201.601 45.2V34H203.585L203.713 35.472V45.2H201.601ZM206.129 42.192C205.457 42.192 204.887 42.0213 204.417 41.68C203.959 41.3387 203.607 40.8533 203.361 40.224C203.116 39.5947 202.993 38.8533 202.993 38C202.993 37.136 203.116 36.3947 203.361 35.776C203.607 35.1467 203.959 34.6613 204.417 34.32C204.887 33.9787 205.457 33.808 206.129 33.808C206.865 33.808 207.5 33.9787 208.033 34.32C208.577 34.6613 208.999 35.1467 209.297 35.776C209.596 36.3947 209.745 37.136 209.745 38C209.745 38.8533 209.596 39.5947 209.297 40.224C208.999 40.8533 208.577 41.3387 208.033 41.68C207.5 42.0213 206.865 42.192 206.129 42.192ZM205.585 40.256C205.969 40.256 206.305 40.16 206.593 39.968C206.892 39.776 207.127 39.5093 207.297 39.168C207.468 38.8267 207.553 38.4373 207.553 38C207.553 37.5627 207.468 37.1733 207.297 36.832C207.137 36.4907 206.908 36.2293 206.609 36.048C206.321 35.856 205.985 35.76 205.601 35.76C205.239 35.76 204.913 35.856 204.625 36.048C204.337 36.24 204.113 36.5067 203.953 36.848C203.793 37.1787 203.713 37.5627 203.713 38C203.713 38.4373 203.793 38.8267 203.953 39.168C204.113 39.5093 204.332 39.776 204.609 39.968C204.897 40.16 205.223 40.256 205.585 40.256ZM211.211 45.2V34H213.195L213.323 35.472V45.2H211.211ZM215.739 42.192C215.067 42.192 214.496 42.0213 214.027 41.68C213.568 41.3387 213.216 40.8533 212.971 40.224C212.725 39.5947 212.603 38.8533 212.603 38C212.603 37.136 212.725 36.3947 212.971 35.776C213.216 35.1467 213.568 34.6613 214.027 34.32C214.496 33.9787 215.067 33.808 215.739 33.808C216.475 33.808 217.109 33.9787 217.643 34.32C218.187 34.6613 218.608 35.1467 218.907 35.776C219.205 36.3947 219.355 37.136 219.355 38C219.355 38.8533 219.205 39.5947 218.907 40.224C218.608 40.8533 218.187 41.3387 217.643 41.68C217.109 42.0213 216.475 42.192 215.739 42.192ZM215.195 40.256C215.579 40.256 215.915 40.16 216.203 39.968C216.501 39.776 216.736 39.5093 216.907 39.168C217.077 38.8267 217.163 38.4373 217.163 38C217.163 37.5627 217.077 37.1733 216.907 36.832C216.747 36.4907 216.517 36.2293 216.219 36.048C215.931 35.856 215.595 35.76 215.211 35.76C214.848 35.76 214.523 35.856 214.235 36.048C213.947 36.24 213.723 36.5067 213.563 36.848C213.403 37.1787 213.323 37.5627 213.323 38C213.323 38.4373 213.403 38.8267 213.563 39.168C213.723 39.5093 213.941 39.776 214.219 39.968C214.507 40.16 214.832 40.256 215.195 40.256ZM223.732 42.192C223.22 42.192 222.74 42.1173 222.292 41.968C221.844 41.808 221.449 41.584 221.108 41.296C220.767 40.9973 220.5 40.6347 220.308 40.208L222.116 39.376C222.276 39.632 222.495 39.856 222.772 40.048C223.049 40.2293 223.369 40.32 223.732 40.32C224.084 40.32 224.356 40.272 224.548 40.176C224.74 40.0693 224.836 39.92 224.836 39.728C224.836 39.536 224.756 39.3973 224.596 39.312C224.447 39.216 224.239 39.136 223.972 39.072L223.236 38.88C222.468 38.6773 221.86 38.3573 221.412 37.92C220.975 37.472 220.756 36.96 220.756 36.384C220.756 35.5627 221.017 34.928 221.54 34.48C222.073 34.032 222.825 33.808 223.796 33.808C224.297 33.808 224.761 33.8827 225.188 34.032C225.625 34.1813 225.999 34.3893 226.308 34.656C226.617 34.9227 226.831 35.232 226.948 35.584L225.204 36.384C225.129 36.1707 224.948 36 224.66 35.872C224.372 35.7333 224.084 35.664 223.796 35.664C223.508 35.664 223.284 35.728 223.124 35.856C222.975 35.9733 222.9 36.1387 222.9 36.352C222.9 36.4907 222.975 36.608 223.124 36.704C223.273 36.7893 223.487 36.864 223.764 36.928L224.804 37.184C225.327 37.312 225.743 37.52 226.052 37.808C226.372 38.0853 226.601 38.4 226.74 38.752C226.889 39.0933 226.964 39.4293 226.964 39.76C226.964 40.24 226.82 40.6667 226.532 41.04C226.255 41.4027 225.871 41.6853 225.38 41.888C224.9 42.0907 224.351 42.192 223.732 42.192Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M31 82C29.3333 82 27.9167 81.4167 26.75 80.25C25.5833 79.0833 25 77.6667 25 76C25 74.3333 25.5833 72.9167 26.75 71.75C27.9167 70.5833 29.3333 70 31 70H41C42.6667 70 44.0833 70.5833 45.25 71.75C46.4167 72.9167 47 74.3333 47 76C47 77.6667 46.4167 79.0833 45.25 80.25C44.0833 81.4167 42.6667 82 41 82H31ZM31 80H41C42.1 80 43.0417 79.6083 43.825 78.825C44.6083 78.0417 45 77.1 45 76C45 74.9 44.6083 73.9583 43.825 73.175C43.0417 72.3917 42.1 72 41 72H31C29.9 72 28.9583 72.3917 28.175 73.175C27.3917 73.9583 27 74.9 27 76C27 77.1 27.3917 78.0417 28.175 78.825C28.9583 79.6083 29.9 80 31 80ZM41 79C41.8333 79 42.5417 78.7083 43.125 78.125C43.7083 77.5417 44 76.8333 44 76C44 75.1667 43.7083 74.4583 43.125 73.875C42.5417 73.2917 41.8333 73 41 73C40.1667 73 39.4583 73.2917 38.875 73.875C38.2917 74.4583 38 75.1667 38 76C38 76.8333 38.2917 77.5417 38.875 78.125C39.4583 78.7083 40.1667 79 41 79Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M55.696 82V72.24H52.192V70.8H60.784V72.24H57.28V82H55.696ZM66.7616 82L66.6656 80.528V74H68.1696V82H66.7616ZM61.1296 78.096V74H62.6496V78.096H61.1296ZM62.6496 78.096C62.6496 78.8107 62.7296 79.36 62.8896 79.744C63.0603 80.128 63.295 80.3947 63.5936 80.544C63.8923 80.6933 64.2283 80.7733 64.6016 80.784C65.2523 80.784 65.759 80.5547 66.1216 80.096C66.4843 79.6373 66.6656 78.992 66.6656 78.16H67.3216C67.3216 79.0027 67.1936 79.728 66.9376 80.336C66.6923 80.9333 66.3403 81.392 65.8816 81.712C65.423 82.032 64.863 82.192 64.2016 82.192C63.583 82.192 63.039 82.064 62.5696 81.808C62.111 81.552 61.7536 81.152 61.4976 80.608C61.2523 80.064 61.1296 79.36 61.1296 78.496V78.096H62.6496ZM71.2184 77.696C71.2184 76.832 71.3837 76.128 71.7144 75.584C72.045 75.04 72.4717 74.6347 72.9944 74.368C73.517 74.1013 74.0664 73.968 74.6424 73.968V75.408C74.1624 75.408 73.7037 75.4827 73.2664 75.632C72.8397 75.7707 72.4877 76.0053 72.2104 76.336C71.9437 76.656 71.8104 77.0933 71.8104 77.648L71.2184 77.696ZM70.2904 82V74H71.8104V82H70.2904ZM75.8685 82V74H77.2925L77.3885 75.472V82H75.8685ZM81.4045 82V77.904H82.9245V82H81.4045ZM81.4045 77.904C81.4045 77.1787 81.3192 76.6293 81.1485 76.256C80.9885 75.872 80.7592 75.6053 80.4605 75.456C80.1725 75.3067 79.8365 75.2267 79.4525 75.216C78.8018 75.216 78.2952 75.4453 77.9325 75.904C77.5698 76.3627 77.3885 77.008 77.3885 77.84H76.7325C76.7325 76.9973 76.8552 76.2773 77.1005 75.68C77.3565 75.072 77.7138 74.608 78.1725 74.288C78.6418 73.968 79.1965 73.808 79.8365 73.808C80.4658 73.808 81.0098 73.936 81.4685 74.192C81.9378 74.448 82.2952 74.848 82.5405 75.392C82.7965 75.9253 82.9245 76.6293 82.9245 77.504V77.904H81.4045ZM92.3595 82.192C91.5595 82.192 90.8555 82.016 90.2475 81.664C89.6395 81.3013 89.1595 80.8053 88.8075 80.176C88.4662 79.5467 88.2955 78.8213 88.2955 78C88.2955 77.1787 88.4662 76.4533 88.8075 75.824C89.1488 75.1947 89.6235 74.704 90.2315 74.352C90.8395 73.9893 91.5382 73.808 92.3275 73.808C93.1168 73.808 93.8155 73.9893 94.4235 74.352C95.0315 74.704 95.5062 75.1947 95.8475 75.824C96.1888 76.4533 96.3595 77.1787 96.3595 78C96.3595 78.8213 96.1888 79.5467 95.8475 80.176C95.5062 80.8053 95.0315 81.3013 94.4235 81.664C93.8262 82.016 93.1382 82.192 92.3595 82.192ZM92.3595 80.8C92.8395 80.8 93.2662 80.6827 93.6395 80.448C94.0128 80.2027 94.3008 79.872 94.5035 79.456C94.7168 79.04 94.8235 78.5547 94.8235 78C94.8235 77.4453 94.7168 76.96 94.5035 76.544C94.3008 76.128 94.0075 75.8027 93.6235 75.568C93.2395 75.3227 92.8075 75.2 92.3275 75.2C91.8368 75.2 91.4048 75.3227 91.0315 75.568C90.6582 75.8027 90.3648 76.128 90.1515 76.544C89.9382 76.96 89.8315 77.4453 89.8315 78C89.8315 78.5547 89.9382 79.04 90.1515 79.456C90.3648 79.872 90.6635 80.2027 91.0475 80.448C91.4315 80.6827 91.8688 80.8 92.3595 80.8ZM98.0247 82V74H99.4488L99.5448 75.472V82H98.0247ZM103.561 82V77.904H105.081V82H103.561ZM103.561 77.904C103.561 77.1787 103.475 76.6293 103.305 76.256C103.145 75.872 102.915 75.6053 102.617 75.456C102.329 75.3067 101.993 75.2267 101.609 75.216C100.958 75.216 100.451 75.4453 100.089 75.904C99.7261 76.3627 99.5448 77.008 99.5448 77.84H98.8888C98.8888 76.9973 99.0114 76.2773 99.2568 75.68C99.5128 75.072 99.8701 74.608 100.329 74.288C100.798 73.968 101.353 73.808 101.993 73.808C102.622 73.808 103.166 73.936 103.625 74.192C104.094 74.448 104.451 74.848 104.697 75.392C104.953 75.9253 105.081 76.6293 105.081 77.504V77.904H103.561Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M120.192 82L123.408 70.8H125.632L122.288 82H120.192ZM113.44 82L110.128 70.8H112.352L115.536 82H113.44ZM113.728 82L116.784 70.8H118.768L115.728 82H113.728ZM119.984 82L116.976 70.8H118.96L122.08 82H119.984ZM126.806 82V74H128.918V82H126.806ZM127.862 72.704C127.542 72.704 127.259 72.5867 127.014 72.352C126.768 72.1067 126.646 71.8187 126.646 71.488C126.646 71.1573 126.768 70.8747 127.014 70.64C127.259 70.3947 127.542 70.272 127.862 70.272C128.192 70.272 128.475 70.3947 128.71 70.64C128.955 70.8747 129.078 71.1573 129.078 71.488C129.078 71.8187 128.955 72.1067 128.71 72.352C128.475 72.5867 128.192 72.704 127.862 72.704ZM133.857 82.192C133.345 82.192 132.865 82.1173 132.417 81.968C131.969 81.808 131.574 81.584 131.233 81.296C130.892 80.9973 130.625 80.6347 130.433 80.208L132.241 79.376C132.401 79.632 132.62 79.856 132.897 80.048C133.174 80.2293 133.494 80.32 133.857 80.32C134.209 80.32 134.481 80.272 134.673 80.176C134.865 80.0693 134.961 79.92 134.961 79.728C134.961 79.536 134.881 79.3973 134.721 79.312C134.572 79.216 134.364 79.136 134.097 79.072L133.361 78.88C132.593 78.6773 131.985 78.3573 131.537 77.92C131.1 77.472 130.881 76.96 130.881 76.384C130.881 75.5627 131.142 74.928 131.665 74.48C132.198 74.032 132.95 73.808 133.921 73.808C134.422 73.808 134.886 73.8827 135.313 74.032C135.75 74.1813 136.124 74.3893 136.433 74.656C136.742 74.9227 136.956 75.232 137.073 75.584L135.329 76.384C135.254 76.1707 135.073 76 134.785 75.872C134.497 75.7333 134.209 75.664 133.921 75.664C133.633 75.664 133.409 75.728 133.249 75.856C133.1 75.9733 133.025 76.1387 133.025 76.352C133.025 76.4907 133.1 76.608 133.249 76.704C133.398 76.7893 133.612 76.864 133.889 76.928L134.929 77.184C135.452 77.312 135.868 77.52 136.177 77.808C136.497 78.0853 136.726 78.4 136.865 78.752C137.014 79.0933 137.089 79.4293 137.089 79.76C137.089 80.24 136.945 80.6667 136.657 81.04C136.38 81.4027 135.996 81.6853 135.505 81.888C135.025 82.0907 134.476 82.192 133.857 82.192ZM138.398 85.2V74H140.382L140.51 75.472V85.2H138.398ZM142.926 82.192C142.254 82.192 141.684 82.0213 141.214 81.68C140.756 81.3387 140.404 80.8533 140.158 80.224C139.913 79.5947 139.79 78.8533 139.79 78C139.79 77.136 139.913 76.3947 140.158 75.776C140.404 75.1467 140.756 74.6613 141.214 74.32C141.684 73.9787 142.254 73.808 142.926 73.808C143.662 73.808 144.297 73.9787 144.83 74.32C145.374 74.6613 145.796 75.1467 146.094 75.776C146.393 76.3947 146.542 77.136 146.542 78C146.542 78.8533 146.393 79.5947 146.094 80.224C145.796 80.8533 145.374 81.3387 144.83 81.68C144.297 82.0213 143.662 82.192 142.926 82.192ZM142.382 80.256C142.766 80.256 143.102 80.16 143.39 79.968C143.689 79.776 143.924 79.5093 144.094 79.168C144.265 78.8267 144.35 78.4373 144.35 78C144.35 77.5627 144.265 77.1733 144.094 76.832C143.934 76.4907 143.705 76.2293 143.406 76.048C143.118 75.856 142.782 75.76 142.398 75.76C142.036 75.76 141.71 75.856 141.422 76.048C141.134 76.24 140.91 76.5067 140.75 76.848C140.59 77.1787 140.51 77.5627 140.51 78C140.51 78.4373 140.59 78.8267 140.75 79.168C140.91 79.5093 141.129 79.776 141.406 79.968C141.694 80.16 142.02 80.256 142.382 80.256ZM149.416 77.792C149.416 76.928 149.581 76.2133 149.912 75.648C150.253 75.0827 150.685 74.6613 151.208 74.384C151.741 74.1067 152.296 73.968 152.872 73.968V76.016C152.381 76.016 151.917 76.0747 151.48 76.192C151.053 76.3093 150.706 76.5013 150.44 76.768C150.173 77.0347 150.04 77.376 150.04 77.792H149.416ZM147.928 82V74H150.04V82H147.928ZM158.107 82V70.8H165.291V72.8H160.299V75.488H164.459V77.488H160.299V82H158.107ZM166.662 82V70.8H168.774V82H166.662ZM174.36 82.192C173.549 82.192 172.824 82.016 172.184 81.664C171.554 81.3013 171.058 80.8053 170.696 80.176C170.344 79.5467 170.168 78.8213 170.168 78C170.168 77.1787 170.344 76.4533 170.696 75.824C171.048 75.1947 171.538 74.704 172.168 74.352C172.797 73.9893 173.517 73.808 174.328 73.808C175.149 73.808 175.874 73.9893 176.504 74.352C177.133 74.704 177.624 75.1947 177.976 75.824C178.328 76.4533 178.503 77.1787 178.503 78C178.503 78.8213 178.328 79.5467 177.976 80.176C177.624 80.8053 177.133 81.3013 176.504 81.664C175.885 82.016 175.17 82.192 174.36 82.192ZM174.36 80.24C174.754 80.24 175.101 80.144 175.4 79.952C175.698 79.76 175.928 79.4987 176.088 79.168C176.258 78.8267 176.344 78.4373 176.344 78C176.344 77.5627 176.258 77.1787 176.088 76.848C175.917 76.5067 175.677 76.24 175.368 76.048C175.069 75.856 174.722 75.76 174.328 75.76C173.944 75.76 173.597 75.856 173.288 76.048C172.989 76.24 172.754 76.5067 172.584 76.848C172.413 77.1787 172.328 77.5627 172.328 78C172.328 78.4373 172.413 78.8267 172.584 79.168C172.754 79.4987 172.994 79.76 173.304 79.952C173.613 80.144 173.965 80.24 174.36 80.24ZM187.041 82L189.697 74H191.841L189.121 82H187.041ZM181.729 82L184.289 74H186.129L183.601 82H181.729ZM181.521 82L178.801 74H180.945L183.489 82H181.521ZM187.041 82L184.545 74H186.369L188.913 82H187.041Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M41 122C42.6667 122 44.0833 121.417 45.25 120.25C46.4167 119.083 47 117.667 47 116C47 114.333 46.4167 112.917 45.25 111.75C44.0833 110.583 42.6667 110 41 110H31C29.3333 110 27.9167 110.583 26.75 111.75C25.5833 112.917 25 114.333 25 116C25 117.667 25.5833 119.083 26.75 120.25C27.9167 121.417 29.3333 122 31 122H41ZM41 120H31C29.9 120 28.9583 119.608 28.175 118.825C27.3917 118.042 27 117.1 27 116C27 114.9 27.3917 113.958 28.175 113.175C28.9583 112.392 29.9 112 31 112H41C42.1 112 43.0417 112.392 43.825 113.175C44.6083 113.958 45 114.9 45 116C45 117.1 44.6083 118.042 43.825 118.825C43.0417 119.608 42.1 120 41 120ZM31 119C30.1667 119 29.4583 118.708 28.875 118.125C28.2917 117.542 28 116.833 28 116C28 115.167 28.2917 114.458 28.875 113.875C29.4583 113.292 30.1667 113 31 113C31.8333 113 32.5417 113.292 33.125 113.875C33.7083 114.458 34 115.167 34 116C34 116.833 33.7083 117.542 33.125 118.125C32.5417 118.708 31.8333 119 31 119Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M54.448 118.448L53.984 116.784L59.696 110.8H61.696L54.448 118.448ZM53.424 122V110.8H54.944V122H53.424ZM59.968 122L55.408 116.304L56.48 115.312L61.904 122H59.968ZM66.3576 122.192C65.579 122.192 64.891 122.016 64.2936 121.664C63.6963 121.301 63.227 120.805 62.8856 120.176C62.5443 119.547 62.3736 118.821 62.3736 118C62.3736 117.179 62.5443 116.453 62.8856 115.824C63.227 115.195 63.6963 114.704 64.2936 114.352C64.9016 113.989 65.595 113.808 66.3736 113.808C67.1096 113.808 67.755 113.995 68.3096 114.368C68.8643 114.731 69.2963 115.253 69.6056 115.936C69.9256 116.608 70.0856 117.403 70.0856 118.32H63.6216L63.9096 118.08C63.9096 118.645 64.0216 119.136 64.2456 119.552C64.4696 119.968 64.7736 120.288 65.1576 120.512C65.5416 120.725 65.979 120.832 66.4696 120.832C67.003 120.832 67.4456 120.709 67.7976 120.464C68.1603 120.208 68.443 119.888 68.6456 119.504L69.9576 120.112C69.7443 120.528 69.467 120.896 69.1256 121.216C68.7843 121.525 68.379 121.765 67.9096 121.936C67.451 122.107 66.9336 122.192 66.3576 122.192ZM64.0056 117.36L63.7016 117.12H68.7576L68.4696 117.36C68.4696 116.891 68.3736 116.491 68.1816 116.16C67.9896 115.819 67.7336 115.563 67.4136 115.392C67.0936 115.211 66.7363 115.12 66.3416 115.12C65.9576 115.12 65.5843 115.211 65.2216 115.392C64.8696 115.563 64.5763 115.813 64.3416 116.144C64.1176 116.475 64.0056 116.88 64.0056 117.36ZM75.1233 122.192C74.3446 122.192 73.6566 122.016 73.0593 121.664C72.4619 121.301 71.9926 120.805 71.6513 120.176C71.3099 119.547 71.1393 118.821 71.1393 118C71.1393 117.179 71.3099 116.453 71.6513 115.824C71.9926 115.195 72.4619 114.704 73.0593 114.352C73.6673 113.989 74.3606 113.808 75.1393 113.808C75.8753 113.808 76.5206 113.995 77.0753 114.368C77.6299 114.731 78.0619 115.253 78.3713 115.936C78.6913 116.608 78.8513 117.403 78.8513 118.32H72.3873L72.6753 118.08C72.6753 118.645 72.7873 119.136 73.0113 119.552C73.2353 119.968 73.5393 120.288 73.9233 120.512C74.3073 120.725 74.7446 120.832 75.2352 120.832C75.7686 120.832 76.2113 120.709 76.5633 120.464C76.9259 120.208 77.2086 119.888 77.4113 119.504L78.7233 120.112C78.5099 120.528 78.2326 120.896 77.8913 121.216C77.5499 121.525 77.1446 121.765 76.6753 121.936C76.2166 122.107 75.6993 122.192 75.1233 122.192ZM72.7713 117.36L72.4673 117.12H77.5233L77.2353 117.36C77.2353 116.891 77.1393 116.491 76.9473 116.16C76.7553 115.819 76.4993 115.563 76.1793 115.392C75.8593 115.211 75.5019 115.12 75.1073 115.12C74.7233 115.12 74.3499 115.211 73.9873 115.392C73.6353 115.563 73.3419 115.813 73.1073 116.144C72.8833 116.475 72.7713 116.88 72.7713 117.36ZM80.4329 125.2V114H81.8569L81.9529 115.472V125.2H80.4329ZM84.5769 122.192C83.9049 122.192 83.3182 122.016 82.8169 121.664C82.3262 121.312 81.9475 120.821 81.6809 120.192C81.4142 119.563 81.2809 118.832 81.2809 118C81.2809 117.157 81.4142 116.427 81.6809 115.808C81.9475 115.179 82.3262 114.688 82.8169 114.336C83.3182 113.984 83.9049 113.808 84.5769 113.808C85.2915 113.808 85.9209 113.984 86.4649 114.336C87.0089 114.688 87.4302 115.179 87.7289 115.808C88.0382 116.427 88.1929 117.157 88.1929 118C88.1929 118.832 88.0382 119.563 87.7289 120.192C87.4302 120.821 87.0089 121.312 86.4649 121.664C85.9209 122.016 85.2915 122.192 84.5769 122.192ZM84.2089 120.816C84.6889 120.816 85.1102 120.699 85.4729 120.464C85.8355 120.219 86.1182 119.888 86.3209 119.472C86.5342 119.045 86.6409 118.555 86.6409 118C86.6409 117.445 86.5395 116.96 86.3369 116.544C86.1342 116.117 85.8515 115.787 85.4889 115.552C85.1262 115.307 84.7049 115.184 84.2249 115.184C83.7875 115.184 83.3929 115.307 83.0409 115.552C82.6995 115.787 82.4329 116.117 82.2409 116.544C82.0489 116.971 81.9529 117.456 81.9529 118C81.9529 118.555 82.0489 119.045 82.2409 119.472C82.4329 119.888 82.6995 120.219 83.0409 120.464C83.3822 120.699 83.7715 120.816 84.2089 120.816Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M94.216 122V110.8H101.4V112.8H96.408V115.488H100.568V117.488H96.408V122H94.216ZM102.771 122V110.8H104.883V122H102.771ZM110.469 122.192C109.658 122.192 108.933 122.016 108.293 121.664C107.664 121.301 107.168 120.805 106.805 120.176C106.453 119.547 106.277 118.821 106.277 118C106.277 117.179 106.453 116.453 106.805 115.824C107.157 115.195 107.648 114.704 108.277 114.352C108.906 113.989 109.626 113.808 110.437 113.808C111.258 113.808 111.984 113.989 112.613 114.352C113.242 114.704 113.733 115.195 114.085 115.824C114.437 116.453 114.613 117.179 114.613 118C114.613 118.821 114.437 119.547 114.085 120.176C113.733 120.805 113.242 121.301 112.613 121.664C111.994 122.016 111.28 122.192 110.469 122.192ZM110.469 120.24C110.864 120.24 111.21 120.144 111.509 119.952C111.808 119.76 112.037 119.499 112.197 119.168C112.368 118.827 112.453 118.437 112.453 118C112.453 117.563 112.368 117.179 112.197 116.848C112.026 116.507 111.786 116.24 111.477 116.048C111.178 115.856 110.832 115.76 110.437 115.76C110.053 115.76 109.706 115.856 109.397 116.048C109.098 116.24 108.864 116.507 108.693 116.848C108.522 117.179 108.437 117.563 108.437 118C108.437 118.437 108.522 118.827 108.693 119.168C108.864 119.499 109.104 119.76 109.413 119.952C109.722 120.144 110.074 120.24 110.469 120.24ZM123.15 122L125.806 114H127.95L125.23 122H123.15ZM117.838 122L120.398 114H122.238L119.71 122H117.838ZM117.63 122L114.91 114H117.054L119.598 122H117.63ZM123.15 122L120.654 114H122.478L125.022 122H123.15ZM135.826 122.192C135.314 122.192 134.834 122.117 134.386 121.968C133.938 121.808 133.543 121.584 133.202 121.296C132.861 120.997 132.594 120.635 132.402 120.208L134.21 119.376C134.37 119.632 134.589 119.856 134.866 120.048C135.143 120.229 135.463 120.32 135.826 120.32C136.178 120.32 136.45 120.272 136.642 120.176C136.834 120.069 136.93 119.92 136.93 119.728C136.93 119.536 136.85 119.397 136.69 119.312C136.541 119.216 136.333 119.136 136.066 119.072L135.33 118.88C134.562 118.677 133.954 118.357 133.506 117.92C133.069 117.472 132.85 116.96 132.85 116.384C132.85 115.563 133.111 114.928 133.634 114.48C134.167 114.032 134.919 113.808 135.89 113.808C136.391 113.808 136.855 113.883 137.282 114.032C137.719 114.181 138.093 114.389 138.402 114.656C138.711 114.923 138.925 115.232 139.042 115.584L137.298 116.384C137.223 116.171 137.042 116 136.754 115.872C136.466 115.733 136.178 115.664 135.89 115.664C135.602 115.664 135.378 115.728 135.218 115.856C135.069 115.973 134.994 116.139 134.994 116.352C134.994 116.491 135.069 116.608 135.218 116.704C135.367 116.789 135.581 116.864 135.858 116.928L136.898 117.184C137.421 117.312 137.837 117.52 138.146 117.808C138.466 118.085 138.695 118.4 138.834 118.752C138.983 119.093 139.058 119.429 139.058 119.76C139.058 120.24 138.914 120.667 138.626 121.04C138.349 121.403 137.965 121.685 137.474 121.888C136.994 122.091 136.445 122.192 135.826 122.192ZM140.303 122V110.8H142.415V122H140.303ZM145.615 122V117.904H147.727V122H145.615ZM145.615 117.904C145.615 117.36 145.551 116.939 145.423 116.64C145.295 116.341 145.119 116.128 144.895 116C144.671 115.861 144.41 115.792 144.111 115.792C143.567 115.781 143.146 115.947 142.847 116.288C142.559 116.629 142.415 117.136 142.415 117.808H141.711C141.711 116.955 141.834 116.235 142.079 115.648C142.335 115.051 142.687 114.597 143.135 114.288C143.594 113.968 144.127 113.808 144.735 113.808C145.375 113.808 145.914 113.936 146.351 114.192C146.799 114.448 147.14 114.848 147.375 115.392C147.61 115.925 147.727 116.619 147.727 117.472V117.904H145.615ZM153.172 122.192C152.361 122.192 151.636 122.016 150.996 121.664C150.367 121.301 149.871 120.805 149.508 120.176C149.156 119.547 148.98 118.821 148.98 118C148.98 117.179 149.156 116.453 149.508 115.824C149.86 115.195 150.351 114.704 150.98 114.352C151.609 113.989 152.329 113.808 153.14 113.808C153.961 113.808 154.687 113.989 155.316 114.352C155.945 114.704 156.436 115.195 156.788 115.824C157.14 116.453 157.316 117.179 157.316 118C157.316 118.821 157.14 119.547 156.788 120.176C156.436 120.805 155.945 121.301 155.316 121.664C154.697 122.016 153.983 122.192 153.172 122.192ZM153.172 120.24C153.567 120.24 153.913 120.144 154.212 119.952C154.511 119.76 154.74 119.499 154.9 119.168C155.071 118.827 155.156 118.437 155.156 118C155.156 117.563 155.071 117.179 154.9 116.848C154.729 116.507 154.489 116.24 154.18 116.048C153.881 115.856 153.535 115.76 153.14 115.76C152.756 115.76 152.409 115.856 152.1 116.048C151.801 116.24 151.567 116.507 151.396 116.848C151.225 117.179 151.14 117.563 151.14 118C151.14 118.437 151.225 118.827 151.396 119.168C151.567 119.499 151.807 119.76 152.116 119.952C152.425 120.144 152.777 120.24 153.172 120.24ZM160.197 117.792C160.197 116.928 160.362 116.213 160.693 115.648C161.034 115.083 161.466 114.661 161.989 114.384C162.522 114.107 163.077 113.968 163.653 113.968V116.016C163.162 116.016 162.698 116.075 162.261 116.192C161.834 116.309 161.488 116.501 161.221 116.768C160.954 117.035 160.821 117.376 160.821 117.792H160.197ZM158.709 122V114H160.821V122H158.709ZM168.067 122.192C167.182 122.192 166.51 121.973 166.051 121.536C165.603 121.099 165.379 120.475 165.379 119.664V111.504H167.491V119.2C167.491 119.541 167.566 119.803 167.715 119.984C167.865 120.155 168.083 120.24 168.371 120.24C168.478 120.24 168.595 120.219 168.723 120.176C168.851 120.123 168.985 120.048 169.123 119.952L169.859 121.536C169.603 121.728 169.315 121.883 168.995 122C168.686 122.128 168.377 122.192 168.067 122.192ZM164.083 115.792V114H169.491V115.792H164.083ZM174.924 122.192C174.092 122.192 173.351 122.016 172.7 121.664C172.05 121.301 171.543 120.805 171.18 120.176C170.818 119.536 170.636 118.811 170.636 118C170.636 117.179 170.818 116.453 171.18 115.824C171.543 115.195 172.044 114.704 172.684 114.352C173.324 113.989 174.06 113.808 174.892 113.808C175.692 113.808 176.423 114.005 177.084 114.4C177.746 114.795 178.226 115.365 178.524 116.112L176.54 116.816C176.391 116.507 176.156 116.261 175.836 116.08C175.527 115.888 175.18 115.792 174.796 115.792C174.402 115.792 174.055 115.888 173.756 116.08C173.458 116.261 173.223 116.517 173.052 116.848C172.882 117.179 172.796 117.563 172.796 118C172.796 118.437 172.882 118.821 173.052 119.152C173.223 119.472 173.463 119.728 173.772 119.92C174.082 120.112 174.434 120.208 174.828 120.208C175.212 120.208 175.559 120.107 175.868 119.904C176.188 119.701 176.423 119.435 176.572 119.104L178.572 119.808C178.263 120.565 177.778 121.152 177.116 121.568C176.466 121.984 175.735 122.192 174.924 122.192ZM185.083 122L184.955 120.528V114H187.067V122H185.083ZM179.659 118.096V114H181.771V118.096H179.659ZM181.771 118.096C181.771 118.629 181.829 119.051 181.947 119.36C182.075 119.659 182.251 119.877 182.475 120.016C182.709 120.144 182.971 120.208 183.259 120.208C183.813 120.219 184.235 120.053 184.523 119.712C184.811 119.36 184.955 118.853 184.955 118.192H185.675C185.675 119.045 185.547 119.771 185.291 120.368C185.035 120.955 184.683 121.408 184.235 121.728C183.787 122.037 183.259 122.192 182.651 122.192C182.011 122.192 181.467 122.064 181.019 121.808C180.571 121.552 180.229 121.157 179.995 120.624C179.771 120.08 179.659 119.381 179.659 118.528V118.096H181.771ZM192.192 122.192C191.307 122.192 190.635 121.973 190.176 121.536C189.728 121.099 189.504 120.475 189.504 119.664V111.504H191.616V119.2C191.616 119.541 191.691 119.803 191.84 119.984C191.99 120.155 192.208 120.24 192.496 120.24C192.603 120.24 192.72 120.219 192.848 120.176C192.976 120.123 193.11 120.048 193.248 119.952L193.984 121.536C193.728 121.728 193.44 121.883 193.12 122C192.811 122.128 192.502 122.192 192.192 122.192ZM188.208 115.792V114H193.616V115.792H188.208ZM202.906 122.192C202.096 122.192 201.37 122.016 200.73 121.664C200.101 121.301 199.605 120.805 199.242 120.176C198.89 119.547 198.714 118.821 198.714 118C198.714 117.179 198.89 116.453 199.242 115.824C199.594 115.195 200.085 114.704 200.714 114.352C201.344 113.989 202.064 113.808 202.874 113.808C203.696 113.808 204.421 113.989 205.05 114.352C205.68 114.704 206.17 115.195 206.522 115.824C206.874 116.453 207.05 117.179 207.05 118C207.05 118.821 206.874 119.547 206.522 120.176C206.17 120.805 205.68 121.301 205.05 121.664C204.432 122.016 203.717 122.192 202.906 122.192ZM202.906 120.24C203.301 120.24 203.648 120.144 203.946 119.952C204.245 119.76 204.474 119.499 204.634 119.168C204.805 118.827 204.89 118.437 204.89 118C204.89 117.563 204.805 117.179 204.634 116.848C204.464 116.507 204.224 116.24 203.914 116.048C203.616 115.856 203.269 115.76 202.874 115.76C202.49 115.76 202.144 115.856 201.834 116.048C201.536 116.24 201.301 116.507 201.13 116.848C200.96 117.179 200.874 117.563 200.874 118C200.874 118.437 200.96 118.827 201.13 119.168C201.301 119.499 201.541 119.76 201.85 119.952C202.16 120.144 202.512 120.24 202.906 120.24ZM209.243 122V113.2C209.243 112.347 209.462 111.685 209.899 111.216C210.337 110.736 211.003 110.496 211.899 110.496C212.209 110.496 212.534 110.549 212.875 110.656C213.227 110.763 213.547 110.891 213.835 111.04L213.051 112.56C212.881 112.475 212.726 112.411 212.587 112.368C212.449 112.325 212.321 112.304 212.203 112.304C211.915 112.304 211.702 112.405 211.563 112.608C211.425 112.8 211.355 113.115 211.355 113.552V122H209.243ZM207.915 115.696V114H213.323V115.696H207.915ZM215.525 122V113.2C215.525 112.347 215.743 111.685 216.181 111.216C216.618 110.736 217.285 110.496 218.181 110.496C218.49 110.496 218.815 110.549 219.157 110.656C219.509 110.763 219.829 110.891 220.117 111.04L219.333 112.56C219.162 112.475 219.007 112.411 218.869 112.368C218.73 112.325 218.602 112.304 218.485 112.304C218.197 112.304 217.983 112.405 217.845 112.608C217.706 112.8 217.637 113.115 217.637 113.552V122H215.525ZM214.197 115.696V114H219.605V115.696H214.197Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M31.825 157L37.425 162.6L36 164L28 156L36 148L37.425 149.4L31.825 155H44V157H31.825Z">
  </path>
  <path
    android:fillColor="#FFFAF9FA"
    android:pathData="M53.424 162V150.8H57.2C57.9467 150.8 58.6027 150.949 59.168 151.248C59.744 151.536 60.192 151.941 60.512 152.464C60.8427 152.976 61.008 153.573 61.008 154.256C61.008 154.928 60.832 155.525 60.48 156.048C60.1387 156.571 59.6693 156.981 59.072 157.28C58.4747 157.568 57.8027 157.712 57.056 157.712H54.992V162H53.424ZM59.68 162L57.024 157.424L58.272 156.592L61.456 162H59.68ZM54.992 156.272H57.344C57.728 156.272 58.0693 156.187 58.368 156.016C58.6773 155.835 58.9227 155.595 59.104 155.296C59.296 154.987 59.392 154.64 59.392 154.256C59.392 153.659 59.184 153.173 58.768 152.8C58.352 152.427 57.8133 152.24 57.152 152.24H54.992V156.272ZM66.6858 162.192C65.9071 162.192 65.2191 162.016 64.6218 161.664C64.0244 161.301 63.5551 160.805 63.2138 160.176C62.8724 159.547 62.7018 158.821 62.7018 158C62.7018 157.179 62.8724 156.453 63.2138 155.824C63.5551 155.195 64.0244 154.704 64.6218 154.352C65.2298 153.989 65.9231 153.808 66.7018 153.808C67.4378 153.808 68.0831 153.995 68.6378 154.368C69.1924 154.731 69.6244 155.253 69.9338 155.936C70.2538 156.608 70.4138 157.403 70.4138 158.32H63.9498L64.2378 158.08C64.2378 158.645 64.3498 159.136 64.5738 159.552C64.7978 159.968 65.1018 160.288 65.4858 160.512C65.8698 160.725 66.3071 160.832 66.7977 160.832C67.3311 160.832 67.7738 160.709 68.1258 160.464C68.4884 160.208 68.7711 159.888 68.9738 159.504L70.2858 160.112C70.0724 160.528 69.7951 160.896 69.4538 161.216C69.1124 161.525 68.7071 161.765 68.2378 161.936C67.7791 162.107 67.2618 162.192 66.6858 162.192ZM64.3338 157.36L64.0298 157.12H69.0858L68.7978 157.36C68.7978 156.891 68.7018 156.491 68.5098 156.16C68.3178 155.819 68.0618 155.563 67.7418 155.392C67.4218 155.211 67.0644 155.12 66.6698 155.12C66.2858 155.12 65.9124 155.211 65.5498 155.392C65.1978 155.563 64.9044 155.813 64.6698 156.144C64.4458 156.475 64.3338 156.88 64.3338 157.36ZM75.0034 162.192C74.2034 162.192 73.5847 161.989 73.1474 161.584C72.71 161.168 72.4914 160.576 72.4914 159.808V151.504H74.0114V159.584C74.0114 159.979 74.1074 160.283 74.2994 160.496C74.502 160.699 74.79 160.8 75.1634 160.8C75.27 160.8 75.3874 160.779 75.5154 160.736C75.6434 160.693 75.798 160.608 75.9794 160.48L76.5554 161.664C76.278 161.845 76.0114 161.979 75.7554 162.064C75.51 162.149 75.2594 162.192 75.0034 162.192ZM71.1314 155.312V154H76.2834V155.312H71.1314ZM83.496 162L83.4 160.528V154H84.904V162H83.496ZM77.864 158.096V154H79.384V158.096H77.864ZM79.384 158.096C79.384 158.811 79.464 159.36 79.624 159.744C79.7947 160.128 80.0293 160.395 80.328 160.544C80.6267 160.693 80.9627 160.773 81.336 160.784C81.9867 160.784 82.4933 160.555 82.856 160.096C83.2187 159.637 83.4 158.992 83.4 158.16H84.056C84.056 159.003 83.928 159.728 83.672 160.336C83.4267 160.933 83.0747 161.392 82.616 161.712C82.1573 162.032 81.5973 162.192 80.936 162.192C80.3173 162.192 79.7733 162.064 79.304 161.808C78.8453 161.552 78.488 161.152 78.232 160.608C77.9867 160.064 77.864 159.36 77.864 158.496V158.096H79.384ZM87.9528 157.696C87.9528 156.832 88.1181 156.128 88.4488 155.584C88.7794 155.04 89.2061 154.635 89.7288 154.368C90.2514 154.101 90.8008 153.968 91.3768 153.968V155.408C90.8968 155.408 90.4381 155.483 90.0008 155.632C89.5741 155.771 89.2221 156.005 88.9448 156.336C88.6781 156.656 88.5448 157.093 88.5448 157.648L87.9528 157.696ZM87.0247 162V154H88.5448V162H87.0247ZM92.6029 162V154H94.0269L94.1229 155.472V162H92.6029ZM98.1389 162V157.904H99.6589V162H98.1389ZM98.1389 157.904C98.1389 157.179 98.0535 156.629 97.8829 156.256C97.7229 155.872 97.4935 155.605 97.1949 155.456C96.9069 155.307 96.5709 155.227 96.1869 155.216C95.5362 155.216 95.0295 155.445 94.6669 155.904C94.3042 156.363 94.1229 157.008 94.1229 157.84H93.4669C93.4669 156.997 93.5895 156.277 93.8349 155.68C94.0909 155.072 94.4482 154.608 94.9069 154.288C95.3762 153.968 95.9309 153.808 96.5709 153.808C97.2002 153.808 97.7442 153.936 98.2029 154.192C98.6722 154.448 99.0295 154.848 99.2749 155.392C99.5309 155.925 99.6589 156.629 99.6589 157.504V157.904H98.1389ZM108.566 162.192C107.766 162.192 107.147 161.989 106.71 161.584C106.273 161.168 106.054 160.576 106.054 159.808V151.504H107.574V159.584C107.574 159.979 107.67 160.283 107.862 160.496C108.065 160.699 108.353 160.8 108.726 160.8C108.833 160.8 108.95 160.779 109.078 160.736C109.206 160.693 109.361 160.608 109.542 160.48L110.118 161.664C109.841 161.845 109.574 161.979 109.318 162.064C109.073 162.149 108.822 162.192 108.566 162.192ZM104.694 155.312V154H109.846V155.312H104.694ZM115.172 162.192C114.372 162.192 113.668 162.016 113.06 161.664C112.452 161.301 111.972 160.805 111.62 160.176C111.279 159.547 111.108 158.821 111.108 158C111.108 157.179 111.279 156.453 111.62 155.824C111.961 155.195 112.436 154.704 113.044 154.352C113.652 153.989 114.351 153.808 115.14 153.808C115.929 153.808 116.628 153.989 117.236 154.352C117.844 154.704 118.319 155.195 118.66 155.824C119.001 156.453 119.172 157.179 119.172 158C119.172 158.821 119.001 159.547 118.66 160.176C118.319 160.805 117.844 161.301 117.236 161.664C116.639 162.016 115.951 162.192 115.172 162.192ZM115.172 160.8C115.652 160.8 116.079 160.683 116.452 160.448C116.825 160.203 117.113 159.872 117.316 159.456C117.529 159.04 117.636 158.555 117.636 158C117.636 157.445 117.529 156.96 117.316 156.544C117.113 156.128 116.82 155.803 116.436 155.568C116.052 155.323 115.62 155.2 115.14 155.2C114.649 155.2 114.217 155.323 113.844 155.568C113.471 155.803 113.177 156.128 112.964 156.544C112.751 156.96 112.644 157.445 112.644 158C112.644 158.555 112.751 159.04 112.964 159.456C113.177 159.872 113.476 160.203 113.86 160.448C114.244 160.683 114.681 160.8 115.172 160.8ZM125.112 162V150.8H131.896V152.24H126.68V155.76H131.224V157.2H126.68V162H125.112ZM133.478 162V150.8H134.998V162H133.478ZM140.719 162.192C139.919 162.192 139.215 162.016 138.607 161.664C137.999 161.301 137.519 160.805 137.167 160.176C136.826 159.547 136.655 158.821 136.655 158C136.655 157.179 136.826 156.453 137.167 155.824C137.508 155.195 137.983 154.704 138.591 154.352C139.199 153.989 139.898 153.808 140.687 153.808C141.476 153.808 142.175 153.989 142.783 154.352C143.391 154.704 143.866 155.195 144.207 155.824C144.548 156.453 144.719 157.179 144.719 158C144.719 158.821 144.548 159.547 144.207 160.176C143.866 160.805 143.391 161.301 142.783 161.664C142.186 162.016 141.498 162.192 140.719 162.192ZM140.719 160.8C141.199 160.8 141.626 160.683 141.999 160.448C142.372 160.203 142.66 159.872 142.863 159.456C143.076 159.04 143.183 158.555 143.183 158C143.183 157.445 143.076 156.96 142.863 156.544C142.66 156.128 142.367 155.803 141.983 155.568C141.599 155.323 141.167 155.2 140.687 155.2C140.196 155.2 139.764 155.323 139.391 155.568C139.018 155.803 138.724 156.128 138.511 156.544C138.298 156.96 138.191 157.445 138.191 158C138.191 158.555 138.298 159.04 138.511 159.456C138.724 159.872 139.023 160.203 139.407 160.448C139.791 160.683 140.228 160.8 140.719 160.8ZM153.462 162L156.166 154H157.686L154.966 162H153.462ZM148.07 162L150.726 154H152.102L149.478 162H148.07ZM147.958 162L145.238 154H146.774L149.414 162H147.958ZM153.462 162L150.838 154H152.23L154.87 162H153.462ZM167.718 162L167.654 160.608V157.824C167.654 157.237 167.585 156.747 167.446 156.352C167.318 155.957 167.115 155.659 166.838 155.456C166.571 155.253 166.214 155.152 165.766 155.152C165.35 155.152 164.987 155.237 164.678 155.408C164.379 155.579 164.129 155.845 163.926 156.208L162.582 155.696C162.774 155.333 163.014 155.013 163.302 154.736C163.59 154.448 163.937 154.224 164.342 154.064C164.747 153.893 165.222 153.808 165.766 153.808C166.523 153.808 167.153 153.957 167.654 154.256C168.155 154.555 168.529 154.987 168.774 155.552C169.03 156.117 169.153 156.816 169.142 157.648L169.126 162H167.718ZM165.366 162.192C164.417 162.192 163.675 161.979 163.142 161.552C162.619 161.115 162.358 160.512 162.358 159.744C162.358 158.923 162.63 158.299 163.174 157.872C163.729 157.435 164.497 157.216 165.478 157.216H167.702V158.416H165.894C165.158 158.416 164.641 158.533 164.342 158.768C164.043 158.992 163.894 159.307 163.894 159.712C163.894 160.085 164.033 160.379 164.31 160.592C164.598 160.795 164.993 160.896 165.494 160.896C165.931 160.896 166.31 160.805 166.63 160.624C166.95 160.432 167.201 160.165 167.382 159.824C167.563 159.483 167.654 159.093 167.654 158.656H168.182C168.182 159.744 167.947 160.608 167.478 161.248C167.019 161.877 166.315 162.192 165.366 162.192ZM176.496 162L176.4 160.528V154H177.904V162H176.496ZM170.864 158.096V154H172.384V158.096H170.864ZM172.384 158.096C172.384 158.811 172.464 159.36 172.624 159.744C172.795 160.128 173.029 160.395 173.328 160.544C173.627 160.693 173.963 160.773 174.336 160.784C174.987 160.784 175.493 160.555 175.856 160.096C176.219 159.637 176.4 158.992 176.4 158.16H177.056C177.056 159.003 176.928 159.728 176.672 160.336C176.427 160.933 176.075 161.392 175.616 161.712C175.157 162.032 174.597 162.192 173.936 162.192C173.317 162.192 172.773 162.064 172.304 161.808C171.845 161.552 171.488 161.152 171.232 160.608C170.987 160.064 170.864 159.36 170.864 158.496V158.096H172.384ZM183.113 162.192C182.313 162.192 181.694 161.989 181.257 161.584C180.819 161.168 180.601 160.576 180.601 159.808V151.504H182.121V159.584C182.121 159.979 182.217 160.283 182.409 160.496C182.611 160.699 182.899 160.8 183.273 160.8C183.379 160.8 183.497 160.779 183.625 160.736C183.753 160.693 183.907 160.608 184.089 160.48L184.665 161.664C184.387 161.845 184.121 161.979 183.865 162.064C183.619 162.149 183.369 162.192 183.113 162.192ZM179.241 155.312V154H184.393V155.312H179.241ZM189.719 162.192C188.919 162.192 188.215 162.016 187.607 161.664C186.999 161.301 186.519 160.805 186.167 160.176C185.826 159.547 185.655 158.821 185.655 158C185.655 157.179 185.826 156.453 186.167 155.824C186.508 155.195 186.983 154.704 187.591 154.352C188.199 153.989 188.898 153.808 189.687 153.808C190.476 153.808 191.175 153.989 191.783 154.352C192.391 154.704 192.866 155.195 193.207 155.824C193.548 156.453 193.719 157.179 193.719 158C193.719 158.821 193.548 159.547 193.207 160.176C192.866 160.805 192.391 161.301 191.783 161.664C191.186 162.016 190.498 162.192 189.719 162.192ZM189.719 160.8C190.199 160.8 190.626 160.683 190.999 160.448C191.372 160.203 191.66 159.872 191.863 159.456C192.076 159.04 192.183 158.555 192.183 158C192.183 157.445 192.076 156.96 191.863 156.544C191.66 156.128 191.367 155.803 190.983 155.568C190.599 155.323 190.167 155.2 189.687 155.2C189.196 155.2 188.764 155.323 188.391 155.568C188.018 155.803 187.724 156.128 187.511 156.544C187.298 156.96 187.191 157.445 187.191 158C187.191 158.555 187.298 159.04 187.511 159.456C187.724 159.872 188.023 160.203 188.407 160.448C188.791 160.683 189.228 160.8 189.719 160.8ZM195.384 162V154H196.808L196.872 155.104C197.128 154.677 197.448 154.357 197.832 154.144C198.216 153.92 198.659 153.808 199.16 153.808C199.8 153.808 200.344 153.957 200.792 154.256C201.24 154.544 201.565 154.987 201.768 155.584C202.003 155.008 202.333 154.571 202.76 154.272C203.187 153.963 203.693 153.808 204.28 153.808C205.187 153.808 205.896 154.107 206.408 154.704C206.92 155.291 207.171 156.197 207.16 157.424V162H205.656V157.904C205.656 157.179 205.576 156.629 205.416 156.256C205.267 155.872 205.064 155.605 204.808 155.456C204.552 155.307 204.253 155.227 203.912 155.216C203.315 155.216 202.851 155.445 202.52 155.904C202.2 156.363 202.04 157.008 202.04 157.84V162H200.52V157.904C200.52 157.179 200.445 156.629 200.296 156.256C200.147 155.872 199.939 155.605 199.672 155.456C199.416 155.307 199.117 155.227 198.776 155.216C198.179 155.216 197.715 155.445 197.384 155.904C197.064 156.363 196.904 157.008 196.904 157.84V162H195.384ZM214.015 162L213.951 160.608V157.824C213.951 157.237 213.882 156.747 213.743 156.352C213.615 155.957 213.412 155.659 213.135 155.456C212.868 155.253 212.511 155.152 212.063 155.152C211.647 155.152 211.284 155.237 210.975 155.408C210.676 155.579 210.426 155.845 210.223 156.208L208.879 155.696C209.071 155.333 209.311 155.013 209.599 154.736C209.887 154.448 210.234 154.224 210.639 154.064C211.044 153.893 211.519 153.808 212.063 153.808C212.82 153.808 213.45 153.957 213.951 154.256C214.452 154.555 214.826 154.987 215.071 155.552C215.327 156.117 215.45 156.816 215.439 157.648L215.423 162H214.015ZM211.663 162.192C210.714 162.192 209.972 161.979 209.439 161.552C208.916 161.115 208.655 160.512 208.655 159.744C208.655 158.923 208.927 158.299 209.471 157.872C210.026 157.435 210.794 157.216 211.775 157.216H213.999V158.416H212.191C211.455 158.416 210.938 158.533 210.639 158.768C210.34 158.992 210.191 159.307 210.191 159.712C210.191 160.085 210.33 160.379 210.607 160.592C210.895 160.795 211.29 160.896 211.791 160.896C212.228 160.896 212.607 160.805 212.927 160.624C213.247 160.432 213.498 160.165 213.679 159.824C213.86 159.483 213.951 159.093 213.951 158.656H214.479C214.479 159.744 214.244 160.608 213.775 161.248C213.316 161.877 212.612 162.192 211.663 162.192ZM220.441 162.192C219.641 162.192 219.022 161.989 218.585 161.584C218.148 161.168 217.929 160.576 217.929 159.808V151.504H219.449V159.584C219.449 159.979 219.545 160.283 219.737 160.496C219.94 160.699 220.228 160.8 220.601 160.8C220.708 160.8 220.825 160.779 220.953 160.736C221.081 160.693 221.236 160.608 221.417 160.48L221.993 161.664C221.716 161.845 221.449 161.979 221.193 162.064C220.948 162.149 220.697 162.192 220.441 162.192ZM216.569 155.312V154H221.721V155.312H216.569ZM223.59 162V154H225.11V162H223.59ZM224.358 152.304C224.112 152.304 223.899 152.213 223.718 152.032C223.536 151.84 223.446 151.621 223.446 151.376C223.446 151.12 223.536 150.907 223.718 150.736C223.899 150.555 224.112 150.464 224.358 150.464C224.614 150.464 224.827 150.555 224.998 150.736C225.179 150.907 225.27 151.12 225.27 151.376C225.27 151.621 225.179 151.84 224.998 152.032C224.827 152.213 224.614 152.304 224.358 152.304ZM230.985 162.192C230.185 162.192 229.476 162.016 228.857 161.664C228.239 161.301 227.753 160.805 227.401 160.176C227.06 159.547 226.889 158.821 226.889 158C226.889 157.179 227.06 156.453 227.401 155.824C227.753 155.195 228.233 154.704 228.841 154.352C229.46 153.989 230.164 153.808 230.953 153.808C231.732 153.808 232.431 153.989 233.049 154.352C233.679 154.715 234.148 155.232 234.457 155.904L233.081 156.48C232.879 156.085 232.585 155.776 232.201 155.552C231.828 155.328 231.396 155.216 230.905 155.216C230.425 155.216 229.999 155.333 229.625 155.568C229.252 155.803 228.959 156.133 228.745 156.56C228.532 156.976 228.425 157.456 228.425 158C228.425 158.544 228.532 159.024 228.745 159.44C228.959 159.856 229.257 160.187 229.641 160.432C230.025 160.667 230.457 160.784 230.937 160.784C231.428 160.784 231.865 160.661 232.249 160.416C232.633 160.16 232.921 159.819 233.113 159.392L234.505 159.952C234.196 160.656 233.727 161.205 233.097 161.6C232.479 161.995 231.775 162.192 230.985 162.192ZM240.921 162L240.857 160.608V157.824C240.857 157.237 240.788 156.747 240.649 156.352C240.521 155.957 240.318 155.659 240.041 155.456C239.774 155.253 239.417 155.152 238.969 155.152C238.553 155.152 238.19 155.237 237.881 155.408C237.582 155.579 237.332 155.845 237.129 156.208L235.785 155.696C235.977 155.333 236.217 155.013 236.505 154.736C236.793 154.448 237.14 154.224 237.545 154.064C237.95 153.893 238.425 153.808 238.969 153.808C239.726 153.808 240.356 153.957 240.857 154.256C241.358 154.555 241.732 154.987 241.977 155.552C242.233 156.117 242.356 156.816 242.345 157.648L242.329 162H240.921ZM238.569 162.192C237.62 162.192 236.878 161.979 236.345 161.552C235.822 161.115 235.561 160.512 235.561 159.744C235.561 158.923 235.833 158.299 236.377 157.872C236.932 157.435 237.7 157.216 238.681 157.216H240.905V158.416H239.097C238.361 158.416 237.844 158.533 237.545 158.768C237.246 158.992 237.097 159.307 237.097 159.712C237.097 160.085 237.236 160.379 237.513 160.592C237.801 160.795 238.196 160.896 238.697 160.896C239.134 160.896 239.513 160.805 239.833 160.624C240.153 160.432 240.404 160.165 240.585 159.824C240.766 159.483 240.857 159.093 240.857 158.656H241.385C241.385 159.744 241.15 160.608 240.681 161.248C240.222 161.877 239.518 162.192 238.569 162.192ZM244.259 162V150.8H245.779V162H244.259ZM247.884 162V150.8H249.404V162H247.884ZM252.485 165.392C252.25 165.392 251.989 165.349 251.701 165.264C251.424 165.179 251.136 165.067 250.837 164.928L251.397 163.68C251.632 163.787 251.834 163.867 252.005 163.92C252.186 163.973 252.33 164 252.437 164C252.704 164 252.928 163.925 253.109 163.776C253.301 163.627 253.456 163.419 253.573 163.152L254.501 160.96L257.349 154H258.981L255.189 162.992C254.986 163.483 254.773 163.909 254.549 164.272C254.325 164.635 254.048 164.912 253.717 165.104C253.397 165.296 252.986 165.392 252.485 165.392ZM254.085 162L250.581 154H252.197L255.093 160.944L255.557 162H254.085Z">
  </path>
</vector>
```

## res/drawable/play_circle.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,2C6.48,2 2,6.48 2,12C2,17.52 6.48,22 12,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 12,2ZM10,16.5V7.5L16,12L10,16.5Z">
  </path>
</vector>
```

## res/drawable/remove_red_eye.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12,4.5C7,4.5 2.73,7.61 1,12C2.73,16.39 7,19.5 12,19.5C17,19.5 21.27,16.39 23,12C21.27,7.61 17,4.5 12,4.5ZM12,17C9.24,17 7,14.76 7,12C7,9.24 9.24,7 12,7C14.76,7 17,9.24 17,12C17,14.76 14.76,17 12,17ZM12,9C10.34,9 9,10.34 9,12C9,13.66 10.34,15 12,15C13.66,15 15,13.66 15,12C15,10.34 13.66,9 12,9Z">
  </path>
</vector>
```

## res/drawable/search.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M15.5,14H14.71L14.43,13.73C15.41,12.59 16,11.11 16,9.5C16,5.91 13.09,3 9.5,3C5.91,3 3,5.91 3,9.5C3,13.09 5.91,16 9.5,16C11.11,16 12.59,15.41 13.73,14.43L14,14.71V15.5L19,20.49L20.49,19L15.5,14V14ZM9.5,14C7.01,14 5,11.99 5,9.5C5,7.01 7.01,5 9.5,5C11.99,5 14,7.01 14,9.5C14,11.99 11.99,14 9.5,14Z">
  </path>
</vector>
```

## res/drawable/share.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M18,16.08C17.24,16.08 16.56,16.38 16.04,16.85L8.91,12.7C8.96,12.47 9,12.24 9,12C9,11.76 8.96,11.53 8.91,11.3L15.96,7.19C16.5,7.69 17.21,8 18,8C19.66,8 21,6.66 21,5C21,3.34 19.66,2 18,2C16.34,2 15,3.34 15,5C15,5.24 15.04,5.47 15.09,5.7L8.04,9.81C7.5,9.31 6.79,9 6,9C4.34,9 3,10.34 3,12C3,13.66 4.34,15 6,15C6.79,15 7.5,14.69 8.04,14.19L15.16,18.35C15.11,18.56 15.08,18.78 15.08,19C15.08,20.61 16.39,21.92 18,21.92C19.61,21.92 20.92,20.61 20.92,19C20.92,17.39 19.61,16.08 18,16.08Z">
  </path>
</vector>
```

## res/drawable/smartphone.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M16,1H8C6.62,1 5.5,2.12 5.5,3.5V20.5C5.5,21.88 6.62,23 8,23H16C17.38,23 18.5,21.88 18.5,20.5V3.5C18.5,2.12 17.38,1 16,1ZM12,22C11.17,22 10.5,21.33 10.5,20.5C10.5,19.67 11.17,19 12,19C12.83,19 13.5,19.67 13.5,20.5C13.5,21.33 12.83,22 12,22ZM16.5,18H7.5V4H16.5V18Z">
  </path>
</vector>
```

## res/drawable/stacked_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M8,9.2H5V15H8V9.2ZM8,16.5H5V19H8V16.5ZM13.399,5H10.599V8.5H13.399V5ZM13.399,10H10.599V13H13.399V10ZM13.399,14.5H10.599V19H13.399V14.5ZM19,13H16.199V15H19V13ZM19,16.5H16.199V19H19V16.5Z"
    android:fillType="1">
  </path>
</vector>
```

## res/drawable/stars.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M11.99,2C6.47,2 2,6.48 2,12C2,17.52 6.47,22 11.99,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 11.99,2ZM16.23,18L12,15.45L7.77,18L8.89,13.19L5.16,9.96L10.08,9.54L12,5L13.92,9.53L18.84,9.95L15.11,13.18L16.23,18Z">
  </path>
</vector>
```

## res/drawable/subtract.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M19,13H13H11H5V11H11H13H19V13Z">
  </path>
</vector>
```

## res/drawable/test_level_drawable.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape
  xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@color/primary_dark_material_dark">
  </solid>
  <corners android:radius="10dp">
  </corners>
</shape>
```

## res/drawable/tick.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M7.121,10.364l5.303,5.303l-2.121,2.121l-5.303,-5.303z">
  </path>
  <path
    android:fillColor="#FF000000"
    android:pathData="M16.667,7.182l2.121,2.121l-8.485,8.485l-2.121,-2.121z">
  </path>
</vector>
```

## res/drawable/transfer.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <group>
    <clip-path android:pathData="M0,0h24v24h-24z">
    </clip-path>
    <group>
      <clip-path android:pathData="M0,0h24v24h-24z">
      </clip-path>
      <path
        android:fillColor="#FF1C1B1F"
        android:pathData="M7,21L5.6,19.6L7.175,17.95C5.425,17.75 3.958,16.992 2.775,15.675C1.592,14.358 1,12.8 1,11C1,9.05 1.679,7.396 3.037,6.037C4.396,4.679 6.05,4 8,4H11V6H8C6.617,6 5.438,6.488 4.463,7.463C3.487,8.438 3,9.617 3,11C3,12.233 3.388,13.3 4.162,14.2C4.938,15.1 5.908,15.667 7.075,15.9L5.6,14.425L7,13L11,17L7,21ZM13,20V13H22V20H13ZM13,11V4H22V11H13ZM15,9H20V6H15V9Z">
      </path>
    </group>
  </group>
</vector>
```

## res/drawable/two_way_arrows.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M5.83,12L9,8.83L7.59,7.42L3,12L7.59,16.59L9,15.17L5.83,12ZM18.17,12L15,15.17L16.41,16.58L21,12L16.41,7.41L15,8.83L18.17,12Z">
  </path>
</vector>
```

## res/drawable/vpn_key.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M12.65,10C11.83,7.67 9.61,6 7,6C3.69,6 1,8.69 1,12C1,15.31 3.69,18 7,18C9.61,18 11.83,16.33 12.65,14H17V18H21V14H23V10H12.65ZM7,14C5.9,14 5,13.1 5,12C5,10.9 5.9,10 7,10C8.1,10 9,10.9 9,12C9,13.1 8.1,14 7,14Z">
  </path>
</vector>
```

## res/drawable/warning.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:height="24dp"
  android:width="24dp"
  android:viewportWidth="24.0"
  android:viewportHeight="24.0">
  <path
    android:fillColor="#FF000000"
    android:pathData="M1,21H23L12,2L1,21ZM13,18H11V16H13V18ZM13,14H11V10H13V14Z">
  </path>
</vector>
```

## res/layout/exo_player_control_ffwd_button.xml (restored from `res/layout-v23/exo_player_control_ffwd_button.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
  xmlns:android="http://schemas.android.com/apk/res/android">
  <Button
    android:id="@id/exo_ffwd_with_amount"
    android:singleLine="false"
    style="@style/ExoStyledControls.Button.Center.FfwdWithAmount">
  </Button>
</merge>
```

## res/layout/exo_player_control_rewind_button.xml (restored from `res/layout-v23/exo_player_control_rewind_button.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
  xmlns:android="http://schemas.android.com/apk/res/android">
  <Button
    android:id="@id/exo_rew_with_amount"
    android:singleLine="false"
    style="@style/ExoStyledControls.Button.Center.RewWithAmount">
  </Button>
</merge>
```

## res/layout/activity_gist.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:id="@id/modalGistViewLayout"
  android:visibility="2"
  android:layout_width="-1"
  android:layout_height="-1"
  android:alpha="0.0">
  <io.customer.messaginginapp.ui.ModalInAppMessageView
    android:id="@id/gistView"
    android:layout_width="-1"
    android:layout_height="-1">
  </io.customer.messaginginapp.ui.ModalInAppMessageView>
</RelativeLayout>
```

## res/layout/exo_player_control_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
  xmlns:android="http://schemas.android.com/apk/res/android">
  <View
    android:id="@id/exo_controls_background"
    android:background="@color/exo_black_opacity_60"
    android:layout_width="0dp"
    android:layout_height="0dp">
  </View>
  <FrameLayout
    android:layout_gravity="0x50"
    android:id="@id/exo_bottom_bar"
    android:background="@color/exo_bottom_bar_background"
    android:layout_width="-1"
    android:layout_height="@dimen/exo_styled_bottom_bar_height"
    android:layout_marginTop="@dimen/exo_styled_bottom_bar_margin_top"
    android:layoutDirection="0">
    <LinearLayout
      android:layout_gravity="0x800013"
      android:id="@id/exo_time"
      android:paddingLeft="@dimen/exo_styled_bottom_bar_time_padding"
      android:paddingRight="@dimen/exo_styled_bottom_bar_time_padding"
      android:layout_width="-2"
      android:layout_height="-2"
      android:layoutDirection="0"
      android:paddingStart="@dimen/exo_styled_bottom_bar_time_padding"
      android:paddingEnd="@dimen/exo_styled_bottom_bar_time_padding">
      <TextView
        android:id="@id/exo_position"
        style="@style/ExoStyledControls.TimeText.Position">
      </TextView>
      <TextView style="@style/ExoStyledControls.TimeText.Separator">
      </TextView>
      <TextView
        android:id="@id/exo_duration"
        style="@style/ExoStyledControls.TimeText.Duration">
      </TextView>
    </LinearLayout>
    <LinearLayout
      android:layout_gravity="0x800015"
      android:id="@id/exo_basic_controls"
      android:layout_width="-2"
      android:layout_height="-2"
      android:layoutDirection="0">
      <ImageButton
        android:id="@id/exo_vr"
        style="@style/ExoStyledControls.Button.Bottom.VR">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_shuffle"
        style="@style/ExoStyledControls.Button.Bottom.Shuffle">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_repeat_toggle"
        style="@style/ExoStyledControls.Button.Bottom.RepeatToggle">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_subtitle"
        style="@style/ExoStyledControls.Button.Bottom.CC">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_settings"
        style="@style/ExoStyledControls.Button.Bottom.Settings">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_fullscreen"
        style="@style/ExoStyledControls.Button.Bottom.FullScreen">
      </ImageButton>
      <ImageButton
        android:id="@id/exo_overflow_show"
        style="@style/ExoStyledControls.Button.Bottom.OverflowShow">
      </ImageButton>
    </LinearLayout>
    <HorizontalScrollView
      android:layout_gravity="0x800015"
      android:id="@id/exo_extra_controls_scroll_view"
      android:visibility="1"
      android:layout_width="-2"
      android:layout_height="-2">
      <LinearLayout
        android:id="@id/exo_extra_controls"
        android:layout_width="-2"
        android:layout_height="-2"
        android:layoutDirection="0">
        <ImageButton
          android:id="@id/exo_overflow_hide"
          style="@style/ExoStyledControls.Button.Bottom.OverflowHide">
        </ImageButton>
      </LinearLayout>
    </HorizontalScrollView>
  </FrameLayout>
  <View
    android:layout_gravity="0x50"
    android:id="@id/exo_progress_placeholder"
    android:layout_width="-1"
    android:layout_height="@dimen/exo_styled_progress_layout_height"
    android:layout_marginBottom="@dimen/exo_styled_progress_margin_bottom">
  </View>
  <LinearLayout
    android:gravity="0x10"
    android:layout_gravity="0x800055"
    android:orientation="0"
    android:id="@id/exo_minimal_controls"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_marginBottom="@dimen/exo_styled_minimal_controls_margin_bottom"
    android:layoutDirection="0">
    <ImageButton
      android:id="@id/exo_minimal_fullscreen"
      style="@style/ExoStyledControls.Button.Bottom.FullScreen">
    </ImageButton>
  </LinearLayout>
  <LinearLayout
    android:gravity="0x11"
    android:layout_gravity="0x11"
    android:id="@id/exo_center_controls"
    android:background="@0x0106000d"
    android:padding="@dimen/exo_styled_controls_padding"
    android:clipToPadding="false"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layoutDirection="0">
    <ImageButton
      android:id="@id/exo_prev"
      style="@style/ExoStyledControls.Button.Center.Previous">
    </ImageButton>
    <include layout="@layout/exo_player_control_rewind_button">
    </include>
    <ImageButton
      android:id="@id/exo_play_pause"
      style="@style/ExoStyledControls.Button.Center.PlayPause">
    </ImageButton>
    <include layout="@layout/exo_player_control_ffwd_button">
    </include>
    <ImageButton
      android:id="@id/exo_next"
      style="@style/ExoStyledControls.Button.Center.Next">
    </ImageButton>
  </LinearLayout>
</merge>
```

## res/layout/exo_player_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
  xmlns:android="http://schemas.android.com/apk/res/android">
  <androidx.media3.ui.AspectRatioFrameLayout
    android:layout_gravity="0x11"
    android:id="@id/exo_content_frame"
    android:layout_width="-1"
    android:layout_height="-1">
    <View
      android:id="@id/exo_shutter"
      android:background="@0x0106000c"
      android:layout_width="-1"
      android:layout_height="-1">
    </View>
    <ImageView
      android:id="@id/exo_artwork"
      android:layout_width="-1"
      android:layout_height="-1"
      android:scaleType="1">
    </ImageView>
    <androidx.media3.ui.SubtitleView
      android:id="@id/exo_subtitles"
      android:layout_width="-1"
      android:layout_height="-1">
    </androidx.media3.ui.SubtitleView>
    <ProgressBar
      android:layout_gravity="0x11"
      android:id="@id/exo_buffering"
      android:layout_width="-2"
      android:layout_height="-2"
      android:indeterminate="true">
    </ProgressBar>
    <TextView
      android:textSize="@dimen/exo_error_message_text_size"
      android:textColor="@color/exo_white"
      android:gravity="0x11"
      android:layout_gravity="0x11"
      android:id="@id/exo_error_message"
      android:background="@drawable/exo_rounded_rectangle"
      android:paddingLeft="@dimen/exo_error_message_text_padding_horizontal"
      android:paddingTop="@dimen/exo_error_message_text_padding_vertical"
      android:paddingRight="@dimen/exo_error_message_text_padding_horizontal"
      android:paddingBottom="@dimen/exo_error_message_text_padding_vertical"
      android:layout_width="-2"
      android:layout_height="@dimen/exo_error_message_height"
      android:layout_marginBottom="@dimen/exo_error_message_margin_bottom">
    </TextView>
  </androidx.media3.ui.AspectRatioFrameLayout>
  <FrameLayout
    android:id="@id/exo_ad_overlay"
    android:layout_width="-1"
    android:layout_height="-1">
  </FrameLayout>
  <FrameLayout
    android:id="@id/exo_overlay"
    android:layout_width="-1"
    android:layout_height="-1">
  </FrameLayout>
  <View
    android:id="@id/exo_controller_placeholder"
    android:layout_width="-1"
    android:layout_height="-1">
  </View>
</merge>
```

## res/layout/exo_styled_settings_list.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.recyclerview.widget.RecyclerView
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:id="@id/exo_settings_listview"
  android:background="@color/exo_black_opacity_70"
  android:scrollbars="0x200"
  android:layout_width="-1"
  android:layout_height="-1">
</androidx.recyclerview.widget.RecyclerView>
```

## res/layout/exo_styled_settings_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:orientation="0"
  android:background="?0x0101030e"
  android:layout_width="-1"
  android:layout_height="-2"
  android:minWidth="@dimen/exo_setting_width"
  android:minHeight="@dimen/exo_settings_height"
  android:layoutDirection="3">
  <ImageView
    android:id="@id/exo_icon"
    android:layout_width="@dimen/exo_settings_icon_size"
    android:layout_height="@dimen/exo_settings_icon_size"
    android:layout_marginLeft="8dp"
    android:layout_marginTop="12dp"
    android:layout_marginRight="8dp">
  </ImageView>
  <LinearLayout
    android:gravity="0x800013"
    android:orientation="1"
    android:paddingRight="4dp"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_marginLeft="2dp"
    android:layout_marginRight="2dp"
    android:minHeight="@dimen/exo_settings_height"
    android:layoutDirection="3"
    android:paddingEnd="4dp">
    <TextView
      android:textSize="@dimen/exo_settings_main_text_size"
      android:textColor="@color/exo_white"
      android:id="@id/exo_main_text"
      android:layout_width="-2"
      android:layout_height="-2"
      android:textDirection="5">
    </TextView>
    <TextView
      android:textSize="@dimen/exo_settings_sub_text_size"
      android:textColor="@color/exo_white_opacity_70"
      android:id="@id/exo_sub_text"
      android:layout_width="-2"
      android:layout_height="-2"
      android:textDirection="5">
    </TextView>
  </LinearLayout>
</LinearLayout>
```

## res/layout/exo_styled_sub_settings_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:orientation="0"
  android:background="?0x0101030e"
  android:layout_width="-1"
  android:layout_height="-2"
  android:minWidth="@dimen/exo_setting_width"
  android:minHeight="@dimen/exo_settings_height"
  android:layoutDirection="3">
  <ImageView
    android:id="@id/exo_check"
    android:visibility="1"
    android:layout_width="@dimen/exo_settings_icon_size"
    android:layout_height="@dimen/exo_settings_icon_size"
    android:layout_marginLeft="8dp"
    android:layout_marginTop="12dp"
    android:layout_marginRight="8dp"
    android:src="@drawable/exo_styled_controls_check">
  </ImageView>
  <TextView
    android:textSize="@dimen/exo_settings_main_text_size"
    android:textColor="@color/exo_white"
    android:gravity="0x800013"
    android:id="@id/exo_text"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_marginRight="4dp"
    android:minHeight="@dimen/exo_settings_height"
    android:textDirection="5"
    android:layout_marginEnd="4dp">
  </TextView>
</LinearLayout>
```

## res/mipmap-anydpi/ic_launcher.xml (restored from `res/mipmap-anydpi-v21/ic_launcher.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon
  xmlns:android="http://schemas.android.com/apk/res/android">
  <background android:drawable="@drawable/ic_launcher_background">
  </background>
  <foreground android:drawable="@drawable/ic_launcher_foreground">
  </foreground>
  <monochrome android:drawable="@drawable/ic_launcher_foreground">
  </monochrome>
</adaptive-icon>
```

## res/mipmap-anydpi/ic_launcher_round.xml (restored from `res/mipmap-anydpi-v21/ic_launcher_round.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon
  xmlns:android="http://schemas.android.com/apk/res/android">
  <background android:drawable="@drawable/ic_launcher_background">
  </background>
  <foreground android:drawable="@drawable/ic_launcher_foreground">
  </foreground>
  <monochrome android:drawable="@drawable/ic_launcher_foreground">
  </monochrome>
</adaptive-icon>
```

## res/xml/accessibility_service_config.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<accessibility-service
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:description="@string/input_service_description"
  android:summary="@string/input_service_label"
  android:accessibilityEventTypes="0x400000"
  android:accessibilityFeedbackType="0x10"
  android:notificationTimeout="10"
  android:accessibilityFlags="0x8050"
  android:canRetrieveWindowContent="true"
  android:isAccessibilityTool="true">
</accessibility-service>
```

## res/xml/appsflyer_backup_rules.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<full-backup-content>
  <exclude
    domain="sharedpref"
    path="appsflyer-data">
  </exclude>
  <exclude
    domain="sharedpref"
    path="appsflyer-purchase-data">
  </exclude>
  <exclude
    domain="database"
    path="afpurchases.db">
  </exclude>
</full-backup-content>
```

## res/xml/appsflyer_data_extraction_rules.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<data-extraction-rules>
  <cloud-backup>
    <exclude
      domain="sharedpref"
      path="appsflyer-data">
    </exclude>
    <exclude
      domain="sharedpref"
      path="appsflyer-purchase-data">
    </exclude>
    <exclude
      domain="database"
      path="afpurchases.db">
    </exclude>
  </cloud-backup>
  <device-transfer>
    <exclude
      domain="sharedpref"
      path="appsflyer-purchase-data">
    </exclude>
    <exclude
      domain="sharedpref"
      path="appsflyer-data">
    </exclude>
    <exclude
      domain="database"
      path="afpurchases.db">
    </exclude>
  </device-transfer>
</data-extraction-rules>
```

## res/xml/backup_rules.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<full-backup-content>
  <exclude
    domain="sharedpref"
    path="com.wispr.flowapp.install.xml">
  </exclude>
  <exclude
    domain="sharedpref"
    path="com.wispr.flowapp_preferences.xml">
  </exclude>
  <exclude
    domain="sharedpref"
    path="wispr_supabase_session.xml">
  </exclude>
  <exclude
    domain="sharedpref"
    path="wispr_workos_session.xml">
  </exclude>
  <exclude
    domain="sharedpref"
    path="com.wispr.flowapp.appsflyer_identity.xml">
  </exclude>
  <exclude
    domain="database"
    path=".">
  </exclude>
  <exclude
    domain="file"
    path=".">
  </exclude>
  <exclude
    domain="external"
    path=".">
  </exclude>
</full-backup-content>
```

## res/xml/data_extraction_rules.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<data-extraction-rules>
  <cloud-backup>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp.install.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp_preferences.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="wispr_supabase_session.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="wispr_workos_session.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp.appsflyer_identity.xml">
    </exclude>
    <exclude
      domain="database"
      path=".">
    </exclude>
    <exclude
      domain="file"
      path=".">
    </exclude>
    <exclude
      domain="external"
      path=".">
    </exclude>
  </cloud-backup>
  <device-transfer>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp.install.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp_preferences.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="wispr_supabase_session.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="wispr_workos_session.xml">
    </exclude>
    <exclude
      domain="sharedpref"
      path="com.wispr.flowapp.appsflyer_identity.xml">
    </exclude>
    <exclude
      domain="database"
      path=".">
    </exclude>
    <exclude
      domain="file"
      path=".">
    </exclude>
    <exclude
      domain="external"
      path=".">
    </exclude>
  </device-transfer>
</data-extraction-rules>
```

## res/xml/network_security_config.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<network-security-config>
  <base-config cleartextTrafficPermitted="false">
    <trust-anchors>
      <certificates src="system">
      </certificates>
    </trust-anchors>
  </base-config>
  <domain-config cleartextTrafficPermitted="true">
    <domain includeSubdomains="true">
      localhost
    </domain>
    <domain includeSubdomains="true">
      10.0.2.2
    </domain>
  </domain-config>
  <domain-config>
    <domain includeSubdomains="false">
      api.wisprflow.ai
    </domain>
    <domain includeSubdomains="false">
      api-east.wisprflow.ai
    </domain>
    <pin-set expiration="2027-01-13">
      <pin digest="SHA-256">
        ++MBgDH5WGvL9Bcn5Be30cRcL0f5O+NyoXuWtQdX1aI=
      </pin>
      <pin digest="SHA-256">
        f0KW/FtqTjs108NpYj42SrGvOB2PpxIVM8nWxjPqJGE=
      </pin>
      <pin digest="SHA-256">
        NqvDJlas/GRcYbcWE8S/IceH9cq77kg0jVhZeAPXq8k=
      </pin>
      <pin digest="SHA-256">
        9+ze1cZgR9KO1kZrVDxA4HQ6voHRCSVNz4RdTCx4U8U=
      </pin>
      <pin digest="SHA-256">
        KwccWaCgrnaw6tsrrSO61FgLacNgG2MMLq8GE6+oP5I=
      </pin>
    </pin-set>
  </domain-config>
  <domain-config>
    <domain includeSubdomains="false">
      inference.wisprflow.com
    </domain>
    <pin-set expiration="2027-04-22">
      <pin digest="SHA-256">
        hxqRlPTu1bMS/0DITB1SSu0vd4u/8l8TjPgfaAp63Gc=
      </pin>
      <pin digest="SHA-256">
        Vfd95BwDeSQo+NUYxVEEIlvkOlWY2SalKK1lPhzOx78=
      </pin>
      <pin digest="SHA-256">
        QXnt2YHvdHR3tJYmQIr0Paosp6t/nggsEGD4QJZ3Q0g=
      </pin>
      <pin digest="SHA-256">
        mEflZT5enoR1FuXLgYYGqnVEoZvmf9c2bVBpiOjYQ0c=
      </pin>
      <pin digest="SHA-256">
        C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=
      </pin>
      <pin digest="SHA-256">
        diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=
      </pin>
    </pin-set>
  </domain-config>
  <debug-overrides>
    <trust-anchors>
      <certificates src="system">
      </certificates>
      <certificates src="user">
      </certificates>
    </trust-anchors>
  </debug-overrides>
</network-security-config>
```

## res/xml/splits0.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<splits>
  <module name="">
    <language>
      <entry
        key="af"
        split="config.af">
      </entry>
      <entry
        key="am"
        split="config.am">
      </entry>
      <entry
        key="ar"
        split="config.ar">
      </entry>
      <entry
        key="as"
        split="config.as">
      </entry>
      <entry
        key="az"
        split="config.az">
      </entry>
      <entry
        key="be"
        split="config.be">
      </entry>
      <entry
        key="bg"
        split="config.bg">
      </entry>
      <entry
        key="bn"
        split="config.bn">
      </entry>
      <entry
        key="bs"
        split="config.bs">
      </entry>
      <entry
        key="ca"
        split="config.ca">
      </entry>
      <entry
        key="cs"
        split="config.cs">
      </entry>
      <entry
        key="da"
        split="config.da">
      </entry>
      <entry
        key="de"
        split="config.de">
      </entry>
      <entry
        key="el"
        split="config.el">
      </entry>
      <entry
        key="en"
        split="config.en">
      </entry>
      <entry
        key="es"
        split="config.es">
      </entry>
      <entry
        key="et"
        split="config.et">
      </entry>
      <entry
        key="eu"
        split="config.eu">
      </entry>
      <entry
        key="fa"
        split="config.fa">
      </entry>
      <entry
        key="fi"
        split="config.fi">
      </entry>
      <entry
        key="fr"
        split="config.fr">
      </entry>
      <entry
        key="gl"
        split="config.gl">
      </entry>
      <entry
        key="gu"
        split="config.gu">
      </entry>
      <entry
        key="hi"
        split="config.hi">
      </entry>
      <entry
        key="hr"
        split="config.hr">
      </entry>
      <entry
        key="hu"
        split="config.hu">
      </entry>
      <entry
        key="hy"
        split="config.hy">
      </entry>
      <entry
        key="in"
        split="config.in">
      </entry>
      <entry
        key="is"
        split="config.is">
      </entry>
      <entry
        key="it"
        split="config.it">
      </entry>
      <entry
        key="iw"
        split="config.iw">
      </entry>
      <entry
        key="ja"
        split="config.ja">
      </entry>
      <entry
        key="ka"
        split="config.ka">
      </entry>
      <entry
        key="kk"
        split="config.kk">
      </entry>
      <entry
        key="km"
        split="config.km">
      </entry>
      <entry
        key="kn"
        split="config.kn">
      </entry>
      <entry
        key="ko"
        split="config.ko">
      </entry>
      <entry
        key="ky"
        split="config.ky">
      </entry>
      <entry
        key="lo"
        split="config.lo">
      </entry>
      <entry
        key="lt"
        split="config.lt">
      </entry>
      <entry
        key="lv"
        split="config.lv">
      </entry>
      <entry
        key="mk"
        split="config.mk">
      </entry>
      <entry
        key="ml"
        split="config.ml">
      </entry>
      <entry
        key="mn"
        split="config.mn">
      </entry>
      <entry
        key="mr"
        split="config.mr">
      </entry>
      <entry
        key="ms"
        split="config.ms">
      </entry>
      <entry
        key="my"
        split="config.my">
      </entry>
      <entry
        key="nb"
        split="config.nb">
      </entry>
      <entry
        key="ne"
        split="config.ne">
      </entry>
      <entry
        key="nl"
        split="config.nl">
      </entry>
      <entry
        key="no"
        split="config.no">
      </entry>
      <entry
        key="or"
        split="config.or">
      </entry>
      <entry
        key="pa"
        split="config.pa">
      </entry>
      <entry
        key="pl"
        split="config.pl">
      </entry>
      <entry
        key="pt"
        split="config.pt">
      </entry>
      <entry
        key="ro"
        split="config.ro">
      </entry>
      <entry
        key="ru"
        split="config.ru">
      </entry>
      <entry
        key="si"
        split="config.si">
      </entry>
      <entry
        key="sk"
        split="config.sk">
      </entry>
      <entry
        key="sl"
        split="config.sl">
      </entry>
      <entry
        key="sq"
        split="config.sq">
      </entry>
      <entry
        key="sr"
        split="config.sr">
      </entry>
      <entry
        key="sv"
        split="config.sv">
      </entry>
      <entry
        key="sw"
        split="config.sw">
      </entry>
      <entry
        key="ta"
        split="config.ta">
      </entry>
      <entry
        key="te"
        split="config.te">
      </entry>
      <entry
        key="th"
        split="config.th">
      </entry>
      <entry
        key="tl"
        split="config.tl">
      </entry>
      <entry
        key="tr"
        split="config.tr">
      </entry>
      <entry
        key="uk"
        split="config.uk">
      </entry>
      <entry
        key="ur"
        split="config.ur">
      </entry>
      <entry
        key="uz"
        split="config.uz">
      </entry>
      <entry
        key="vi"
        split="config.vi">
      </entry>
      <entry
        key="zh"
        split="config.zh">
      </entry>
      <entry
        key="zu"
        split="config.zu">
      </entry>
    </language>
  </module>
</splits>
```

