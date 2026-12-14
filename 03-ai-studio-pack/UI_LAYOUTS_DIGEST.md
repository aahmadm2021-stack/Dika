# UI Layouts, Themes, Styles, Drawables & Design Tokens Digest — com.dika.mobile

## Visual Design System Snapshot — com.dika.mobile
- **UI Rendering Engine**: Android XML Layouts (881 files)
- **App Theme**: `@style/i3` | **App Icon**: `@mipmap/l5`
- **Dark Theme (`values-night`)**: Present
- **App XML Drawables (`<shape>/<vector>/<selector>`)**: 35 prioritized files included below

### Core Theme Palette & Typography Tokens
- `android:windowBackground`: `@color/a7g`
- `android:statusBarColor`: `@android:color/transparent`
- `android:navigationBarColor`: `@android:color/transparent`
- `android:textColorPrimary`: `@color/ak`
- `android:fontFamily`: `sans-serif-medium`


## res/values/colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <color name="a">#FFF7F7F7</color>
  <color name="g">#FF000000</color>
  <color name="h">#FFFFFFFF</color>
  <color name="p">#FF7FA87F</color>
  <color name="a0">#FFC15768</color>
  <color name="a3">#FF3A56F8</color>
  <color name="a4">#FF1F1F1F</color>
  <color name="a5">#FF252525</color>
  <color name="a6">#FF383B42</color>
  <color name="a7">#1F000000</color>
  <color name="a8">#8A000000</color>
  <color name="a9">#FFFED700</color>
  <color name="a_">#FFF0F0F0</color>
  <color name="ae">#FFF44336</color>
  <color name="af">#FF051B28</color>
  <color name="ak">#FF000000</color>
  <color name="al">#00000000</color>
  <color name="am">#1A000000</color>
  <color name="ao">#26000000</color>
  <color name="ap">#33000000</color>
  <color name="aq">#4D000000</color>
  <color name="ar">#66000000</color>
  <color name="as">#80000000</color>
  <color name="at">#99000000</color>
  <color name="au">#CD000000</color>
  <color name="av">#E6000000</color>
  <color name="aw">#80FFFFFF</color>
  <color name="ax">#80000000</color>
  <color name="b6">#FF5A595B</color>
  <color name="b7">#FFD6D7D7</color>
  <color name="b8">#FF1D873B</color>
  <color name="b9">#FFD93025</color>
  <color name="b_">#FF424242</color>
  <color name="ba">#FFFFFFFF</color>
  <color name="bb">#03000000</color>
  <color name="bc">#37000000</color>
  <color name="be">#FFBDAD15</color>
  <color name="bf">#FF000000</color>
  <color name="bh">#FFFAFAFA</color>
  <color name="bi">#4D004CFF</color>
  <color name="bj">#4D03BC15</color>
  <color name="bk">#FF05FFF6</color>
  <color name="bl">#660D047E</color>
  <color name="bm">#4D1222B7</color>
  <color name="bn">#1A15073F</color>
  <color name="bo">#FF15073F</color>
  <color name="bp">#3315073F</color>
  <color name="bq">#3C15073F</color>
  <color name="br">#4D15073F</color>
  <color name="bs">#6615073F</color>
  <color name="bt">#0D15073F</color>
  <color name="bu">#8015073F</color>
  <color name="bv">#9915073F</color>
  <color name="bw">#CC15073F</color>
  <color name="bx">#FF1A1A1A</color>
  <color name="by">#1A555555</color>
  <color name="bz">#1AAB92F7</color>
  <color name="c0">#1AFA5E70</color>
  <color name="c1">#FF222222</color>
  <color name="c2">#FF252525</color>
  <color name="c3">#FF2F0D78</color>
  <color name="c4">#99330C4C</color>
  <color name="c5">#331A1A1A</color>
  <color name="c6">#FF333333</color>
  <color name="c7">#33AB92F7</color>
  <color name="c8">#33FFFFFF</color>
  <color name="c9">#FF340070</color>
  <color name="c_">#FF383950</color>
  <color name="ca">#FF41FE88</color>
  <color name="cb">#33460688</color>
  <color name="cc">#80460688</color>
  <color name="cd">#4DD3C4FF</color>
  <color name="ce">#4FFFFFFF</color>
  <color name="cf">#1A592404</color>
  <color name="cg">#FF666666</color>
  <color name="ch">#66926619</color>
  <color name="ci">#66BCC0C3</color>
  <color name="cj">#4D6729B5</color>
  <color name="ck">#4D7000DC</color>
  <color name="cl">#1A7D53FF</color>
  <color name="cm">#FF7D53FF</color>
  <color name="cn">#337D53FF</color>
  <color name="co">#807D53FF</color>
  <color name="cp">#B37D53FF</color>
  <color name="cq">#FF7C7D7F</color>
  <color name="cr">#8025001F</color>
  <color name="cs">#80333333</color>
  <color name="ct">#80555555</color>
  <color name="cu">#80FFF4D8</color>
  <color name="cv">#80FFFFFF</color>
  <color name="cw">#FF8332CC</color>
  <color name="cx">#FF843804</color>
  <color name="cy">#66931B49</color>
  <color name="cz">#FF974107</color>
  <color name="d0">#33979797</color>
  <color name="d1">#FF999999</color>
  <color name="d2">#99FFFFFF</color>
  <color name="d3">#FFA8A8A8</color>
  <color name="d4">#1AAB92F7</color>
  <color name="d5">#FFAB92F7</color>
  <color name="d6">#33AB92F7</color>
  <color name="d7">#CC333333</color>
  <color name="d8">#CC6036E3</color>
  <color name="d9">#FFCCCCCC</color>
  <color name="d_">#FFD8281F</color>
  <color name="da">#4DDB8D00</color>
  <color name="db">#E6E3E1E6</color>
  <color name="dc">#E6000000</color>
  <color name="dd">#E69E6B00</color>
  <color name="de">#E6BCBCBC</color>
  <color name="df">#FFEEEEEE</color>
  <color name="dg">#FFF57495</color>
  <color name="dh">#4DF62222</color>
  <color name="di">#FFF6F6F6</color>
  <color name="dj">#CCF8FAFF</color>
  <color name="dk">#FFFA5B72</color>
  <color name="dl">#FFFA5D70</color>
  <color name="dm">#FFFEC018</color>
  <color name="dn">#FF00285B</color>
  <color name="do">#FF002C8A</color>
  <color name="dp">#FF002DFB</color>
  <color name="dq">#FF003A07</color>
  <color name="dr">#FF0050C1</color>
  <color name="ds">#FF00520A</color>
  <color name="dt">#FF00529B</color>
  <color name="du">#FF0054FF</color>
  <color name="dv">#FF0059BD</color>
  <color name="dw">#FF008305</color>
  <color name="dx">#FF00A4FF</color>
  <color name="dy">#FF00C130</color>
  <color name="dz">#FF00DBF4</color>
  <color name="e0">#FF01171F</color>
  <color name="e1">#FF0386FC</color>
  <color name="e2">#FF052701</color>
  <color name="e3">#FF076F51</color>
  <color name="e4">#FF08092A</color>
  <color name="e5">#FF08286C</color>
  <color name="e6">#FF0933B7</color>
  <color name="e7">#FF095600</color>
  <color name="e8">#FF0A51B6</color>
  <color name="e9">#FF0B8A1F</color>
  <color name="e_">#FF0BC998</color>
  <color name="ea">#FF0C30A1</color>
  <color name="eb">#FF0D071F</color>
  <color name="ec">#FF0D213B</color>
  <color name="ed">#FF0E003C</color>
  <color name="ee">#FF0E9253</color>
  <color name="ef">#FF0F0500</color>
  <color name="eg">#FF110600</color>
  <color name="eh">#FF110801</color>
  <color name="ei">#FF130500</color>
  <color name="ej">#FF130637</color>
  <color name="ek">#FF1669CB</color>
  <color name="el">#FF1A1410</color>
  <color name="em">#FF1ADAB2</color>
  <color name="en">#FF1D150A</color>
  <color name="eo">#FF1F0017</color>
  <color name="ep">#FF1F6BDD</color>
  <color name="eq">#FF1F9CC8</color>
  <color name="er">#FF230800</color>
  <color name="es">#FF261A1A</color>
  <color name="et">#FF273600</color>
  <color name="eu">#FF27D1AE</color>
  <color name="ev">#FF280707</color>
  <color name="ew">#FF28073F</color>
  <color name="ex">#FF291E5C</color>
  <color name="ey">#FF2B0707</color>
  <color name="ez">#FF2B2015</color>
  <color name="f0">#FF2FD4EF</color>
  <color name="f1">#FF300EAE</color>
  <color name="f2">#FF312418</color>
  <color name="f3">#FF32E6B5</color>
  <color name="f4">#FF333333</color>
  <color name="f5">#FF3356DF</color>
  <color name="f6">#FF341399</color>
  <color name="f7">#FF342100</color>
  <color name="f8">#FF370D00</color>
  <color name="f9">#FF3A1F83</color>
  <color name="f_">#FF3B1C6A</color>
  <color name="fa">#FF3B3135</color>
  <color name="fb">#FF3C0C0C</color>
  <color name="fc">#FF3F569C</color>
  <color name="fd">#FF4079FF</color>
  <color name="fe">#FF412403</color>
  <color name="ff">#FF426DFF</color>
  <color name="fg">#FF44CEFF</color>
  <color name="fh">#FF45067D</color>
  <color name="fi">#FF463BA9</color>
  <color name="fj">#FF486DFF</color>
  <color name="fk">#FF490F00</color>
  <color name="fl">#FF492F16</color>
  <color name="fm">#FFFF495C</color>
  <color name="fn">#33FF495C</color>
  <color name="fo">#FF4C9F24</color>
  <color name="fp">#FF4D0E00</color>
  <color name="fq">#FF502D02</color>
  <color name="fr">#FF510C8F</color>
  <color name="fs">#FF511D0D</color>
  <color name="ft">#FF518AFA</color>
  <color name="fu">#FF5302CA</color>
  <color name="fv">#FF53A0FF</color>
  <color name="fw">#FF551DA7</color>
  <color name="fx">#FF5610D4</color>
  <color name="fy">#FF5633C3</color>
  <color name="fz">#FF592404</color>
  <color name="g0">#FF5A00FF</color>
  <color name="g1">#FF5C1B04</color>
  <color name="g2">#FF5CB9FF</color>
  <color name="g3">#FF6036E3</color>
  <color name="g4">#FF61003A</color>
  <color name="g5">#FF610810</color>
  <color name="g6">#FF623535</color>
  <color name="g7">#FF646464</color>
  <color name="g8">#FF666666</color>
  <color name="g9">#FF671F09</color>
  <color name="g_">#FF685E84</color>
  <color name="ga">#FF6862FF</color>
  <color name="gb">#FF6919F5</color>
  <color name="gc">#FF6E1000</color>
  <color name="gd">#FF6ED400</color>
  <color name="ge">#FF6F6F6F</color>
  <color name="gf">#FF712F00</color>
  <color name="gg">#FF71998C</color>
  <color name="gh">#FF75470E</color>
  <color name="gi">#FF7F1313</color>
  <color name="gj">#FF8056FF</color>
  <color name="gk">#FF8118FD</color>
  <color name="gl">#FF8200C1</color>
  <color name="gm">#FF84695E</color>
  <color name="gn">#FF86351D</color>
  <color name="go">#FF89219F</color>
  <color name="gp">#FF8B61F1</color>
  <color name="gq">#FF8BC1FF</color>
  <color name="gr">#FF8C1FDD</color>
  <color name="gs">#FF8D4207</color>
  <color name="gt">#FF8DA289</color>
  <color name="gu">#FF8E899A</color>
  <color name="gv">#FF906C4C</color>
  <color name="gw">#FF9376FF</color>
  <color name="gx">#FF963800</color>
  <color name="gy">#FF96FE87</color>
  <color name="gz">#FF973FFC</color>
  <color name="h0">#FF98660D</color>
  <color name="h1">#FF998A71</color>
  <color name="h2">#FF9A6F30</color>
  <color name="h3">#FF9AAFF7</color>
  <color name="h4">#FF9C9C9C</color>
  <color name="h5">#FF9FA4AD</color>
  <color name="h6">#FFA10803</color>
  <color name="h7">#FFA16C2F</color>
  <color name="h8">#FFA229E9</color>
  <color name="h9">#FFA437C8</color>
  <color name="h_">#FFA45BFF</color>
  <color name="ha">#FFA55800</color>
  <color name="hb">#FFFFA8A8</color>
  <color name="hc">#FFB28B61</color>
  <color name="hd">#FFB34500</color>
  <color name="he">#FFB8BACC</color>
  <color name="hf">#FFB96A1B</color>
  <color name="hg">#FFBA6D00</color>
  <color name="hh">#FFBA985D</color>
  <color name="hi">#FFBAF61B</color>
  <color name="hj">#FFBC7F30</color>
  <color name="hk">#FFBCB6B4</color>
  <color name="hl">#FFBCBCBC</color>
  <color name="hm">#FFBD5515</color>
  <color name="hn">#FFBDBDBD</color>
  <color name="ho">#FFBE68FF</color>
  <color name="hp">#FFC10058</color>
  <color name="hq">#FFC242FF</color>
  <color name="hr">#FFFFC261</color>
  <color name="hs">#FFC2A788</color>
  <color name="ht">#FFC33D47</color>
  <color name="hu">#FFC38146</color>
  <color name="hv">#FFFFC400</color>
  <color name="hw">#FFC5BCCC</color>
  <color name="hx">#FFC69D78</color>
  <color name="hy">#FFC71FC8</color>
  <color name="hz">#FFC7BD9F</color>
  <color name="i0">#FFC89D66</color>
  <color name="i1">#FFFFC90D</color>
  <color name="i2">#FFC92A2A</color>
  <color name="i3">#FFC97E2A</color>
  <color name="i4">#FFCAA168</color>
  <color name="i5">#FFCB1333</color>
  <color name="i6">#FFCBA068</color>
  <color name="i7">#FFCC3C12</color>
  <color name="i8">#FFCCAC8B</color>
  <color name="i9">#FFCCCAD0</color>
  <color name="i_">#FFCCCCCC</color>
  <color name="ia">#FFD0FFC9</color>
  <color name="ib">#FFD1A070</color>
  <color name="ic">#FFD24F0E</color>
  <color name="id">#FFFFD3B6</color>
  <color name="ie">#FFD456FF</color>
  <color name="if">#FFD4844A</color>
  <color name="ig">#FFD49F01</color>
  <color name="ih">#FFD4E8FF</color>
  <color name="ii">#FFD5A471</color>
  <color name="ij">#FFD8B842</color>
  <color name="ik">#FFD900A4</color>
  <color name="il">#FFDD1FCD</color>
  <color name="im">#FFDDAA68</color>
  <color name="in">#FFDDDDDD</color>
  <color name="io">#FFDEEDFF</color>
  <color name="ip">#FFE04B47</color>
  <color name="iq">#FFE19A25</color>
  <color name="ir">#FFE31CC6</color>
  <color name="is">#FFE3D400</color>
  <color name="it">#FFE43702</color>
  <color name="iu">#FFE47931</color>
  <color name="iv">#FFE61F7C</color>
  <color name="iw">#FFE6CC96</color>
  <color name="ix">#FFE6CC9F</color>
  <color name="iy">#FFE6CEFF</color>
  <color name="iz">#FFE95029</color>
  <color name="j0">#FFE95A29</color>
  <color name="j1">#FFE96A29</color>
  <color name="j2">#FFE99A29</color>
  <color name="j3">#FFE9BC82</color>
  <color name="j4">#FFE9FFFA</color>
  <color name="j5">#FFECB267</color>
  <color name="j6">#FFECBC02</color>
  <color name="j7">#FFEE79F0</color>
  <color name="j8">#FFEEFFF6</color>
  <color name="j9">#FFEFA83C</color>
  <color name="j_">#FFEFD7B8</color>
  <color name="ja">#FFEFDEFF</color>
  <color name="jb">#FFEFEFEF</color>
  <color name="jc">#FFF0A942</color>
  <color name="jd">#FFF0D124</color>
  <color name="je">#FFF1D57A</color>
  <color name="jf">#FFF1F61B</color>
  <color name="jg">#FFFFF39F</color>
  <color name="jh">#FFF3EE6D</color>
  <color name="ji">#FFF43667</color>
  <color name="jj">#FFF58E19</color>
  <color name="jk">#FFF5BF52</color>
  <color name="jl">#FFF65965</color>
  <color name="jm">#FFF6F5F7</color>
  <color name="jn">#FFF6F7FA</color>
  <color name="jo">#FFF7B73B</color>
  <color name="jp">#FFF7FF17</color>
  <color name="jq">#FFF8B355</color>
  <color name="jr">#FFF8E1B2</color>
  <color name="js">#FFF8E71C</color>
  <color name="jt">#FFF9B721</color>
  <color name="ju">#FFF9E772</color>
  <color name="jv">#FFF9F8F4</color>
  <color name="jw">#FFF9F9F9</color>
  <color name="jx">#FFFA5E70</color>
  <color name="jy">#FFFAE28E</color>
  <color name="jz">#FFFAFAFA</color>
  <color name="k0">#FFFB8484</color>
  <color name="k1">#FFFC9003</color>
  <color name="k2">#FFFCE054</color>
  <color name="k3">#FFFDE055</color>
  <color name="k4">#FFFDE7C1</color>
  <color name="k5">#FFFECEFF</color>
  <color name="k6">#FFFF0114</color>
  <color name="k7">#FFFF3D3D</color>
  <color name="k8">#FFFF4545</color>
  <color name="k9">#FFFF47E3</color>
  <color name="k_">#FFFF4A69</color>
  <color name="ka">#FFFF4B9A</color>
  <color name="kb">#FFFF6100</color>
  <color name="kc">#FFFF6300</color>
  <color name="kd">#FFFF640A</color>
  <color name="ke">#FFFF69F5</color>
  <color name="kf">#FFFF6F00</color>
  <color name="kg">#FFFF7119</color>
  <color name="kh">#FFFF7A00</color>
  <color name="ki">#FFFF7E00</color>
  <color name="kj">#FFFF8F31</color>
  <color name="kk">#FFFF9700</color>
  <color name="kl">#FFFF9854</color>
  <color name="km">#FFFFA51D</color>
  <color name="kn">#FFFFA937</color>
  <color name="ko">#FFFFAE2D</color>
  <color name="kp">#FFFFAF3E</color>
  <color name="kq">#FFFFB15B</color>
  <color name="kr">#FFFFB247</color>
  <color name="ks">#FFFFB36D</color>
  <color name="kt">#FFFFB500</color>
  <color name="ku">#FFFFBA28</color>
  <color name="kv">#FFFFBC0F</color>
  <color name="kw">#FFFFBD9A</color>
  <color name="kx">#FFFFBE00</color>
  <color name="ky">#FFFFC139</color>
  <color name="kz">#FFFFC839</color>
  <color name="l0">#FFFFC876</color>
  <color name="l1">#FFFFCA00</color>
  <color name="l2">#FFFFCA08</color>
  <color name="l3">#FFFFCB50</color>
  <color name="l4">#FFFFCD8A</color>
  <color name="l5">#FFFFCF5E</color>
  <color name="l6">#FFFFD054</color>
  <color name="l7">#80FFFFD1</color>
  <color name="l8">#FFFFD39A</color>
  <color name="l9">#FFFFD44E</color>
  <color name="l_">#FFFFD486</color>
  <color name="la">#FFFFD681</color>
  <color name="lb">#FFFFD6A4</color>
  <color name="lc">#FFFFD82E</color>
  <co
```

## res/values/themes.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Themes extracted from resources.arsc (values: 10 entries) -->
<resources>
  <style name="cy" parent="android:Theme.Material.Dialog.Alert">
    <item name="android:buttonBarButtonStyle">@style/a14</item>
  </style>
  <style name="cz" parent="android:Theme.Material.Light.Dialog.Alert">
    <item name="android:buttonBarButtonStyle">@style/a14</item>
  </style>
  <style name="i8" parent="android:Theme.Light.NoTitleBar">
    <item name="android:backgroundDimAmount">0.4</item>
    <item name="android:windowBackground">@color/a7g</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">false</item>
    <item name="android:windowAnimationStyle">@null</item>
    <item name="android:windowFullscreen">false</item>
    <item name="android:backgroundDimEnabled">false</item>
  </style>
  <style name="i9" parent="android:Theme.Light.NoTitleBar">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowFrame">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">false</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:windowAnimationStyle">@android:style/Animation.Dialog</item>
    <item name="android:windowSoftInputMode">adjustPan</item>
  </style>
  <style name="in" parent="android:Theme.Material.Light.NoActionBar">
    <item name="android:textColorHintInverse">@color/j</item>
    <item name="android:textColorHint">@color/i</item>
    <item name="android:textColorLink">?android:attr/colorAccent</item>
    <item name="android:buttonBarStyle">?attr/dv</item>
    <item name="android:buttonBarButtonStyle">?attr/dr</item>
    <item name="android:textColorLinkInverse">?android:attr/colorAccent</item>
  </style>
  <style name="io" parent="android:Theme.Material.Light.NoActionBar">
    <item name="android:textColorHintInverse">@color/i</item>
    <item name="android:textColorHint">@color/j</item>
    <item name="android:textColorLink">?android:attr/colorAccent</item>
    <item name="android:buttonBarStyle">?attr/dv</item>
    <item name="android:buttonBarButtonStyle">?attr/dr</item>
    <item name="android:textColorLinkInverse">?android:attr/colorAccent</item>
  </style>
  <style name="pf" parent="android:Theme.DeviceDefault">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:colorBackgroundCacheHint">@null</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
  </style>
  <style name="rf" parent="android:Theme">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:backgroundDimEnabled">false</item>
  </style>
  <style name="a3y" parent="android:Theme.Light.NoTitleBar">
    <item name="android:windowBackground">@color/a8t</item>
    <item name="android:windowFrame">@null</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:backgroundDimEnabled">true</item>
  </style>
  <style name="a41" parent="android:Theme.Light.NoTitleBar">
    <item name="android:windowBackground">@color/a8t</item>
    <item name="android:windowFrame">@null</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:backgroundDimEnabled">true</item>
  </style>
</resources>

```

## res/values/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values: 726 entries) -->
<resources>
  <style name="a" parent="p8">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:windowAnimationStyle">@null</item>
    <item name="android:background">@android:color/transparent</item>
    <item name="android:backgroundDimEnabled">false</item>
    <item name="android:windowDisablePreview">true</item>
    <item name="android:colorBackgroundCacheHint">@null</item>
    <item name="android:windowActionBar">false</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
  </style>
  <style name="b" parent="q">
  </style>
  <style name="c" parent="r">
  </style>
  <style name="d">
    <item name="android:colorAccent">#FFFFFF00</item>
  </style>
  <style name="e" parent="s">
  </style>
  <style name="f" parent="t">
  </style>
  <style name="g" parent="u">
  </style>
  <style name="h" parent="e">
    <item name="android:windowEnterAnimation">@anim/aa</item>
    <item name="android:windowExitAnimation">@anim/ab</item>
  </style>
  <style name="i" parent="e">
    <item name="android:windowEnterAnimation">@anim/ag</item>
    <item name="android:windowExitAnimation">@anim/ah</item>
  </style>
  <style name="j" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/b1</item>
    <item name="android:windowExitAnimation">@anim/b2</item>
  </style>
  <style name="k" parent="p3">
    <item name="android:textColorPrimary">@color/ak</item>
    <item name="g">@dimen/bh</item>
    <item name="hd">@color/mo</item>
    <item name="i1">@color/a9t</item>
    <item name="i3">@color/pk</item>
    <item name="ach">@style/a48</item>
  </style>
  <style name="l" parent="rl">
    <item name="android:itemTextAppearance">?android:attr/actionMenuTextAppearance</item>
  </style>
  <style name="m" parent="k">
    <item name="aex">false</item>
    <item name="af6">true</item>
  </style>
  <style name="n" parent="i3">
    <item name="aex">false</item>
    <item name="af6">true</item>
  </style>
  <style name="o" parent="n">
    <item name="android:screenOrientation">portrait</item>
    <item name="android:configChanges">keyboardHidden|orientation|screenSize</item>
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowAnimationStyle">@android:style/Animation.Translucent</item>
    <item name="aex">false</item>
    <item name="af6">true</item>
  </style>
  <style name="p">
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="py">false</item>
    <item name="to">12dp</item>
    <item name="tp">3dp</item>
    <item name="xb">@drawable/fb</item>
    <item name="ac2">@color/a8u</item>
    <item name="acb">@dimen/gm</item>
  </style>
  <style name="q" parent="android:Widget">
    <item name="android:layout">@layout/j</item>
    <item name="dy">@dimen/r</item>
    <item name="xz">@layout/vr</item>
    <item name="y0">@layout/a0</item>
    <item name="a1n">@layout/vs</item>
    <item name="a77">@layout/vt</item>
  </style>
  <style name="r" parent="q">
  </style>
  <style name="s" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/d</item>
    <item name="android:windowExitAnimation">@anim/e</item>
  </style>
  <style name="t" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/c</item>
    <item name="android:windowExitAnimation">@anim/f</item>
  </style>
  <style name="u" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/k</item>
    <item name="android:windowExitAnimation">@anim/l</item>
  </style>
  <style name="v" parent="android:Widget">
    <item name="ek">@dimen/ci</item>
    <item name="el">@dimen/ch</item>
    <item name="en">@dimen/ch</item>
    <item name="eo">true</item>
    <item name="ep">false</item>
  </style>
  <style name="w" parent="android:Widget">
    <item name="android:textAppearance">@style/m0</item>
    <item name="android:maxLines">1</item>
    <item name="android:scrollHorizontally">true</item>
  </style>
  <style name="x" parent="android:Widget">
    <item name="android:background">@null</item>
    <item name="android:paddingLeft">?attr/kp</item>
    <item name="android:paddingTop">@dimen/aa</item>
    <item name="android:paddingRight">?attr/kp</item>
  </style>
  <style name="y" parent="android:Widget">
    <item name="android:layout_width">32dp</item>
    <item name="android:layout_height">32dp</item>
    <item name="android:src">@null</item>
    <item name="android:scaleType">fitCenter</item>
    <item name="android:contentDescription">@null</item>
    <item name="android:importantForAccessibility">no</item>
  </style>
  <style name="z" parent="android:Widget">
    <item name="android:paddingLeft">?attr/kp</item>
    <item name="android:paddingTop">@dimen/aa</item>
    <item name="android:paddingRight">?attr/kp</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="a0" parent="it">
    <item name="android:textAppearance">?attr/aab</item>
    <item name="android:textColor">@color/a47</item>
    <item name="android:ellipsize">end</item>
    <item name="android:layout_width">wrap_content</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:singleLine">true</item>
  </style>
  <style name="a1" parent="android:TextAppearance.Material">
  </style>
  <style name="a2" parent="android:TextAppearance.Material.Body1">
  </style>
  <style name="a3" parent="android:TextAppearance.Material.Body2">
  </style>
  <style name="a4" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="a5" parent="android:TextAppearance.Material.Caption">
  </style>
  <style name="a6" parent="android:TextAppearance.Material.Display1">
  </style>
  <style name="a7" parent="android:TextAppearance.Material.Display2">
  </style>
  <style name="a8" parent="android:TextAppearance.Material.Display3">
  </style>
  <style name="a9" parent="android:TextAppearance.Material.Display4">
  </style>
  <style name="a_" parent="android:TextAppearance.Material.Headline">
  </style>
  <style name="aa" parent="android:TextAppearance.Material.Inverse">
  </style>
  <style name="ab" parent="android:TextAppearance.Material.Large">
  </style>
  <style name="ac" parent="android:TextAppearance.Material.Large.Inverse">
  </style>
  <style name="af" parent="android:TextAppearance.Material.Medium">
  </style>
  <style name="ag" parent="android:TextAppearance.Material.Medium.Inverse">
  </style>
  <style name="ah" parent="android:TextAppearance.Material.Menu">
  </style>
  <style name="aj" parent="android:TextAppearance.Material.SearchResult.Subtitle">
  </style>
  <style name="ak" parent="android:TextAppearance.Material.SearchResult.Title">
  </style>
  <style name="al" parent="android:TextAppearance.Material.Small">
  </style>
  <style name="am" parent="android:TextAppearance.Material.Small.Inverse">
  </style>
  <style name="an" parent="android:TextAppearance.Material.Subhead">
  </style>
  <style name="ao" parent="an">
    <item name="android:textColor">?android:attr/textColorPrimaryInverse</item>
    <item name="android:textColorHighlight">?android:attr/textColorHighlightInverse</item>
    <item name="android:textColorHint">?android:attr/textColorHintInverse</item>
    <item name="android:textColorLink">?android:attr/textColorLinkInverse</item>
  </style>
  <style name="ap" parent="android:TextAppearance.Material.Title">
  </style>
  <style name="aq" parent="ap">
    <item name="android:textColor">?android:attr/textColorPrimaryInverse</item>
    <item name="android:textColorHighlight">?android:attr/textColorHighlightInverse</item>
    <item name="android:textColorHint">?android:attr/textColorHintInverse</item>
    <item name="android:textColorLink">?android:attr/textColorLinkInverse</item>
  </style>
  <style name="as" parent="android:TextAppearance.Material.Widget.ActionBar.Menu">
  </style>
  <style name="at" parent="android:TextAppearance.Material.Widget.ActionBar.Subtitle">
  </style>
  <style name="au" parent="android:TextAppearance.Material.Widget.ActionBar.Subtitle.Inverse">
  </style>
  <style name="av" parent="android:TextAppearance.Material.Widget.ActionBar.Title">
  </style>
  <style name="aw" parent="android:TextAppearance.Material.Widget.ActionBar.Title.Inverse">
  </style>
  <style name="ax" parent="android:TextAppearance.Material.Widget.ActionMode.Subtitle">
  </style>
  <style name="ay" parent="android:TextAppearance.Material.Widget.ActionMode.Title">
  </style>
  <style name="az" parent="android:TextAppearance.Material.Widget.Button">
  </style>
  <style name="b0" parent="android:TextAppearance.Material.Widget.Button.Borderless.Colored">
  </style>
  <style name="b1" parent="android:TextAppearance.Material.Widget.Button.Colored">
  </style>
  <style name="b2" parent="android:TextAppearance.Material.Widget.Button.Inverse">
  </style>
  <style name="b3" parent="android:TextAppearance.Small">
    <item name="android:textColor">?android:attr/textColorPrimaryDisableOnly</item>
  </style>
  <style name="b4" parent="la">
    <item name="android:textSize">@dimen/ba</item>
    <item name="android:textColor">?android:attr/textColorSecondary</item>
    <item name="android:fontFamily">sans-serif-medium</item>
  </style>
  <style name="b5" parent="android:TextAppearance.Material.Widget.PopupMenu.Large">
  </style>
  <style name="b6" parent="android:TextAppearance.Material.Widget.PopupMenu.Small">
  </style>
  <style name="b7" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="b8" parent="android:TextAppearance.Material.Widget.TextView.SpinnerItem">
  </style>
  <style name="b9" parent="la">
    <item name="android:textSize">@dimen/sv</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textColor">?attr/ho</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:letterSpacing">0.0893</item>
    <item name="ok">sans-serif-medium</item>
  </style>
  <style name="b_" parent="ld">
    <item name="android:textSize">14sp</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">true</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:letterSpacing">0.0893</item>
    <item name="ok">sans-serif-medium</item>
  </style>
  <style name="ba" parent="m0">
    <item name="android:textSize">20sp</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:letterSpacing">0.0125</item>
    <item name="ok">sans-serif-medium</item>
  </style>
  <style name="bb" parent="ly">
    <item name="android:textSize">14sp</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:letterSpacing">0.0071</item>
    <item name="ok">sans-serif-medium</item>
  </style>
  <style name="bc" parent="android:TextAppearance.Medium">
    <item name="android:textColor">?android:attr/textColorPrimaryDisableOnly</item>
  </style>
  <style name="bd" parent="android:TextAppearance.Material.Widget.ActionBar.Subtitle">
  </style>
  <style name="be" parent="android:TextAppearance.Material.Widget.ActionBar.Title">
  </style>
  <style name="bf" parent="dx">
  </style>
  <style name="bg">
    <item name="android:listViewStyle">@style/vs</item>
    <item name="android:windowAnimationStyle">@style/f</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="bh" parent="dl">
  </style>
  <style name="bi" parent="bh">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="bj" parent="bh">
    <item name="af0">@dimen/a2</item>
    <item name="af1">@dimen/a3</item>
    <item name="af2">@dimen/a4</item>
    <item name="af3">@dimen/a5</item>
  </style>
  <style name="bk" parent="bh">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="bl" parent="oo">
  </style>
  <style name="bm" parent="dy">
  </style>
  <style name="bn" parent="bm">
    <item name="f">@style/rs</item>
    <item name="m">@style/rn</item>
    <item name="n">@null</item>
    <item name="a6">?attr/m</item>
    <item name="i1">@color/a68</item>
    <item name="i3">@color/a66</item>
    <item name="xv">@drawable/b9</item>
  </style>
  <style name="bo" parent="dn">
  </style>
  <style name="bp" parent="bo">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="bq" parent="bo">
    <item name="af0">@dimen/a2</item>
    <item name="af1">@dimen/a3</item>
    <item name="af2">@dimen/a4</item>
    <item name="af3">@dimen/a5</item>
  </style>
  <style name="br" parent="bo">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="bs" parent="p2">
  </style>
  <style name="bz" parent="do">
  </style>
  <style name="c0" parent="d8">
  </style>
  <style name="c1">
    <item name="android:listViewStyle">@style/vs</item>
    <item name="android:windowAnimationStyle">@style/f</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="c2" parent="dp">
  </style>
  <style name="c3" parent="c2">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="c4" parent="d_">
  </style>
  <style name="c5" parent="c2">
    <item name="af0">@dimen/a2</item>
    <item name="af1">@dimen/a3</item>
    <item name="af2">@dimen/a4</item>
    <item name="af3">@dimen/a5</item>
  </style>
  <style name="c6" parent="c2">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="c7" parent="q4">
  </style>
  <style name="c8" parent="dq">
  </style>
  <style name="c9" parent="db">
  </style>
  <style name="c_" parent="c8">
    <item name="m">@style/ti</item>
    <item name="n">@null</item>
    <item name="i1">@color/a68</item>
    <item name="i3">@color/a66</item>
    <item name="xv">@drawa
```

## res/values/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="a">16dp</dimen>
  <dimen name="b">72dp</dimen>
  <dimen name="c">56dp</dimen>
  <dimen name="d">0dp</dimen>
  <dimen name="e">0dp</dimen>
  <dimen name="f">4dp</dimen>
  <dimen name="g">16dp</dimen>
  <dimen name="h">10dp</dimen>
  <dimen name="i">6dp</dimen>
  <dimen name="j">48dp</dimen>
  <dimen name="k">180dp</dimen>
  <dimen name="l">5dp</dimen>
  <dimen name="m">-3dp</dimen>
  <dimen name="n">48dp</dimen>
  <dimen name="o">48dp</dimen>
  <dimen name="p">36dp</dimen>
  <dimen name="q">48dp</dimen>
  <dimen name="r">48dp</dimen>
  <dimen name="t">6dp</dimen>
  <dimen name="u">8dp</dimen>
  <dimen name="w">720dp</dimen>
  <dimen name="x">320dp</dimen>
  <dimen name="y">2dp</dimen>
  <dimen name="z">4dp</dimen>
  <dimen name="a0">4dp</dimen>
  <dimen name="a1">2dp</dimen>
  <dimen name="a4">320dp</dimen>
  <dimen name="a5">320dp</dimen>
  <dimen name="a6">8dp</dimen>
  <dimen name="a7">8dp</dimen>
  <dimen name="a_">24dp</dimen>
  <dimen name="aa">18dp</dimen>
  <dimen name="ab">8dp</dimen>
  <dimen name="ae">32dp</dimen>
  <dimen name="af">8dp</dimen>
  <dimen name="ag">8dp</dimen>
  <dimen name="ah">7dp</dimen>
  <dimen name="ai">4dp</dimen>
  <dimen name="aj">10dp</dimen>
  <dimen name="ak">16dp</dimen>
  <dimen name="al">80dp</dimen>
  <dimen name="am">64dp</dimen>
  <dimen name="an">48dp</dimen>
  <dimen name="ap">296dp</dimen>
  <dimen name="aq">4dp</dimen>
  <dimen name="ar">48dp</dimen>
  <dimen name="as">320dp</dimen>
  <dimen name="at">2dp</dimen>
  <dimen name="au">2dp</dimen>
  <dimen name="av">20dp</dimen>
  <dimen name="aw">48dp</dimen>
  <dimen name="ax">36dp</dimen>
  <dimen name="ay">16dp</dimen>
  <dimen name="az">0px</dimen>
  <dimen name="b0">14sp</dimen>
  <dimen name="b1">14sp</dimen>
  <dimen name="b2">14sp</dimen>
  <dimen name="b3">12sp</dimen>
  <dimen name="b4">34sp</dimen>
  <dimen name="b5">45sp</dimen>
  <dimen name="b6">56sp</dimen>
  <dimen name="b7">112sp</dimen>
  <dimen name="b8">24sp</dimen>
  <dimen name="b9">22sp</dimen>
  <dimen name="b_">18sp</dimen>
  <dimen name="ba">14sp</dimen>
  <dimen name="bb">16sp</dimen>
  <dimen name="bc">14sp</dimen>
  <dimen name="bd">16sp</dimen>
  <dimen name="be">16dp</dimen>
  <dimen name="bf">20sp</dimen>
  <dimen name="bg">20dp</dimen>
  <dimen name="bh">48dp</dimen>
  <dimen name="bi">16dp</dimen>
  <dimen name="bj">16dp</dimen>
  <dimen name="bk">16dp</dimen>
  <dimen name="bl">16dp</dimen>
  <dimen name="bm">60dp</dimen>
  <dimen name="bn">48dp</dimen>
  <dimen name="bo">50dp</dimen>
  <dimen name="bp">30dp</dimen>
  <dimen name="bq">42dp</dimen>
  <dimen name="br">40dp</dimen>
  <dimen name="bs">12sp</dimen>
  <dimen name="bt">8dp</dimen>
  <dimen name="bx">73dp</dimen>
  <dimen name="by">45dp</dimen>
  <dimen name="bz">176dp</dimen>
  <dimen name="c0">261dp</dimen>
  <dimen name="c1">17sp</dimen>
  <dimen name="c2">17sp</dimen>
  <dimen name="c3">40dp</dimen>
  <dimen name="c4">15dp</dimen>
  <dimen name="c5">15dp</dimen>
  <dimen name="c6">15dp</dimen>
  <dimen name="c7">15sp</dimen>
  <dimen name="c8">0.5dp</dimen>
  <dimen name="c9">6dp</dimen>
  <dimen name="c_">500dp</dimen>
  <dimen name="ca">20dp</dimen>
  <dimen name="cb">8dp</dimen>
  <dimen name="cc">6dp</dimen>
  <dimen name="cd">2dp</dimen>
  <dimen name="ce">8dp</dimen>
  <dimen name="cf">18dp</dimen>
  <dimen name="cg">1dp</dimen>
  <dimen name="ch">2dp</dimen>
  <dimen name="ci">2dp</dimen>
  <dimen name="cj">64dp</dimen>
  <dimen name="ck">5dp</dimen>
  <dimen name="cl">4dp</dimen>
  <dimen name="cm">6dp</dimen>
  <dimen name="cn">8dp</dimen>
  <dimen name="co">4dp</dimen>
  <dimen name="cp">2dp</dimen>
  <dimen name="cq">320dp</dimen>
  <dimen name="cr">320dp</dimen>
  <dimen name="cs">15dp</dimen>
  <dimen name="ct">3px</dimen>
  <dimen name="cu">10dp</dimen>
  <dimen name="cv">50dp</dimen>
  <dimen name="cw">100dp</dimen>
  <dimen name="cx">4dp</dimen>
  <dimen name="cy">168dp</dimen>
  <dimen name="cz">96dp</dimen>
  <dimen name="d0">14sp</dimen>
  <dimen name="d1">8dp</dimen>
  <dimen name="d2">56dp</dimen>
  <dimen name="d3">24dp</dimen>
  <dimen name="d4">96dp</dimen>
  <dimen name="d5">56dp</dimen>
  <dimen name="d6">10dp</dimen>
  <dimen name="d7">8dp</dimen>
  <dimen name="d8">1dp</dimen>
  <dimen name="d9">12sp</dimen>
  <dimen name="d_">8dp</dimen>
  <dimen name="da">16dp</dimen>
  <dimen name="db">64dp</dimen>
  <dimen name="dc">0.5dp</dimen>
  <dimen name="dd">6dp</dimen>
  <dimen name="de">24dp</dimen>
  <dimen name="df">40dp</dimen>
  <dimen name="dg">56dp</dimen>
  <dimen name="dh">6dp</dimen>
  <dimen name="di">6dp</dimen>
  <dimen name="dj">16dp</dimen>
  <dimen name="dk">32dp</dimen>
  <dimen name="dl">24dp</dimen>
  <dimen name="dm">16dp</dimen>
  <dimen name="dn">32dp</dimen>
  <dimen name="do">4dp</dimen>
  <dimen name="dp">280dp</dimen>
  <dimen name="dq">8dp</dimen>
  <dimen name="dr">8dp</dimen>
  <dimen name="ds">128dp</dimen>
  <dimen name="du">0dp</dimen>
  <dimen name="dv">6dp</dimen>
  <dimen name="dw">0dp</dimen>
  <dimen name="dx">-1px</dimen>
  <dimen name="dy">-1px</dimen>
  <dimen name="dz">12dp</dimen>
  <dimen name="e0">14dp</dimen>
  <dimen name="e1">16dp</dimen>
  <dimen name="e2">14sp</dimen>
  <dimen name="e3">264dp</dimen>
  <dimen name="e4">72dp</dimen>
  <dimen name="e5">14sp</dimen>
  <dimen name="e6">12sp</dimen>
  <dimen name="e7">5dp</dimen>
  <dimen name="e8">55dp</dimen>
  <dimen name="e9">260dp</dimen>
  <dimen name="e_">380dp</dimen>
  <dimen name="ea">450dp</dimen>
  <dimen name="eb">0.5dp</dimen>
  <dimen name="ec">50dp</dimen>
  <dimen name="ed">50dp</dimen>
  <dimen name="ee">16sp</dimen>
  <dimen name="ef">20dp</dimen>
  <dimen name="eg">275dp</dimen>
  <dimen name="eh">15dp</dimen>
  <dimen name="ei">107dp</dimen>
  <dimen name="el">0dp</dimen>
  <dimen name="em">1dp</dimen>
  <dimen name="en">10dp</dimen>
  <dimen name="eo">100dp</dimen>
  <dimen name="ep">101dp</dimen>
  <dimen name="eq">102dp</dimen>
  <dimen name="er">103dp</dimen>
  <dimen name="es">104dp</dimen>
  <dimen name="et">105dp</dimen>
  <dimen name="eu">106dp</dimen>
  <dimen name="ev">107dp</dimen>
  <dimen name="ew">108dp</dimen>
  <dimen name="ex">109dp</dimen>
  <dimen name="ey">11dp</dimen>
  <dimen name="ez">110dp</dimen>
  <dimen name="f0">112dp</dimen>
  <dimen name="f1">113dp</dimen>
  <dimen name="f2">114dp</dimen>
  <dimen name="f3">115dp</dimen>
  <dimen name="f4">116dp</dimen>
  <dimen name="f5">12dp</dimen>
  <dimen name="f6">120dp</dimen>
  <dimen name="f7">121dp</dimen>
  <dimen name="f8">122dp</dimen>
  <dimen name="f9">123dp</dimen>
  <dimen name="f_">124dp</dimen>
  <dimen name="fa">125dp</dimen>
  <dimen name="fb">126dp</dimen>
  <dimen name="fc">127dp</dimen>
  <dimen name="fd">128dp</dimen>
  <dimen name="fe">129dp</dimen>
  <dimen name="ff">13dp</dimen>
  <dimen name="fg">130dp</dimen>
  <dimen name="fh">131dp</dimen>
  <dimen name="fi">132dp</dimen>
  <dimen name="fj">133dp</dimen>
  <dimen name="fk">134dp</dimen>
  <dimen name="fl">135dp</dimen>
  <dimen name="fm">136dp</dimen>
  <dimen name="fn">137dp</dimen>
  <dimen name="fo">139dp</dimen>
  <dimen name="fp">14dp</dimen>
  <dimen name="fq">140dp</dimen>
  <dimen name="fr">142dp</dimen>
  <dimen name="fs">144dp</dimen>
  <dimen name="ft">145dp</dimen>
  <dimen name="fu">146dp</dimen>
  <dimen name="fv">147dp</dimen>
  <dimen name="fw">148dp</dimen>
  <dimen name="fx">149dp</dimen>
  <dimen name="fy">15dp</dimen>
  <dimen name="fz">150dp</dimen>
  <dimen name="g0">1500dp</dimen>
  <dimen name="g1">151dp</dimen>
  <dimen name="g2">153dp</dimen>
  <dimen name="g3">154dp</dimen>
  <dimen name="g4">155dp</dimen>
  <dimen name="g5">156dp</dimen>
  <dimen name="g6">157dp</dimen>
  <dimen name="g7">158dp</dimen>
  <dimen name="g8">16dp</dimen>
  <dimen name="g9">160dp</dimen>
  <dimen name="g_">161dp</dimen>
  <dimen name="ga">162dp</dimen>
  <dimen name="gb">163dp</dimen>
  <dimen name="gc">164dp</dimen>
  <dimen name="gd">166dp</dimen>
  <dimen name="ge">167dp</dimen>
  <dimen name="gf">168dp</dimen>
  <dimen name="gg">17dp</dimen>
  <dimen name="gh">170dp</dimen>
  <dimen name="gi">171dp</dimen>
  <dimen name="gj">174dp</dimen>
  <dimen name="gk">175dp</dimen>
  <dimen name="gl">179dp</dimen>
  <dimen name="gm">18dp</dimen>
  <dimen name="gn">180dp</dimen>
  <dimen name="go">182dp</dimen>
  <dimen name="gp">184dp</dimen>
  <dimen name="gq">185dp</dimen>
  <dimen name="gr">186dp</dimen>
  <dimen name="gs">189dp</dimen>
  <dimen name="gt">19dp</dimen>
  <dimen name="gu">190dp</dimen>
  <dimen name="gv">191dp</dimen>
  <dimen name="gw">192dp</dimen>
  <dimen name="gx">193dp</dimen>
  <dimen name="gy">194dp</dimen>
  <dimen name="gz">195dp</dimen>
  <dimen name="h0">196dp</dimen>
  <dimen name="h1">197dp</dimen>
  <dimen name="h2">198dp</dimen>
  <dimen name="h3">1.5dp</dimen>
  <dimen name="h4">2dp</dimen>
  <dimen name="h5">20dp</dimen>
  <dimen name="h6">200dp</dimen>
  <dimen name="h7">201dp</dimen>
  <dimen name="h8">206dp</dimen>
  <dimen name="h9">207dp</dimen>
  <dimen name="h_">208dp</dimen>
  <dimen name="ha">21dp</dimen>
  <dimen name="hb">210dp</dimen>
  <dimen name="hc">214dp</dimen>
  <dimen name="hd">216dp</dimen>
  <dimen name="he">218dp</dimen>
  <dimen name="hf">219dp</dimen>
  <dimen name="hg">22dp</dimen>
  <dimen name="hh">220dp</dimen>
  <dimen name="hi">222dp</dimen>
  <dimen name="hj">225dp</dimen>
  <dimen name="hk">226dp</dimen>
  <dimen name="hl">228dp</dimen>
  <dimen name="hm">229dp</dimen>
  <dimen name="hn">23dp</dimen>
  <dimen name="ho">230dp</dimen>
  <dimen name="hp">232dp</dimen>
  <dimen name="hq">234dp</dimen>
  <dimen name="hr">235dp</dimen>
  <dimen name="hs">238dp</dimen>
  <dimen name="ht">239dp</dimen>
  <dimen name="hu">24dp</dimen>
  <dimen name="hv">240dp</dimen>
  <dimen name="hw">243dp</dimen>
  <dimen name="hx">244dp</dimen>
  <dimen name="hy">247dp</dimen>
  <dimen name="hz">248dp</dimen>
  <dimen name="i0">249dp</dimen>
  <dimen name="i1">25dp</dimen>
  <di
```

## res/color/b.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="@color/ai" android:state_accelerated="false" />
  <item android:color="@android:color/transparent" />
</selector>
```

## res/color/a43.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hq" android:alpha="@dimen/rx" />
</selector>
```

## res/color/a44.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hq" android:alpha="@dimen/rz" />
</selector>
```

## res/color/a45.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hq" android:alpha="@dimen/s0" />
</selector>
```

## res/color/a46.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hv" android:alpha="@dimen/rx" />
</selector>
```

## res/color/a47.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hv" android:alpha="@dimen/rz" />
</selector>
```

## res/color/a48.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hv" android:alpha="@dimen/s0" />
</selector>
```

## res/color/a49.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:color="?attr/hv" android:alpha="0.12" />
</selector>
```

## res/color/a4_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_enabled="true"
      android:color="?attr/hq"
      android:alpha="0.54" />
  <item android:color="?attr/hq" android:alpha="0.12" />
</selector>
```

## res/color/a4a.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="true" android:color="?attr/i1" />
  <item android:color="?attr/hv" android:alpha="0.32" />
</selector>
```

## res/drawable-watch/ai.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="@android:color/black" />
</shape>
```

## res/drawable-watch/gn.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:gravity="center_vertical"
      android:height="40dp"
      android:width="40dp"
      android:left="4dp">
    <shape android:shape="1">
      <solid android:color="@android:color/black" />
    </shape>
  </item>
  <item android:left="15dp" android:top="1dp">
    <bitmap android:gravity="center_vertical|left" android:src="@res/0x7f080134" />
  </item>
</layer-list>
```

## res/drawable-watch/gp.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:left="3dp"
      android:top="3dp"
      android:right="3dp"
      android:bottom="3dp">
    <shape android:shape="0">
      <solid android:color="#18ffffff" />
      <padding
          android:left="50dp"
          android:top="8dp"
          android:right="11dp"
          android:bottom="7dp" />
    </shape>
  </item>
  <item android:left="-36dp">
    <bitmap android:gravity="center_vertical|left" android:src="@res/0x7f080133" />
  </item>
</layer-list>
```

## res/drawable-watch/gs.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:gravity="center_vertical"
      android:height="40dp"
      android:width="40dp"
      android:left="4dp">
    <shape android:shape="1">
      <solid android:color="@android:color/black" />
    </shape>
  </item>
  <item android:left="15dp">
    <bitmap android:gravity="center_vertical|left" android:src="@res/0x7f080134" />
  </item>
</layer-list>
```

## res/drawable-xxhdpi/fu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a33"
    android:autoMirrored="true" />
```

## res/drawable-xxhdpi/fv.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a3d"
    android:autoMirrored="true" />
```

## res/drawable-xxhdpi/fx.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a4r"
    android:autoMirrored="true" />
```

## res/drawable/a.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<gradient
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:angle="0"
    android:type="0"
    android:startX="48.7653"
    android:startY="61.0927"
    android:endX="78.5885"
    android:endY="90.9159">
  <item android:color="#44000000" android:offset="0" />
  <item android:color="#00000000" android:offset="1" />
</gradient>
```

## res/drawable/a1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ripple xmlns:android="http://schemas.android.com/apk/res/android" android:color="?android:attr/colorControlHighlight" />
```

## res/drawable/a2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_focused="true" android:drawable="@drawable/a8" />
  <item android:state_pressed="true" android:drawable="@drawable/a8" />
  <item android:drawable="@android:color/transparent" />
</selector>
```

## res/drawable/a3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:drawable="@res/0x7f080020" />
  <item android:drawable="@res/0x7f08001f" />
</selector>
```

## res/drawable/a4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<animated-selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:id="@id/n4"
      android:state_checked="true"
      android:drawable="@drawable/g1" />
  <item android:id="@id/bcy" android:drawable="@drawable/g3" />
  <transition
      android:drawable="@drawable/g4"
      android:toId="@id/n4"
      android:fromId="@id/bcy" />
  <transition
      android:drawable="@drawable/g2"
      android:toId="@id/bcy"
      android:fromId="@id/n4" />
</animated-selector>
```

## res/drawable/a7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/s"
    android:insetRight="@dimen/s"
    android:insetTop="@dimen/t"
    android:insetBottom="@dimen/t">
  <ripple android:color="?android:attr/colorControlHighlight">
    <item>
      <selector>
        <item android:state_enabled="false">
          <shape android:shape="0">
            <corners android:radius="@dimen/y" />
            <solid android:color="?android:attr/colorButtonNormal" />
            <padding
                android:left="@dimen/u"
                android:top="@dimen/v"
                android:right="@dimen/u"
                android:bottom="@dimen/v" />
          </shape>
        </item>
        <item>
          <shape android:shape="0">
            <corners android:radius="@dimen/y" />
            <solid android:color="?android:attr/colorAccent" />
            <padding
                android:left="@dimen/u"
                android:top="@dimen/v"
                android:right="@dimen/u"
                android:bottom="@dimen/v" />
          </shape>
        </item>
      </selector>
    </item>
  </ripple>
</inset>
```

## res/drawable/a8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/s"
    android:insetRight="@dimen/s"
    android:insetTop="@dimen/t"
    android:insetBottom="@dimen/t">
  <shape android:shape="0">
    <corners android:radius="@dimen/y" />
    <solid android:color="@android:color/black" />
    <padding
        android:left="@dimen/u"
        android:top="@dimen/v"
        android:right="@dimen/u"
        android:bottom="@dimen/v" />
  </shape>
</inset>
```

## res/drawable/a9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:drawable="@res/0x7f080026" />
  <item android:drawable="@res/0x7f080025" />
</selector>
```

## res/drawable/a_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<animated-selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:id="@id/amv"
      android:state_checked="true"
      android:drawable="@drawable/g7" />
  <item android:id="@id/amq" android:drawable="@drawable/g5" />
  <transition
      android:drawable="@drawable/g8"
      android:toId="@id/amq"
      android:fromId="@id/amv" />
  <transition
      android:drawable="@drawable/g6"
      android:toId="@id/amv"
      android:fromId="@id/amq" />
</animated-selector>
```

## res/drawable/ae.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="@android:color/black" />
</shape>
```

## res/drawable/af.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@android:color/black" />
</shape>
```

## res/drawable/ah.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ripple
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:color="@color/f"
    android:radius="20dp" />
```

## res/drawable/ai.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="16dp"
    android:insetRight="16dp"
    android:insetTop="16dp"
    android:insetBottom="16dp">
  <shape android:shape="0">
    <corners android:radius="?attr/ko" />
    <solid android:color="@android:color/black" />
  </shape>
</inset>
```

## res/drawable/aj.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/ai"
    android:insetRight="@dimen/ai"
    android:insetTop="@dimen/aj"
    android:insetBottom="@dimen/ah">
  <selector>
    <item android:state_enabled="false">
      <nine-patch
          android:src="@res/0x7f080064"
          android:tint="?attr/hj"
          android:alpha="?android:attr/disabledAlpha" />
    </item>
    <item android:state_focused="false" android:state_pressed="false">
      <nine-patch android:src="@res/0x7f080064" android:tint="?attr/hj" />
    </item>
    <item>
      <nine-patch android:src="@res/0x7f080063" android:tint="?attr/hh" />
    </item>
  </selector>
</inset>
```

## res/drawable/ak.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:autoMirrored="true"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M20,11L7.8,11l5.6,-5.6L12,4l-8,8l8,8l1.4,-1.4L7.8,13L20,13L20,11z" />
</vector>
```

## res/drawable/al.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:autoMirrored="true"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <group
      android:name="arrow"
      android:pivotX="12"
      android:pivotY="12"
      android:rotation="90">
    <path android:fillColor="@android:color/darker_gray" android:pathData="M7,14 L12,9 L17,14 L7,14 Z" />
    <path android:pathData="M0,0 L24,0 L24,24 L0,24 L0,0 Z" />
  </group>
</vector>
```

## res/drawable/am.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M19,6.41L17.59,5,12,10.59,6.41,5,5,6.41,10.59,12,5,17.59,6.41,19,12,13.41,17.59,19,19,17.59,13.41,12z" />
</vector>
```

## res/drawable/ao.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M10,6l-1.4,1.4 4.599999,4.6 -4.599999,4.6 1.4,1.4 6,-6z" />
</vector>
```

## res/values-ar/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-ar: 2758 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">مبروك .أنك أصبحت مضيف للمغامرة</string>
  <string name="b">التوجه إلى المنزل</string>
  <string name="c">التنقل إلى أعلى</string>
  <string name="d">خيارات أكثر</string>
  <string name="e">تم</string>
  <string name="f">عرض الكل</string>
  <string name="g">اختيار تطبيق</string>
  <string name="h">إيقاف</string>
  <string name="i">مفعّلة</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">حذف</string>
  <string name="m">enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">فضاء</string>
  <string name="r">Sym+</string>
  <string name="s">القائمة+</string>
  <string name="t">بحث…</string>
  <string name="u">محو طلب البحث</string>
  <string name="v">طلب بحث</string>
  <string name="w">البحث</string>
  <string name="x">إرسال طلب البحث</string>
  <string name="y">بحث صوتي</string>
  <string name="z">مشاركة مع</string>
  <string name="a0">مشاركة مع %s</string>
  <string name="a1">تصغير</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">DIKA بدردشة الفيديو ,يسر الأذنين.</string>
  <string name="a4">DIKA</string>
  <string name="a5">الإصدار %s</string>
  <string name="a6">الأعلى</string>
  <string name="a7">تم حظر</string>
  <string name="a8">زيارة الصفحة الرئيسية</string>
  <string name="a9">حساب أطول من 12 رقمًا</string>
  <string name="aa">حساب:</string>
  <string name="ab">حساب</string>
  <string name="ac">حصة تراكمية</string>
  <string name="ad">مركز الفعاليات</string>
  <string name="ae">قواعد النشاط</string>
  <string name="af">تم إضافة القائمة السوداء الشخصية ، فلن يتمكن من الدردشة معك بشكل خاص</string>
  <string name="ag">زيادة</string>
  <string name="ah">تابع</string>
  <string name="ai">الفاصوليا+%d</string>
  <string name="aj">تم إدخالك في القائمة السوداء من قبل المشرف</string>
  <string name="ak">تم إضافة إلى القائمة السوداء</string>
  <string name="al">دخول</string>
  <string name="am">هل تريد دفع %s كونيزات لتصبح عضوا في الغرفة</string>
  <string name="an">إدخال في القائمة السوداء</string>
  <string name="ao">إدخاله في القائمة السوداء؟ لن يتمكن من دخول هذه الغرفة بعد الإدخال</string>
  <string name="ap">هل أنت متأكد من إضافة %s إلى القائمة السوداء؟</string>
  <string name="aq">إضافة إلى القائمة السوداء الشخصية</string>
  <string name="ar">هل تتأكد من إضافته إلى القائمة السوداء؟ لا يمكنه إرسال رسالة إليك بعد الإضافة</string>
  <string name="as">هل تتأكد من الإضافته إلى القائمة السوداء للغرف؟ لا يمكنه الدخول بعد الإضافة</string>
  <string name="at">اضافة إلى القائمة السوداء الغرفة</string>
  <string name="au">تم إضافة إلى القائمة السوداء ، لن يكون قادرًا على الدخول</string>
  <string name="av">أضف %d كونيزات إلى</string>
  <string name="ax">لا يوجد غرفة لإدارة</string>
  <string name="ay">جروب فخام</string>
  <string name="az">بعد %d ثوان انقرها</string>
  <string name="b0">بيانات الوكالة</string>
  <string name="b1">قائمة الوكيل</string>
  <string name="b2">تم فصل الجهاز، يرجى المحاولة مرة أخرى</string>
  <string name="b3">يوافق</string>
  <string name="b4">&amp;</string>
  <string name="b5">بالتسجيل ، فإنك توافق على…</string>
  <string name="b6">أنا </string>
  <string name="b7">ألبوم</string>
  <string name="b8">هذا الشخص كسول ، لم يقم بتحميل صورة بعد!</string>
  <string name="b9">جميع</string>
  <string name="b_">جميع الأصدقاء</string>
  <string name="ba">الكل في الغرفة</string>
  <string name="bb">كل المايكات</string>
  <string name="bc">كل</string>
  <string name="bd">كل المستخدمين في الغرفة</string>
  <string name="be">جميع</string>
  <string name="bf">لقد بدأت في بث هذا النوع من غرف البث المباشر.</string>
  <string name="bg">لديك غرفة صوت يتم بثها. حاليا هل متأكد تريد إغلاق غرفة الصوت وبدء غرفة الفيديو؟</string>
  <string name="bh">كنت في القائمة السوداء من الطرف الآخر</string>
  <string name="bi">تم الاستلام</string>
  <string name="bj">تم استلام</string>
  <string name="bk">صباح</string>
  <string name="bl">مضيف المفضل لم يبدأ البث بعد  فلنرى الآخرين ~</string>
  <string name="bm">راتب المضيف</string>
  <string name="bn">لا تقبل المضيف حاليًا طلبات تواصل المايك</string>
  <string name="bo">المضيف سوف يعود قريبا</string>
  <string name="bp">إرسال الي</string>
  <string name="bq">كلمة المرور</string>
  <string name="br">مفتاح المرور</string>
  <string name="bt">اي مشكلة حول الشحن</string>
  <string name="bu">عذرًا ، البرنامج غير طبيعي وسيخرج قريبًا.</string>
  <string name="bv">DIKA</string>
  <string name="bw">انتقل إلى التحديث</string>
  <string name="bx">تذكير تحديث الاصدار؟</string>
  <string name="by">قم بتسجيل الدخول للموافقة على اتفاقية DIKA &gt;</string>
  <string name="c0">جاري طلب تواصل مايك بالصوتي</string>
  <string name="c1">%s تطلب تواصل المايك</string>
  <string name="c2">وافق</string>
  <string name="c3">يرجى إعطاء التطبيق الأذونات اللازمة بحيث يمكن للبرنامج العمل بشكل طبيعي</string>
  <string name="c4">يرجى إعطاء إذن الألبوم للتطبيق حتى يمكن استخدامه بشكل طبيعي</string>
  <string name="c5">شاشة مغلقة والميزة غير متوفرة</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">متابع</string>
  <string name="c8">فشل متابع</string>
  <string name="c9">تم متابع</string>
  <string name="c_">متابعتك</string>
  <string name="ca">ابدأ المزاد</string>
  <string name="cb">لا يمكن أن يكون سعرك أقل من أدنى سعر ابتدائي</string>
  <string name="cc">أعلى سعر المزاد حاليًا</string>
  <string name="cd">الانتهاء من التسعير</string>
  <string name="ce">تحتاج لتقديم السعر</string>
  <string name="cf">لا يوجد وصف للمزاد</string>
  <string name="cg">لتجاوز الأقصى سعر المزاد</string>
  <string name="ch">لا يمكن أن يكون سعرك أقل من أعلى سعر حالي</string>
  <string name="ci">إعدادات المزاد لهذه الجول</string>
  <string name="cj">ابدأ المزاد</string>
  <string name="ck">سعر الإبتدائي</string>
  <string name="cl">سعر الإبتداء الحالي</string>
  <string name="cm">طلب المايك</string>
  <string name="cn">المضيف لا يقبل الطلبات ليكون على المايك في الوقت الحالي</string>
  <string name="co">انضم إلى المناقشة وتحدث بحرية مع الجميع</string>
  <string name="cp">طلبات المايك معطلة</string>
  <string name="cq">لا توجد طلبات مايك حاليًا</string>
  <string name="cr">قائمة الطلبات</string>
  <string name="cs">بعد فتح طلب التواصل مع الميكروفون, يمكن للجمهور التقدم بطلب ليكون على المايك، وسوف يدعو المضيف/صاحب الروم المستخدم للتواصل على المايك بعد الموافقة على التطبيق.</string>
  <string name="ct">التقدم بطلب للحصول على الميكروفون</string>
  <string name="cu">تطبيق قيد التقدم</string>
  <string name="cv">غير متصل</string>
  <string name="cw">فشل في الاتصال، لا توجد مايك متاحة</string>
  <string name="cx">هل تريد الخروج من الغرفة الحالية والدخول إلى الصفحة البث؟</string>
  <string name="cy">آسفين على التأخير. حالياً دا نطابقك ويا مرشح جديد.</string>
  <string name="cz">أطلق تحدّي</string>
  <string name="d0">يرجى الانتظار بالدور</string>
  <string name="d1">العودة إلى الميكروفون الافتراضي</string>
  <string name="d2">فشل العثور على الخصم، يرجى المحاولة مرة أخرى في وقت لاحق</string>
  <string name="d3">PK</string>
  <string name="d4">انقر لإلغاء المباراة</string>
  <string name="d5">خارجي</string>
  <string name="d6">يدعوك إلى مباراة PK!</string>
  <string name="d7">المعلم</string>
  <string name="d8">ترتيب الغرفة</string>
  <string name="d9">لا يوجد أصدقاء تقدر تدعوهم الان</string>
  <string name="d_">غرفة الصديق القابلة للدعوة：%d</string>
  <string name="da">الان اعرض فقط غرف الأصدقاء المتاحة للـ PK</string>
  <string name="db">يُرجى عدم المغادرة أثناء وجود pk قيد التنفيذ</string>
  <string name="dc">موافق</string>
  <string name="dd">انتهت الدعوة</string>
  <string name="de">ادعو أصدقاء</string>
  <string name="df">المستلم لحد الان ما وافق</string>
  <string name="dg">رفض</string>
  <string name="dh">انتهت مهلة الدعوة</string>
  <string name="di">المطابقة التلقائية</string>
  <string name="dj">أبحث عن غرفة للمطابقة</string>
  <string name="dk">استعدوا وشجعوا غرفتكم!</string>
  <string name="dl">الخصوم مستعدين</string>
  <string name="dm">المباراة بنجاح</string>
  <string name="dn">مطابقة...</string>
  <string name="do">بدأ %1$s تحدي PK.\nيلا ننضم للـ PK!</string>
  <string name="dp">ما يشارك بمكافآت PK</string>
  <string name="dq">النقاط</string>
  <string name="dr">المباريات</string>
  <string name="ds">نسبة الفوز</string>
  <string name="dt">فشلت المباراة</string>
  <string name="du">نقاط+</string>
  <string name="dv">بعد البداية، يتم تحديد المسابقة على أساس قيمة الهدية المستلمة</string>
  <string name="dw">%1$s نقاط</string>
  <string name="dx">أفضل مساهم توب 1</string>
  <string name="dy">نتيجة المباراة الحالية</string>
  <string name="dz">عملات</string>
  <string name="e0">نقاط</string>
  <string name="e1">مكافأة</string>
  <string name="e2">قواعد اللعبة</string>
  <string name="e3">حكيم</string>
  <string name="e4">%s</string>
  <string name="e5">بدء PK بعد %1$s ثانية</string>
  <string name="e6">PK قيد التقدم</string>
  <string name="e7">يرسم</string>
  <string name="e8">يخسر</string>
  <string name="e9">فوز</string>
  <string name="e_">تحدي الغرف</string>
  <string name="ea">قاتلوا على الغرفة</string>
  <string name="eb">ادعُ غرفة ثانية وشجّع غرفتك الخاصة</string>
  <string name="ec">انتظر حتى يقبل الطرف الآخر دعوة PK</string>
  <string name="ed">يرجى الانتظار بالدور.</string>
  <string name="ee">وقت الانتظار: %1$s s</string>
  <string name="ef">عدد PKs هذا الأسبوع</string>
  <string name="eg">جوله اخرى</string>
  <string name="eh">معدل الفوز هذا الأسبوع</string>
  <string name="ei">الاتصال تلقائيا</string>
  <string name="ej">بروفيل</string>
  <string name="ek">عنوان الصورة غير طبيعي ، يرجى المحاولة مرة أخرى!</string>
  <string name="es">العودة إلى الصفحة الرئيسية</string>
  <string name="et">بالون الاعتراف</string>
  <string name="eu">حظر المعرف:</string>
  <string name="ev">تفاصيل الحظر :</string>
  <string name="ew">وقت إلغاء الحظر:</string>
  <strin
```

## res/values-en/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-en: 58 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="apc">All audio</string>
  <string name="ape">You can use system recordings to record audio</string>
  <string name="apg">Get system camera permission denied</string>
  <string name="aph">CameraRoll</string>
  <string name="api">%1$s (%2$d)</string>
  <string name="apj">Cancel</string>
  <string name="apn">Completed</string>
  <string name="apo">Confirm</string>
  <string name="app">This month</string>
  <string name="apq">This week</string>
  <string name="apt">Original</string>
  <string name="apw">Editor</string>
  <string name="apx">you can use your camera to take photos or videos</string>
  <string name="aq1">gif</string>
  <string name="aq3">Read memory card access denied</string>
  <string name="aq4">OK</string>
  <string name="aq5">Long</string>
  <string name="aq6">Select up to %1$s Audio</string>
  <string name="aq7">Select up to %1$s images</string>
  <string name="aq8">Select up to %1$s Video</string>
  <string name="aq9">The minimum audio selection cannot be less than %1$s</string>
  <string name="aq_">The minimum selection of pictures shall not be less than %1$s</string>
  <string name="aqa">Video Selection Cannot%1$sNumber</string>
  <string name="aqc">Original (%1$s)</string>
  <string name="aqe">Take Picture</string>
  <string name="aqh">Please Select</string>
  <string name="aqi">Preview</string>
  <string name="aqj">%1$d/%2$d</string>
  <string name="aqk">Preview(%1$d)</string>
  <string name="aql">Prompt</string>
  <string name="aqm">Save audio to phone？</string>
  <string name="aqn">Do you want to save pictures to your phone?</string>
  <string name="aqo">Do you want to save video to your phone?</string>
  <string name="aqq">Record Video</string>
  <string name="aqr">not pictures or video</string>
  <string name="aqs">Audio save failed</string>
  <string name="aqt">Picture save failed</string>
  <string name="aqu">save successfully until</string>
  <string name="aqv">Video save failed</string>
  <string name="aqx">Select audio for more than %1$d s</string>
  <string name="aqy">Select audio for less than %1$d s</string>
  <string name="aqz">The selected file is larger than %1$s</string>
  <string name="ar0">The selected file is less than %1$s</string>
  <string name="ar1">Unsupported selection type</string>
  <string name="ar2">Select video for more than %1$d s</string>
  <string name="ar3">Select video for less than %1$d s</string>
  <string name="ar7">Shot</string>
  <string name="ar8">Tape</string>
  <string name="ar9">Using camera</string>
  <string name="ar_">Using recording function</string>
  <string name="ard">webp</string>
  <string name="bcf">Crop</string>
  <string name="bci">Edit Photo</string>
  <string name="bcj">Original</string>
  <string name="bck">Crop</string>
  <string name="bcm">not supported crop type</string>
  <string name="bcn">Rotate</string>
  <string name="bco">Scale</string>
</resources>

```

## res/values-es/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-es: 2755 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Felicitaciones por convertirse en un host de exploración\n</string>
  <string name="b">Ir a inicio</string>
  <string name="c">Desplazarse hacia arriba</string>
  <string name="d">Más opciones</string>
  <string name="e">Hecho</string>
  <string name="f">Ver todo</string>
  <string name="g">Seleccionar una aplicación</string>
  <string name="h">DESACTIVADO</string>
  <string name="i">ACTIVADO</string>
  <string name="j">Alt +</string>
  <string name="k">Ctrl +</string>
  <string name="l">Suprimir</string>
  <string name="m">Intro</string>
  <string name="n">Función +</string>
  <string name="o">Meta +</string>
  <string name="p">Mayús +</string>
  <string name="q">Espacio</string>
  <string name="r">Sym +</string>
  <string name="s">Menú +</string>
  <string name="t">Buscar…</string>
  <string name="u">Borrar consulta</string>
  <string name="v">Consulta de búsqueda</string>
  <string name="w">Buscar</string>
  <string name="x">Enviar consulta</string>
  <string name="y">Búsqueda por voz</string>
  <string name="z">Compartir con</string>
  <string name="a0">Compartir con %s</string>
  <string name="a1">Ocultar</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika chat de vídeo,voz muy delicada</string>
  <string name="a4">DIKA</string>
  <string name="a5">Versión %s</string>
  <string name="a6">Encima</string>
  <string name="a7">Prohibido con éxito</string>
  <string name="a8">Visite la página de inicio</string>
  <string name="a9">La longitud de la cuenta es mayor que 12 dígitos</string>
  <string name="aa">Número de cuenta:</string>
  <string name="ab">Número de cuenta</string>
  <string name="ac">División acumulativa</string>
  <string name="ad">Centro de eventos</string>
  <string name="ae">Reglas de actividad</string>
  <string name="af">Éxito, él puede 't enviarle un mensaje</string>
  <string name="ag">Agregar</string>
  <string name="ah">Añádase lo siguiente</string>
  <string name="ai">Frijoles+%d</string>
  <string name="aj">El administrador le ha puesto en la lista negra</string>
  <string name="ak">Agregar a la lista negra correctamente</string>
  <string name="al">Juntar</string>
  <string name="am">Si pagar %s monedas de oro para convertirse en un miembro de la habitación</string>
  <string name="an">Añadir a la lista negra</string>
  <string name="ao">¿Añadir a la lista negra? No podrá entrar en esta sala después de unirse</string>
  <string name="ap">¿Está seguro de agregar %s a la lista negra?</string>
  <string name="aq">Añadir a la lista negra personal</string>
  <string name="ar">¿Está seguro de añadir a la lista negra? Él no puede enviarle un mensaje después de agregar</string>
  <string name="as">¿Está seguro de agregar a la lista negra de la habitación? No puede entrar después de agregar</string>
  <string name="at">Agregar a la lista negra de la sala</string>
  <string name="au">Éxito, no podrá entrar</string>
  <string name="av">agregar %d monedas en</string>
  <string name="ax">No tienes espacio para gestionar</string>
  <string name="ay">Equipo avanzado</string>
  <string name="az">Después de %d segundos para hacer clic en él</string>
  <string name="b0">Datos del gremio</string>
  <string name="b1">Lista de gremios</string>
  <string name="b2">Dispositivo desconectado, inténtelo de nuevo</string>
  <string name="b3">Convenir</string>
  <string name="b4">&amp;</string>
  <string name="b5">Al registrarse, usted acepta nuestro</string>
  <string name="b6">Me </string>
  <string name="b7">Álbum</string>
  <string name="b8">¡Este tío es tan vago que aún no ha subido ninguna foto!</string>
  <string name="b9">TODO</string>
  <string name="b_">Todos los amigos</string>
  <string name="ba">Todo en la habitación</string>
  <string name="bb">Todo el micrófono</string>
  <string name="bc">todo</string>
  <string name="bd">Todos los usuarios de la sala</string>
  <string name="be">Todo</string>
  <string name="bf">Ha abierto una sala de este tipo.</string>
  <string name="bg">Actualmente tiene una sala de audio está transmitiendo. ¿Está seguro de que desea cerrar la sala de audio e iniciar la sala de vídeo?</string>
  <string name="bh">Ya está en la lista negra del otro bando</string>
  <string name="bi">Recibido</string>
  <string name="bj">Recopilado</string>
  <string name="bk">a.m.</string>
  <string name="bl">El anfitrión que te gusta aún no se ha transmitido en vivo,\n ve a ver a otro host primero</string>
  <string name="bm">Salario del host</string>
  <string name="bn">El anfitrión no acepta la vida de los huéspedes</string>
  <string name="bo">El ancla estará de vuelta</string>
  <string name="bp">y dársela a</string>
  <string name="bq">Contraseña</string>
  <string name="br">Llave de acceso</string>
  <string name="bt">¿Alguna pregunta sobre la recarga?</string>
  <string name="bu">Lo sentimos, el programa es un error y se cerrará.</string>
  <string name="bv">Dika</string>
  <string name="bw">Ir a actualizar</string>
  <string name="bx">Actualizar si se detecta la última versión</string>
  <string name="by">Registrarse significa que ha leído y aceptado el Acuerdo de usuario de Dika</string>
  <string name="c0">Aplicar</string>
  <string name="c1">%s se está aplicando</string>
  <string name="c2">Aprobado</string>
  <string name="c3">Por favor, conceda los permisos necesarios para que el programa funcione.</string>
  <string name="c4">Por favor, dé permiso al álbum de la aplicación para que se pueda usar normalmente.</string>
  <string name="c5">El área de chat está cerrada y la función no está disponible</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">Seguir</string>
  <string name="c8">Después de un error</string>
  <string name="c9">¡Sigue el éxito,Ambos se siguen el uno al otro!</string>
  <string name="c_">Te siguió</string>
  <string name="ca">Iniciar una subasta</string>
  <string name="cb">Su precio no puede ser inferior al precio mínimo de partida</string>
  <string name="cc">Precio de oferta más alto actual</string>
  <string name="cd">Ya has pujado</string>
  <string name="ce">También debes pujar</string>
  <string name="cf">Sin descripción de la subasta</string>
  <string name="cg">Para superar el precio máximo de puja</string>
  <string name="ch">Su precio no puede ser inferior al precio máximo actual</string>
  <string name="ci">Configuración actual de la ronda de subastas</string>
  <string name="cj">Iniciar pujas</string>
  <string name="ck">Precio de salida:</string>
  <string name="cl">Precio de salida actual</string>
  <string name="cm">Solicitar Micro</string>
  <string name="cn">El anfitrión no acepta solicitudes para estar en el micrófono por el momento.</string>
  <string name="co">Únete a la discusión y habla libremente con todos.</string>
  <string name="cp">Peticiones de micro desactivadas.</string>
  <string name="cq">Aún no hay solicitudes de micro.</string>
  <string name="cr">Lista de solicitudes</string>
  <string name="cs">Después de abrir la solicitud para estar en el micrófono, la audiencia puede solicitar estar en el micrófono. El anfitrión o administrador de la sala invitará al usuario a comunicarse por el micrófono una vez aprobada la solicitud.</string>
  <string name="ct">Solicitar estar en el micrófono</string>
  <string name="cu">Solicitud en proceso.</string>
  <string name="cv">Fuera de línea</string>
  <string name="cw">No se pudo usar el micrófono; no hay una posición de micrófono disponible.</string>
  <string name="cx">¿Quieres salir de la sala actual y entrar en la página en directo?</string>
  <string name="cy">Llegas tarde, te emparejamos con una nueva persona</string>
  <string name="cz">inició un desafío</string>
  <string name="d0">Esperando en la fila, por favor espere</string>
  <string name="d1">Volver a la posición predeterminada del micrófono</string>
  <string name="d2">No se ha encontrado al oponente, inténtelo más tarde.</string>
  <string name="d3">PK</string>
  <string name="d4">Haga clic para cancelar el partido</string>
  <string name="d5">exterior</string>
  <string name="d6">Te invita a una partida de PK</string>
  <string name="d7">gurú</string>
  <string name="d8">Clasificación de salas</string>
  <string name="d9">No hay amigos a quienes invitar por ahora</string>
  <string name="d_">Sala de amigos (invitables): %d</string>
  <string name="da">Mostrar solo salas de amigos disponibles para un PK en este momento</string>
  <string name="db">Por favor, no te vayas mientras pk está en curso</string>
  <string name="dc">de acuerdo</string>
  <string name="dd">Invitación finalizada</string>
  <string name="de">invitar a amigos</string>
  <string name="df">El destinatario aún no ha aceptado</string>
  <string name="dg">Rechazar</string>
  <string name="dh">La invitación ha caducado</string>
  <string name="di">Adecuación automática</string>
  <string name="dj">Buscando una sala para el enfrentamiento</string>
  <string name="dk">¡Prepárate y anima a tu sala!</string>
  <string name="dl">Los oponentes están listos.</string>
  <string name="dm">Partido con éxito</string>
  <string name="dn">Combinación...</string>
  <string name="do">%1$s ha iniciado un PK. \n¡Únete al PK!</string>
  <string name="dp">No participa en las recompensas de PK</string>
  <string name="dq">Pts.</string>
  <string name="dr">PJ</string>
  <string name="ds">%Victorias</string>
  <string name="dt">Fallo de coincidencia</string>
  <string name="du">puntos+</string>
  <string name="dv">Tras la salida, la competición se basa en el valor del regalo recibido</string>
  <string name="dw">%1$s puntos</string>
  <string name="dx">Contribuyente N.º1</string>
  <string name="dy">Puntuación del partido actual</string>
  <string name="dz">Monedas</string>
  <string name="e0">Puntos</string>
  <string name="e1">Premi
```

## res/values-fa/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-fa: 2692 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">تبریک می‌گوییم که میزبان کاوشگر هستید</string>
  <string name="b">پیمایش به صفحه اصلی</string>
  <string name="c">رفتن به بالا</string>
  <string name="d">گزینه‌های بیشتر</string>
  <string name="e">تمام</string>
  <string name="f">دیدن همه</string>
  <string name="g">انتخاب برنامه</string>
  <string name="h">خاموش</string>
  <string name="i">روشن</string>
  <string name="j">‎Alt+‎</string>
  <string name="k">‎Ctrl+‎</string>
  <string name="l">حذف</string>
  <string name="m">enter</string>
  <string name="n">‎Function+‎</string>
  <string name="o">‎Meta+‎</string>
  <string name="p">‎Shift+‎</string>
  <string name="q">فاصله</string>
  <string name="r">‎Sym+‎</string>
  <string name="s">منو+</string>
  <string name="t">جستجو…‏</string>
  <string name="u">پاک کردن پُرسمان</string>
  <string name="v">درخواست جستجو</string>
  <string name="w">جستجو</string>
  <string name="x">ارسال پُرسمان</string>
  <string name="y">جستجوی گفتاری</string>
  <string name="z">هم‌رسانی با</string>
  <string name="a0">هم‌رسانی با %s</string>
  <string name="a1">کوچک کردن</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">چت صوتی Dika، صدای بسیار ظریف</string>
  <string name="a4">Dika</string>
  <string name="a5">%sنسخه</string>
  <string name="a6">بالا</string>
  <string name="a7">با موفقیت ممنوع شد</string>
  <string name="a8">از صفحه اصلی بازدید کنید</string>
  <string name="a9">طول حساب بیشتر از 12 رقم است</string>
  <string name="aa">:شماره حساب</string>
  <string name="ab">حساب</string>
  <string name="ac">بخش انباشته</string>
  <string name="ad">مرکز رویدادها</string>
  <string name="ae">قوانین فعالیت</string>
  <string name="af">موفق باشید، او نمی تواند برای شما پیامی بفرستد</string>
  <string name="ag">اضافه کنید</string>
  <string name="ah">موارد زیر را اضافه کنید</string>
  <string name="ai">لوبیا + %d</string>
  <string name="aj">شما توسط مدیر در لیست سیاه قرار گرفته اید</string>
  <string name="ak">با موفقیت به لیست سیاه اضافه شد</string>
  <string name="al">بپیوندید</string>
  <string name="am">آیا برای عضویت در اتاق، سکه های طلا %s پرداخت شود</string>
  <string name="an">به لیست سیاه اضافه کنید</string>
  <string name="ao">به لیست سیاه اضافه شود؟ او پس از عضویت نمی تواند وارد این اتاق شود</string>
  <string name="ap">آیا مطمئن هستید که %s را به لیست سیاه اضافه می کنید؟</string>
  <string name="aq">به لیست سیاه شخصی اضافه کنید</string>
  <string name="ar">آیا مطمئن هستید که به لیست سیاه اضافه می شوید؟ او نمی تواند پس از افزودن پیامی برای شما ارسال کند</string>
  <string name="as">آیا مطمئن هستید که به لیست سیاه اتاق اضافه می کنید؟ او نمی تواند پس از افزودن وارد شود</string>
  <string name="at">به لیست سیاه اتاق اضافه کنید</string>
  <string name="au">موفقیت، او نمی تواند وارد شود</string>
  <string name="av">سکه های %d را به آن اضافه کنید</string>
  <string name="ax">شما جایی برای مدیریت ندارید</string>
  <string name="ay">تیم پیشرفته</string>
  <string name="az">بعد از %d ثانیه روی آن کلیک کنید</string>
  <string name="b0">داده های آژانس</string>
  <string name="b1">آژانس</string>
  <string name="b2">دستگاه قطع شد، لطفاً دوباره امتحان کنید</string>
  <string name="b3">موافقم</string>
  <string name="b4">&amp;</string>
  <string name="b5">با ثبت نام، با ما موافقت می کنید</string>
  <string name="b6">من</string>
  <string name="b7">آلبوم</string>
  <string name="b8">！این مرد تنبل است و هنوز عکسی آپلود نکرده است</string>
  <string name="b9">همه</string>
  <string name="b_">همه دوستان</string>
  <string name="ba">همه در اتاق</string>
  <string name="bb">همه میکروفون ها</string>
  <string name="bc">همه</string>
  <string name="bd">کاربر تمام اتاق</string>
  <string name="be">همه</string>
  <string name="bf">شما شروع به پخش این نوع اتاق زنده کرده اید.</string>
  <string name="bg">شما در حال حاضر یک اتاق صوتی در حال پخش دارید. آیا مطمئنید که می‌خواهید اتاق صوتی را ببندید و اتاق ویدیو را راه‌اندازی کنید؟</string>
  <string name="bh">این کاربر تأیید صحت دوست را روشن کرده است و فقط دوستان می توانند پیام ارسال کنند.</string>
  <string name="bi">دریافت کرد</string>
  <string name="bj">قبلا دریافت شده است</string>
  <string name="bk">AM</string>
  <string name="bl">میزبانی که دوست دارید هنوز به صورت زنده پخش نشده است،\n ابتدا میزبان دیگری را ببینید</string>
  <string name="bm">حقوق میزبان</string>
  <string name="bn">میزبان اقامت مهمان را نمی پذیرد</string>
  <string name="bo">میزبان به زودی برمی گردد</string>
  <string name="bp">و به آن بدهید</string>
  <string name="bq">گذرواژه</string>
  <string name="br">گذرکلید</string>
  <string name="bt">آیا در مورد شارژ مجدد سوالی دارید؟</string>
  <string name="bu">با عرض پوزش، برنامه خطا دارد و بسته می شود.</string>
  <string name="bv">Dika</string>
  <string name="bw">برو آپدیت کن</string>
  <string name="bx">در صورت بروز رسانی آخرین نسخه، تشخیص داده می شود</string>
  <string name="by">برای موافقت با 《قرارداد Dika》 وارد شوید</string>
  <string name="c0">اعمال کردن</string>
  <string name="c1">%s در حال اعمال است</string>
  <string name="c2">تصویب شد</string>
  <string name="c3">لطفا مجوزهای لازم را برای اجرای برنامه بدهید.</string>
  <string name="c4">لطفاً به آلبوم برنامه اجازه دهید تا بتوان از آن به طور معمول استفاده کرد.</string>
  <string name="c5">منطقه چت بسته است و این ویژگی در دسترس نیست</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">فالو کنید</string>
  <string name="c8">دنبال کردن ناموفق بود</string>
  <string name="c9">موفقیت را دنبال کنید </string>
  <string name="c_">دنبالت کرد</string>
  <string name="ca">حراج را آغاز کنید</string>
  <string name="cb">قیمت شما نمی تواند کمتر از حداقل قیمت اولیه باشد</string>
  <string name="cc">بالاترین قیمت پیشنهادی فعلی</string>
  <string name="cd">شما قبلا پیشنهاد داده اید</string>
  <string name="ce">شما همچنین باید پیشنهاد بدهید</string>
  <string name="cf">بدون شرح حراج</string>
  <string name="cg">برای تجاوز از حداکثر قیمت پیشنهادی</string>
  <string name="ch">قیمت شما نمی تواند کمتر از حداکثر قیمت فعلی باشد</string>
  <string name="ci">دور فعلی تنظیمات حراج</string>
  <string name="cj">شروع به مناقصه کنید</string>
  <string name="ck">قیمت شروع:</string>
  <string name="cl">قیمت شروع فعلی</string>
  <string name="cm">درخواست میکروفون</string>
  <string name="cn">میزبان در حال حاضر درخواست‌های مربوط به حضور در میکروفون را نمی‌پذیرد.</string>
  <string name="co">به بحث بپیوندید و آزادانه با همه صحبت کنید.</string>
  <string name="cp">درخواست میکروفون غیرفعال است</string>
  <string name="cq">فعلاً درخواست میکروفونی ثبت نشده</string>
  <string name="cr">لیست درخواست‌ها</string>
  <string name="cs">پس از باز شدن درخواست میکروفون، حضار می‌توانند برای حضور در میکروفون درخواست دهند. مدیر میزبان/اتاق پس از تأیید درخواست، از کاربر دعوت می‌کند تا در میکروفون باشد.</string>
  <string name="ct">درخواست میکروفون</string>
  <string name="cu">درخواست در حال انجام است.</string>
  <string name="cv">آفلاین</string>
  <string name="cw">اتصال ناموفق بود، میکروفونی در دسترس نبود</string>
  <string name="cx">آیا می خواهید از اتاق فعلی خارج شوید و وارد صفحه زنده شوید؟</string>
  <string name="cy">بابت تاخیر عذرخواهی می‌کنیم. در حال حاضر در حال تطبیق شما با یک کاندیدای جدید هستیم.</string>
  <string name="cz">چالش راه‌اندازی</string>
  <string name="d0">لطفاً در صف منتظر بمانید.</string>
  <string name="d1">به موقعیت پیش فرض میکروفون برگردید</string>
  <string name="d2">حریف پیدا نشد، لطفاً بعداً دوباره امتحان کنید</string>
  <string name="d3">PK</string>
  <string name="d4">برای لغو مسابقه کلیک کنید</string>
  <string name="d5">خارجی</string>
  <string name="d6">شما را به مسابقه PK دعوت می کند!</string>
  <string name="d7">گورو</string>
  <string name="d8">رتبه بندی اتاق</string>
  <string name="d9">در حال حاضر هیچ دوستی برای دعوت کردن وجود ندارد</string>
  <string name="d_">اتاق دوست قابل دعوت: %d</string>
  <string name="da">فقط اتاق‌های دوستان را که در حال حاضر برای PK (رقابت) در دسترس هستند، نمایش بده</string>
  <string name="db">لطفاً تا زمانی که pk در حال انجام است، آن را ترک نکنید</string>
  <string name="dc">موافقم</string>
  <string name="dd">دعوت‌نامه به پایان رسید</string>
  <string name="de">دوستان را دعوت کنید</string>
  <string name="df">گیرنده هنوز نپذیرفته است</string>
  <string name="dg">رد کردن</string>
  <string name="dh">مهلت دعوت‌نامه به پایان رسید</string>
  <string name="di">تطبیق خودکار</string>
  <string name="dj">در حال جستجو برای یافتن یک اتاق مناسب جهت رقابت</string>
  <string name="dk">آماده شوید و اتاق خود را تشویق کنید!</string>
  <string name="dl">حریفان آماده‌اند.</string>
  <string name="dm">مطابقت با موفقیت</string>
  <string name="dn">...تطبیق</string>
  <string name="do">%1$s یک PK (رقابت) را آغاز کرده است.\nبیایید به این رقابت بپیوندیم!</string>
  <string name="dp">در پاداش‌های PK شرکت نمی‌کند</string>
  <string name="dq">امتیاز</string>
  <string name="dr">بازی‌ها</string>
  <string name="ds">نرخ برد</string>
  <string name="dt">تطابق ناموفق</string>
  <string name="du">امتیاز +</string>
  <string name="dv">پس از شروع، رقابت بر اساس ارزش هدیه دریافت شده است</string>
  <string name="dw">%1$s امتیاز</string>
  <string name="dx">مشارک کننده اول</string>
  <string name="dy">امتیازات این مسابقه</string>
  <string name="dz">سکه</string>
  <string name="e0">امتیاز</string>
  <string name="e1">پاداش</string>
  <string name="e2">قوانین بازی</string>
  <string name="e3">حکیم</string>
  <string name="e4">%1$s</string>
  <string name="e5">PK را بعد از %1$s ثانیه شروع کنید</string>
  <string name="e6">PK در حال انجام است</string>
  <string name="e7">قرعه کشی کنید</string>
  <string name="e8">از دست دادن</string>
  <string name="e9">پیروزی</string>
  <string name="e_">چالش اتاق</string>
  <string name="ea">برای اتاق خود بجنگید</string>
  <string name="eb">اتاق دیگری را به چالش دعوت کنید و به اتاق خودتان روحیه بدهید</string>
  <string name="ec">منتظر بمانید تا طرف مقابل دعوت نامه PK را بپ
```

## res/values-h320dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="sj">8dp</dimen>
</resources>

```

## res/values-h360dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="tv">4dp</dimen>
  <dimen name="tx">18dp</dimen>
  <dimen name="ty">40dp</dimen>
  <dimen name="tz">2dp</dimen>
  <dimen name="u1">2dp</dimen>
  <dimen name="u2">40dp</dimen>
  <dimen name="u3">20dp</dimen>
  <dimen name="ud">128dp</dimen>
  <dimen name="uf">4dp</dimen>
</resources>

```

## res/values-h480dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="tv">0dp</dimen>
  <dimen name="tx">22dp</dimen>
  <dimen name="ty">48dp</dimen>
  <dimen name="u2">48dp</dimen>
  <dimen name="ud">168dp</dimen>
  <dimen name="uf">0dp</dimen>
</resources>

```

## res/values-h550dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="sj">24dp</dimen>
</resources>

```

## res/values-h720dp/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="q">54dp</dimen>
</resources>

```

## res/values-in/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-in: 2754 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Selamat, Anda telah menjadi penjelajah host  n</string>
  <string name="b">Tunjukkan jalan ke rumah</string>
  <string name="c">Kembali ke atas</string>
  <string name="d">Opsi lainnya</string>
  <string name="e">Selesai</string>
  <string name="f">Lihat semua</string>
  <string name="g">Pilih aplikasi</string>
  <string name="h">NONAKTIF</string>
  <string name="i">AKTIF</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">delete</string>
  <string name="m">enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">spasi</string>
  <string name="r">Sym+</string>
  <string name="s">Menu+</string>
  <string name="t">Telusuri...</string>
  <string name="u">Hapus kueri</string>
  <string name="v">Telusuri kueri</string>
  <string name="w">Telusuri</string>
  <string name="x">Kirim kueri</string>
  <string name="y">Penelusuran suara</string>
  <string name="z">Bagikan dengan</string>
  <string name="a0">Bagikan dengan %s</string>
  <string name="a1">Ciutkan</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Obrolan video langsung Dika, suara yang sangat halus</string>
  <string name="a4">Dika</string>
  <string name="a5">Versi %s</string>
  <string name="a6">Atas</string>
  <string name="a7">berhasil diblokir</string>
  <string name="a8">Kunjungi beranda</string>
  <string name="a9">Panjang akun lebih dari 12 digit</string>
  <string name="aa">nomor akun:</string>
  <string name="ab">Akun</string>
  <string name="ac">Divisi Akumulatif</string>
  <string name="ad">Pusat Acara</string>
  <string name="ae">Aturan aktivitas</string>
  <string name="af">Berhasil, dia tidak dapat mengirimi Anda pesan</string>
  <string name="ag">Tambah</string>
  <string name="ah">Tambahkan yang berikut</string>
  <string name="ai">Kacang+%d</string>
  <string name="aj">Anda telah masuk daftar hitam oleh administrator</string>
  <string name="ak">Berhasil menambahkan ke daftar hitam</string>
  <string name="al">Gabung</string>
  <string name="am">Apakah akan membayar koin emas %s untuk menjadi anggota kamar</string>
  <string name="an">Tambahkan ke daftar hitam</string>
  <string name="ao">Tambahkan ke daftar hitam? Dia tidak akan bisa memasuki kamar ini setelah bergabung</string>
  <string name="ap">Anda yakin akan menambahkan %s ke daftar hitam?</string>
  <string name="aq">Tambahkan ke daftar hitam pribadi</string>
  <string name="ar">Anda yakin akan menambahkan ke daftar hitam? Dia tidak dapat mengirimi Anda pesan setelah menambahkan</string>
  <string name="as">Anda yakin menambahkan ke daftar hitam ruang? Dia tidak bisa masuk setelah menambahkan</string>
  <string name="at">Tambahkan ke daftar hitam ruangan</string>
  <string name="au">Sukses, dia tidak akan bisa masuk</string>
  <string name="av">tambahkan %d koin ke</string>
  <string name="ax">Anda tidak memiliki ruang untuk dikelola</string>
  <string name="ay">Tim tingkat lanjut</string>
  <string name="az">Setelah %d detik untuk mengekliknya</string>
  <string name="b0">Data agensi</string>
  <string name="b1">Agensi</string>
  <string name="b2">Perangkat terputus, silakan coba lagi</string>
  <string name="b3">Setuju</string>
  <string name="b4">&amp;</string>
  <string name="b5">Dengan mendaftar, Anda menyetujui</string>
  <string name="b6">Saya </string>
  <string name="b7">Album</string>
  <string name="b8">Orang ini malas dan belum mengunggah foto!</string>
  <string name="b9">Semua</string>
  <string name="b_">Semua teman</string>
  <string name="ba">Semua di dalam kamar</string>
  <string name="bb">semua mikrofon</string>
  <string name="bc">semua</string>
  <string name="bd">semua pengguna kamar</string>
  <string name="be">Semua</string>
  <string name="bf">Anda telah mulai menyiarkan ruang livestreaming jenis ini.</string>
  <string name="bg">Saat ini Anda memiliki ruang audio yang sedang disiarkan. Yakin ingin menutup ruang audio dan memulai ruang video?</string>
  <string name="bh">Pengguna ini telah mengaktifkan verifikasi teman dan hanya teman yang dapat mengirim pesan.</string>
  <string name="bi">Diterima</string>
  <string name="bj">Sudah diterima</string>
  <string name="bk">AM</string>
  <string name="bl">Host yang Anda suka belum disiarkan live, \n lihat host lain dulu</string>
  <string name="bm">Gaji penyiar</string>
  <string name="bn">Host tidak menerima tamu yang tinggal</string>
  <string name="bo">Host akan segera kembali</string>
  <string name="bp">dan berikan kepada</string>
  <string name="bq">Sandi</string>
  <string name="br">Kunci sandi</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">Maaf,programnye error dan akan ditutup.</string>
  <string name="bv">Dika</string>
  <string name="bw">Pergi untuk memperbarui</string>
  <string name="bx">terdeteks jika versi istest adalah update</string>
  <string name="by">Masuk untuk menyetujui 《Dika Agreement》</string>
  <string name="c0">Menerapkan</string>
  <string name="c1">%s sedang menerapkan</string>
  <string name="c2">Disetujui</string>
  <string name="c3">Tolong beri izin yang diperlukan untuk membuat program bekerja.</string>
  <string name="c4">Tolong beri izin album aplikasi agar dapat digunakan secara normal.</string>
  <string name="c5">Area obrolan ditutup dan fitur tidak tersedia</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s&lt;/font&gt;</string>
  <string name="c7">Mengikuti</string>
  <string name="c8">Mengikuti gagal</string>
  <string name="c9">Ikuti kesuksesan</string>
  <string name="c_">Mengikuti Anda</string>
  <string name="ca">Mulailah lelang</string>
  <string name="cb">Harga Anda tidak boleh kurang dari harga awal minimum</string>
  <string name="cc">Harga penawaran tertinggi saat ini</string>
  <string name="cd">Anda sudah menawar</string>
  <string name="ce">Anda juga perlu menawar</string>
  <string name="cf">Tidak ada deskripsi lelang</string>
  <string name="cg">Untuk melebihi harga tawaran maksimum</string>
  <string name="ch">Harga Anda tidak boleh kurang dari harga maksimum saat ini</string>
  <string name="ci">Putaran pengaturan lelang saat ini</string>
  <string name="cj">Mulailah mengulur</string>
  <string name="ck">Harga satrting:</string>
  <string name="cl">Harga awal saat ini</string>
  <string name="cm">Minta Mik</string>
  <string name="cn">Pembawa acara tidak menerima permohonan untuk menjadi pembicara untuk sementara waktu</string>
  <string name="co">Bergabunglah dalam diskusi dan berbicaralah dengan bebas dengan semua orang</string>
  <string name="cp">Permintaan mik dinonaktifkan.</string>
  <string name="cq">Belum ada permintaan mik.</string>
  <string name="cr">Daftar Permohonan</string>
  <string name="cs">Setelah pendaftaran untuk menjadi pembicara dibuka, audiens dapat mengajukan permohonan untuk menjadi pembicara, dan pembawa acara/manajer ruangan akan mengundang pengguna untuk berkomunikasi melalui mikrofon setelah permohonan disetujui.</string>
  <string name="ct">Ajukan permohonan untuk menjadi pembicara</string>
  <string name="cu">Pendaftaran sedang berlangsung</string>
  <string name="cv">Offline</string>
  <string name="cw">Gagal terhubung, tidak ada slot yang tersedia</string>
  <string name="cx">Apakah Anda ingin keluar dari ruang saat ini dan masuk ke halaman langsung?</string>
  <string name="cy">Anda terlambat, Anda akan dicocokkan dengan orang baru</string>
  <string name="cz">memulai tantangan</string>
  <string name="d0">Menunggu dalam antrean, harap tunggu</string>
  <string name="d1">Kembali ke posisi mikrofon default</string>
  <string name="d2">Gagal menemukan lawan,silakan coba lagi nanti</string>
  <string name="d3">PK</string>
  <string name="d4">Klik untuk membatalkan pertandingan</string>
  <string name="d5">luar</string>
  <string name="d6">Memundang Anda untuk pertandingan PK!</string>
  <string name="d7">guru</string>
  <string name="d8">Rangkaian kamar</string>
  <string name="d9">Tidak ada teman yang bisa diundang untuk saat ini</string>
  <string name="d_">Ruang Teman yang Bisa Diundang: %d</string>
  <string name="da">Hanya tampilkan ruang teman yang tersedia untuk PK saat ini</string>
  <string name="db">Harap jangan pergi saat pk sedang berlangsung</string>
  <string name="dc">Setuju</string>
  <string name="dd">Undangan berakhir</string>
  <string name="de">mengundang teman</string>
  <string name="df">Penerima belum menerima undangan</string>
  <string name="dg">Ditolak</string>
  <string name="dh">Undangan kedaluwarsa</string>
  <string name="di">Percocokan otomatis</string>
  <string name="dj">Sedang mencari ruangan yang cocok</string>
  <string name="dk">Bersiaplah dan berikan dukungan untuk ruanganmu!</string>
  <string name="dl">Lawan sudah siap.</string>
  <string name="dm">Mencocok dengan sukses</string>
  <string name="dn">Mencocok...</string>
  <string name="do">%1$s telah memulai PK.\nAyo bergabung dengan PK-nya!</string>
  <string name="dp">Tidak berpartisipasi dalam hadiah PK</string>
  <string name="dq">Skor</string>
  <string name="dr">Pertandingan</string>
  <string name="ds">Win Rate</string>
  <string name="dt">Pencocokan Gagal</string>
  <string name="du">titik+</string>
  <string name="dv">Setelah awal, kompetisi berdasarkan nilai hadiah yang diterima</string>
  <string name="dw">%1$s titik</string>
  <string name="dx">Kontributor Teratas 1</string>
  <string name="dy">Skor pertandingan ini</string>
  <string name="dz">Koin</string>
  <string name="e0">Poin</string>
  <string name="e1">Hadiah</string>
  <string name="e2">Aturan Permainan</string>
  <string name="e3">Sage</string>
  <string name="e4">%s</string>
  <string name="e5">Mulai PK setelah %1$s s</string>
  <string name="e6">PK dalam proses</string>
  <string name="e7">Mengga
```

## res/values/strings.xml (preview)
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values: 2963 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Congratulations on becoming an explor host\n</string>
  <string name="b">Navigate home</string>
  <string name="c">Navigate up</string>
  <string name="d">More options</string>
  <string name="e">Done</string>
  <string name="f">See all</string>
  <string name="g">Choose an app</string>
  <string name="h">OFF</string>
  <string name="i">ON</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">delete</string>
  <string name="m">enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">space</string>
  <string name="r">Sym+</string>
  <string name="s">Menu+</string>
  <string name="t">Search…</string>
  <string name="u">Clear query</string>
  <string name="v">Search query</string>
  <string name="w">Search</string>
  <string name="x">Submit query</string>
  <string name="y">Voice search</string>
  <string name="z">Share with</string>
  <string name="a0">Share with %s</string>
  <string name="a1">Collapse</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika voice chat，very delicate voice</string>
  <string name="a4">Dika</string>
  <string name="a5">Version %s</string>
  <string name="a6">Above</string>
  <string name="a7">Successfully banned</string>
  <string name="a8">Visit homepage</string>
  <string name="a9">Account length is greater than 12 digits</string>
  <string name="a_">pvcjahfcfnblycsf</string>
  <string name="aa">account number:</string>
  <string name="ab">Account</string>
  <string name="ac">Accumulative Division</string>
  <string name="ad">Activity Center</string>
  <string name="ae">Activity Rules</string>
  <string name="af">Success, he can't send you a message</string>
  <string name="ag">Add</string>
  <string name="ah">Add following</string>
  <string name="ai">Beans+%d</string>
  <string name="aj">You have been blacklisted by the administrator</string>
  <string name="ak">Add to blacklist successfully</string>
  <string name="al">Join</string>
  <string name="am">Whether to pay %s gold coins to become a room member</string>
  <string name="an">Add to blacklist list</string>
  <string name="ao">Add to blacklist? He will not be able to enter this room after joining</string>
  <string name="ap">Are you sure to add %s into blacklist?</string>
  <string name="aq">Add to personal blacklist</string>
  <string name="ar">Are you sure to add to the blacklist? He can't send you a message after adding</string>
  <string name="as">Are you sure add to room blacklist?He can not enter after adding</string>
  <string name="at">Add to the room blacklist</string>
  <string name="au">Success, he will not be able to enter</string>
  <string name="av">add %d coins into</string>
  <string name="aw">zmoskiqaucvxlawh</string>
  <string name="ax">You have no room to manage</string>
  <string name="ay">Advanced team</string>
  <string name="az">After %d seconds to click on it</string>
  <string name="b0">Agency data</string>
  <string name="b1">Agency</string>
  <string name="b2">Device disconnected, please try again</string>
  <string name="b3">Agree</string>
  <string name="b4">&amp;</string>
  <string name="b5">By signing up, you agree to our</string>
  <string name="b6">Me </string>
  <string name="b7">Album</string>
  <string name="b8">This guy is lazy and hasn't uploaded photos yet!</string>
  <string name="b9">ALL</string>
  <string name="b_">All friends</string>
  <string name="ba">All In The Room</string>
  <string name="bb">All mic</string>
  <string name="bc">All</string>
  <string name="bd">All Room User</string>
  <string name="be">All</string>
  <string name="bf">You have started broadcasting this type of live room.</string>
  <string name="bg">You currently have a audio room is broadcasting. Are you sure you want to close the audio room and start the video room?</string>
  <string name="bh">This user has turned on friend verification and only friends can send message.</string>
  <string name="bi">Received</string>
  <string name="bj">Already received</string>
  <string name="bk">AM</string>
  <string name="bl">The host you like hasn’t been broadcast live yet,\n go see other host first</string>
  <string name="bm">Host salary</string>
  <string name="bn">Host does not accept guest living</string>
  <string name="bo">Host will come back soon</string>
  <string name="bp">and give it to</string>
  <string name="bq">Password</string>
  <string name="br">Passkey</string>
  <string name="bs">androidx.startup</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">Sorry, the program is error and will close.</string>
  <string name="bv">Dika</string>
  <string name="bw">Go Update</string>
  <string name="bx">Detected if the latest version is updated</string>
  <string name="by">Sign in to agree 《Dika Agreement》</string>
  <string name="bz">com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior</string>
  <string name="c0">Applying</string>
  <string name="c1">%s is applying</string>
  <string name="c2">Approved</string>
  <string name="c3">Please give the necessary permissions to make the program work.</string>
  <string name="c4">Please give the app album permission so that it can be used normally.</string>
  <string name="c5">The chat area is closed and the feature is not available</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">Follow</string>
  <string name="c8">Following failed</string>
  <string name="c9">Follow success</string>
  <string name="c_">Followed you</string>
  <string name="ca">Initiate an auction</string>
  <string name="cb">Your price cannot be less than the minimum starting price</string>
  <string name="cc">Current highest bid price</string>
  <string name="cd">You have already bid</string>
  <string name="ce">You also need to bid</string>
  <string name="cf">No auction description</string>
  <string name="cg">To exceed the maximum bid price</string>
  <string name="ch">Your price cannot be less than the current maximum price</string>
  <string name="ci">Current round of auction settings</string>
  <string name="cj">Start bidding</string>
  <string name="ck">Starting price:</string>
  <string name="cl">Current starting price</string>
  <string name="cm">Request Mic</string>
  <string name="cn">The host is not accepting applications to be on the microphone for the time being</string>
  <string name="co">Join the discussion and speak freely with everyone</string>
  <string name="cp">Mic requests are disabled.</string>
  <string name="cq">No mic requests yet.</string>
  <string name="cr">Application List</string>
  <string name="cs">After the application for being on the microphone is opened, the audience can apply to be on the microphone, and the host/room manager will invite the user to communicate on the microphone after the application is approved.</string>
  <string name="ct">Apply to be on the microphone</string>
  <string name="cu">Application in progress</string>
  <string name="cv">Offline</string>
  <string name="cw">Failed to connect, no available slots</string>
  <string name="cx">Do you want to exit the current room and enter the live page?</string>
  <string name="cy">Sorry for being late. We are currently matching you with a new candidate.</string>
  <string name="cz">launched a challenge</string>
  <string name="d0">Please wait in line.</string>
  <string name="d1">Return to Default Mic Position</string>
  <string name="d2">Failed to find opponent,please try again later</string>
  <string name="d3">PK</string>
  <string name="d4">Click to cancel match</string>
  <string name="d5">exter</string>
  <string name="d6">Invites you to a PK match!</string>
  <string name="d7">guru</string>
  <string name="d8">Room ranking</string>
  <string name="d9">No invitable friends for the moment</string>
  <string name="d_">Invitable Friend Room：%d</string>
  <string name="da">Only show friend rooms available for PK now</string>
  <string name="db">Please don't leave while pk is in progress</string>
  <string name="dc">Agree</string>
  <string name="dd">Invitation ended</string>
  <string name="de">Invite friends</string>
  <string name="df">The recipient has not accepted yet</string>
  <string name="dg">Reject</string>
  <string name="dh">Invitation timed out</string>
  <string name="di">Random match</string>
  <string name="dj">Searching for a matching room</string>
  <string name="dk">Get ready and cheer for your room!</string>
  <string name="dl">The opponents are ready</string>
  <string name="dm">Match successfully</string>
  <string name="dn">Matching...</string>
  <string name="do">%1$s has initiated a PK.\nLet's join the PK!</string>
  <string name="dp">Does not participate in PK rewards</string>
  <string name="dq">Scores</string>
  <string name="dr">Matches</string>
  <string name="ds">Win Rate</string>
  <string name="dt">Match Failed</string>
  <string name="du">points+</string>
  <string name="dv">After the start, the competition is based on the value of the gift received</string>
  <string name="dw">%1$s points</string>
  <string name="dx">Top 1 Contributor</string>
  <string name="dy">Current Match Score</string>
  <string name="dz">Coins</string>
  <string name="e0">Points</string>
  <string name="e1">Reward</string>
  <string name="e2">Game Rules</string>
  <string name="e3">sage</string>
  <string name="e4">%s</string>
  <string name="e5">Start PK after %1$s s</string>
  <string name="e6">PK in progress</string>
  <string name="e7">Draw</string>
  <string name="e8">Lose</string>
  <string name="e9">Victory</string>
  <string name="e_">ROOM CHALLENGE</string>
  <string name="ea">Fight for the Room</string>
  <string name="eb">Invite another room and cheer for your own room</string>
  <string name="ec">Wait for the other party to accept the PK invitation</string>
  <string name="ed">Please wait in line.</string>
  <string name="ee">Waiting time: %1$s s</string>
  <string name="ef">This week's pk number</string>
  <string name="eg">One more round</string>
  <string name="eh">This week's win rate</string>
  <string name="ei">Automatically Connect</string>
  <string name="ej">Avatar</string>
  <string name="ek">Error, please try again</string>
  <string name="ep">0:00</string>
  <string name="es">Back to home</string>
  <string name="et">Balloon</string>
  <string name="eu">Ban ID:</string>
  <string name="ev">Ban details:</string>
  <string name="ew">Unban Time:</string>
  <string name="ex">Permanent Ban</string>
  <string name="ey">Ban reason:</string>
  <string name="ez">Ban time:</string>
  <string name="f0">1 day</string>
  <string name="f1">forever</string>
  <string name="f2">1 Month</string>
  <string name="f3">1 week</string>
  <string name="f4">Ban type:</string>
  <string name="f5">Black-screen/No show</string>
  <string name="f6">Inviter</string>
  <string name="f7">Other reason</string>
  <string name="f8">Personal abuse</string>
  <string name="f9">Politically sensitive issue</string>
  <string name="f_">Sexual harassment</string>
  <string name="fa">Ban account</string>
  <string name="fb">Are you sure you want to ban this user's account?</string>
  <string name="fc">Ban anchor</string>
  <string name="fd">Are you sure you want to ban this broadcaster from streaming?</string>
  <string name="fe">Ban public speech</string>
  <string name="ff">Your public screen speaking rights have been banned. For details, please contact the official.</string>
  <string name="fg">Are you sure you want to ban this user from commenting in public?</string>
  <string name="fh">You have been banned from the public screen</string>
  <string name="fi">Unban time:</string>
  <string name="fj">Ban up mic</string>
  <string name="fk">Your microphone access has been banned. For details, please contact the official.</string>
  <string name="fl">The user you invited has been banned from using the microphone. Please try again later.</string>
  <string name="fm">Are you sure you want to ban this user from speaking?</string>
  <string name="fn">You have been banned from speaking on the microphone</string>
  <string name="fo">Abuse</string>
  <string name="fp">Defraud</string>
  <string name="fq">Delay salary</string>
  <string name="fr">Harass</string>
  <string name="fs">Illegal recharge</string>
  <string name="ft">Multiple account</string>
  <string name="fv">Porn</string>
  <string name="fw">Refund</string>
  <string name="fx">Take user away</string>
  <string name="fy">Troublemaker</string>
  <string name="fz">%1s and %2s have entered as a pair</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="g1">The current barrage text length %1d has exceeded the maximum 40 limit</string>
  <string name="g2">Barrage does not support @ message</string>
  <string name="g3">Basic information</string>
  <string name="g4">Hit</string>
  <string name="g5">Big eyes</string>
  <string name="g8">Thin face</string>
  <string name="g9">Filter</string>
  <string name="ga">Buffing</string>
  <string name="gh">Sticker</string>
  <string name="gk">Whitering</string>
  <string name="gn">Become SVIP</string>
  <string name="go">Become VIP</string>
  <string name="gr">benefactor:</string>
  <string name="gs">bg_dress_up_mall_top</string>
  <string name="gt">bg_dress_up_my_top</string>
  <string name="gu">bg_gift_effect_1</string>
  <string name="gv">bg_gift_effect_2</string>
  <string name="gw">bg_gift_effect_3</string>
  <string name="gx">bg_gift_effect_4</string>
  <string name="gy">bg_letter_1_1</string>
  <string name="gz">bg_letter_1_2</string>
  <string name="h0">bg_letter_1_3</string>
  <string name="h1">bg_letter_1_4</string>
  <string name="h2">bg_lucky_draw_game</string>
  <string name="h3">bg_lucky_draw_reward_dec</string>
  <string name="h4">bg_myrelationship_bro</string>
  <string name="h5">bg_myrelationship_bro_b</string>
  <string name="h6">bg_myrelationship_bro_bs</string>
  <string name="h7">bg_myrelationship_bro_s</string>
  <string name="h8">bg_myrelationship_cp</string>
  <string name="h9">bg_myrelationship_cp_b</string>
  <string name="h_">bg_myrelationship_cp_bs</string>
  <string name="ha">bg_myrelationship_cp_s</string>
  <string name="hb">bg_myrelationship_fam</string>
  <string name="hc">bg_myrelationship_fam_b</string>
  <string name="hd">bg_myrelationship_fam_bs</string>
  <string name="he">bg_myrelationship_fam_s</string>
  <string name="hf">bg_myrelationship_fri</string>
  <string name="hg">bg_myrelationship_fri_b</string>
  <string name="hh">bg_myrelationship_fri_bs</string>
  <string name="hi">bg_myrelationship_fri_s</string>
  <string name="hj">bg_myrelationship_sis</string>
  <string name="hk">bg_myrelationship_sis_b</string>
  <string name="hl">bg_myrelationship_sis_bs</string>
  <string name="hm">bg_myrelationship_sis_s</string>
  <string name="hn">bg_room_game_func</string>
  <string name="ho">bg_user_info_dress_up_vip1</string>
  <string name="hp">bg_user_info_dress_up_vip2</string>
  <string name="hq">bg_user_info_dress_up_vip3</string>
  <string name="hr">bg_user_info_dress_up_vip4</string>
  <string name="hs">bg_user_info_dress_up_vip5</string>
  <string name="ht">bg_user_info_dress_up_vip6</string>
  <string name="hu">bg_user_info_dress_up_vip7</string>
  <string name="hv">bg_user_info_dress_up_vip8</string>
  <string name="hw">bg_user_info_vip1</string>
  <string name="hx">bg_user_info_vip2</string>
  <string name="hy">bg_user_info_vip3</string>
  <string name="hz">bg_user_info_vip4</string>
  <string name="i0">bg_user_info_vip5</string>
  <string name="i1">bg_user_info_vip6</string>
  <string name="i2">bg_user_info_vip7</string>
  <string name="i3">bg_user_info_vip8</string>
  <string name="i4">Recharge record</string>
  <string name="i5">Recharge record</string>
  <string name="i6">Payment Details</string>
  <string name="i7">Mall payout</string>
  <string name="i8">expenditure: %s</string>
  <string name="i9">Spending Gift</string>
  <string name="i_">Game record</string>
  <string name="ia">Expense gift record</string>
  <string name="ib">Income gift record</string>
  <string name="ic">Incoming Gift</string>
  <string name="id">Invitation record</string>
  <string name="ie">You don't have any bill recorded</string>
  <string name="if">Invitation record</string>
  <string name="ig">Bill</string>
  <string name="ih">Withdrawal record</string>
  <string name="ii">Please switch to the corresponding account to complete the order.</string>
  <string name="ij">Confirm</string>
  <string name="ik">Bound</string>
  <string name="bind_facebook_msg">Dika wants to log in using Facebook.com</string>
  <string name="il">Dika wants to log in using Google.com</string>
  <string name="im">Binding mobile number</string>
  <string name="in">Binding phone failed!</string>
  <string name="io">After you bind your phone number, you can log in with your phone number.</string>
  <string name="ip">Please bind your phone number first.</string>
  <string name="iq">Binding result</string>
  <string name="ir">Binding success</string>
  <string name="is">This will allow APP and websites to share your information</string>
  <string name="it">Birthday</string>
  <string name="iu">Birthdate cannot be empty!</string>
  <string name="iv">The other party may be busy</string>
  <string name="iw">Cancellation successful</string>
  <string name="ix">The other party has cancelled</string>
  <string name="iy">Timeout, cancelled</string>
  <string name="iz">The other party's network is poor</string>
  <string name="j0">Poor network connection, please switch networks</string>
  <string name="j1">The initiator has not entered the room</string>
  <string name="j2">The recipient has not entered the room.</string>
  <string name="j3">You have blocked this user</string>
  <string name="j4">You have been blocked by this user</string>
  <string name="j5">Get 2 free matches</string>
  <string name="j6">Free</string>
  <string name="j7">%s coins/min</string>
  <string name="j8">Your trial sessions or fees will only be deducted after a successful match.</string>
  <string name="j9">Experience it now</string>
  <string name="j_">Random matching</string>
  <string name="ja">Private chat permission</string>
  <string name="jb">No threshold</string>
  <string name="jc">Please complete the video verification before viewing this benefit.</string>
  <string name="jd">Exclusive rights</string>
  <string name="je">Enable [Match] and receive more video calls!</string>
  <string name="jf">Start your random romance with one click</string>
  <string name="jg">We'll give you 2 free matches.</string>
  <string name="jh">Earn points per second</string>
  <string name="ji">Exclusive benefits</string>
  <string name="jj">Random match</string>
  <string name="jk">Video %s</string>
  <string name="jl">No connection</string>
  <string name="jm">Refuse</string>
  <string name="jn">They viewed your homepage~</string>
  <string name="jo">Quick Match</string>
  <string name="jp">stop</string>
  <string name="jq">Match</string>
  <string name="jr">Random matching has been in progress for more than 2 minutes. Do you want to rematch?</string>
  <string name="js">Matching timeout</string>
  <string name="jt">Random match enabled</string>
  <string name="ju">Accept</string>
  <string name="jv">Earn</string>
  <string name="jw">Invite you to a video call</string>
  <string name="jx">Sorry, your credit is running low, %1$ss Later, it will be hung up</string>
  <string name="jy">Welcome to 1v1 video chat</string>
  <string name="jz">Connected successfully, billing has started. Have a pleasant chat!</string>
  <string name="k0">Attention: If the screen is cut out for more than one minute, it will automatically hang up, which will affect the profit</string>
  <string name="k1">Your free trial period has ended; billing has begun.</string>
  <string name="k3">Blacklist</string>
  <string name="k5">No blacklist is set yet</string>
  <string name="k6">Remove the blacklist?</string>
  <string name="k7">Successful operation</string>
  <string name="k9">Success!</string>
  <string name="k_">Will it</string>
  <string name="kc"> Special effects for small gifts in this room have been blocked</string>
  <string name="kd">Divide into details</string>
  <string name="ke">You haven't got a recharge score yet.</string>
  <string name="kf">My share reward</string>
  <string name="kg">com.google.android.material.bottomsheet.BottomSheetBehavior</string>
  <string name="kh">Expand halfway</string>
  <string name="kk">Broadcast content cannot be empty！</string>
  <string name="kl">Please take a mic first</string>
  <string name="km">The broadcast transmission interval is 60 seconds, please wait a moment.</string>
  <string name="kn">Successfully sent</string>
  <string name="ko">No more data</string>
  <string name="kp">load more failed</string>
  <string name="kq">Loading…</string>
  <string name="kr">Purchase</string>
  <string name="ks">Buy</string>
  <string name="kt">Confirm to spend %s coins to buy %s (%s days)?</string>
  <string name="ku">Purchase the room lock?</string>
  <string name="kv">Purchase success</string>
  <string name="kw">Answer</string>
  <string name="kx">Video</string>
  <string name="ky">Decline</string>
  <string name="kz">Hang Up</string>
  <string name="l0">Incoming call</string>
  <string name="l1">Ongoing call</string>
  <string name="l2">Screening an incoming call</string>
  <string name="l3">Busy</string>
  <string name="l4">Offline</string>
  <string name="l5">Online</string>
  <string name="l6">Switch camera</string>
  <string name="l7">Sorry, failed to initialize the camera</string>
  <string name="l8">Guest live</string>
  <string name="l9">Unopened Apply</string>
  <string name="l_">not switchable locked mic</string>
  <string name="la">Cancel</string>
  <string name="lb">Cancel</string>
  <string name="lc">unfollow failed</string>
  <string name="ld">Unfollow success</string>
  <string name="le">Unfollowing will no longer be a friend relationship，Confirm to unfollow？</string>
  <string name="lf">Cancel Backlist</string>
  <string name="lg">Cancel Blacklist</string>
  <string name="lh">Are you sure want to cancel the registeration?</string>
  <string name="li">Unset administrator successfully</string>
  <string name="lj">Cancel sort mic</string>
  <string name="lk">Unset administrator</string>
  <string name="ll">Currently unable to record in the room, whether to close the room？</string>
  <string name="lm">Video file size is: %1$dKB,</string>
  <string name="ln">Video file size is: %1$.2fMB,</string>
  <string name="lo">Ride</string>
  <string name="lp">Level %s</string>
  <string name="lq">Change mobile number</string>
  <string name="lr">Unloading the phone failed!</string>
  <string name="ls">charge cover</string>
  <string name="lt">Change the phone number</string>
  <string name="lu">Sure to change to %d seats? You can not change back again in this live broadcast if you changed it.</string>
  <string name="lv">Successfully changed the phone</string>
  <string name="lw">Click to change or delete photo. Drag photo to change order.</string>
  <string name="lx">Characters entered %1$d of %2$d</string>
  <string name="ly">Character limit exceeded %1$d of %2$d</string>
  <string name="lz">%1$d/%2$d</string>
  <string name="m0">Recharge</string>
  <string name="m1">Top up&gt;&gt;</string>
  <string name="m2">Redemption Code Recharge</string>
  <string name="m3">check detail&gt;&gt;</string>
  <string name="m4">Initiating recharge failed</string>
  <string name="m5">%.1f</string>
  <string name="m6">Payment</string>
  <string name="m7">Tips: You can only receive rewards for one level!</string>
  <string name="m8">tier%s</string>
  <string name="m9">Receive a value %s gift package!</string>
  <string name="m_">Congratulations! You have successfully received the first charging gift package of this month. Don't forget to continue participating in the following month~</string>
  <string name="ma">Recharge %1$s to receive a luxurious gift package worth %2$s</string>
  <string name="mb">Congratulations! You have completed your first recharge as a user. This recharge is your first recharge of the month, and Dika will give you the following additional rewards!</string>
  <string name="mc">Monthly First Recharge</string>
  <string name="md">Confirm recharge</string>
  <string name="me">If you encounter any problems during recharge, you can contact the official customer service by clicking here.</string>
  <string name="mf">Please select the amount of recharge</string>
  <string name="mg">Account number: %s</string>
  <string name="mh">First top up bonus 20Gold coin</string>
  <string n
```

## res/menu/a.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/c8"
      android:icon="@res/0x7f080198"
      android:title="@string/b5a"
      app:actionViewClass="androidx.appcompat.widget.SearchView"
      app:showAsAction="cp" />
</menu>
```

## res/menu/b.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/ahu"
      android:icon="@res/0x7f0802d5"
      android:title="@string/bck"
      app:showAsAction="a57" />
  <item
      android:id="@id/ahw"
      android:icon="@drawable/t8"
      android:enabled="false"
      android:title=""
      app:showAsAction="a57" />
</menu>
```

## res/layout/a.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/iu"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/by"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:singleLine="true" />
  <TextView
      android:id="@id/bx"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:visibility="gone"
      android:layout_marginTop="@dimen/m"
      android:singleLine="true" />
</LinearLayout>
```

## res/layout/a0.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/av2"
    style="@style/vq"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="start"
    android:scrollbars="0x200"
    android:fadingEdge="0x0"
    android:clipToPadding="false"
    android:cacheColorHint="@null"
    android:divider="?attr/xy"
    android:overScrollMode="ifContentScrolls"
    android:textAlignment="viewStart"
    app:paddingBottomNoButtons="@dimen/a6"
    app:paddingTopNoTitle="@dimen/a7"
    class="androidx.appcompat.app.AlertController$RecycleListView" />
```

## res/layout/a1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/ai0"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textAppearance="@style/m2"
      android:textColor="?attr/ack"
      android:ellipsize="end"
      android:background="?attr/acl"
      android:paddingLeft="@dimen/zs"
      android:paddingTop="@dimen/zw"
      android:paddingRight="@dimen/zs"
      android:paddingBottom="@dimen/zw"
      android:layout_margin="@dimen/zt"
      android:maxWidth="256dp"
      android:maxLines="3"
      android:paddingStart="@dimen/zs"
      android:paddingEnd="@dimen/zs" />
</LinearLayout>
```

## res/layout/a2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_about_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:title="@string/bao" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a66"
      android:layout_width="@dimen/eo"
      android:layout_height="@dimen/eo"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="131dp"
      android:src="@mipmap/l5"
      android:layout_below="@id/toolbar"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/be0"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp"
      android:textColor="@color/a8v"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/gt"
      android:layout_below="@id/a66"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/am"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zj"
      android:textColor="@color/a8u"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/ff"
      android:text="@string/bv"
      android:layout_below="@id/be0"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fy"
      android:textColor="@color/a8u"
      android:gravity="center_horizontal"
      android:layout_gravity="bottom|center_horizontal"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginBottom="@dimen/h5"
      android:text="@string/a2"
      android:layout_alignParentBottom="true"
      android:layout_centerHorizontal="true"
      android:layout_marginHorizontal="@dimen/h5" />
</RelativeLayout>
```

## res/layout/a3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lx">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/akk"
      android:layout_width="@dimen/el"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8"
      android:textStyle="bold"
      android:textColor="@color/a9t"
      android:ellipsize="end"
      android:gravity="start"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginRight="@dimen/h5"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/h5"
      app:layout_constraintBottom_toTopOf="@id/dz"
      app:layout_constraintEnd_toStartOf="@id/r9"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/dz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/a8v"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/ku"
      android:maxWidth="@dimen/fz"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/akk" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b5f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/a8v"
      android:layout_marginStart="@dimen/ku"
      app:layout_constraintBottom_toBottomOf="@id/dz"
      app:layout_constraintStart_toEndOf="@id/dz"
      app:layout_constraintTop_toTopOf="@id/dz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/r9"
      android:layout_width="@dimen/kj"
      android:layout_height="@dimen/kj"
      android:padding="@dimen/en"
      android:src="@mipmap/zv"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc"
      android:background="@color/d0"
      app:layout_constraintBottom_toBottomOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/a4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_bill_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:title="@string/ig" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc"
      android:background="@color/mu" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bfw"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/a5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_binder_phone_number_0"
    android:background="@color/jm">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz"
      android:layout_height="@dimen/iz"
      android:layout_marginTop="@dimen/kz"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/fa"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="375:161"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/ach"
      android:layout_width="@dimen/l_"
      android:layout_height="@dimen/l_"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5"
      android:textColor="@color/bo"
      android:gravity="center"
      android:text="@string/im"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/kh"
      android:layout_marginRight="@dimen/hu"
      android:layout_marginHorizontal="@dimen/hu"
      app:d_radius="@dimen/iz"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8"
      android:textColor="@color/bo"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8"
      android:paddingEnd="@dimen/ku"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em"
      android:layout_height="@dimen/f5"
      android:background="@color/i9"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/el"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:background="@null"
      android:hint="@string/a3t"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en"
      android:autofillHints="@string/a3t"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t3"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/g8"
      android:layout_marginRight="@dimen/hu"
      android:layout_marginHorizontal="@dimen/hu"
      app:d_radius="@dimen/iz"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy"
      app:solidColor="@color/qo" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/nx"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/el"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:gravity="center_vertical"
      android:background="@null"
      android:hint="@string/aos"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/sx"
      android:inputType="number"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5"
      android:layout_marginEnd="@dimen/en"
      android:autofillHints="@string/aos"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toStartOf="@id/ny"
      app:layout_constraintStart_toStartOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ny"
      android:layout_width="0dp"
      android:layout_height="@dimen/hu"
      android:textSize="@dimen/en"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:paddingLeft="@dimen/iy"
      android:paddingRight="@dimen/iy"
      android:text="@string/b5l"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5"
      android:paddingHorizontal="@dimen/iy"
      app:d_radius="@dimen/g8"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toEndOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3"
      app:layout_constraintWidth_min="@dimen/l4"
      app:solidColor="@color/a4m" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/jr"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr"
      android:enabled="false"
      android:textSize="@dimen/gm"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3"
      android:layout_marginRight="@dimen/l3"
      android:layout_marginBottom="@dimen/gk"
      android:text="@string/tb"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3"
      app:d_radius="@dimen/hu"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/ia"
      app:solidColor="@color/a4m" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/a6.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_common_web_view_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:ivRightImgRes="@drawable/iy"
      app:rightImageState="a0_"
      app:title="@string/bv" />
  <ProgressBar
      android:id="@id/apc"
      style="@style/vx"
      android:layout_width="match_parent"
      android:layout_height="2dp"
      android:max="100"
      android:progress="0"
      android:progressDrawable="@drawable/oe" />
  <WebView
      android:id="@id/bge"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/a7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_complete_info_0"
    android:background="@color/jm">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/fa"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="375:161"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/ach"
      android:layout_width="@dimen/l_"
      android:layout_height="@dimen/l_"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5"
      android:textColor="@color/bo"
      android:gravity="center"
      android:text="@string/op"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <ImageView
      android:id="@id/b7n"
      android:layout_width="@dimen/m7"
      android:layout_height="@dimen/m7"
      android:layout_marginTop="@dimen/ki"
      android:src="@drawable/i_"
      app:layout_constraintEnd_toStartOf="@id/b5y"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/b7m"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8"
      android:gravity="center"
      android:layout_marginTop="@dimen/m2"
      android:text="@string/wy"
      android:drawablePadding="@dimen/l6"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/iv"
      app:layout_constraintEnd_toEndOf="@id/b7n"
      app:layout_constraintStart_toStartOf="@id/b7n"
      app:layout_constraintTop_toBottomOf="@id/b7n"
      app:text_color_normal="@color/a8v"
      app:text_color_selected="@color/bo" />
  <ImageView
      android:id="@id/b5y"
      android:layout_width="@dimen/m7"
      android:layout_height="@dimen/m7"
      android:src="@drawable/hz"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/b7n"
      app:layout_constraintTop_toTopOf="@id/b7n" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/b5x"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8"
      android:gravity="center"
      android:layout_marginTop="@dimen/m2"
      android:text="@string/wx"
      android:drawablePadding="@dimen/l6"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/iv"
      app:layout_constraintEnd_toEndOf="@id/b5y"
      app:layout_constraintStart_toStartOf="@id/b5y"
      app:layout_constraintTop_toBottomOf="@id/b5y"
      app:text_color_normal="@color/a8v"
      app:text_color_selected="@color/bo" />
  <com.ruffian.library.widget.REditText
      android:id="@id/tp"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:textSize="@dimen/g8"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:ellipsize="end"
      android:gravity="center_vertical"
      android:paddingLeft="12dp"
      android:paddingTop="8dp"
      android:paddingRight="12dp"
      android:paddingBottom="8dp"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/l4"
      android:layout_marginRight="@dimen/hu"
      android:hint="@string/ahn"
      android:maxLines="1"
      android:maxLength="200"
      android:inputType="text"
      android:imeOptions="actionSend"
      android:layout_marginHorizontal="@dimen/hu"
      android:paddingHorizontal="12dp"
      android:paddingVertical="8dp"
      app:background_normal="@color/qo"
      app:corner_radius="29dp"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b5x" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t5"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr"
      android:enabled="false"
      android:textSize="@dimen/gm"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3"
      android:layout_marginTop="@dimen/eo"
      android:layout_marginRight="@dimen/l3"
      android:text="@string/os"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3"
      app:d_radius="@dimen/hu"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tp"
      app:layout_constraintWidth_max="@dimen/ia"
      app:solidColor="@color/a4m" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/a8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_custom_room_background_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:title="@string/r0" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <View
          android:id="@id/bei"
          android:layout_width="match_parent"
          android:layout_height="@dimen/ho"
          android:background="@drawable/qt"
          android:layout_marginLeft="@dimen/fy"
          android:layout_marginTop="@dimen/iz"
          android:layout_marginRight="@dimen/fy"
          android:layout_marginHorizontal="@dimen/fy"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.constraintlayout.widget.Group
          android:id="@id/a11"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:constraint_referenced_ids="iv_upload_state, tv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_upload_state"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@mipmap/uw"
          app:layout_constraintBottom_toTopOf="@id/tv_upload_state"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="@id/bei"
          app:layout_constraintVertical_chainStyle="ane" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_upload_state"
          android:layout_width="@dimen/el"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy"
          android:textColor="@color/a8v"
          android:gravity="center"
          android:layout_marginLeft="@dimen/iz"
          android:layout_marginTop="@dimen/ff"
          android:layout_marginRight="@dimen/iz"
          android:text="@string/bdz"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/iz"
          app:layout_constraintBottom_toBottomOf="@id/bei"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/iv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/abb"
          android:layout_width="@dimen/i2"
          android:layout_height="445dp"
          android:visibility="gone"
          android:layout_marginTop="@dimen/iz"
          android:scaleType="centerCrop"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <Space
          android:id="@id/awf"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/abb"
          app:layout_goneMarginTop="@dimen/ia" />
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/bby"
          android:layout_width="match_parent"
          android:layout_height="@dimen/kv"
          android:textColor="@color/a9t"
          android:layout_marginLeft="@dimen/i1"
          android:layout_marginTop="@dimen/hg"
          android:layout_marginRight="@dimen/i1"
          android:layout_marginHorizontal="@dimen/i1"
          app:d_radius="@dimen/i1"
          app:drawableType="avb"
          app:layout_constraintTop_toBottomOf="@id/awf"
          app:solidColor="@color/a4m" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bc0"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/zg"
          android:textColor="@color/a9t"
          android:text="@string/bdh"
          app:layout_constraintBottom_toTopOf="@id/bbz"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toTopOf="@id/bby"
          app:layout_constraintVertical_chainStyle="ane" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bbz"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5"
          android:textColor="@color/a9t"
          android:gravity="center"
          android:layout_marginTop="@dimen/ku"
          android:drawablePadding="@dimen/k9"
          android:drawableStart="@mipmap/kg"
          app:layout_constraintBottom_toBottomOf="@id/bby"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toBottomOf="@id/bc0" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_rule_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/h5"
          android:textStyle="bold"
          android:textColor="@color/a4m"
          android:layout_marginTop="@dimen/hu"
          android:text="@string/bdr"
          android:drawablePadding="@dimen/ku"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/bby" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_first"
          android:layout_width="@dimen/l2"
          android:layout_height="@dimen/l2"
          android:layout_marginLeft="@dimen/hu"
          android:layout_marginTop="@dimen/iz"
          android:layout_marginRight="@dimen/hu"
          android:src="@mipmap/a5i"
          android:layout_marginHorizontal="@dimen/hu"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/tv_rule_title" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b61"
          android:layout_width="@dimen/el"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg"
          android:textStyle="bold"
          android:textColor="@color/a8u"
          android:gravity="start"
          android:text="@string/bdl"
          android:layout_marginStart="@dimen/io"
          android:layout_marginEnd="@dimen/hu"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toTopOf="@id/iv_first" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_first"
          android:layout_width="@dimen/el"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy"
          android:textColor="@color/a8v"
          android:paddingBottom="@dimen/iz"
          android:layout_marginTop="@dimen/ku"
          android:text="@string/bdm"
          android:layout_marginStart="@dimen/io"
          android:layout_marginEnd="@dimen/hu"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toBottomOf="@id/b61" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/f4"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="iv"
          app:constraint_referenced_ids="iv_first,hint_first" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_second"
          android:layout_width="@dimen/l2"
          android:layout_height="@dimen/l2"
          android:layout_marginLeft="@dimen/hu"
          android:layout_marginTop="@dimen/ku"
          android:layout_marginRight="@dimen/hu"
          android:src="@mipmap/a5l"
          android:layout_marginHorizontal="@dimen/hu"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/f4" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_u"
          android:layout_width="@dimen/el"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg"
          android:textStyle="bold"
          android:textColor="@color/a8u"
          android:gravity="start"
          android:text="@string/bdp"
          android:layout_marginStart="@dimen/io"
          android:layout_marginEnd="@dimen/hu"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_constraintTop_toTopOf="@id/iv_second" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_second"
          android:layout_width="@dimen/el"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy"
          android:textColor="@color/a8v"
          android:paddingBottom="@dimen/iz"
          android:layout_marginTop="@dimen/ku"
          android:text="@string/bdq"
          android:layout_marginStart="@dimen/io"
          android:layout_marginEnd="@dimen/hu"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_c
```

## res/layout/a9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_lazy_fragment_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/bv" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bf4"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/a_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_play_lottie_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/bv" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avg"
      android:layout_width="@dimen/eo"
      android:layout_height="@dimen/kv"
      android:text="@string/akd"
      android:textAllCaps="false"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.airbnb.lottie.LottieAnimationView
      android:id="@id/ag5"
      android:layout_width="@dimen/lh"
      android:layout_height="@dimen/lh"
      android:layout_marginTop="@dimen/lh"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:lottie_autoPlay="false"
      app:lottie_imageAssetsFolder="images/"
      app:lottie_loop="true" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/aa.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_tool_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/bv" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avg"
      android:layout_width="@dimen/eo"
      android:layout_height="@dimen/kv"
      android:text="@string/akd"
      android:textAllCaps="false"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avi"
      android:layout_width="@dimen/eo"
      android:layout_height="@dimen/kv"
      android:text="lazyFragment"
      android:textAllCaps="false"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/avg" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ab.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_dress_up_mall_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/sc"
      app:titleColor="@color/a9t" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abu"
      android:layout_width="@dimen/io"
      android:layout_height="@dimen/io"
      android:layout_marginBottom="@dimen/h4"
      android:src="@mipmap/a5c"
      android:layout_marginEnd="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toStartOf="@id/aaa" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aaa"
      android:layout_width="@dimen/io"
      android:layout_height="@dimen/io"
      android:layout_marginBottom="@dimen/h4"
      android:src="@mipmap/a5b"
      android:layout_marginEnd="@dimen/h5"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.dika.mobile.room.avroom.widget.micro.SvgaMicroWaveView
      android:id="@id/bfu"
      android:layout_width="@dimen/g9"
      android:layout_height="@dimen/g9"
      android:visibility="visible"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      app:autoPlay="true"
      app:layout_constraintBottom_toBottomOf="@id/a29"
      app:layout_constraintEnd_toEndOf="@id/a29"
      app:layout_constraintStart_toStartOf="@id/a29"
      app:layout_constraintTop_toTopOf="@id/a29"
      app:loopCount="0" />
  <com.dika.mobile.ui.widget.WearPreviewView
      android:id="@id/a29"
      android:layout_width="@dimen/fm"
      android:layout_height="@dimen/fm"
      android:layout_marginTop="@dimen/k9"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginTop="@dimen/io"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginHorizontal="@dimen/h5"
      app:angle="af"
      app:drawableType="avb"
      app:endColor="#ff441cc1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f"
      app:startColor="#ff220b68" />
  <com.tongdaxing.erban.libcommon.widget.GradientBgView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginTop="@dimen/io"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginHorizontal="@dimen/h5"
      app:gbv_angle="af"
      app:gbv_borderWidth="@dimen/h4"
      app:gbv_endColor="@color/a8t"
      app:gbv_startColor="#ffab92f7"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_f"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/ey"
      android:layout_marginTop="@dimen/h5"
      android:layout_marginRight="@dimen/ey"
      android:src="@mipmap/mi"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      android:layout_marginHorizontal="@dimen/ey"
      app:layout_constraintTop_toBottomOf="@id/bfu" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiz"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/ja"
      android:layout_marginLeft="@dimen/lt"
      android:layout_marginRight="@dimen/lt"
      android:layout_marginBottom="@dimen/en"
      android:layout_marginHorizontal="@dimen/lt"
      app:layout_constraintBottom_toBottomOf="@id/a_f"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg6"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/i1"
      android:layout_marginTop="@dimen/f5"
      android:layout_marginRight="@dimen/i1"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/i1"
      app:layout_constraintBottom_toTopOf="@id/afi"
      app:layout_constraintTop_toBottomOf="@id/aiz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/afi"
      android:layout_width="match_parent"
      android:layout_height="@dimen/le"
      android:src="@mipmap/j6"
      android:scaleType="fitXY"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b49"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/yl"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:drawablePadding="@dimen/k9"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/fy"
      app:drawableStartCompat="@mipmap/j7"
      app:layout_constraintBottom_toBottomOf="@id/afi"
      app:layout_constraintStart_toStartOf="@id/afi"
      app:layout_constraintTop_toTopOf="@id/afi" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/zx"
      android:layout_width="@dimen/m9"
      android:layout_height="@dimen/k_"
      android:textSize="@dimen/g8"
      android:textColor="@color/lj"
      android:gravity="center"
      android:background="@mipmap/af"
      android:text="@string/b60"
      android:layout_marginEnd="@dimen/f5"
      app:layout_constraintBottom_toBottomOf="@id/afi"
      app:layout_constraintEnd_toStartOf="@id/m0"
      app:layout_constraintTop_toTopOf="@id/afi" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/m0"
      android:layout_width="@dimen/m9"
      android:layout_height="@dimen/k_"
      android:textSize="@dimen/g8"
      android:textStyle="bold"
      android:textColor="@color/f8"
      android:ellipsize="end"
      android:gravity="center"
      android:background="@mipmap/ae"
      android:text="@string/ks"
      android:lines="1"
      android:layout_marginEnd="@dimen/fy"
      app:layout_constraintBottom_toBottomOf="@id/afi"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/afi" />
  <com.dika.mobile.ui.widget.AnimationPlayerView
      android:id="@id/dn"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      app:animateClearsAfterDetached="true"
      app:animateClearsAfterStop="true"
      app:loops="1"
      app:scaleType="ml" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ac.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_dress_up_mall_backpack_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/b75"
      app:titleColor="@color/a9t" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginTop="@dimen/io"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginHorizontal="@dimen/h5"
      app:angle="af"
      app:drawableType="avb"
      app:endColor="#ff441cc1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f"
      app:startColor="#ff220b68" />
  <com.tongdaxing.erban.libcommon.widget.GradientBgView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginTop="@dimen/io"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginHorizontal="@dimen/h5"
      app:gbv_angle="af"
      app:gbv_borderWidth="@dimen/h4"
      app:gbv_endColor="@color/a8t"
      app:gbv_startColor="#ffab92f7"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_f"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/ey"
      android:layout_marginTop="@dimen/h5"
      android:layout_marginRight="@dimen/ey"
      android:src="@mipmap/mi"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      android:layout_marginHorizontal="@dimen/ey"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiz"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/ja"
      android:layout_marginLeft="@dimen/lt"
      android:layout_marginRight="@dimen/lt"
      android:layout_marginBottom="@dimen/en"
      android:layout_marginHorizontal="@dimen/lt"
      app:layout_constraintBottom_toBottomOf="@id/a_f"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg6"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginLeft="@dimen/i1"
      android:layout_marginTop="@dimen/f5"
      android:layout_marginRight="@dimen/i1"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/i1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/aiz" />
  <com.dika.mobile.ui.widget.AnimationPlayerView
      android:id="@id/dn"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      app:animateClearsAfterDetached="true"
      app:animateClearsAfterStop="true"
      app:loops="1"
      app:scaleType="ml" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ad.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_feedback_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:rightTitleSize="@dimen/g8"
      app:title="@string/b6m" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="18sp"
      android:textStyle="bold"
      android:textColor="@color/a8u"
      android:padding="16dp"
      android:text="@string/ut"
      android:textDirection="locale" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/tw"
      android:layout_width="match_parent"
      android:layout_height="140dp"
      android:textSize="@dimen/zg"
      android:textColor="@color/a8u"
      android:textColorHint="@color/a8v"
      android:gravity="start"
      android:background="@drawable/cr"
      android:padding="@dimen/fy"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginRight="@dimen/fy"
      android:hint="@string/uu"
      android:inputType="text|textMultiLine"
      android:textDirection="locale"
      android:autofillHints="@string/uu" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/jw"
      style="?android:attr/borderlessButtonStyle"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_"
      android:textSize="@dimen/zh"
      android:textColor="@color/a9t"
      android:layout_marginLeft="15dp"
      android:layout_marginTop="@dimen/kv"
      android:layout_marginRight="15dp"
      android:text="@string/b8e"
      android:textAllCaps="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="15dp"
      app:d_radius="@dimen/h5"
      app:drawableType="avb"
      app:solidColor="@color/a4m" />
</LinearLayout>
```

## res/layout/ae.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_find_activity_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/vh" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hl"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kh"
      android:layout_marginLeft="@dimen/h5"
      android:layout_marginTop="@dimen/ku"
      android:layout_marginRight="@dimen/h5"
      android:layout_marginHorizontal="@dimen/h5"
      app:d_radius="@dimen/ha"
      app:drawableType="avb"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/jm" />
  <View
      android:id="@id/hm"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju"
      android:background="@drawable/e3"
      android:visibility="invisible"
      android:layout_marginLeft="@dimen/iy"
      android:layout_marginRight="@dimen/iy"
      android:layout_marginHorizontal="@dimen/iy"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toStartOf="@id/hn"
      app:layout_constraintStart_toStartOf="@id/hl"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <View
      android:id="@id/hn"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju"
      android:background="@drawable/e3"
      android:visibility="invisible"
      android:layout_marginLeft="@dimen/iy"
      android:layout_marginRight="@dimen/iy"
      android:layout_marginHorizontal="@dimen/iy"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toEndOf="@id/hl"
      app:layout_constraintStart_toEndOf="@id/hm"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <ImageView
      android:id="@id/a48"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginBottom="7dp"
      android:src="@mipmap/a55"
      app:layout_constraintBottom_toBottomOf="@id/baj"
      app:layout_constraintEnd_toEndOf="@id/baj"
      app:layout_constraintStart_toStartOf="@id/baj" />
  <ImageView
      android:id="@id/a49"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginBottom="7dp"
      android:src="@mipmap/a55"
      app:layout_constraintBottom_toBottomOf="@id/bak"
      app:layout_constraintEnd_toEndOf="@id/bak"
      app:layout_constraintStart_toStartOf="@id/bak" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/baj"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju"
      android:textSize="@dimen/gm"
      android:textColor="@color/a8u"
      android:gravity="center"
      android:layout_marginLeft="@dimen/iy"
      android:layout_marginRight="@dimen/iy"
      android:text="@string/vq"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/iy"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toStartOf="@id/hn"
      app:layout_constraintStart_toStartOf="@id/hl"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bak"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju"
      android:textSize="@dimen/g8"
      android:textColor="@color/a8v"
      android:gravity="center"
      android:layout_marginLeft="@dimen/iy"
      android:layout_marginRight="@dimen/iy"
      android:text="@string/vr"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/iy"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toEndOf="@id/hl"
      app:layout_constraintStart_toEndOf="@id/hm"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bfy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginTop="@dimen/gg"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/hl" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/af.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_forget_psw_0"
    android:background="@color/jm">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz"
      android:layout_height="@dimen/iz"
      android:layout_marginTop="@dimen/kz"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/fa"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="375:161"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/ach"
      android:layout_width="@dimen/l_"
      android:layout_height="@dimen/l_"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5"
      android:textColor="@color/bo"
      android:gravity="center"
      android:text="@string/w3"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/kh"
      android:layout_marginRight="@dimen/hu"
      android:layout_marginHorizontal="@dimen/hu"
      app:d_radius="@dimen/iz"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8"
      android:textColor="@color/bo"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8"
      android:paddingEnd="@dimen/ku"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em"
      android:layout_height="@dimen/f5"
      android:background="@color/i9"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/el"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:background="@null"
      android:hint="@string/a3t"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en"
      android:autofillHints="@string/a3t"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t3"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/g8"
      android:layout_marginRight="@dimen/hu"
      android:layout_marginHorizontal="@dimen/hu"
      app:d_radius="@dimen/iz"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy"
      app:solidColor="@color/qo" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/nx"
      android:layout_width="@dimen/el"
      android:layout_height="@dimen/el"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:background="@null"
      android:hint="@string/aos"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/sx"
      android:inputType="number"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/h5"
      android:layout_marginEnd="@dimen/en"
      android:autofillHints="@string/aos"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toStartOf="@id/ny"
      app:layout_constraintStart_toStartOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ny"
      android:layout_width="0dp"
      android:layout_height="@dimen/hu"
      android:textSize="@dimen/en"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:paddingLeft="@dimen/iy"
      android:paddingRight="@dimen/iy"
      android:text="@string/b5l"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5"
      android:paddingHorizontal="@dimen/iy"
      app:d_radius="@dimen/g8"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toEndOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3"
      app:layout_constraintWidth_min="@dimen/l4"
      app:solidColor="@color/a4m" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/uk"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:background="@drawable/r3"
      android:paddingLeft="@dimen/h5"
      android:paddingRight="@dimen/h5"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/gm"
      android:layout_marginRight="@dimen/hu"
      android:hint="@string/aon"
      android:maxLines="1"
      android:maxLength="12"
      android:digits="@string/sx"
      android:inputType="textPassword"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/hu"
      android:paddingHorizontal="@dimen/h5"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/t3" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ul"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:textSize="@dimen/f5"
      android:textColor="@color/bo"
      android:textColorHint="@color/i9"
      android:background="@drawable/r3"
      android:paddingLeft="@dimen/h5"
      android:paddingRight="@dimen/h5"
      android:layout_marginLeft="@dimen/hu"
      android:layout_marginTop="@dimen/gm"
      android:layout_marginRight="@dimen/hu"
      android:hint="@string/ou"
      android:maxLines="1"
      android:maxLength="12"
      android:digits="@string/sx"
      android:inputType="textPassword"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/hu"
      android:paddingHorizontal="@dimen/h5"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/uk" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ki"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr"
      android:enabled="false"
      android:textSize="@dimen/gm"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3"
      android:layout_marginRight="@dimen/l3"
      android:layout_marginBottom="@dimen/gk"
      android:text="@string/aw0"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3"
      app:d_radius="@dimen/hu"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/ia"
      app:solidColor="@color/a4m" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ag.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_gift_broadcast_list_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:ivRightImgRes="@mipmap/k5"
      app:rightImageState="bfj"
      app:title="@string/v6" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/a6h"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_"
      android:layout_marginBottom="@dimen/l6" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc"
      android:background="@color/mu" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg0"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/ah.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_gift_broadcast_record_list_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:title="@string/v8" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/a6h"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_"
      android:layout_marginBottom="@dimen/l6" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc"
      android:background="@color/mu" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg0"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/ai.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/oi"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lt">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a5o"
      android:layout_width="@dimen/kv"
      android:layout_height="@dimen/kv"
      android:layout_gravity="start|center_vertical"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/fy" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b7c"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fy"
      android:textColor="@color/c6"
      android:ellipsize="end"
      android:gravity="start"
      android:layout_gravity="start|center_vertical"
      android:maxWidth="@dimen/fz"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/lt" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/lt"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zf"
      android:textColor="@color/a9t"
      android:layout_gravity="end|center_vertical"
      android:paddingLeft="@dimen/gm"
      android:paddingTop="@dimen/k9"
      android:paddingRight="@dimen/gm"
      android:paddingBottom="@dimen/k9"
      android:text="@string/yh"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy"
      android:paddingHorizontal="@dimen/gm"
      android:paddingVertical="@dimen/k9"
      app:d_radius="@dimen/fy"
      app:drawableType="avb"
      app:solidColor="@color/a4m" />
  <View
      android:id="@id/b28"
      android:layout_width="match_parent"
      android:layout_height="1px"
      android:layout_gravity="bottom"
      android:background="#fff5f5f5"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginRight="@dimen/fy"
      android:layout_marginHorizontal="@dimen/fy" />
</FrameLayout>
```

## res/layout/aj.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center"
    android:orientation="vertical"
    android:paddingLeft="@dimen/f5"
    android:paddingRight="@dimen/f5"
    android:paddingBottom="@dimen/fp"
    android:animateLayoutChanges="true"
    android:paddingHorizontal="@dimen/f5">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a7v"
      android:layout_width="@dimen/ky"
      android:layout_height="@dimen/ky"
      android:layout_marginTop="@dimen/ku"
      android:scaleType="centerInside"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b6x"
      android:layout_width="@dimen/la"
      android:layout_height="@dimen/la"
      android:visibility="gone"
      android:layout_centerHorizontal="true"
      app:d_radius="@dimen/l6"
      app:drawableType="avb"
      app:solidColor="@color/am" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_k"
      android:layout_width="@dimen/fp"
      android:layout_height="@dimen/fp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/i1"
      android:src="@mipmap/kf"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/zq"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2"
      android:textStyle="bold"
      android:textColor="@color/a7y"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/lh"
      android:lines="1"
      android:textDirection="locale" />
  <androidx.appcompat.widget.AppCompatCheckBox
      android:id="@id/nf"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:background="@null"
      android:padding="@dimen/el"
      android:clickable="false"
      android:layout_marginBottom="-11dp"
      android:button="@drawable/qa"
      android:layout_alignBottom="@id/a7v"
      android:layout_marginEnd="-7dp"
      android:layout_alignEnd="@id/a7v" />
</RelativeLayout>
```

## res/layout/ak.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_gift_wall_state_eidt_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightTitle="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:rightTitle="@string/b50"
      app:rightTitleColor="@color/mp"
      app:rightTitleSize="@dimen/gm"
      app:title="@string/asn"
      app:titleColor="@color/c6"
      app:titleSize="@dimen/gm" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b6o"
      android:layout_width="@dimen/el"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/c6"
      android:layout_marginTop="@dimen/f5"
      android:text="@string/yq"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/g8"
      android:layout_marginEnd="@dimen/g8"
      app:layout_constraintEnd_toStartOf="@id/ne"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatCheckBox
      android:id="@id/ne"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/hu"
      android:textSize="@dimen/fp"
      android:textColor="#ffffc71f"
      android:background="@null"
      android:button="@drawable/qa"
      android:text="@string/yo"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingStart="@dimen/ku"
      android:paddingEnd="@dimen/el"
      android:layout_marginEnd="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/b6o"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b6o" />
  <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
      android:id="@id/awv"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginTop="@dimen/hu"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b6o">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/at6"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:overScrollMode="never"
        app:layoutManager="androidx.recyclerview.widget.GridLayoutManager"
        app:spanCount="4" />
  </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/al.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_give_goods_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:title="@string/b60" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/zy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kk" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg1"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/am.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/kf" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_g"
      android:layout_width="match_parent"
      android:layout_height="@dimen/es"
      android:background="@mipmap/hr"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_h"
      android:layout_width="@dimen/g1"
      android:layout_height="@dimen/le"
      android:background="@mipmap/hp"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_i"
      android:layout_width="@dimen/lk"
      android:layout_height="@dimen/ky"
      android:background="@mipmap/hq"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:round="@dimen/f5" />
  <LinearLayout
      android:id="@id/yt"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toTopOf="@id/y6"
      app:layout_constraintTop_toTopOf="@id/a_g">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bbh"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:paddingLeft="@dimen/fy"
        android:paddingRight="@dimen/fy"
        android:text="@string/bb0"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/b4t"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a9t"
        android:ellipsize="end"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:paddingLeft="@dimen/fy"
        android:paddingRight="@dimen/fy"
        android:text="@string/bb1"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/y6"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintTop_toBottomOf="@id/yt">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/is"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5"
        android:textStyle="bold"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/it"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5"
        android:textStyle="bold"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
  </LinearLayout>
  <View
      android:id="@id/line"
      android:layout_width="@dimen/em"
      android:layout_height="@dimen/ja"
      android:background="@color/a4m"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_g" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bas"
      android:layout_width="match_parent"
      android:layout_height="@dimen/jn"
      android:textSize="@dimen/fy"
      android:textStyle="bold"
      android:textColor="@color/cg"
      android:gravity="center_vertical"
      android:background="@color/nh"
      android:paddingLeft="@dimen/gm"
      android:paddingRight="@dimen/gm"
      android:layout_marginTop="@dimen/ls"
      android:text="@string/kd"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/gm"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/acf"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/ku"
      android:src="@mipmap/ho"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/f5"
      app:layout_constraintBottom_toBottomOf="@id/bas"
      app:layout_constraintEnd_toEndOf="@id/bas"
      app:layout_constraintTop_toTopOf="@id/bas" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/bas">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x200" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/an.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/a4b" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_g"
      android:layout_width="match_parent"
      android:layout_height="@dimen/es"
      android:background="@mipmap/hm"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_h"
      android:layout_width="@dimen/g1"
      android:layout_height="@dimen/le"
      android:background="@mipmap/hp"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_i"
      android:layout_width="@dimen/lk"
      android:layout_height="@dimen/ky"
      android:background="@mipmap/hq"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:round="@dimen/f5" />
  <LinearLayout
      android:id="@id/yt"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toTopOf="@id/y6"
      app:layout_constraintTop_toTopOf="@id/a_g">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bbh"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:paddingLeft="@dimen/fy"
        android:paddingRight="@dimen/fy"
        android:text="@string/bb2"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/b4t"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a9t"
        android:ellipsize="end"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:paddingLeft="@dimen/fy"
        android:paddingRight="@dimen/fy"
        android:text="@string/bb4"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/y6"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8"
      android:layout_marginRight="@dimen/g8"
      android:layout_marginHorizontal="@dimen/g8"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintTop_toBottomOf="@id/yt">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/a77"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5"
        android:textStyle="bold"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/a78"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5"
        android:textStyle="bold"
        android:textColor="@color/a9t"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
  </LinearLayout>
  <View
      android:id="@id/line"
      android:layout_width="@dimen/em"
      android:layout_height="@dimen/ja"
      android:background="@color/fv"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_g" />
  <TextView
      android:id="@id/b79"
      android:layout_width="0dp"
      android:layout_height="@dimen/jn"
      android:textSize="@dimen/zf"
      android:textColor="@color/cg"
      android:gravity="start|center_vertical"
      android:layout_gravity="center_vertical"
      android:background="@color/nh"
      android:layout_marginTop="@dimen/ls"
      android:text="@string/a45"
      android:textDirection="locale"
      android:paddingStart="@dimen/gm"
      android:paddingEnd="@dimen/el"
      app:layout_constraintEnd_toStartOf="@id/b7a"
      app:layout_constraintHorizontal_weight="1"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <TextView
      android:id="@id/b7a"
      android:layout_width="0dp"
      android:layout_height="@dimen/jn"
      android:textSize="@dimen/zf"
      android:textColor="@color/cg"
      android:gravity="end|center_vertical"
      android:layout_gravity="center_vertical"
      android:background="@color/nh"
      android:layout_marginTop="@dimen/ls"
      android:text="@string/au2"
      android:textDirection="locale"
      android:paddingStart="@dimen/el"
      android:paddingEnd="@dimen/gm"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintHorizontal_weight="1"
      app:layout_constraintStart_toEndOf="@id/b79"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginBottom="@dimen/ls"
      app:layout_constraintBottom_toTopOf="@id/a73"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b79">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x200" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/a73"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kk"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_marginLeft="@dimen/kh"
      android:layout_marginTop="@dimen/ls"
      android:layout_marginRight="@dimen/kh"
      android:layout_marginBottom="@dimen/ls"
      android:text="@string/a46"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/kh"
      android:layout_marginVertical="@dimen/ls"
      app:d_radius="@dimen/hu"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/bo" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ao.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:hasRightTitle="true"
      app:rightImageState="a0_"
      app:rightTextState="a0_"
      app:title="@string/afc" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</LinearLayout>
```

## res/layout/ap.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:hasRightTitle="true"
      app:rightImageState="a0_"
      app:rightTextState="a0_"
      app:title="@string/bv" />
  <include layout="@layout/lp" />
</LinearLayout>
```

## res/layout/aq.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:hasRightTitle="true"
      app:rightImageState="a0_"
      app:rightTextState="a0_"
      app:title="@string/afe" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</LinearLayout>
```

## res/layout/ar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:hasRightTitle="true"
      app:rightImageState="a0_"
      app:rightTextState="a0_"
      app:title="@string/aff" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</LinearLayout>
```

## res/layout/as.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t"
      app:hasLine="false"
      app:hasRightImg="false"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:lineColor="@color/a8t"
      app:rightImageState="a0_"
      app:title="@string/aot"
      app:titleColor="@color/c6"
      app:titleSize="@dimen/gm" />
  <androidx.legacy.widget.Space
      android:id="@id/aw2"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2"
      android:layout_marginStart="@dimen/h5"
      android:layout_marginEnd="@dimen/f5"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t4"
      android:layout_width="0dp"
      android:layout_height="@dimen/ja"
      app:d_radius="@dimen/g8"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/aw2"
      app:layout_constraintEnd_toStartOf="@id/jd"
      app:layout_constraintStart_toStartOf="@id/aw2"
      app:layout_constraintTop_toTopOf="@id/aw2"
      app:solidColor="@color/o8" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_search"
      android:layout_width="@dimen/g8"
      android:layout_height="@dimen/g8"
      android:src="@mipmap/a0l"
      android:tint="@color/d9"
      android:layout_marginStart="@dimen/m2"
      app:layout_constraintBottom_toBottomOf="@id/t4"
      app:layout_constraintStart_toStartOf="@id/t4"
      app:layout_constraintTop_toTopOf="@id/t4"
      app:tint="@color/d9" />
  <EditText
      android:id="@id/et_search"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:textSize="@dimen/g8"
      android:background="@color/a8t"
      android:hint="@string/b5b"
      android:lines="1"
      android:imeOptions="actionSearch"
      android:layout_marginStart="@dimen/m2"
      app:layout_constraintBottom_toBottomOf="@id/t4"
      app:layout_constraintEnd_toEndOf="@id/t4"
      app:layout_constraintStart_toEndOf="@id/iv_search"
      app:layout_constraintTop_toTopOf="@id/t4" />
  <TextView
      android:id="@id/jd"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8"
      android:textColor="@color/c6"
      android:padding="@dimen/ls"
      android:text="@string/b5a"
      android:layout_marginStart="@dimen/k9"
      app:layout_constraintBottom_toBottomOf="@id/aw2"
      app:layout_constraintEnd_toEndOf="@id/aw2"
      app:layout_constraintStart_toEndOf="@id/t4"
      app:layout_constraintTop_toTopOf="@id/aw2" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:orientation="vertical"
      android:layout_weight="1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/aw2">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/at.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lx">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/akk"
      android:layout_width="@dimen/el"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8"
      android:textStyle="bold"
      android:textColor="@color/a9t"
      android:ellipsize="end"
      android:gravity="start"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5"
      android:layout_marginEnd="@dimen/lt"
      app:layout_constraintBottom_toTopOf="@id/dz"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/dz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/a8v"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/ls"
      android:maxWidth="@dimen/fz"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/akk" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b5f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/a8v"
      android:includeFontPadding="false"
      android:layout_marginStart="@dimen/ku"
      app:layout_constraintBottom_toBottomOf="@id/dz"
      app:layout_constraintStart_toEndOf="@id/dz"
      app:layout_constraintTop_toTopOf="@id/dz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ce"
      android:layout_width="@dimen/kj"
      android:layout_height="@dimen/kj"
      android:padding="@dimen/en"
      android:src="@mipmap/xh"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ams"
      android:layout_width="@dimen/kj"
      android:layout_height="@dimen/kj"
      android:padding="@dimen/en"
      android:src="@mipmap/a2k"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc"
      android:background="@color/d0"
      app:layout_constraintBottom_toBottomOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/au.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_login_main_0"
    android:background="@color/a4m">
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/axu"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:autoPlay="false"
      app:clearsAfterStop="false"
      app:fillMode="i"
      app:layout_constraintDimensionRatio="1:1"
      app:layout_constraintTop_toTopOf="ani"
      app:loopCount="1" />
  <TextView
      android:id="@id/b4g"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:paddingLeft="@dimen/en"
      android:paddingTop="@dimen/lg"
      android:paddingRight="@dimen/en"
      android:paddingBottom="@dimen/lg"
      android:layout_marginTop="@dimen/l2"
      android:text="@string/bhh"
      android:layout_marginEnd="@dimen/en"
      android:paddingHorizontal="@dimen/en"
      android:paddingVertical="@dimen/lg"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <FrameLayout
      android:id="@id/a_l"
      android:layout_width="0dp"
      android:layout_height="@dimen/l2"
      android:background="@drawable/d0"
      android:layout_marginBottom="@dimen/io"
      app:layout_constraintBottom_toTopOf="@id/a_m"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/iw">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:layout_width="@dimen/io"
        android:layout_height="@dimen/io"
        android:layout_gravity="start|center_vertical"
        android:src="@mipmap/lm"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/iz"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8"
        android:textStyle="bold"
        android:textColor="@color/c6"
        android:layout_gravity="center"
        android:text="@string/a87"
        android:layout_marginStart="@dimen/h5" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/a_m"
      android:layout_width="0dp"
      android:layout_height="@dimen/l2"
      android:background="@drawable/di"
      android:visibility="visible"
      android:layout_marginBottom="@dimen/ma"
      app:layout_constraintBottom_toTopOf="@id/b3g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/iw">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:layout_width="@dimen/io"
        android:layout_height="@dimen/io"
        android:layout_gravity="start|center_vertical"
        android:src="@mipmap/ln"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/iz" />
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8"
        android:textStyle="bold"
        android:textColor="@color/a9t"
        android:layout_gravity="center"
        android:text="@string/a8f"
        android:layout_marginStart="@dimen/h5" />
  </FrameLayout>
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3g"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en"
      android:textColor="@color/i9"
      android:gravity="center"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginRight="@dimen/fy"
      android:layout_marginBottom="@dimen/k6"
      android:text="@string/b5"
      android:layout_marginHorizontal="@dimen/fy"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintHorizontal_chainStyle="ane" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/av.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="62dp">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/kj"
      android:layout_height="@dimen/kj"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/hg"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/a8q"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/iy"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/hu"
      android:layout_marginEnd="@dimen/ls"
      app:layout_constraintEnd_toStartOf="@id/iv_gold"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bas"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey"
      android:textColor="@color/cg"
      android:layout_marginBottom="@dimen/iy"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/hu"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_gold"
      android:layout_width="@dimen/hg"
      android:layout_height="@dimen/hg"
      android:src="@mipmap/kg"
      android:layout_marginEnd="@dimen/ls"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b6q"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b6q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/d1"
      android:gravity="center"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="0dp"
      android:layout_height="@dimen/em"
      android:background="@color/mu"
      android:layout_marginStart="@dimen/hu"
      android:layout_marginEnd="@dimen/fy"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/iv_avatar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/aw.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_o"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:src="@mipmap/lu"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintDimensionRatio="375:103"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.legacy.widget.Space
      android:id="@id/aw4"
      android:layout_width="@dimen/em"
      android:layout_height="@dimen/em"
      app:layout_constraintBottom_toBottomOf="@id/a_o"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/m5"
      android:layout_height="@dimen/m5"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/aw4"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/aw4" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5"
      android:textColor="@color/c6"
      android:ellipsize="end"
      android:gravity="end"
      android:layout_marginTop="@dimen/g8"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/fy"
      app:layout_constraintEnd_toStartOf="@id/b8g"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/iv_avatar"
      app:layout_constraintWidth_max="bgo" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b8g"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5"
      android:textColor="@color/c6"
      android:layout_marginTop="@dimen/g8"
      android:text="@string/b5q"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_nick"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b9q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/d1"
      android:layout_marginTop="@dimen/l2"
      android:layout_marginStart="@dimen/fy"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bbp"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5"
      android:textColor="@color/d1"
      android:layout_marginTop="@dimen/l2"
      android:layout_marginEnd="@dimen/fy"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em"
      android:background="@color/mu"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginTop="@dimen/f5"
      android:layout_marginRight="@dimen/fy"
      android:layout_marginHorizontal="@dimen/fy"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b9q" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ax.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/asj"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_main_0">
  <FrameLayout
      android:id="@id/agr"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/agv"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.ui.widget.tab.TabView
      android:id="@id/agv"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="375:68" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ay.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_main_splash_0">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a8b"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:visibility="gone"
      android:scaleType="centerCrop"
      android:contentDescription="@null" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/axo"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      android:scaleType="centerCrop"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ba3"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_gravity="end"
      android:paddingLeft="@dimen/ey"
      android:paddingTop="@dimen/lg"
      android:paddingRight="@dimen/ey"
      android:paddingBottom="@dimen/lg"
      android:visibility="gone"
      android:layout_marginTop="@dimen/l2"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5"
      android:paddingHorizontal="@dimen/ey"
      android:paddingVertical="@dimen/lg"
      app:d_radius="@dimen/l6"
      app:drawableType="avb"
      app:solidColor="@color/aq" />
</FrameLayout>
```

## res/layout/az.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_medal_list_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t"
      app:hasRightImg="true"
      app:ivRightImgRes="@mipmap/nb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/eb"
      android:layout_width="@dimen/iz"
      android:layout_height="@dimen/iz"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toStartOf="@id/b1g"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b1g"
      style="@style/p"
      android:layout_width="0dp"
      android:layout_height="@dimen/kk"
      android:textSize="@dimen/zk"
      android:textStyle="bold"
      android:textColor="@color/a9t"
      android:gravity="center_vertical"
      android:text="@string/aaa"
      android:layout_marginStart="@dimen/ls"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/eb"
      app:layout_constraintWidth_max="bgo" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/a12"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="medal_list, tv_wear" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/medal_list"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/gm"
      android:layout_marginTop="@dimen/k9"
      android:layout_marginRight="@dimen/gm"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/gm"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_wear"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kn"
      android:textSize="@dimen/ym"
      android:textColor="@color/a9t"
      android:gravity="center"
      android:layout_marginLeft="@dimen/lb"
      android:layout_marginTop="@dimen/ig"
      android:layout_marginRight="@dimen/lb"
      android:text="@string/bd9"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/lb"
      app:d_radius="@dimen/hg"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/medal_list"
      app:solidColor="@color/a4m" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_background"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el"
      android:layout_marginTop="@dimen/jn"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_wear"
      app:layout_goneMarginTop="@dimen/f5"
      app:leftTopRadius="@dimen/f5"
      app:rightTopRadius="@dimen/f5"
      app:solidColor="@color/cn" />
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:src="@mipmap/n3"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/ayc"
      android:layout_width="match_parent"
      android:layout_height="@dimen/i1"
      android:layout_marginLeft="@dimen/gm"
      android:layout_marginTop="@dimen/io"
      android:layout_marginRight="@dimen/gm"
      android:layout_marginHorizontal="@dimen/gm"
      app:layout_constraintEnd_toEndOf="@id/dt_background"
      app:layout_constraintStart_toStartOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewPager"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginLeft="@dimen/gm"
      android:layout_marginTop="@dimen/f5"
      android:layout_marginRight="@dimen/gm"
      android:layout_marginBottom="@dimen/f5"
      android:layout_marginHorizontal="@dimen/gm"
      android:layout_marginVertical="@dimen/f5"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintEnd_toEndOf="@id/dt_background"
      app:layout_constraintStart_toStartOf="@id/dt_background"
      app:layout_constraintTop_toBottomOf="@id/ayc" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:enabled="false"
    android:gravity="center_vertical"
    android:background="?attr/e" />
```

## res/layout/b0.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_message_setting_0"
    android:background="@color/a9t">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50"
      app:rightTitleColor="@color/a4m"
      app:rightTitleSize="@dimen/gm"
      app:title="@string/bem" />
  <TextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp"
      android:textColor="@color/a8v"
      android:background="@color/jm"
      android:paddingLeft="@dimen/fy"
      android:paddingTop="@dimen/en"
      android:paddingRight="@dimen/fy"
      android:paddingBottom="@dimen/en"
      android:text="@string/abp"
      android:paddingHorizontal="@dimen/fy"
      android:paddingVertical="@dimen/en" />
  <LinearLayout
      android:id="@id/afe"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy"
      android:paddingTop="@dimen/ha"
      android:paddingRight="@dimen/fy"
      android:paddingBottom="@dimen/ha"
      android:paddingHorizontal="@dimen/fy"
      android:paddingVertical="@dimen/ha">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a8u"
        android:text="@string/abm"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/a8f"
        android:layout_width="@dimen/gm"
        android:layout_height="@dimen/gm"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em"
      android:background="@color/mu"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginRight="@dimen/fy"
      android:layout_marginHorizontal="@dimen/fy" />
  <LinearLayout
      android:id="@id/afk"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy"
      android:paddingTop="@dimen/ha"
      android:paddingRight="@dimen/fy"
      android:paddingBottom="@dimen/ha"
      android:paddingHorizontal="@dimen/fy"
      android:paddingVertical="@dimen/ha">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a8u"
        android:text="@string/abo"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/a9w"
        android:layout_width="@dimen/gm"
        android:layout_height="@dimen/gm"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em"
      android:background="@color/mu"
      android:layout_marginLeft="@dimen/fy"
      android:layout_marginRight="@dimen/fy"
      android:layout_marginHorizontal="@dimen/fy" />
  <LinearLayout
      android:id="@id/afj"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy"
      android:paddingTop="@dimen/ha"
      android:paddingRight="@dimen/fy"
      android:paddingBottom="@dimen/ha"
      android:paddingHorizontal="@dimen/fy"
      android:paddingVertical="@dimen/ha">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp"
        android:textColor="@color/a8u"
        android:text="@string/abn"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/iv_follow"
        android:layout_width="@dimen/gm"
        android:layout_height="@dimen/gm"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@color/og"
      android:layout_weight="1" />
</LinearLayout>
```

