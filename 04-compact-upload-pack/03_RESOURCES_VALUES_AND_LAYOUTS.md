# UI Screens, Design Tokens, Themes, Styles, Drawables & Resources (881 total layouts, UI-first order)

> ملاحظة: ملخص نظام التصميم (Visual Design System)، قفل أماكن الشاشات والتبويبات، الثيمات، الأنماط، الألوان، وأشكال Drawable XML والشاشات موضوعة في **أعلى الملف** مع فك رموز `@string/` و`@color/` و`@dimen/` مباشرة.

## Screen Containment & Placement Lock (DO NOT swap tabs, fragments, or dialogs!)
- **`MainActivity`** *(Root Tab Shell)*
  - Hosted Tabs / Child Fragments: `LivePagerFragment`, `MessageListFragment`, `MineFragment`
- **`RoomFrameActivity`**
  - Hosted Tabs / Child Fragments: `LivePreviewFragment`, `AudioRoomDetailFragment`, `VideoRoomMasterDetailFragment`, `VideoRoomSlaveDetailFragment`, `VideoRoomMasterMultiDetailFragment`, `VideoRoomSlaveMultiDetailFragment`, `VideoRoomMasterBiuniqueDetailFragment`, `VideoRoomSlaveBiuniqueDetailFragment`
- **`ThemePreViewActivity`**
  - Hosted Tabs / Child Fragments: `LivePagerFragment`, `MessageListFragment`, `MineFragment`
- **`UserInfoActivity`**
  - Hosted Tabs / Child Fragments: `UserInfoMedalListFragment`, `UserInfoDressUpListFragment`, `UserInfoGiftListFragment`
- **`BillsActivity`**
  - Hosted Tabs / Child Fragments: `BillBaseMvpFragment`
- **`MedalListActivity`**
  - Hosted Tabs / Child Fragments: `MedalListFragment`
- **`RankingChatListActivity`**
  - Hosted Tabs / Child Fragments: `RankingChatListFragment`
- **`SystemPhotoSelectionActivity`**
  - Hosted Tabs / Child Fragments: `SelectionFragment`
- **`VisitorsListActivity`**
  - Hosted Tabs / Child Fragments: `VisitorsListFragment`
- **`RoomSettingsActivity`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`
- **`SendGiftActivity`**
  - Owned Dialogs / BottomSheets: `LuckyDrawDialog`
- **`LivePagerFragment`**
  - Hosted Tabs / Child Fragments: `LivePagerNationStreamFragment`, `LivePagerAttentionStreamFragment`, `LivePagerTagStreamFragment`, `LiveSubPagerFragment`
- **`AudioRoomDetailFragment`**
  - Hosted Tabs / Child Fragments: `AudioPkCreatePkDialogFragment`
  - Owned Dialogs / BottomSheets: `AudioPkCreatePkDialogFragment`, `AudioPkInvitedUserDialog`, `RoomModelMusicModeDialog`, `MovieListDialog`, `AudioPkMatchWaitingDialog`, `RoomModeMusicListDialog`, `MultiMicroApplySettingsDialog`, `AudioPkInviteFriendsListDialog`
- **`LiveSubPagerFragment`**
  - Hosted Tabs / Child Fragments: `LivePagerSubRoomListFragment`
- **`PersonalChatFragment`**
  - Hosted Tabs / Child Fragments: `MessageFragment`
- **`AudioPkCreatePkDialogFragment`**
  - Owned Dialogs / BottomSheets: `AudioPkRankDialog`
- **`BillBaseMvpFragment`**
  - Owned Dialogs / BottomSheets: `BillFilterPopupItemAdapter`
- **`DressUpMallItemFragment`**
  - Owned Dialogs / BottomSheets: `DressUpPreviewUserInfoDialog`
- **`LivePreviewFragment`**
  - Owned Dialogs / BottomSheets: `RoomSelectBackgroundDialog`
- **`MedalListFragment`**
  - Owned Dialogs / BottomSheets: `MedalInfoDetailDialog`
- **`MessageListFragment`**
  - Owned Dialogs / BottomSheets: `CustomAlertDialog`
- **`UserInfoMedalListFragment`**
  - Owned Dialogs / BottomSheets: `MedalInfoDetailDialog`
- **`VideoRoomMasterDetailFragment`**
  - Owned Dialogs / BottomSheets: `PaidLiveListDetailDialog`, `PkPreparedStartSearchDialog`, `PkPreparedStartDialog`, `PaidLiveDetailDialog`, `PaidLivePrepareDialog`, `MicroApplyListDialog`
- **`VideoRoomMasterMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`
- **`VideoRoomSlaveDetailFragment`**
  - Owned Dialogs / BottomSheets: `PaidLiveListDetailDialog`, `PaidLivePrepareDialog`, `PaidLiveDetailDialog`
- **`VideoRoomSlaveMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`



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


## res/values/colors.xml (App Design Tokens First)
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
  <color name="ld">#FFFFD8D8</color>
  <color name="le">#FFFFD90D</color>
  <color name="lf">#FFFFDAA3</color>
  <color name="lg">#FFFFDB87</color>
  <color name="lh">#FFFFDF5F</color>
  <color name="li">#FFFFE181</color>
  <color name="lj">#FFFFE1A1</color>
  <color name="lk">#FFFFE2AA</color>
  <color name="ll">#FFFFE3DE</color>
  <color name="lm">#FFFFE416</color>
  <color name="ln">#FFFFE7B4</color>
  <color name="lo">#FFFFE7BD</color>
  <color name="lp">#FFFFE9FC</color>
  <color name="lq">#FFFFEAC6</color>
  <color name="lr">#FFFFECB0</color>
  <color name="ls">#FFFFECC2</color>
  <color name="lt">#FFFFEDC0</color>
  <color name="lu">#FFFFEED0</color>
  <color name="lv">#FFFFEED1</color>
  <color name="lw">#FFFFEED7</color>
  <color name="lx">#FFFFEF9C</color>
  <color name="ly">#FFFFF1C7</color>
  <color name="lz">#FFFFF2CA</color>
  <color name="m0">#FFFFF2E5</color>
  <color name="m1">#FFFFF3DD</color>
  <color name="m2">#FFFFF4D0</color>
  <color name="m3">#FFFFF4D8</color>
  <color name="m4">#FFFFF598</color>
  <color name="m5">#FFFFF600</color>
  <color name="m6">#FFFFF8ED</color>
  <color name="m7">#FFFFF9EE</color>
  <color name="m8">#FFFFFAE7</color>
  <color name="m9">#FFFFFAED</color>
  <color name="m_">#FFFFFB8E</color>
  <color name="ma">#FFFFFC1E</color>
  <color name="mb">#FFFFFD00</color>
  <color name="mc">#FFFFFFD1</color>
  <color name="md">#FFFFFFF9</color>
  <color name="me">#FFFFFFFC</color>
  <color name="mf">#F7389FFF</color>
  <color name="mg">#FFB160F6</color>
  <color name="mh">#FFB3B3B3</color>
  <color name="mi">#FFECF1F5</color>
  <color name="mj">#FF333333</color>
  <color name="mk">#B3000000</color>
  <color name="ml">#FF333333</color>
  <color name="mm">#FF666666</color>
  <color name="mn">#FF999999</color>
  <color name="mo">#FF0888FF</color>
  <color name="mp">#FFB96A1B</color>
  <color name="mq">#FFC0C1C8</color>
  <color name="mr">#FFD1A070</color>
  <color name="ms">#FFE5E5E5</color>
  <color name="mt">#FFEB6715</color>
  <color name="mu">#FFF5F5F5</color>
  <color name="mv">#FFF6F5F7</color>
  <color name="mw">#FFF7F7F7</color>
  <color name="mx">#FFF8F8F8</color>
  <color name="my">#FF0E00B5</color>
  <color name="mz">#FF2D3A47</color>
  <color name="n0">#FF2B2C40</color>
  <color name="n1">#FF2E2E2E</color>
  <color name="n2">#FF32CF8F</color>
  <color name="n3">#FF3492FF</color>
  <color name="n4">#FF383950</color>
  <color name="n5">#FF3A3A3A</color>
  <color name="n6">#FF555555</color>
  <color name="n7">#FF565656</color>
  <color name="n8">#FF595957</color>
  <color name="n9">#FF717171</color>
  <color name="n_">#FF808080</color>
  <color name="na">#FF8737FF</color>
  <color name="nb">#FF894FFF</color>
  <color name="nc">#FF8C8C8C</color>
  <color name="nd">#FF920934</color>
  <color name="ne">#FF999999</color>
  <color name="nf">#FF9E9E9E</color>
  <color name="ng">#FFF15D49</color>
  <color name="nh">#FFF5F3F6</color>
  <color name="ni">#FFA19F9F</color>
  <color name="nj">#FFA9B0B8</color>
  <color name="nk">#FFABABAB</color>
  <color name="nl">#FFABB4BC</color>
  <color name="nm">#FFADADAD</color>
  <color name="nn">#FFB0B0B0</color>
  <color name="no">#FFB160F6</color>
  <color name="np">#FFB1B1B1</color>
  <color name="nq">#FFB37D13</color>
  <color name="nr">#FFB87A25</color>
  <color name="ns">#FFBD1349</color>
  <color name="nt">#FFCECECE</color>
  <color name="nu">#FFCF891B</color>
  <color name="nv">#FFD4D4D4</color>
  <color name="nw">#FFD6D6D6</color>
  <color name="nx">#FFD8D8D8</color>
  <color name="ny">#FFEDBA6A</color>
  <color name="nz">#FFE1E1EA</color>
  <color name="o0">#FFE35249</color>
  <color name="o1">#FFE8044C</color>
  <color name="o2">#FFEBEBEB</color>
  <color name="o3">#FFECECEC</color>
  <color name="o4">#FFECEEEF</color>
  <color name="o5">#FFEFC225</color>
  <color name="o6">#FFF1F1F1</color>
  <color name="o7">#FFF24861</color>
  <color name="o8">#FFF2F2F2</color>
  <color name="o9">#FFF52863</color>
  <color name="o_">#FFF9D78F</color>
  <color name="oa">#FFFA5A72</color>
  <color name="ob">#FFFA5E70</color>
  <color name="oc">#FFFB5971</color>
  <color name="od">#FFFC6DCE</color>
  <color name="oe">#FFFC7B9B</color>
  <color name="of">#FFFCE190</color>
  <color name="og">#FFFCFCFC</color>
  <color name="oh">#FFFD5D6F</color>
  <color name="oi">#FFFD6C59</color>
  <color name="oj">#FFFDB8C0</color>
  <color name="ok">#FFFDE4B4</color>
  <color name="ol">#FFFE525E</color>
  <color name="om">#FFFE5274</color>
  <color name="on">#FFFED700</color>
  <color name="oo">#FFFEDE32</color>
  <color name="op">#FFFF1269</color>
  <color name="oq">#FFFF3A5E</color>
  <color name="or">#FFFF4746</color>
  <color name="os">#FFFF497C</color>
  <color name="ot">#FFFF4A72</color>
  <color name="ou">#FFFF4D61</color>
  <color name="ov">#FFFF5260</color>
  <color name="ow">#FFFF5284</color>
  <color name="ox">#FFFF5582</color>
  <color name="oy">#FFFF5E54</color>
  <color name="oz">#FFFC66CE</color>
  <color name="p0">#FFFF6988</color>
  <color n
```

## res/values/themes.xml (App & Activity Themes)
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

## res/values/styles.xml (Component Styles)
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
    <item name="xv">@drawable/b9</item>
  </style>
  <style name="ca" parent="dc">
  </style>
  <style name="cb" parent="dr">
  </style>
  <style name="cc" parent="cb">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="cd" parent="de">
  </style>
  <style name="ce" parent="cb">
    <item name="af0">@dimen/a2</item>
    <item name="af1">@dimen/a3</item>
    <item name="af2">@dimen/a4</item>
    <item name="af3">@dimen/a5</item>
  </style>
  <style name="cf" parent="cb">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="cg" parent="qw">
  </style>
  <style name="ch" parent="p8">
  </style>
  <style name="cl" parent="ik">
  </style>
  <style name="cm" parent="cl">
    <item name="hj">?android:attr/textColorPrimary</item>
    <item name="a5s">@style/w2</item>
  </style>
  <style name="cn" parent="il">
    <item name="android:colorForeground">@color/sl</item>
    <item name="android:colorBackground">@color/ai</item>
    <item name="android:textColorPrimary">@color/m</item>
    <item name="android:textColorPrimaryDisableOnly">@color/k</item>
    <item name="android:textColorSecondary">@color/s</item>
    <item name="android:textColorPrimaryInverse">@color/n</item>
    <item name="android:textColorSecondaryInverse">@color/t</item>
    <item name="android:textColorHintInverse">@color/j</item>
    <item name="android:windowBackground">@color/ai</item>
    <item name="android:textColorHighlight">@color/sr</item>
    <item name="android:textColorHint">@color/i</item>
    <item name="android:colorForegroundInverse">@color/sm</item>
    <item name="android:textColorTertiary">@color/s</item>
    <item name="android:textColorTertiaryInverse">@color/t</item>
    <item name="android:colorBackgroundCacheHint">@color/b</item>
    <item name="he">@color/ag</item>
    <item name="hf">@color/b6</item>
    <item name="hi">@color/a7n</item>
    <item name="hj">?android:attr/textColorSecondary</item>
    <item name="id">@color/a8_</item>
    <item name="sl">false</item>
  </style>
  <style name="co" parent="cn">
    <item name="hj">?android:attr/textColorPrimary</item>
    <item name="a5s">@style/w2</item>
  </style>
  <style name="cp" parent="ds">
  </style>
  <style name="cq" parent="cp">
    <item name="android:windowMinWidthMajor">@dimen/a8</item>
    <item name="android:windowMinWidthMinor">@dimen/a9</item>
  </style>
  <style name="cr" parent="im">
    <item name="android:colorForeground">@color/sm</item>
    <item name="android:colorBackground">@color/aj</item>
    <item name="android:textColorPrimary">@color/n</item>
    <item name="android:textColorPrimaryDisableOnly">@color/l</item>
    <item name="android:textColorSecondary">@color/t</item>
    <item name="android:textColorPrimaryInverse">@color/m</item>
    <item name="android:textColorSecondaryInverse">@color/s</item>
    <item name="android:textColorHintInverse">@color/i</item>
    <item name="android:windowBackground">@color/aj</item>
    <item name="android:textColorHighlight">@color/ss</item>
    <item name="android:textColorHint">@color/j</item>
    <item name="android:colorForegroundInverse">@color/sl</item>
    <item name="android:textColorTertiary">@color/t</item>
    <item name="android:textColorTertiaryInverse">@color/s</item>
    <item name="android:textColorPrimaryInverseDisableOnly">@color/k</item>
    <item name="android:colorBackgroundCacheHint">@color/c</item>
    <item name="he">@color/ah</item>
    <item name="hf">@color/b7</item>
    <item name="hi">@color/a7o</item>
    <item name="hj">?android:attr/textColorSecondary</item>
    <item name="id">@color/a8a</item>
    <item name="sl">true</item>
  </style>
  <style name="cw" parent="dh">
    <item name="android:windowBackground">@drawable/jy</item>
  </style>
  <style name="cx" parent="di">
  </style>
  <style name="d0" parent="dj">
  </style>
  <style name="d7" parent="d8">
    <item name="android:colorBackground">@color/rg</item>
    <item name="android:buttonBarButtonStyle">?attr/dr</item>
    <item name="android:timePickerDialogTheme">@style/tk</item>
    <item name="android:datePickerDialogTheme">@style/tk</item>
    <item name="android:contextPopupMenuStyle">@style/a2o</item>
    <item name="f">@style/th</item>
    <item name="g">@dimen/xo</item>
    <item name="i">@style/a0g</item>
    <item name="m">@style/t9</item>
    <item name="a5">@style/a0h</item>
    <item name="a9">@style/a2q</item>
    <item name="ag">@style/tl</item>
    <item name="aw">@style/a0k</item>
    <item name="d2">@style/a12</item>
    <item name="d5">@style/a0t</item>
    <item name="d6">@style/tg</item>
    <item name="dr">@style/a12</item>
    <item name="fe">@style/a1l</item>
    <item name="hd">?attr/i8</item>
    <item name="hk">@color/rh</item>
    <item name="i1">@color/rn</item>
    <item name="i3">@color/ro</item>
    <item name="ny">@style/a1
```

## res/values/dimens.xml (Spacing & Typography)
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
  <dimen name="i2">250dp</dimen>
  <dimen name="i3">253dp</dimen>
  <dimen name="i4">254dp</dimen>
  <dimen name="i5">255dp</dimen>
  <dimen name="i6">256dp</dimen>
  <dimen name="i7">257dp</dimen>
  <dimen name="i8">258dp</dimen>
  <dimen name="i9">259dp</dimen>
  <dimen name="i_">26dp</dimen>
  <dimen name="ia">260dp</dimen>
  <dimen name="ib">261dp</dimen>
  <dimen name="ic">264dp</dimen>
  <dimen name="id">265dp</dimen>
  <dimen name="ie">266dp</dimen>
  <dimen name="if">267dp</dimen>
  <dimen name="ig">27dp</dimen>
  <dimen name="ih">270dp</dimen>
  <dimen name="ii">272dp</dimen>
  <dimen name="ij">273dp</dimen>
  <dimen name="ik">275dp</dimen>
  <dimen name="il">276dp</dimen>
  <dimen name="im">277dp</dimen>
  <dimen name="in">279dp</dimen>
  <dimen name="io">28dp</dimen>
  <dimen name="ip">280dp</dimen>
  <dimen name="iq">282dp</dimen>
  <dimen name="ir">284dp</dimen>
  <dimen name="is">285dp</dimen>
  <dimen name="it">286dp</dimen>
  <dimen name="iu">288dp</dimen>
  <dimen name="iv">29dp</dimen>
  <dimen name="iw">290dp</dimen>
  <dimen name="ix">293dp</dimen>
  <dimen name="iy">3dp</dimen>
  <dimen name="iz">30dp</dimen>
  <dimen name="j0">300dp</dimen>
  <dimen name="j1">303dp</dimen>
  <dimen name="j2">303dp</dimen>
  <dimen name="j3">305dp</dimen>
  <dimen name="j4">309dp</dimen>
  <dimen name="j5">31dp</dimen>
  <dimen name="j6">311dp</dimen>
  <dimen name="j7">312dp</dimen>
  <dimen name="j8">313dp</dimen>
  <dimen name="j9">315dp</dimen>
  <dimen name="j_">319dp</dimen>
  <dimen name="ja">32dp</dimen>
  <dimen name="jb">320dp</dimen>
  <dimen name="jc">322dp</dimen>
  <dimen name="jd">324dp</dimen>
  <dimen name="je">327dp</dimen>
  <dimen name="jf">33dp</dimen>
  <dimen name="jg">331dp</dimen>
  <dimen name="jh">332dp</dimen>
  <dimen name="ji">334dp</dimen>
  <dimen name="jj">335dp</dimen>
  <dimen name="jk">34dp</dimen>
  <dimen name="jl">343dp</dimen>
  <dimen name="jm">345dp</dimen>
  <dimen name="jn">35dp</dimen>
  <dimen name="jo">350dp</dimen>
  <dimen name="jp">351dp</dimen>
  <dimen name="jq">353dp</dimen>
  <dimen name="jr">355dp</dimen>
  <dimen name="js">358dp</dimen>
  <dimen name="jt">359dp</dimen>
  <dimen name="ju">36dp</dimen>
  <dimen name="jv">360dp</dimen>
  <dimen name="jw">366dp</dimen>
  <dimen name="jx">368dp</dimen>
  <dimen name="jy">37dp</dimen>
  <dimen name="jz">374dp</dimen>
  <dimen name="k0">375dp</dimen>
  <dimen name="k1">376dp</dimen>
  <dimen name="k2">38dp</dimen>
  <dimen name="k3">382dp</dimen>
  <dimen name="k4">383dp</dimen>
  <dimen name="k5">387dp</dimen>
  <dimen name="k6">39dp</dimen>
  <dimen name="k7">392dp</dimen>
  <dimen name="k8">396dp</dimen>
  <dimen name="k9">4dp</dimen>
  <dimen name="k_">40dp</dimen>
  <dimen name="ka">400dp</dimen>
  <dimen name="kb">403dp</dimen>
  <dimen name="kc">41dp</dimen>
  <dimen name="kd">412dp</dimen>
  <dimen name="ke">414dp</dimen>
  <dimen name="kf">415dp</dimen>
  <dimen name="kg">416dp</dimen>
  <dimen name="kh">42dp</dimen>
  <dimen name="ki">43dp</dimen>
  <dimen name="kj">44dp</dimen>
  <dimen name="kk">45dp</dimen>
  <dimen name="kl">450dp</dimen>
  <dimen name="km">458dp</dimen>
  <dimen name="kn">46dp</dimen>
  <dimen name="ko">464dp</dimen>
  <dimen name="kp">468dp</dimen>
  <dimen name="kq">47dp</dimen>
  <dimen name="kr">48dp</dimen>
  <dimen name="ks">487dp</dimen>
  <dimen name="kt">49dp</dimen>
  <dimen name="ku">5dp</dimen>
  <dimen name="kv">50dp</dimen>
  <dimen name="kw">503dp</dimen>
  <dimen name="kx">51dp</dimen>
  <dimen name="ky">52dp</dimen>
  <dimen name="kz">53dp</dimen>
  <dimen name="l0">54dp</dimen>
  <dimen name="l1">55dp</dimen>
  <dimen name="l2">56dp</dimen>
  <dimen name="l3">57dp</dimen>
  <dimen name="l4">58dp</dimen>
  <dimen name="l5">59dp</dimen>
  <dimen name="l6">6dp</dimen>
  <dimen name="l7">60dp</dimen>
  <dimen name="l8">61dp</dimen>
  <dimen name="l9">62dp</dimen>
  <dimen name="l_">63dp</dimen>
  <dimen name="la">64dp</dimen>
  <dimen name="lb">65dp</dimen>
  <dimen name="lc">66dp</dimen>
  <dimen name="ld">67dp</dimen>
  <dimen name="le">68dp</dimen>
  <dimen name="lf">69dp</dimen>
  <dimen name="lg">7dp</dimen>
  <dimen name="lh">70dp</dimen>
  <dimen name="li">71dp</dimen>
  <dimen name="lj">72dp</dimen>
  <dimen name="lk">73dp</dimen>
  <dimen name="ll">74dp</dimen>
  <dimen name="lm">75dp</dimen>
  <dimen name="ln">76dp</dimen>
  <dimen name="lo">77dp</dimen>
  <dimen name="lp">78dp</dimen>
  <dimen name="lq">79dp</dimen>
  <dimen name="lr">7.5dp</dimen>
  <dimen name="ls">8dp</dimen>
  <dimen name="lt">80dp</dimen>
  <dimen name="lu">81dp</dimen>
  <dimen name="lv">82dp</dimen>
  <dimen name="lw">83dp</dimen>
  <dimen name="lx">84dp</dimen>
  <dimen name="ly">85dp</dimen>
  <dimen name="lz">86dp</dimen>
  <dimen name="m0">87dp</dimen>
  <dimen name="m1">88dp</dimen>
  <dimen name="m2">9dp</dimen>
  <dimen name="m3">90dp</dimen>
  <dimen name="m4">91dp</dimen>
  <dimen name="m5">92dp</dimen>
  <dimen name="m6">93dp</dimen>
  <dimen name="m7">94dp</dimen>
  <dimen name="m8">95dp</dimen>
  <dimen name="m9">96dp</dimen>
  <dimen name="m_">97dp</dimen>
  <dimen name="ma">98dp</dimen>
  <dimen name="mb">9.5dp</dimen>
  <dimen name="mc">0.5dp</dimen>
  <dimen name="md">8dp</dimen>
  <dimen name="me">0dp</dimen>
  <dimen name="mf">50dp</dimen>
  <dimen name="mg">16sp</dimen>
  <dimen name="mh">0.5dp</dimen>
  <dimen name="mp">3dp</dimen>
  <dimen name="mq">20dp</dimen>
  <dimen name="mr">55dp</dimen>
  <dimen name="ms">15dp</dimen>
  <dimen name="mt">15dp</dimen>
  <dimen name="mu">20dp</dimen>
  <dimen name="mv">800dp</dimen>
  <dimen name="mw">120dp</dimen>
  <dimen name="mx">42dp</dimen>
  <dimen name="my">11dp</dimen>
  <dimen name="mz">10dp</dimen>
  <dimen name="n0">11dp</dimen>
  <dimen name="n1">2dp</dimen>
  <dimen name="n2">21dp</dimen>
  <dimen name="n3">11dp</dimen>
  <dimen name="n4">20dp</dimen>
  <dimen name="n5">320dp</dimen>
  <dimen name="n6">1px</dimen>
  <dimen name="q7">0dp</dimen>
  <dimen name="q8">1dp</dimen>
  <dimen name=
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

## res/color/a4b.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_enabled="true"
      android:color="?attr/i1"
      android:alpha="0.24" />
  <item android:color="@android:color/transparent" />
</selector>
```

## res/color/a4c.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_enabled="true"
      android:color="?attr/i1"
      android:alpha="0.54" />
  <item android:color="?attr/hv" android:alpha="0.12" />
</selector>
```

## res/color/a4d.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_enabled="true"
      android:color="?attr/i1"
      android:alpha="0.24" />
  <item android:color="?attr/hv" android:alpha="0.12" />
</selector>
```

## res/color/a4e.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="true" android:color="?attr/i1" />
  <item android:color="?attr/hv" android:alpha="0.38" />
</selector>
```

## res/color/a4f.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_checked="true"
      android:color="?attr/i1"
      android:alpha="0.24" />
  <item android:color="@android:color/transparent" />
</selector>
```

## App Drawable XMLs (<shape>, <vector>, <gradient>, <selector> — 35 files)

### res/drawable-watch/ai.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="@android:color/black" />
</shape>
```

### res/drawable-watch/gn.xml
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

### res/drawable-watch/gp.xml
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

### res/drawable-watch/gs.xml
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

### res/drawable-xxhdpi/fu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a33"
    android:autoMirrored="true" />
```

### res/drawable-xxhdpi/fv.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a3d"
    android:autoMirrored="true" />
```

### res/drawable-xxhdpi/fx.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<nine-patch
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/a4r"
    android:autoMirrored="true" />
```

### res/drawable/a.xml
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

### res/drawable/a1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ripple xmlns:android="http://schemas.android.com/apk/res/android" android:color="?android:attr/colorControlHighlight" />
```

### res/drawable/a2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_focused="true" android:drawable="@drawable/a8" />
  <item android:state_pressed="true" android:drawable="@drawable/a8" />
  <item android:drawable="@android:color/transparent" />
</selector>
```

### res/drawable/a3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:drawable="@res/0x7f080020" />
  <item android:drawable="@res/0x7f08001f" />
</selector>
```

### res/drawable/a4.xml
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

### res/drawable/a7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/s"
    android:insetRight="@dimen/s"
    android:insetTop="@dimen/t /* 6dp */"
    android:insetBottom="@dimen/t /* 6dp */">
  <ripple android:color="?android:attr/colorControlHighlight">
    <item>
      <selector>
        <item android:state_enabled="false">
          <shape android:shape="0">
            <corners android:radius="@dimen/y /* 2dp */" />
            <solid android:color="?android:attr/colorButtonNormal" />
            <padding
                android:left="@dimen/u /* 8dp */"
                android:top="@dimen/v"
                android:right="@dimen/u /* 8dp */"
                android:bottom="@dimen/v" />
          </shape>
        </item>
        <item>
          <shape android:shape="0">
            <corners android:radius="@dimen/y /* 2dp */" />
            <solid android:color="?android:attr/colorAccent" />
            <padding
                android:left="@dimen/u /* 8dp */"
                android:top="@dimen/v"
                android:right="@dimen/u /* 8dp */"
                android:bottom="@dimen/v" />
          </shape>
        </item>
      </selector>
    </item>
  </ripple>
</inset>
```

### res/drawable/a8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/s"
    android:insetRight="@dimen/s"
    android:insetTop="@dimen/t /* 6dp */"
    android:insetBottom="@dimen/t /* 6dp */">
  <shape android:shape="0">
    <corners android:radius="@dimen/y /* 2dp */" />
    <solid android:color="@android:color/black" />
    <padding
        android:left="@dimen/u /* 8dp */"
        android:top="@dimen/v"
        android:right="@dimen/u /* 8dp */"
        android:bottom="@dimen/v" />
  </shape>
</inset>
```

### res/drawable/a9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:drawable="@res/0x7f080026" />
  <item android:drawable="@res/0x7f080025" />
</selector>
```

### res/drawable/a_.xml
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

### res/drawable/ae.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="@android:color/black" />
</shape>
```

### res/drawable/af.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@android:color/black" />
</shape>
```

### res/drawable/ah.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ripple
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:color="@color/f"
    android:radius="20dp" />
```

### res/drawable/ai.xml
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

### res/drawable/aj.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<inset
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:insetLeft="@dimen/ai /* 4dp */"
    android:insetRight="@dimen/ai /* 4dp */"
    android:insetTop="@dimen/aj /* 10dp */"
    android:insetBottom="@dimen/ah /* 7dp */">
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

### res/drawable/ak.xml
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

### res/drawable/al.xml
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

### res/drawable/am.xml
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

### res/drawable/ao.xml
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

### res/drawable/ap.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:height="24dp"
    android:width="24dp"
    android:autoMirrored="true"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="#ffffffff" android:pathData="M16,1L4,1c-1.1,0 -2,0.9 -2,2v14h2L4,3h12L16,1zM19,5L8,5c-1.1,0 -2,0.9 -2,2v14c0,1.1 0.9,2 2,2h11c1.1,0 2,-0.9 2,-2L21,7c0,-1.1 -0.9,-2 -2,-2zM19,21L8,21L8,7h11v14z" />
</vector>
```

### res/drawable/aq.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:height="24dp"
    android:width="24dp"
    android:autoMirrored="true"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="#ffffffff" android:pathData="M9.64,7.64c0.23,-0.5 0.36,-1.05 0.36,-1.64 0,-2.21 -1.79,-4 -4,-4S2,3.79 2,6s1.79,4 4,4c0.59,0 1.14,-0.13 1.64,-0.36L10,12l-2.36,2.36C7.14,14.13 6.59,14 6,14c-2.21,0 -4,1.79 -4,4s1.79,4 4,4 4,-1.79 4,-4c0,-0.59 -0.13,-1.14 -0.36,-1.64L12,14l7,7h3v-1L9.64,7.64zM6,8c-1.1,0 -2,-0.89 -2,-2s0.9,-2 2,-2 2,0.89 2,2 -0.9,2 -2,2zM6,20c-1.1,0 -2,-0.89 -2,-2s0.9,-2 2,-2 2,0.89 2,2 -0.9,2 -2,2zM12,12.5c-0.28,0 -0.5,-0.22 -0.5,-0.5s0.22,-0.5 0.5,-0.5 0.5,0.22 0.5,0.5 -0.22,0.5 -0.5,0.5zM19,3l-6,6 2,2 7,-7L22,3z" />
</vector>
```

### res/drawable/ar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M12,8c1.1,0 2,-0.9 2,-2s-0.9,-2 -2,-2c-1.1,0 -2,0.9 -2,2S10.9,8 12,8zM12,10c-1.1,0 -2,0.9 -2,2s0.9,2 2,2c1.1,0 2,-0.9 2,-2S13.1,10 12,10zM12,16c-1.1,0 -2,0.9 -2,2s0.9,2 2,2c1.1,0 2,-0.9 2,-2S13.1,16 12,16z" />
</vector>
```

### res/drawable/as.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="#ffffffff" android:pathData="M19,2h-4.18C14.4,0.84 13.3,0 12,0c-1.3,0 -2.4,0.84 -2.82,2L5,2c-1.1,0 -2,0.9 -2,2v16c0,1.1 0.9,2 2,2h14c1.1,0 2,-0.9 2,-2L21,4c0,-1.1 -0.9,-2 -2,-2zM12,2c0.55,0 1,0.45 1,1s-0.45,1 -1,1 -1,-0.45 -1,-1 0.45,-1 1,-1zM19,20L5,20L5,4h2v3h10L17,4h2v16z" />
</vector>
```

### res/drawable/at.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="#ffffffff" android:pathData="M3,5h2L5,3c-1.1,0 -2,0.9 -2,2zM3,13h2v-2L3,11v2zM7,21h2v-2L7,19v2zM3,9h2L5,7L3,7v2zM13,3h-2v2h2L13,3zM19,3v2h2c0,-1.1 -0.9,-2 -2,-2zM5,21v-2L3,19c0,1.1 0.9,2 2,2zM3,17h2v-2L3,15v2zM9,3L7,3v2h2L9,3zM11,21h2v-2h-2v2zM19,13h2v-2h-2v2zM19,21c1.1,0 2,-0.9 2,-2h-2v2zM19,9h2L21,7h-2v2zM19,17h2v-2h-2v2zM15,21h2v-2h-2v2zM15,5h2L17,3h-2v2zM7,17h10L17,7L7,7v10zM9,9h6v6L9,15L9,9z" />
</vector>
```

### res/drawable/au.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="#ffffffff" android:pathData="M18,16.08c-0.76,0 -1.44,0.3 -1.96,0.77L8.91,12.7c0.05,-0.23 0.09,-0.46 0.09,-0.7s-0.04,-0.47 -0.09,-0.7l7.05,-4.11c0.54,0.5 1.25,0.81 2.04,0.81 1.66,0 3,-1.34 3,-3s-1.34,-3 -3,-3 -3,1.34 -3,3c0,0.24 0.04,0.47 0.09,0.7L8.04,9.81C7.5,9.31 6.79,9 6,9c-1.66,0 -3,1.34 -3,3s1.34,3 3,3c0.79,0 1.5,-0.31 2.04,-0.81l7.12,4.16c-0.05,0.21 -0.08,0.43 -0.08,0.65 0,1.61 1.31,2.92 2.92,2.92 1.61,0 2.92,-1.31 2.92,-2.92s-1.31,-2.92 -2.92,-2.92z" />
</vector>
```

### res/drawable/av.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M15.5,14l-0.8,0l-0.3,-0.3c1,-1.1 1.6,-2.6 1.6,-4.2C16,5.9 13.1,3 9.5,3C5.9,3 3,5.9 3,9.5S5.9,16 9.5,16c1.6,0 3.1,-0.6 4.2,-1.6l0.3,0.3l0,0.8l5,5l1.5,-1.5L15.5,14zM9.5,14C7,14 5,12 5,9.5S7,5 9.5,5C12,5 14,7 14,9.5S12,14 9.5,14z" />
</vector>
```

### res/drawable/aw.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<vector
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:tint="?attr/hj"
    android:height="24dp"
    android:width="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
  <path android:fillColor="@android:color/black" android:pathData="M12,14c1.7,0 3,-1.3 3,-3l0,-6c0,-1.7 -1.3,-3 -3,-3c-1.7,0 -3,1.3 -3,3l0,6C9,12.7 10.3,14 12,14zM17.299999,11c0,3 -2.5,5.1 -5.3,5.1c-2.8,0 -5.3,-2.1 -5.3,-5.1L5,11c0,3.4 2.7,6.2 6,6.7L11,21l2,0l0,-3.3c3.3,-0.5 6,-3.3 6,-6.7L17.299999,11.000001z" />
</vector>
```

### res/drawable/ax.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_focused="true"
      android:state_enabled="false"
      android:state_pressed="true"
      android:drawable="@res/0x7f080046" />
  <item
      android:state_focused="true"
      android:state_enabled="false"
      android:drawable="@res/0x7f080046" />
  <item
      android:state_focused="true"
      android:state_pressed="true"
      android:drawable="@drawable/b5" />
  <item
      android:state_focused="false"
      android:state_pressed="true"
      android:drawable="@drawable/b5" />
  <item android:state_focused="true" android:drawable="@res/0x7f080040" />
  <item android:drawable="@android:color/transparent" />
</selector>
```

### res/drawable/ay.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_focused="true"
      android:state_enabled="false"
      android:state_pressed="true"
      android:drawable="@res/0x7f080047" />
  <item
      android:state_focused="true"
      android:state_enabled="false"
      android:drawable="@res/0x7f080047" />
  <item
      android:state_focused="true"
      android:state_pressed="true"
      android:drawable="@drawable/b6" />
  <item
      android:state_focused="false"
      android:state_pressed="true"
      android:drawable="@drawable/b6" />
  <item android:state_focused="true" android:drawable="@res/0x7f080040" />
  <item android:drawable="@android:color/transparent" />
</selector>
```

## res/layout-land/r_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.button.MaterialButtonToggleGroup
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/ahb"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:visibility="gone"
    app:checkedButton="@id/ah_"
    app:selectionRequired="true"
    app:singleSelection="true">
  <Button
      android:id="@id/ah_"
      style="?attr/z6"
      android:layout_width="0dp"
      android:text="@string/aa3 /* "AM" */"
      android:layout_weight="1"
      android:insetTop="4dp"
      android:insetBottom="4dp" />
  <Button
      android:id="@id/aha"
      style="?attr/z6"
      android:layout_width="0dp"
      android:text="@string/aa7 /* "PM" */"
      android:layout_weight="1"
      android:insetTop="4dp"
      android:insetBottom="4dp" />
</com.google.android.material.button.MaterialButtonToggleGroup>
```

## res/layout-land/rg.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/ahj"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/a17"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal"
      app:layout_constraintGuide_begin="16dp" />
  <include
      android:id="@id/ah7"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="4dp"
      app:layout_constraintBottom_toTopOf="@id/ahb"
      app:layout_constraintLeft_toLeftOf="ani"
      app:layout_constraintTop_toTopOf="@id/a17"
      app:layout_constraintVertical_chainStyle="ane"
      layout="@layout/r7" />
  <include
      android:id="@id/ahb"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_marginTop="12dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintLeft_toLeftOf="@id/ah7"
      app:layout_constraintRight_toRightOf="@id/ah7"
      app:layout_constraintTop_toBottomOf="@id/ah7"
      app:layout_constraintVertical_chainStyle="ane"
      layout="@layout/r_" />
  <com.google.android.material.timepicker.ClockFaceView
      android:id="@id/ah8"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/cj /* 64dp */"
      app:layout_constraintStart_toEndOf="@id/ah7"
      app:layout_constraintTop_toTopOf="ani" />
</merge>
```

## res/layout-land/s9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="match_parent">
  <LinearLayout
      android:id="@id/ak6"
      style="?attr/ze"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="start"
      android:orientation="vertical"
      android:paddingLeft="@dimen/u5 /* 12dp */"
      android:paddingRight="@dimen/u5 /* 12dp */"
      android:paddingBottom="@dimen/u5 /* 12dp */"
      android:paddingStart="@dimen/u5 /* 12dp */"
      android:paddingEnd="@dimen/u5 /* 12dp */">
    <FrameLayout
        android:id="@id/ak8"
        android:layout_width="@dimen/ud /* 0dp */"
        android:layout_height="0dp"
        android:paddingLeft="@dimen/ua /* 12dp */"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:layout_weight="1"
        android:paddingStart="@dimen/ua /* 12dp */">
      <include layout="@layout/sb" />
      <include layout="@layout/sa" />
    </FrameLayout>
    <include layout="@layout/sc" />
  </LinearLayout>
  <View
      style="?attr/zd"
      android:layout_width="@dimen/u7 /* 1dp */"
      android:layout_height="match_parent"
      android:layout_gravity="end" />
</merge>
```

## res/layout-ldrtl/rd.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:baselineAligned="false"
    android:layoutDirection="0"
    app:layout_constraintLeft_toLeftOf="ani"
    app:layout_constraintRight_toRightOf="ani"
    app:layout_constraintTop_toTopOf="ani">
  <include
      android:id="@id/ahb"
      android:layout_width="@dimen/rr /* 52dp */"
      android:layout_height="@dimen/rp /* 96dp */"
      android:layout_marginStart="0dp"
      android:layout_marginEnd="@dimen/rq /* 12dp */"
      layout="@layout/r9" />
  <include layout="@layout/ri" />
</LinearLayout>
```

## res/layout-sw600dp/ch.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/wl"
    android:theme="@style/rm"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom|center_horizontal"
    class="com.google.android.material.snackbar.Snackbar$SnackbarLayout" />
```

## res/layout-sw600dp/s3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/a7d"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom|center_horizontal"
    class="com.google.android.material.snackbar.Snackbar$SnackbarLayout" />
```

## res/layout-v26/rx.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.datepicker.MaterialCalendarGridView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/ajg"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center"
    android:addStatesFromChildren="false"
    android:descendantFocusability="1"
    android:listSelector="@android:color/transparent"
    android:horizontalSpacing="@dimen/uf /* 2dp */"
    android:verticalSpacing="@dimen/ug /* 0dp */"
    android:defaultFocusHighlightEnabled="false" />
```

## res/layout-v26/x.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarOverlayLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/r7"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/u" />
  <androidx.appcompat.widget.ActionBarContainer
      android:id="@id/bt"
      style="?attr/i"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="top"
      android:layout_alignParentTop="true"
      android:touchscreenBlocksFocus="true"
      android:keyboardNavigationCluster="true">
    <androidx.appcompat.widget.Toolbar
        android:id="@id/br"
        style="?attr/aci"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:navigationContentDescription="@string/c /* "Navigate up" */" />
    <androidx.appcompat.widget.ActionBarContextView
        android:id="@id/c0"
        style="?attr/a5"
        android:theme="?attr/a6"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:visibility="gone" />
  </androidx.appcompat.widget.ActionBarContainer>
</androidx.appcompat.widget.ActionBarOverlayLayout>
```

## res/layout-watch/i.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ButtonBarLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/lw"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="bottom"
    android:orientation="horizontal"
    android:paddingLeft="12dp"
    android:paddingTop="4dp"
    android:paddingRight="12dp"
    android:paddingBottom="4dp"
    android:layoutDirection="3">
  <Button
      android:id="@android:id/button3"
      style="?attr/dt"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_weight="1" />
  <Button
      android:id="@android:id/button2"
      style="?attr/ds"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_weight="1" />
  <Button
      android:id="@android:id/button1"
      style="?attr/du"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_weight="1" />
</androidx.appcompat.widget.ButtonBarLayout>
```

## res/layout-watch/k.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/b26"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="top|center_horizontal"
    android:orientation="vertical">
  <LinearLayout
      android:id="@id/b1w"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_horizontal"
      android:orientation="vertical"
      android:layout_marginTop="24dp">
    <ImageView
        android:id="@android:id/icon"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center_horizontal"
        android:adjustViewBounds="true"
        android:maxWidth="24dp"
        android:maxHeight="24dp" />
    <androidx.appcompat.widget.DialogTitle
        android:id="@id/cl"
        style="?android:attr/windowTitleStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center" />
  </LinearLayout>
  <android.widget.Space
      android:id="@id/b1h"
      android:layout_width="match_parent"
      android:layout_height="@dimen/ab /* 8dp */"
      android:visibility="gone" />
</LinearLayout>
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
      android:layout_marginTop="@dimen/m /* -3dp */"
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
    app:paddingBottomNoButtons="@dimen/a6 /* 8dp */"
    app:paddingTopNoTitle="@dimen/a7 /* 8dp */"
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
      android:paddingLeft="@dimen/zs /* 16dp */"
      android:paddingTop="@dimen/zw /* 6.5dp */"
      android:paddingRight="@dimen/zs /* 16dp */"
      android:paddingBottom="@dimen/zw /* 6.5dp */"
      android:layout_margin="@dimen/zt /* 8dp */"
      android:maxWidth="256dp"
      android:maxLines="3"
      android:paddingStart="@dimen/zs /* 16dp */"
      android:paddingEnd="@dimen/zs /* 16dp */" />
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
      app:title="@string/bao /* "About Dika" */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a66"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/eo /* 100dp */"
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
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/gt /* 19dp */"
      android:layout_below="@id/a66"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/am"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zj /* 17sp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/ff /* 13dp */"
      android:text="@string/bv /* "Dika" */"
      android:layout_below="@id/be0"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_horizontal"
      android:layout_gravity="bottom|center_horizontal"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:text="@string/a2 /* "Dika Technology Co., Ltd." */"
      android:layout_alignParentBottom="true"
      android:layout_centerHorizontal="true"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */" />
</RelativeLayout>
```

## res/layout/a3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lx /* 84dp */">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/akk"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="start"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/dz"
      app:layout_constraintEnd_toStartOf="@id/r9"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/dz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/ku /* 5dp */"
      android:maxWidth="@dimen/fz /* 150dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/akk" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b5f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/dz"
      app:layout_constraintStart_toEndOf="@id/dz"
      app:layout_constraintTop_toTopOf="@id/dz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/r9"
      android:layout_width="@dimen/kj /* 44dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/zv"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/d0 /* #33979797 */"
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
      app:title="@string/ig /* "Bill" */" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_ /* 40dp */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/mu /* #FFF5F5F5 */" />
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
    android:background="@color/jm /* #FFF6F5F7 */">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_marginTop="@dimen/kz /* 53dp */"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp /* 14dp */"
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
      android:layout_width="@dimen/l_ /* 63dp */"
      android:layout_height="@dimen/l_ /* 63dp */"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:text="@string/im /* "Binding mobile number" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj /* 72dp */"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/kh /* 42dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8 /* 16dp */"
      android:paddingEnd="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@null"
      android:hint="@string/a3t /* "Please enter phone number" */"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:autofillHints="@string/a3t /* "Please enter phone number" */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t3"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy"
      app:solidColor="@color/qo /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/nx"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:gravity="center_vertical"
      android:background="@null"
      android:hint="@string/aos /* "Please enter code" */"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="number"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      android:autofillHints="@string/aos /* "Please enter code" */"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toStartOf="@id/ny"
      app:layout_constraintStart_toStartOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ny"
      android:layout_width="0dp"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/iy /* 3dp */"
      android:paddingRight="@dimen/iy /* 3dp */"
      android:text="@string/b5l /* "Send" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      android:paddingHorizontal="@dimen/iy /* 3dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toEndOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3"
      app:layout_constraintWidth_min="@dimen/l4 /* 58dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/jr"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:enabled="false"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3 /* 57dp */"
      android:layout_marginRight="@dimen/l3 /* 57dp */"
      android:layout_marginBottom="@dimen/gk /* 175dp */"
      android:text="@string/tb /* "Confirm binding" */"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3 /* 57dp */"
      app:d_radius="@dimen/hu /* 24dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/ia /* 260dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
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
      app:title="@string/bv /* "Dika" */" />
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
    android:background="@color/jm /* #FFF6F5F7 */">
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
      android:layout_width="@dimen/l_ /* 63dp */"
      android:layout_height="@dimen/l_ /* 63dp */"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:text="@string/op /* "complete information" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj /* 72dp */"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <ImageView
      android:id="@id/b7n"
      android:layout_width="@dimen/m7 /* 94dp */"
      android:layout_height="@dimen/m7 /* 94dp */"
      android:layout_marginTop="@dimen/ki /* 43dp */"
      android:src="@drawable/i_"
      app:layout_constraintEnd_toStartOf="@id/b5y"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/b7m"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:gravity="center"
      android:layout_marginTop="@dimen/m2 /* 9dp */"
      android:text="@string/wy /* "male" */"
      android:drawablePadding="@dimen/l6 /* 6dp */"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/iv"
      app:layout_constraintEnd_toEndOf="@id/b7n"
      app:layout_constraintStart_toStartOf="@id/b7n"
      app:layout_constraintTop_toBottomOf="@id/b7n"
      app:text_color_normal="@color/a8v /* #FF8E899A */"
      app:text_color_selected="@color/bo /* #FF15073F */" />
  <ImageView
      android:id="@id/b5y"
      android:layout_width="@dimen/m7 /* 94dp */"
      android:layout_height="@dimen/m7 /* 94dp */"
      android:src="@drawable/hz"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/b7n"
      app:layout_constraintTop_toTopOf="@id/b7n" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/b5x"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:gravity="center"
      android:layout_marginTop="@dimen/m2 /* 9dp */"
      android:text="@string/wx /* "female" */"
      android:drawablePadding="@dimen/l6 /* 6dp */"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/iv"
      app:layout_constraintEnd_toEndOf="@id/b5y"
      app:layout_constraintStart_toStartOf="@id/b5y"
      app:layout_constraintTop_toBottomOf="@id/b5y"
      app:text_color_normal="@color/a8v /* #FF8E899A */"
      app:text_color_selected="@color/bo /* #FF15073F */" />
  <com.ruffian.library.widget.REditText
      android:id="@id/tp"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:ellipsize="end"
      android:gravity="center_vertical"
      android:paddingLeft="12dp"
      android:paddingTop="8dp"
      android:paddingRight="12dp"
      android:paddingBottom="8dp"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/l4 /* 58dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:hint="@string/ahn /* "Nickname" */"
      android:maxLines="1"
      android:maxLength="200"
      android:inputType="text"
      android:imeOptions="actionSend"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      android:paddingHorizontal="12dp"
      android:paddingVertical="8dp"
      app:background_normal="@color/qo /* #FFFFFFFF */"
      app:corner_radius="29dp"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b5x" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t5"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:enabled="false"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3 /* 57dp */"
      android:layout_marginTop="@dimen/eo /* 100dp */"
      android:layout_marginRight="@dimen/l3 /* 57dp */"
      android:text="@string/os /* "Confirm" */"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3 /* 57dp */"
      app:d_radius="@dimen/hu /* 24dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tp"
      app:layout_constraintWidth_max="@dimen/ia /* 260dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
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
      app:title="@string/r0 /* "Customize theme" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <View
          android:id="@id/bei"
          android:layout_width="match_parent"
          android:layout_height="@dimen/ho /* 230dp */"
          android:background="@drawable/qt"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/iz /* 30dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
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
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:gravity="center"
          android:layout_marginLeft="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ff /* 13dp */"
          android:layout_marginRight="@dimen/iz /* 30dp */"
          android:text="@string/bdz /* "Choose your theme" */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/iz /* 30dp */"
          app:layout_constraintBottom_toBottomOf="@id/bei"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/iv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/abb"
          android:layout_width="@dimen/i2 /* 250dp */"
          android:layout_height="445dp"
          android:visibility="gone"
          android:layout_marginTop="@dimen/iz /* 30dp */"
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
          app:layout_goneMarginTop="@dimen/ia /* 260dp */" />
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/bby"
          android:layout_width="match_parent"
          android:layout_height="@dimen/kv /* 50dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_marginLeft="@dimen/i1 /* 25dp */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:layout_marginRight="@dimen/i1 /* 25dp */"
          android:layout_marginHorizontal="@dimen/i1 /* 25dp */"
          app:d_radius="@dimen/i1 /* 25dp */"
          app:drawableType="avb"
          app:layout_constraintTop_toBottomOf="@id/awf"
          app:solidColor="@color/a4m /* #FF7D53FF */" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bc0"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/zg /* 14sp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:text="@string/bdh /* "Upload" */"
          app:layout_constraintBottom_toTopOf="@id/bbz"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toTopOf="@id/bby"
          app:layout_constraintVertical_chainStyle="ane" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bbz"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:gravity="center"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:drawablePadding="@dimen/k9 /* 4dp */"
          android:drawableStart="@mipmap/kg"
          app:layout_constraintBottom_toBottomOf="@id/bby"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toBottomOf="@id/bc0" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_rule_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/h5 /* 20dp */"
          android:textStyle="bold"
          android:textColor="@color/a4m /* #FF7D53FF */"
          android:layout_marginTop="@dimen/hu /* 24dp */"
          android:text="@string/bdr /* "How to upload theme" */"
          android:drawablePadding="@dimen/ku /* 5dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/bby" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_first"
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/iz /* 30dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5i"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/tv_rule_title" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b61"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bdl /* "Choose Image" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toTopOf="@id/iv_first" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_first"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdm /* "Please choose the image you wish to upload" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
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
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5l"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/f4" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_u"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bdp /* "Upload Image" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_constraintTop_toTopOf="@id/iv_second" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_second"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdq /* "Choose the image to upload, this operation will confirm gold coins deduction." */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_constraintTop_toBottomOf="@id/b_u" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/f7"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="iv"
          app:constraint_referenced_ids="iv_second,hint_second" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_third"
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5m"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/f7" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bao"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bds /* "Review in progress" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_third"
          app:layout_constraintTop_toTopOf="@id/iv_third" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_third"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdt"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app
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
      app:title="@string/bv /* "Dika" */" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bf4"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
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
      app:title="@string/bv /* "Dika" */" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avg"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:text="@string/akd /* "Open" */"
      android:textAllCaps="false"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.airbnb.lottie.LottieAnimationView
      android:id="@id/ag5"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="@dimen/lh /* 70dp */"
      android:layout_marginTop="@dimen/lh /* 70dp */"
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
      app:title="@string/bv /* "Dika" */" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avg"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:text="@string/akd /* "Open" */"
      android:textAllCaps="false"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/avi"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/kv /* 50dp */"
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
      app:barBackColor="@color/a8t /* #00000000 */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/sc /* "Mall" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abu"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:src="@mipmap/a5c"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toStartOf="@id/aaa" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aaa"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:src="@mipmap/a5b"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.dika.mobile.room.avroom.widget.micro.SvgaMicroWaveView
      android:id="@id/bfu"
      android:layout_width="@dimen/g9 /* 160dp */"
      android:layout_height="@dimen/g9 /* 160dp */"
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
      android:layout_width="@dimen/fm /* 136dp */"
      android:layout_height="@dimen/fm /* 136dp */"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:angle="af"
      app:drawableType="avb"
      app:endColor="#ff441cc1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f"
      app:startColor="#ff220b68" />
  <com.tongdaxing.erban.libcommon.widget.GradientBgView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:gbv_angle="af"
      app:gbv_borderWidth="@dimen/h4 /* 2dp */"
      app:gbv_endColor="@color/a8t /* #00000000 */"
      app:gbv_startColor="#ffab92f7"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_f"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/ey /* 11dp */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/ey /* 11dp */"
      android:src="@mipmap/mi"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      android:layout_marginHorizontal="@dimen/ey /* 11dp */"
      app:layout_constraintTop_toBottomOf="@id/bfu" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiz"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_marginLeft="@dimen/lt /* 80dp */"
      android:layout_marginRight="@dimen/lt /* 80dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      android:layout_marginHorizontal="@dimen/lt /* 80dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_f"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg6"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/i1 /* 25dp */"
      android:layout_marginTop="@dimen/f5 /* 12dp */"
      android:layout_marginRight="@dimen/i1 /* 25dp */"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/i1 /* 25dp */"
      app:layout_constraintBottom_toTopOf="@id/afi"
      app:layout_constraintTop_toBottomOf="@id/aiz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/afi"
      android:layout_width="match_parent"
      android:layout_height="@dimen/le /* 68dp */"
      android:src="@mipmap/j6"
      android:scaleType="fitXY"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b49"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/yl /* 14sp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/fy /* 15dp */"
      app:drawableStartCompat="@mipmap/j7"
      app:layout_constraintBottom_toBottomOf="@id/afi"
      app:layout_constraintStart_toStartOf="@id/afi"
      app:layout_constraintTop_toTopOf="@id/afi" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/zx"
      android:layout_width="@dimen/m9 /* 96dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/lj /* #FFFFE1A1 */"
      android:gravity="center"
      android:background="@mipmap/af"
      android:text="@string/b60 /* "Send" */"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/afi"
      app:layout_constraintEnd_toStartOf="@id/m0"
      app:layout_constraintTop_toTopOf="@id/afi" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/m0"
      android:layout_width="@dimen/m9 /* 96dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/f8 /* #FF370D00 */"
      android:ellipsize="end"
      android:gravity="center"
      android:background="@mipmap/ae"
      android:text="@string/ks /* "Buy" */"
      android:lines="1"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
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
      app:barBackColor="@color/a8t /* #00000000 */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/b75 /* "Mine" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:angle="af"
      app:drawableType="avb"
      app:endColor="#ff441cc1"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f"
      app:startColor="#ff220b68" />
  <com.tongdaxing.erban.libcommon.widget.GradientBgView
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:gbv_angle="af"
      app:gbv_borderWidth="@dimen/h4 /* 2dp */"
      app:gbv_endColor="@color/a8t /* #00000000 */"
      app:gbv_startColor="#ffab92f7"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_f"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/ey /* 11dp */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/ey /* 11dp */"
      android:src="@mipmap/mi"
      android:scaleType="fitXY"
      android:adjustViewBounds="true"
      android:layout_marginHorizontal="@dimen/ey /* 11dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/aiz"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_marginLeft="@dimen/lt /* 80dp */"
      android:layout_marginRight="@dimen/lt /* 80dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      android:layout_marginHorizontal="@dimen/lt /* 80dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_f"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_f" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg6"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/i1 /* 25dp */"
      android:layout_marginTop="@dimen/f5 /* 12dp */"
      android:layout_marginRight="@dimen/i1 /* 25dp */"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/i1 /* 25dp */"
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
      app:rightTitleSize="@dimen/g8 /* 16dp */"
      app:title="@string/b6m /* "Feedback" */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="18sp"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:padding="16dp"
      android:text="@string/ut /* "Feedback content" */"
      android:textDirection="locale" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/tw"
      android:layout_width="match_parent"
      android:layout_height="140dp"
      android:textSize="@dimen/zg /* 14sp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:textColorHint="@color/a8v /* #FF8E899A */"
      android:gravity="start"
      android:background="@drawable/cr"
      android:padding="@dimen/fy /* 15dp */"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:hint="@string/uu /* "Please describe your problem and situation in detail, thank you for your valuable comments.." */"
      android:inputType="text|textMultiLine"
      android:textDirection="locale"
      android:autofillHints="@string/uu /* "Please describe your problem and situation in detail, thank you for your valuable comments.." */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/jw"
      style="?android:attr/borderlessButtonStyle"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/zh /* 15sp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="15dp"
      android:layout_marginTop="@dimen/kv /* 50dp */"
      android:layout_marginRight="15dp"
      android:text="@string/b8e /* "Submit" */"
      android:textAllCaps="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="15dp"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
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
      app:title="@string/vh /* "Event" */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hl"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kh /* 42dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/ha /* 21dp */"
      app:drawableType="avb"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <View
      android:id="@id/hm"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju /* 36dp */"
      android:background="@drawable/e3"
      android:visibility="invisible"
      android:layout_marginLeft="@dimen/iy /* 3dp */"
      android:layout_marginRight="@dimen/iy /* 3dp */"
      android:layout_marginHorizontal="@dimen/iy /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toStartOf="@id/hn"
      app:layout_constraintStart_toStartOf="@id/hl"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <View
      android:id="@id/hn"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju /* 36dp */"
      android:background="@drawable/e3"
      android:visibility="invisible"
      android:layout_marginLeft="@dimen/iy /* 3dp */"
      android:layout_marginRight="@dimen/iy /* 3dp */"
      android:layout_marginHorizontal="@dimen/iy /* 3dp */"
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
      android:layout_height="@dimen/ju /* 36dp */"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/iy /* 3dp */"
      android:layout_marginRight="@dimen/iy /* 3dp */"
      android:text="@string/vq /* "Permanent" */"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/iy /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toStartOf="@id/hn"
      app:layout_constraintStart_toStartOf="@id/hl"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bak"
      android:layout_width="0dp"
      android:layout_height="@dimen/ju /* 36dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/iy /* 3dp */"
      android:layout_marginRight="@dimen/iy /* 3dp */"
      android:text="@string/vr /* "Limited" */"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/iy /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/hl"
      app:layout_constraintEnd_toEndOf="@id/hl"
      app:layout_constraintStart_toEndOf="@id/hm"
      app:layout_constraintTop_toTopOf="@id/hl" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bfy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginTop="@dimen/gg /* 17dp */"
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
    android:background="@color/jm /* #FFF6F5F7 */">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_marginTop="@dimen/kz /* 53dp */"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp /* 14dp */"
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
      android:layout_width="@dimen/l_ /* 63dp */"
      android:layout_height="@dimen/l_ /* 63dp */"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:text="@string/w3 /* "Forget password" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj /* 72dp */"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/kh /* 42dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8 /* 16dp */"
      android:paddingEnd="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@null"
      android:hint="@string/a3t /* "Please enter phone number" */"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:autofillHints="@string/a3t /* "Please enter phone number" */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t3"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy"
      app:solidColor="@color/qo /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/nx"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@null"
      android:hint="@string/aos /* "Please enter code" */"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="number"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      android:autofillHints="@string/aos /* "Please enter code" */"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toStartOf="@id/ny"
      app:layout_constraintStart_toStartOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ny"
      android:layout_width="0dp"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/iy /* 3dp */"
      android:paddingRight="@dimen/iy /* 3dp */"
      android:text="@string/b5l /* "Send" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      android:paddingHorizontal="@dimen/iy /* 3dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toEndOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3"
      app:layout_constraintWidth_min="@dimen/l4 /* 58dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/uk"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@drawable/r3"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/gm /* 18dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:hint="@string/aon /* "Please input new password" */"
      android:maxLines="1"
      android:maxLength="12"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="textPassword"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/t3" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ul"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@drawable/r3"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/gm /* 18dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:hint="@string/ou /* "Enter your password again" */"
      android:maxLines="1"
      android:maxLength="12"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="textPassword"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/uk" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ki"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:enabled="false"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3 /* 57dp */"
      android:layout_marginRight="@dimen/l3 /* 57dp */"
      android:layout_marginBottom="@dimen/gk /* 175dp */"
      android:text="@string/aw0 /* "Reset Password" */"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3 /* 57dp */"
      app:d_radius="@dimen/hu /* 24dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/ia /* 260dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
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
      app:title="@string/v6 /* "Server Broadcast" */" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/a6h"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:layout_marginBottom="@dimen/l6 /* 6dp */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/mu /* #FFF5F5F5 */" />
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
      app:title="@string/v8 /* "Record" */" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/a6h"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:layout_marginBottom="@dimen/l6 /* 6dp */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/mu /* #FFF5F5F5 */" />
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
    android:layout_height="@dimen/lt /* 80dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a5o"
      android:layout_width="@dimen/kv /* 50dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:layout_gravity="start|center_vertical"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/fy /* 15dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b7c"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:ellipsize="end"
      android:gravity="start"
      android:layout_gravity="start|center_vertical"
      android:maxWidth="@dimen/fz /* 150dp */"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/lt /* 80dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/lt"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zf /* 13sp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_gravity="end|center_vertical"
      android:paddingLeft="@dimen/gm /* 18dp */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingRight="@dimen/gm /* 18dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:text="@string/yh /* "Send" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      android:paddingHorizontal="@dimen/gm /* 18dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/fy /* 15dp */"
      app:drawableType="avb"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <View
      android:id="@id/b28"
      android:layout_width="match_parent"
      android:layout_height="1px"
      android:layout_gravity="bottom"
      android:background="#fff5f5f5"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */" />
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
    android:paddingLeft="@dimen/f5 /* 12dp */"
    android:paddingRight="@dimen/f5 /* 12dp */"
    android:paddingBottom="@dimen/fp /* 14dp */"
    android:animateLayoutChanges="true"
    android:paddingHorizontal="@dimen/f5 /* 12dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a7v"
      android:layout_width="@dimen/ky /* 52dp */"
      android:layout_height="@dimen/ky /* 52dp */"
      android:layout_marginTop="@dimen/ku /* 5dp */"
      android:scaleType="centerInside"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b6x"
      android:layout_width="@dimen/la /* 64dp */"
      android:layout_height="@dimen/la /* 64dp */"
      android:visibility="gone"
      android:layout_centerHorizontal="true"
      app:d_radius="@dimen/l6 /* 6dp */"
      app:drawableType="avb"
      app:solidColor="@color/am /* #1A000000 */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a_k"
      android:layout_width="@dimen/fp /* 14dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/i1 /* 25dp */"
      android:src="@mipmap/kf"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/zq"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textStyle="bold"
      android:textColor="@color/a7y"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/lh /* 70dp */"
      android:lines="1"
      android:textDirection="locale" />
  <androidx.appcompat.widget.AppCompatCheckBox
      android:id="@id/nf"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:background="@null"
      android:padding="@dimen/el /* 0dp */"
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
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/mp /* #FFB96A1B */"
      app:rightTitleSize="@dimen/gm /* 18dp */"
      app:title="@string/asn /* "Gift received" */"
      app:titleColor="@color/c6 /* #FF333333 */"
      app:titleSize="@dimen/gm /* 18dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b6o"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:layout_marginTop="@dimen/f5 /* 12dp */"
      android:text="@string/yq /* "You can choose to hide gifts that are only visible to you and not to other users." */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintEnd_toStartOf="@id/ne"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatCheckBox
      android:id="@id/ne"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="#ffffc71f"
      android:background="@null"
      android:button="@drawable/qa"
      android:text="@string/yo /* "All hide" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingStart="@dimen/ku /* 5dp */"
      android:paddingEnd="@dimen/el /* 0dp */"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/b6o"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b6o" />
  <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
      android:id="@id/awv"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginTop="@dimen/hu /* 24dp */"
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
      app:title="@string/b60 /* "Send" */" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/zy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kk /* 45dp */" />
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
      app:title="@string/kf /* "My share reward" */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_g"
      android:layout_width="match_parent"
      android:layout_height="@dimen/es /* 104dp */"
      android:background="@mipmap/hr"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5 /* 12dp */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_h"
      android:layout_width="@dimen/g1 /* 151dp */"
      android:layout_height="@dimen/le /* 68dp */"
      android:background="@mipmap/hp"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5 /* 12dp */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_i"
      android:layout_width="@dimen/lk /* 73dp */"
      android:layout_height="@dimen/ky /* 52dp */"
      android:background="@mipmap/hq"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:round="@dimen/f5 /* 12dp */" />
  <LinearLayout
      android:id="@id/yt"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toTopOf="@id/y6"
      app:layout_constraintTop_toTopOf="@id/a_g">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bbh"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:paddingLeft="@dimen/fy /* 15dp */"
        android:paddingRight="@dimen/fy /* 15dp */"
        android:text="@string/bb0 /* "Today's share (gold coin)" */"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy /* 15dp */" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/b4t"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:ellipsize="end"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:paddingLeft="@dimen/fy /* 15dp */"
        android:paddingRight="@dimen/fy /* 15dp */"
        android:text="@string/bb1 /* "Cumulative total share (gold coin)" */"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy /* 15dp */" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/y6"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintTop_toBottomOf="@id/yt">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/is"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5 /* 20dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/it"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5 /* 20dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
  </LinearLayout>
  <View
      android:id="@id/line"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:background="@color/a4m /* #FF7D53FF */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_g" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bas"
      android:layout_width="match_parent"
      android:layout_height="@dimen/jn /* 35dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/cg /* #FF666666 */"
      android:gravity="center_vertical"
      android:background="@color/nh /* #FFF5F3F6 */"
      android:paddingLeft="@dimen/gm /* 18dp */"
      android:paddingRight="@dimen/gm /* 18dp */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:text="@string/kd /* "Divide into details" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/gm /* 18dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/acf"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/ku /* 5dp */"
      android:src="@mipmap/ho"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/bas"
      app:layout_constraintEnd_toEndOf="@id/bas"
      app:layout_constraintTop_toTopOf="@id/bas" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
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
      app:title="@string/a4b /* "Invitation details" */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_g"
      android:layout_width="match_parent"
      android:layout_height="@dimen/es /* 104dp */"
      android:background="@mipmap/hm"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5 /* 12dp */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_h"
      android:layout_width="@dimen/g1 /* 151dp */"
      android:layout_height="@dimen/le /* 68dp */"
      android:background="@mipmap/hp"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5 /* 12dp */" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/a_i"
      android:layout_width="@dimen/lk /* 73dp */"
      android:layout_height="@dimen/ky /* 52dp */"
      android:background="@mipmap/hq"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:contentDescription="@null"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:round="@dimen/f5 /* 12dp */" />
  <LinearLayout
      android:id="@id/yt"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toTopOf="@id/y6"
      app:layout_constraintTop_toTopOf="@id/a_g">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bbh"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:paddingLeft="@dimen/fy /* 15dp */"
        android:paddingRight="@dimen/fy /* 15dp */"
        android:text="@string/bb2 /* "Number of invitations today" */"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy /* 15dp */" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/b4t"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:ellipsize="end"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:paddingLeft="@dimen/fy /* 15dp */"
        android:paddingRight="@dimen/fy /* 15dp */"
        android:text="@string/bb4 /* "Cumulative number of invitations" */"
        android:layout_weight="1"
        android:paddingHorizontal="@dimen/fy /* 15dp */" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/y6"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:orientation="horizontal"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintTop_toBottomOf="@id/yt">
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/a77"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5 /* 20dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/a78"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/h5 /* 20dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_gravity="center_horizontal"
        android:layout_marginTop="10dp"
        android:text="0"
        android:layout_weight="1" />
  </LinearLayout>
  <View
      android:id="@id/line"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:background="@color/fv /* #FF53A0FF */"
      app:layout_constraintBottom_toBottomOf="@id/a_g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/a_g" />
  <TextView
      android:id="@id/b79"
      android:layout_width="0dp"
      android:layout_height="@dimen/jn /* 35dp */"
      android:textSize="@dimen/zf /* 13sp */"
      android:textColor="@color/cg /* #FF666666 */"
      android:gravity="start|center_vertical"
      android:layout_gravity="center_vertical"
      android:background="@color/nh /* #FFF5F3F6 */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:text="@string/a45 /* "Invitation list" */"
      android:textDirection="locale"
      android:paddingStart="@dimen/gm /* 18dp */"
      android:paddingEnd="@dimen/el /* 0dp */"
      app:layout_constraintEnd_toStartOf="@id/b7a"
      app:layout_constraintHorizontal_weight="1"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <TextView
      android:id="@id/b7a"
      android:layout_width="0dp"
      android:layout_height="@dimen/jn /* 35dp */"
      android:textSize="@dimen/zf /* 13sp */"
      android:textColor="@color/cg /* #FF666666 */"
      android:gravity="end|center_vertical"
      android:layout_gravity="center_vertical"
      android:background="@color/nh /* #FFF5F3F6 */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:text="@string/au2 /* "Registration time" */"
      android:textDirection="locale"
      android:paddingStart="@dimen/el /* 0dp */"
      android:paddingEnd="@dimen/gm /* 18dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintHorizontal_weight="1"
      app:layout_constraintStart_toEndOf="@id/b79"
      app:layout_constraintTop_toBottomOf="@id/a_g" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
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
      android:layout_height="@dimen/kk /* 45dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/kh /* 42dp */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:layout_marginRight="@dimen/kh /* 42dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      android:text="@string/a46 /* "Invite more friends" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/kh /* 42dp */"
      android:layout_marginVertical="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/hu /* 24dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/bo /* #FF15073F */" />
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
      app:title="@string/afc /* "My following" */" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn /* #FFF6F7FA */">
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
      app:title="@string/bv /* "Dika" */" />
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
      app:title="@string/afe /* "My fans" */" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn /* #FFF6F7FA */">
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
      app:title="@string/aff /* "Friends" */" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="vertical"
      android:background="@color/jn /* #FFF6F7FA */">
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
      app:barBackColor="@color/a8t /* #00000000 */"
      app:hasLine="false"
      app:hasRightImg="false"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:lineColor="@color/a8t /* #00000000 */"
      app:rightImageState="a0_"
      app:title="@string/aot /* "Choose country or region" */"
      app:titleColor="@color/c6 /* #FF333333 */"
      app:titleSize="@dimen/gm /* 18dp */" />
  <androidx.legacy.widget.Space
      android:id="@id/aw2"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t4"
      android:layout_width="0dp"
      android:layout_height="@dimen/ja /* 32dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/aw2"
      app:layout_constraintEnd_toStartOf="@id/jd"
      app:layout_constraintStart_toStartOf="@id/aw2"
      app:layout_constraintTop_toTopOf="@id/aw2"
      app:solidColor="@color/o8 /* #FFF2F2F2 */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_search"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      android:src="@mipmap/a0l"
      android:tint="@color/d9 /* #FFCCCCCC */"
      android:layout_marginStart="@dimen/m2 /* 9dp */"
      app:layout_constraintBottom_toBottomOf="@id/t4"
      app:layout_constraintStart_toStartOf="@id/t4"
      app:layout_constraintTop_toTopOf="@id/t4"
      app:tint="@color/d9 /* #FFCCCCCC */" />
  <EditText
      android:id="@id/et_search"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:textSize="@dimen/g8 /* 16dp */"
      android:background="@color/a8t /* #00000000 */"
      android:hint="@string/b5b /* "Search country" */"
      android:lines="1"
      android:imeOptions="actionSearch"
      android:layout_marginStart="@dimen/m2 /* 9dp */"
      app:layout_constraintBottom_toBottomOf="@id/t4"
      app:layout_constraintEnd_toEndOf="@id/t4"
      app:layout_constraintStart_toEndOf="@id/iv_search"
      app:layout_constraintTop_toTopOf="@id/t4" />
  <TextView
      android:id="@id/jd"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:padding="@dimen/ls /* 8dp */"
      android:text="@string/b5a /* "Search" */"
      android:layout_marginStart="@dimen/k9 /* 4dp */"
      app:layout_constraintBottom_toBottomOf="@id/aw2"
      app:layout_constraintEnd_toEndOf="@id/aw2"
      app:layout_constraintStart_toEndOf="@id/t4"
      app:layout_constraintTop_toTopOf="@id/aw2" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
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
    android:layout_height="@dimen/lx /* 84dp */">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/akk"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="start"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/lt /* 80dp */"
      app:layout_constraintBottom_toTopOf="@id/dz"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/dz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:maxWidth="@dimen/fz /* 150dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/akk" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b5f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:includeFontPadding="false"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/dz"
      app:layout_constraintStart_toEndOf="@id/dz"
      app:layout_constraintTop_toTopOf="@id/dz" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ce"
      android:layout_width="@dimen/kj /* 44dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/xh"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ams"
      android:layout_width="@dimen/kj /* 44dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/a2k"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/d0 /* #33979797 */"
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
    android:background="@color/a4m /* #FF7D53FF */">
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
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/en /* 10dp */"
      android:paddingTop="@dimen/lg /* 7dp */"
      android:paddingRight="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/lg /* 7dp */"
      android:layout_marginTop="@dimen/l2 /* 56dp */"
      android:text="@string/bhh /* "Contact us" */"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      android:paddingHorizontal="@dimen/en /* 10dp */"
      android:paddingVertical="@dimen/lg /* 7dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <FrameLayout
      android:id="@id/a_l"
      android:layout_width="0dp"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:background="@drawable/d0"
      android:layout_marginBottom="@dimen/io /* 28dp */"
      app:layout_constraintBottom_toTopOf="@id/a_m"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/iw /* 290dp */">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:layout_width="@dimen/io /* 28dp */"
        android:layout_height="@dimen/io /* 28dp */"
        android:layout_gravity="start|center_vertical"
        android:src="@mipmap/lm"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/iz /* 30dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textStyle="bold"
        android:textColor="@color/c6 /* #FF333333 */"
        android:layout_gravity="center"
        android:text="@string/a87 /* "Login with Google" */"
        android:layout_marginStart="@dimen/h5 /* 20dp */" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/a_m"
      android:layout_width="0dp"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:background="@drawable/di"
      android:visibility="visible"
      android:layout_marginBottom="@dimen/ma /* 98dp */"
      app:layout_constraintBottom_toTopOf="@id/b3g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/iw /* 290dp */">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:layout_width="@dimen/io /* 28dp */"
        android:layout_height="@dimen/io /* 28dp */"
        android:layout_gravity="start|center_vertical"
        android:src="@mipmap/ln"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/iz /* 30dp */" />
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:layout_gravity="center"
        android:text="@string/a8f /* "Login with Mobile" */"
        android:layout_marginStart="@dimen/h5 /* 20dp */" />
  </FrameLayout>
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3g"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/i9 /* #FFCCCAD0 */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:layout_marginBottom="@dimen/k6 /* 39dp */"
      android:text="@string/b5 /* "By signing up, you agree to our" */"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */"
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
      android:layout_width="@dimen/kj /* 44dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/hg /* 22dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/a8q /* #FF212121 */"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/iy /* 3dp */"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      app:layout_constraintEnd_toStartOf="@id/iv_gold"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bas"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/cg /* #FF666666 */"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_gold"
      android:layout_width="@dimen/hg /* 22dp */"
      android:layout_height="@dimen/hg /* 22dp */"
      android:src="@mipmap/kg"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b6q"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b6q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/d1 /* #FF999999 */"
      android:gravity="center"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="0dp"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/mu /* #FFF5F5F5 */"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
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
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/em /* 1dp */"
      app:layout_constraintBottom_toBottomOf="@id/a_o"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/m5 /* 92dp */"
      android:layout_height="@dimen/m5 /* 92dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/aw4"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/aw4" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:ellipsize="end"
      android:gravity="end"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/fy /* 15dp */"
      app:layout_constraintEnd_toStartOf="@id/b8g"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/iv_avatar"
      app:layout_constraintWidth_max="bgo" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b8g"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:text="@string/b5q /* "Send Lucky Bag" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_nick"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b9q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/d1 /* #FF999999 */"
      android:layout_marginTop="@dimen/l2 /* 56dp */"
      android:layout_marginStart="@dimen/fy /* 15dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bbp"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/d1 /* #FF999999 */"
      android:layout_marginTop="@dimen/l2 /* 56dp */"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/mu /* #FFF5F5F5 */"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginTop="@dimen/f5 /* 12dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */"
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
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="end"
      android:paddingLeft="@dimen/ey /* 11dp */"
      android:paddingTop="@dimen/lg /* 7dp */"
      android:paddingRight="@dimen/ey /* 11dp */"
      android:paddingBottom="@dimen/lg /* 7dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/l2 /* 56dp */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      android:paddingHorizontal="@dimen/ey /* 11dp */"
      android:paddingVertical="@dimen/lg /* 7dp */"
      app:d_radius="@dimen/l6 /* 6dp */"
      app:drawableType="avb"
      app:solidColor="@color/aq /* #4D000000 */" />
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
      app:barBackColor="@color/a8t /* #00000000 */"
      app:hasRightImg="true"
      app:ivRightImgRes="@mipmap/nb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/eb"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toStartOf="@id/b1g"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b1g"
      style="@style/p"
      android:layout_width="0dp"
      android:layout_height="@dimen/kk /* 45dp */"
      android:textSize="@dimen/zk /* 18sp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center_vertical"
      android:text="@string/aaa /* "My Badge" */"
      android:layout_marginStart="@dimen/ls /* 8dp */"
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
      android:layout_marginLeft="@dimen/gm /* 18dp */"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:layout_marginRight="@dimen/gm /* 18dp */"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/gm /* 18dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_wear"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kn /* 46dp */"
      android:textSize="@dimen/ym /* 16sp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/lb /* 65dp */"
      android:layout_marginTop="@dimen/ig /* 27dp */"
      android:layout_marginRight="@dimen/lb /* 65dp */"
      android:text="@string/bd9 /* "Wear badge" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/lb /* 65dp */"
      app:d_radius="@dimen/hg /* 22dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/medal_list"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_background"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginTop="@dimen/jn /* 35dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_wear"
      app:layout_goneMarginTop="@dimen/f5 /* 12dp */"
      app:leftTopRadius="@dimen/f5 /* 12dp */"
      app:rightTopRadius="@dimen/f5 /* 12dp */"
      app:solidColor="@color/cn /* #337D53FF */" />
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
      android:layout_height="@dimen/i1 /* 25dp */"
      android:layout_marginLeft="@dimen/gm /* 18dp */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:layout_marginRight="@dimen/gm /* 18dp */"
      android:layout_marginHorizontal="@dimen/gm /* 18dp */"
      app:layout_constraintEnd_toEndOf="@id/dt_background"
      app:layout_constraintStart_toStartOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewPager"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginLeft="@dimen/gm /* 18dp */"
      android:layout_marginTop="@dimen/f5 /* 12dp */"
      android:layout_marginRight="@dimen/gm /* 18dp */"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      android:layout_marginHorizontal="@dimen/gm /* 18dp */"
      android:layout_marginVertical="@dimen/f5 /* 12dp */"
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
    android:background="@color/a9t /* #FFFFFFFF */">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/a4m /* #FF7D53FF */"
      app:rightTitleSize="@dimen/gm /* 18dp */"
      app:title="@string/bem /* "Message settings" */" />
  <TextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:background="@color/jm /* #FFF6F5F7 */"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:text="@string/abp /* "Accept private messsages from" */"
      android:paddingHorizontal="@dimen/fy /* 15dp */"
      android:paddingVertical="@dimen/en /* 10dp */" />
  <LinearLayout
      android:id="@id/afe"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingTop="@dimen/ha /* 21dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:paddingBottom="@dimen/ha /* 21dp */"
      android:paddingHorizontal="@dimen/fy /* 15dp */"
      android:paddingVertical="@dimen/ha /* 21dp */">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:text="@string/abm /* "All users" */"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/a8f"
        android:layout_width="@dimen/gm /* 18dp */"
        android:layout_height="@dimen/gm /* 18dp */"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/mu /* #FFF5F5F5 */"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */" />
  <LinearLayout
      android:id="@id/afk"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingTop="@dimen/ha /* 21dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:paddingBottom="@dimen/ha /* 21dp */"
      android:paddingHorizontal="@dimen/fy /* 15dp */"
      android:paddingVertical="@dimen/ha /* 21dp */">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:text="@string/abo /* "Friends" */"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/a9w"
        android:layout_width="@dimen/gm /* 18dp */"
        android:layout_height="@dimen/gm /* 18dp */"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/mu /* #FFF5F5F5 */"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */" />
  <LinearLayout
      android:id="@id/afj"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingTop="@dimen/ha /* 21dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:paddingBottom="@dimen/ha /* 21dp */"
      android:paddingHorizontal="@dimen/fy /* 15dp */"
      android:paddingVertical="@dimen/ha /* 21dp */">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:text="@string/abn /* "Followed users" */"
        android:layout_weight="1" />
    <ImageView
        android:id="@id/iv_follow"
        android:layout_width="@dimen/gm /* 18dp */"
        android:layout_height="@dimen/gm /* 18dp */"
        android:src="@drawable/ik" />
  </LinearLayout>
  <View
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@color/og /* #FFFCFCFC */"
      android:layout_weight="1" />
</LinearLayout>
```

## res/layout/b1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/ae1"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_modify_info_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/d1 /* #FF999999 */"
      app:rightTitleSize="@dimen/zi /* 16sp */"
      app:title="@string/b7j /* "Signature" */" />
  <androidx.cardview.widget.CardView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_margin="8dp"
      app:cardCornerRadius="8dp"
      app:cardElevation="3dp">
    <androidx.appcompat.widget.AppCompatEditText
        android:id="@id/ui"
        android:layout_width="match_parent"
        android:layout_height="@dimen/eo /* 100dp */"
        android:textSize="@dimen/zg /* 14sp */"
        android:textColor="@color/c6 /* #FF333333 */"
        android:gravity="start"
        android:background="@color/a9t /* #FFFFFFFF */"
        android:paddingLeft="@dimen/h5 /* 20dp */"
        android:paddingTop="@dimen/en /* 10dp */"
        android:paddingRight="@dimen/h5 /* 20dp */"
        android:paddingBottom="@dimen/en /* 10dp */"
        android:maxLength="200"
        android:textDirection="locale"
        android:textAlignment="viewStart"
        android:paddingHorizontal="@dimen/h5 /* 20dp */"
        android:paddingVertical="@dimen/en /* 10dp */" />
  </androidx.cardview.widget.CardView>
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/qv /* #FFF6F5F7 */" />
</LinearLayout>
```

## res/layout/b2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <ImageView
      android:id="@id/a5u"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:src="@mipmap/la"
      android:scaleType="centerCrop" />
  <View
      android:id="@id/a5v"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/as /* #80000000 */" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t /* #00000000 */"
      app:hasLeftImg="false"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:lineColor="@color/a9v /* #1AFFFFFF */"
      app:title="@string/afr /* "My player" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */"
      app:titleSize="@dimen/gm /* 18dp */" />
  <ImageView
      android:id="@id/btn_back"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:padding="@dimen/l6 /* 6dp */"
      android:layout_marginBottom="@dimen/k9 /* 4dp */"
      android:src="@drawable/fc"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/btn_add"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:padding="@dimen/l6 /* 6dp */"
      android:layout_marginBottom="@dimen/ku /* 5dp */"
      android:src="@mipmap/hy"
      android:layout_marginEnd="@dimen/lg /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/btn_search"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:padding="@dimen/l6 /* 6dp */"
      android:layout_marginBottom="@dimen/k9 /* 4dp */"
      android:src="@mipmap/a5n"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toStartOf="@id/btn_add" />
  <TextView
      android:id="@id/btn_cancel_search"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:text="@string/la /* "Cancel" */"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/bg_search"
      app:layout_constraintEnd_toEndOf="@id/toolbar"
      app:layout_constraintTop_toTopOf="@id/bg_search" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/yu"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:constraint_referenced_ids="toolbar,btn_add,btn_search" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/yi"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="bg_search,iv_edit_search,et_search,btn_edit_clear,btn_cancel_search" />
  <View
      android:id="@id/bg_search"
      android:layout_width="0dp"
      android:layout_height="@dimen/ja /* 32dp */"
      android:background="@drawable/s6"
      android:layout_marginBottom="@dimen/l6 /* 6dp */"
      android:alpha="0.2"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toStartOf="@id/btn_cancel_search"
      app:layout_constraintStart_toEndOf="@id/btn_back" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_edit_search"
      android:layout_width="@dimen/h5 /* 20dp */"
      android:layout_height="@dimen/h5 /* 20dp */"
      android:src="@mipmap/a5o"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/bg_search"
      app:layout_constraintStart_toStartOf="@id/bg_search"
      app:layout_constraintTop_toTopOf="@id/bg_search" />
  <EditText
      android:id="@id/et_search"
      android:layout_width="0dp"
      android:layout_height="@dimen/ja /* 32dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:textColorHint="@color/cg /* #FF666666 */"
      android:gravity="center_vertical"
      android:background="@null"
      android:paddingLeft="@dimen/ff /* 13dp */"
      android:paddingRight="@dimen/ff /* 13dp */"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:hint="@string/aew /* "Enter song name" */"
      android:lines="1"
      android:singleLine="true"
      android:textCursorDrawable="@drawable/tg"
      android:paddingHorizontal="@dimen/ff /* 13dp */"
      app:layout_constraintBottom_toBottomOf="@id/bg_search"
      app:layout_constraintEnd_toStartOf="@id/btn_edit_clear"
      app:layout_constraintStart_toEndOf="@id/iv_edit_search"
      app:layout_constraintTop_toTopOf="@id/bg_search" />
  <ImageView
      android:id="@id/btn_edit_clear"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:src="@mipmap/z9"
      android:layout_marginEnd="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/bg_search"
      app:layout_constraintEnd_toEndOf="@id/bg_search"
      app:layout_constraintTop_toTopOf="@id/bg_search" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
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
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/gd"
      android:layout_width="@dimen/jj /* 335dp */"
      android:layout_height="@dimen/la /* 64dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/ja /* 32dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/ja /* 32dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a9u /* #CCFFFFFF */" />
  <ImageView
      android:id="@id/a2m"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:src="@mipmap/ol"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/gd"
      app:layout_constraintStart_toStartOf="@id/gd"
      app:layout_constraintTop_toTopOf="@id/gd" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/ba4"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toTopOf="@id/b3m"
      app:layout_constraintEnd_toStartOf="@id/aa_"
      app:layout_constraintStart_toEndOf="@id/a2m"
      app:layout_constraintTop_toTopOf="@id/gd"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3m"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ff /* 13dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/gd"
      app:layout_constraintEnd_toStartOf="@id/aa_"
      app:layout_constraintStart_toEndOf="@id/a2m"
      app:layout_constraintTop_toBottomOf="@id/ba4" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aa_"
      android:layout_width="@dimen/jk /* 34dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:layout_gravity="center_vertical"
      android:paddingLeft="@dimen/ku /* 5dp */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingRight="@dimen/ku /* 5dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:paddingHorizontal="@dimen/ku /* 5dp */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/gd"
      app:layout_constraintEnd_toStartOf="@id/aa9"
      app:layout_constraintTop_toTopOf="@id/gd" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aa9"
      android:layout_width="@dimen/jk /* 34dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:paddingLeft="@dimen/ku /* 5dp */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingRight="@dimen/ku /* 5dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:src="@mipmap/xi"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      android:paddingHorizontal="@dimen/ku /* 5dp */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/gd"
      app:layout_constraintEnd_toEndOf="@id/gd"
      app:layout_constraintTop_toTopOf="@id/gd" />
  <com.dika.mobile.room.audio.widget.VoiceSeekView
      android:id="@id/akq"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/jm /* #FFF6F5F7 */">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightImg="true"
      app:hasRightTitle="true"
      app:ivRightImgRes="@mipmap/ub"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/aup /* "Modify Intimacy Relationship" */" />
  <View
      android:id="@id/g2"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/se"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/g1"
      app:layout_constraintTop_toTopOf="@id/g1" />
  <androidx.constraintlayout.utils.widget.ImageFilterView
      android:id="@id/g1"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:scaleType="centerCrop"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintDimensionRatio="670:240"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:round="@dimen/f5 /* 12dp */" />
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center"
      android:background="@mipmap/ef"
      android:paddingLeft="@dimen/en /* 10dp */"
      android:paddingRight="@dimen/en /* 10dp */"
      android:paddingHorizontal="@dimen/en /* 10dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g1"
      app:layout_constraintWidth_min="@dimen/m0 /* 87dp */">
    <ImageView
        android:layout_width="@dimen/f5 /* 12dp */"
        android:layout_height="@dimen/f5 /* 12dp */"
        android:src="@mipmap/a2h" />
    <TextView
        android:id="@id/amf"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/f5 /* 12dp */"
        android:textColor="@color/fk /* #FF490F00 */"
        android:layout_marginStart="@dimen/iy /* 3dp */"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toTopOf="@id/g1" />
  </LinearLayout>
  <ImageView
      android:id="@id/ec"
      android:layout_width="@dimen/ky /* 52dp */"
      android:layout_height="@dimen/ky /* 52dp */"
      android:layout_marginTop="@dimen/ha /* 21dp */"
      android:layout_marginStart="@dimen/ki /* 43dp */"
      app:layout_constraintStart_toStartOf="@id/g1"
      app:layout_constraintTop_toTopOf="@id/g1" />
  <ImageView
      android:id="@id/ed"
      android:layout_width="@dimen/ky /* 52dp */"
      android:layout_height="@dimen/ky /* 52dp */"
      android:layout_marginTop="@dimen/ha /* 21dp */"
      android:layout_marginEnd="@dimen/ki /* 43dp */"
      app:layout_constraintEnd_toEndOf="@id/g1"
      app:layout_constraintTop_toTopOf="@id/g1" />
  <ImageView
      android:id="@id/a1m"
      android:layout_width="@dimen/l1 /* 55dp */"
      android:layout_height="@dimen/l1 /* 55dp */"
      android:src="@mipmap/a23"
      app:layout_constraintCircle="@id/ec" />
  <ImageView
      android:id="@id/a1n"
      android:layout_width="@dimen/l1 /* 55dp */"
      android:layout_height="@dimen/l1 /* 55dp */"
      android:src="@mipmap/a23"
      app:layout_constraintCircle="@id/ed" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/z9"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a1m"
      app:layout_constraintEnd_toEndOf="@id/a1m" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/z_"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/a1n"
      app:layout_constraintEnd_toEndOf="@id/a1n" />
  <TextView
      android:id="@id/al0"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/g4 /* #FF61003A */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:singleLine="true"
      app:layout_constraintEnd_toEndOf="@id/a1m"
      app:layout_constraintStart_toStartOf="@id/a1m"
      app:layout_constraintTop_toBottomOf="@id/a1m" />
  <TextView
      android:id="@id/al1"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/g4 /* #FF61003A */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:singleLine="true"
      app:layout_constraintEnd_toEndOf="@id/a1n"
      app:layout_constraintStart_toStartOf="@id/a1n"
      app:layout_constraintTop_toBottomOf="@id/a1n" />
  <ImageView
      android:id="@id/icon"
      android:layout_width="@dimen/l4 /* 58dp */"
      android:layout_height="@dimen/l4 /* 58dp */"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g1" />
  <TextView
      android:id="@id/b1a"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/fp /* 14dp */"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/icon"
      app:layout_constraintWidth_min="@dimen/l7 /* 60dp */" />
  <TextView
      android:id="@id/b_w"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/iz /* 30dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/auq /* "Select Relationship" */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintTop_toBottomOf="@id/g1" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/af7"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:scrollbars="0x0"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:overScrollMode="never"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layoutManager="androidx.recyclerview.widget.GridLayoutManager"
      app:layout_constraintTop_toBottomOf="@id/b_w"
      app:spanCount="4" />
  <TextView
      android:id="@id/bb_"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/g_ /* #FF685E84 */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      android:text="@string/aun /* "You can change to any of the above intimacy relationships." */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/bba" />
  <TextView
      android:id="@id/bba"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/auo /* "Your intimacy points will not change, but you only have one chance. Please choose carefully." */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/je" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/je"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kn /* 46dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/kz /* 53dp */"
      android:text="@string/os /* "Confirm" */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/hn /* 23dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:solidColor="@color/br /* #4D15073F */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_my_visitors_list_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/afz /* "My visitor" */" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/xd"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@color/a9t /* #FFFFFFFF */"
      android:paddingTop="@dimen/l6 /* 6dp */"
      android:paddingBottom="@dimen/fy /* 15dp */"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
    <androidx.appcompat.widget.AppCompatButton
        android:id="@id/lr"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textColor="@color/a4m /* #FF7D53FF */"
        android:background="@drawable/s1"
        android:paddingLeft="@dimen/en /* 10dp */"
        android:paddingTop="@dimen/m2 /* 9dp */"
        android:paddingRight="@dimen/en /* 10dp */"
        android:paddingBottom="@dimen/m2 /* 9dp */"
        android:minWidth="113dp"
        android:text="@string/ag3 /* "Who saw me" */"
        android:textAllCaps="false"
        android:layout_marginStart="@dimen/h5 /* 20dp */"
        android:layout_marginEnd="@dimen/en /* 10dp */"
        android:paddingHorizontal="@dimen/en /* 10dp */"
        android:paddingVertical="@dimen/m2 /* 9dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintEnd_toStartOf="@id/kj"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <androidx.appcompat.widget.AppCompatButton
        android:id="@id/kj"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:gravity="center"
        android:background="@color/a8t /* #00000000 */"
        android:paddingLeft="@dimen/en /* 10dp */"
        android:paddingTop="@dimen/m2 /* 9dp */"
        android:paddingRight="@dimen/en /* 10dp */"
        android:paddingBottom="@dimen/m2 /* 9dp */"
        android:minWidth="113dp"
        android:text="@string/ag2 /* "Who have I seen" */"
        android:textAllCaps="false"
        android:layout_marginStart="@dimen/en /* 10dp */"
        android:layout_marginEnd="@dimen/h5 /* 20dp */"
        android:paddingHorizontal="@dimen/en /* 10dp */"
        android:paddingVertical="@dimen/m2 /* 9dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toEndOf="@id/lr"
        app:layout_constraintTop_toTopOf="ani" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewPager"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/xd" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/bg9"
    android:layout_width="match_parent"
    android:layout_height="@dimen/m5 /* 92dp */"
    android:background="@drawable/qn"
    android:layout_marginLeft="@dimen/ls /* 8dp */"
    android:layout_marginTop="@dimen/en /* 10dp */"
    android:layout_marginRight="@dimen/ls /* 8dp */"
    android:layout_marginBottom="@dimen/en /* 10dp */"
    android:layout_marginHorizontal="@dimen/ls /* 8dp */"
    android:layout_marginVertical="@dimen/en /* 10dp */">
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/tv_diamond_count"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textStyle="bold"
      android:textColor="@color/bo /* #FF15073F */"
      android:ellipsize="end"
      android:gravity="start|center_vertical"
      android:layout_gravity="start|top"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:drawableEnd="@mipmap/wk"
      android:textDirection="locale"
      android:autoSizeTextType="1"
      android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
      android:autoSizeMinTextSize="@dimen/en /* 10dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      android:autoSizeMaxTextSize="@dimen/h5 /* 20dp */"
      app:isNumber="true"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintWidth_max="@dimen/f0 /* 112dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b4n"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="end|center_vertical"
      android:layout_gravity="start|top"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:textDirection="locale"
      android:autoSizeTextType="1"
      android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
      android:autoSizeMinTextSize="@dimen/ls /* 8dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      android:autoSizeMaxTextSize="@dimen/g8 /* 16dp */"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_diamond_count"
      app:layout_constraintWidth_max="@dimen/f0 /* 112dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b6.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/bg9"
    android:layout_width="match_parent"
    android:layout_height="@dimen/m5 /* 92dp */"
    android:background="@drawable/qn"
    android:layout_marginLeft="@dimen/ls /* 8dp */"
    android:layout_marginTop="@dimen/en /* 10dp */"
    android:layout_marginRight="@dimen/ls /* 8dp */"
    android:layout_marginBottom="@dimen/en /* 10dp */"
    android:layout_marginHorizontal="@dimen/ls /* 8dp */"
    android:layout_marginVertical="@dimen/en /* 10dp */">
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/tv_diamond_count"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textStyle="bold"
      android:textColor="@color/bo /* #FF15073F */"
      android:ellipsize="end"
      android:gravity="start|center_vertical"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:drawableEnd="@mipmap/wk"
      android:autoSizeTextType="1"
      android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
      android:autoSizeMinTextSize="@dimen/en /* 10dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      android:autoSizeMaxTextSize="@dimen/h5 /* 20dp */"
      app:isNumber="true"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintWidth_max="@dimen/f0 /* 112dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b4n"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="start|center_vertical"
      android:layout_gravity="start|top"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:textDirection="locale"
      android:autoSizeTextType="1"
      android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
      android:autoSizeMinTextSize="@dimen/ls /* 8dp */"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      android:autoSizeMaxTextSize="@dimen/g8 /* 16dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_diamond_count"
      app:layout_constraintWidth_max="@dimen/f0 /* 112dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/asj"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_preview_theme_0">
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bg3"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.dika.mobile.ui.widget.tab.TabView
      android:id="@id/agv"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="375:68" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bg_preview"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:angle="af"
      app:drawableType="a0g"
      app:endColor="@color/a_0 /* #66FFFFFF */"
      app:layout_constraintBottom_toTopOf="@id/agv"
      app:layout_constraintHeight_percent="0.5"
      app:startColor="@color/a8t /* #00000000 */" />
  <TextView
      android:id="@id/btn_cancel"
      android:layout_width="@dimen/fs /* 144dp */"
      android:layout_height="@dimen/k2 /* 38dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a8w /* #FFCCCAD0 */"
      android:gravity="center"
      android:background="@mipmap/j_"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/la /* "Cancel" */"
      app:layout_constraintBottom_toTopOf="@id/b9h"
      app:layout_constraintEnd_toStartOf="@id/btn_buy"
      app:layout_constraintStart_toStartOf="ani" />
  <TextView
      android:id="@id/btn_buy"
      android:layout_width="@dimen/fs /* 144dp */"
      android:layout_height="@dimen/k2 /* 38dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/f8 /* #FF370D00 */"
      android:gravity="center"
      android:background="@mipmap/j9"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/ks /* "Buy" */"
      app:layout_constraintBottom_toTopOf="@id/b9h"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/btn_cancel" />
  <TextView
      android:id="@id/b9h"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/cg /* #FF666666 */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/i1 /* 25dp */"
      android:text="@string/sd /* "Previewing" */"
      app:layout_constraintBottom_toTopOf="@id/agv" />
  <com.dika.mobile.ui.widget.OrbitLoadingView
      android:id="@id/a3a"
      android:layout_width="@dimen/kv /* 50dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:background="@drawable/qp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane"
      app:olv_color="@color/a4m /* #FF7D53FF */"
      app:olv_size="35dp"
      app:olv_speed="1500" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_pwd_login_0"
    android:background="@color/jm /* #FFF6F5F7 */">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_marginTop="@dimen/kz /* 53dp */"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp /* 14dp */"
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
      android:layout_width="@dimen/l_ /* 63dp */"
      android:layout_height="@dimen/l_ /* 63dp */"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:text="@string/al9 /* "Password login" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj /* 72dp */"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/kh /* 42dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8 /* 16dp */"
      android:paddingEnd="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@null"
      android:hint="@string/a3t /* "Please enter phone number" */"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:autofillHints="@string/a3t /* "Please enter phone number" */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/aq4"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@drawable/r3"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:hint="@string/a3s /* "Please enter password" */"
      android:maxLines="1"
      android:maxLength="12"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="textPassword"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      android:autofillHints="@string/a3s /* "Please enter password" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b9w"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/iz /* 30dp */"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:gravity="center"
      android:layout_marginTop="12dp"
      android:text="@string/b7n /* "SMS Login" */"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      app:layout_constraintStart_toStartOf="@id/aq4"
      app:layout_constraintTop_toBottomOf="@id/aq4" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/w_"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/iz /* 30dp */"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:gravity="center"
      android:layout_marginTop="12dp"
      android:text="@string/w3 /* "Forget password" */"
      android:layout_marginEnd="@dimen/ja /* 32dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/aq4" />
  <View
      android:id="@id/line"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/ls /* 8dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      android:layout_marginEnd="@dimen/lg /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/oh"
      app:layout_constraintEnd_toStartOf="@id/w_"
      app:layout_constraintTop_toTopOf="@id/oh" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/oh"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/iz /* 30dp */"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:gravity="center"
      android:layout_marginTop="12dp"
      android:text="@string/bhh /* "Contact us" */"
      android:layout_marginEnd="@dimen/l6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/line"
      app:layout_constraintTop_toBottomOf="@id/aq4" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/alk"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:enabled="false"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginLeft="@dimen/l3 /* 57dp */"
      android:layout_marginRight="@dimen/l3 /* 57dp */"
      android:layout_marginBottom="@dimen/gk /* 175dp */"
      android:text="@string/a83 /* "Log in" */"
      android:alpha="0.5"
      android:layout_marginHorizontal="@dimen/l3 /* 57dp */"
      app:d_radius="@dimen/hu /* 24dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="@dimen/ia /* 260dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bai"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/i9 /* #FFCCCAD0 */"
      android:padding="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/iz /* 30dp */"
      android:text="点我切换环境"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_rank_contribute_list_0"
    android:background="@color/ak /* #FF000000 */">
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/bf4"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:orientation="horizontal"
      android:overScrollMode="never"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <LinearLayout
      android:id="@id/adx"
      android:layout_width="match_parent"
      android:layout_height="50dp"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:layout_marginTop="25dp"
      app:layout_constraintTop_toTopOf="ani">
    <ImageView
        android:id="@id/a5h"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:src="@drawable/fc"
        android:scaleType="centerCrop"
        android:layout_marginStart="10dp" />
    <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
        android:id="@id/magic_indicator"
        android:layout_width="0dp"
        android:layout_height="50dp"
        android:layout_weight="1"
        android:layout_marginStart="12dp"
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/abc"
        android:layout_width="50dp"
        android:layout_height="50dp"
        android:layout_gravity="center"
        android:src="@mipmap/rf"
        android:scaleType="centerInside"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
  </LinearLayout>
  <androidx.constraintlayout.widget.Group
      android:id="@id/a0k"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="tv_area_name, iv_flip" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_area_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      android:text="@string/ys /* "Global" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/adx"
      app:layout_constraintEnd_toStartOf="@id/iv_flip" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_flip"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/r4"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_area_name"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_area_name" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/b_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_ranking_chat_list_0">
  <View
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@color/a4m /* #FF7D53FF */"
      app:layout_constraintBottom_toBottomOf="@id/blank"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t /* #00000000 */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/pl /* "Contribution list" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */"
      app:titleSize="@dimen/gg /* 17dp */" />
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/a17"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      app:layout_constraintGuide_percent="0.5" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/top_ranking_bt"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/e2"
      android:padding="@dimen/ls /* 8dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/bhp /* "Wealth" */"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toStartOf="@id/a17"
      app:layout_constraintHorizontal_bias="1"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:layout_constraintWidth_min="@dimen/f2 /* 114dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/charm_ranking_bt"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:background="@drawable/e3"
      android:padding="@dimen/ls /* 8dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/ml /* "Charm" */"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/a17"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:layout_constraintWidth_min="@dimen/f2 /* 114dp */" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/ev"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="iv"
      app:constraint_referenced_ids="top_ranking_bt,charm_ranking_bt" />
  <TextView
      android:id="@id/tv_hint"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/as1 /* "Count all gifts sent & received in room: 1 金币 = 1 爱心，exclude lucky gifts." */"
      android:drawablePadding="@dimen/ku /* 5dp */"
      android:drawableStart="@mipmap/kn"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintTop_toBottomOf="@id/ev" />
  <View
      android:id="@id/blank"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/ku /* 5dp */"
      app:layout_constraintTop_toBottomOf="@id/tv_hint" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewPager"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_hint" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/ba.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_reset_pwd_0"
    android:background="@color/jm /* #FFF6F5F7 */">
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/ca"
      app:layout_constraintDimensionRatio="375:577"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/fd"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_marginTop="@dimen/kz /* 53dp */"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/fp /* 14dp */"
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
      android:layout_width="@dimen/l_ /* 63dp */"
      android:layout_height="@dimen/l_ /* 63dp */"
      android:src="@mipmap/lp"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g"
      app:layout_constraintTop_toTopOf="@id/b1g" />
  <com.dika.mobile.ui.widget.LogoTextView
      android:id="@id/b1g"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:text="@string/avz /* "Reset Password" */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/fa"
      app:layout_constraintWidth_max="bgo" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/acg"
      android:layout_width="@dimen/lj /* 72dp */"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/iy /* 3dp */"
      android:src="@mipmap/lo"
      app:layout_constraintBottom_toBottomOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="@id/b1g" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sy"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/kh /* 42dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b1g"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b98"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/g8 /* 16dp */"
      android:paddingEnd="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toStartOf="@id/sy"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <View
      android:id="@id/bez"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/b98"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/ant"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:background="@null"
      android:hint="@string/a3t /* "Please enter phone number" */"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:autofillHints="@string/a3t /* "Please enter phone number" */"
      app:layout_constraintBottom_toBottomOf="@id/sy"
      app:layout_constraintEnd_toEndOf="@id/sy"
      app:layout_constraintStart_toEndOf="@id/bez"
      app:layout_constraintTop_toTopOf="@id/sy" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t3"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sy"
      app:solidColor="@color/qo /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/nx"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:gravity="center_vertical"
      android:background="@null"
      android:hint="@string/aos /* "Please enter code" */"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="number"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      android:autofillHints="@string/aos /* "Please enter code" */"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toStartOf="@id/ny"
      app:layout_constraintStart_toStartOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ny"
      android:layout_width="0dp"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/iy /* 3dp */"
      android:paddingRight="@dimen/iy /* 3dp */"
      android:text="@string/b5l /* "Send" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      android:paddingHorizontal="@dimen/iy /* 3dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/t3"
      app:layout_constraintEnd_toEndOf="@id/t3"
      app:layout_constraintTop_toTopOf="@id/t3"
      app:layout_constraintWidth_min="@dimen/l4 /* 58dp */"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sz"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/gm /* 18dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/t3"
      app:solidColor="@color/qo /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_pwd_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="start"
      android:text="@string/agx /* "Set password" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/sz"
      app:layout_constraintStart_toStartOf="@id/sz"
      app:layout_constraintTop_toTopOf="@id/sz" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/a6t"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:gravity="start|center_vertical"
      android:background="@null"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:hint="@string/a3u /* "Input password" */"
      android:maxLength="12"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="text"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/sz"
      app:layout_constraintEnd_toEndOf="@id/sz"
      app:layout_constraintStart_toEndOf="@id/line1"
      app:layout_constraintTop_toTopOf="@id/sz" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/sx"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/gm /* 18dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:d_radius="@dimen/iz /* 30dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/sz"
      app:solidColor="@color/qo /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_new_pwd_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/bo /* #FF15073F */"
      android:text="@string/tg /* "Confirm" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/sx"
      app:layout_constraintStart_toStartOf="@id/sx"
      app:layout_constraintTop_toTopOf="@id/sx" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/a6u"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/el /* 0dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:textColorHint="@color/i9 /* #FFCCCAD0 */"
      android:gravity="start|center_vertical"
      android:background="@null"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:hint="@string/ou /* "Enter your password again" */"
      android:maxLength="12"
      android:digits="@string/sx /* "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=>,.>?/;:'" */"
      android:inputType="text"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/sx"
      app:layout_constraintEnd_toEndOf="@id/sx"
      app:layout_constraintStart_toEndOf="@id/line2"
      app:layout_constraintTop_toTopOf="@id/sx" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/f1"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="u9"
      app:constraint_referenced_ids="tv_pwd_title,tv_new_pwd_title" />
  <View
      android:id="@id/line1"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      android:layout_marginStart="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/sz"
      app:layout_constraintStart_toEndOf="@id/f1"
      app:layout_constraintTop_toTopOf="@id/sz" />
  <View
      android:id="@id/line2"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:background="@color/i9 /* #FFCCCAD0 */"
      android:layout_marginStart="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/sx"
      app:layout_constraintStart_toEndOf="@id/f1"
      app:layout_constraintTop_toTopOf="@id/sx" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/o5"
      android:layout_width="0dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:enabled="false"
      android:textSize="@dimen/gm /* 18dp */"
      an
```

## res/layout/bb.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/asg"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_room_0">
  <androidx.fragment.app.FragmentContainerView
      android:id="@id/agq"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.dika.mobile.room.avroom.widget.room.RoomLoadingMaskView
      android:id="@id/aox"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <TextView
      android:id="@id/a5a"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_gravity="bottom|center_horizontal"
      android:background="@drawable/s_"
      android:paddingLeft="@dimen/en /* 10dp */"
      android:paddingRight="@dimen/en /* 10dp */"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/eo /* 100dp */"
      android:text="@string/a2m /* "Network timeout, reconnecting" */"
      android:paddingHorizontal="@dimen/en /* 10dp */" />
</FrameLayout>
```

## res/layout/bc.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_chat_0">
  <View
      android:id="@id/blank"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/rj"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintHeight_percent="0.5" />
  <TextView
      android:id="@id/toolbar"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:visibility="visible"
      android:text="@string/asu /* "Message" */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <ImageView
      android:id="@id/btn_back"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:visibility="gone"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/nickName"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/nickName" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/nickName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:gravity="center"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:visibility="gone"
      android:layout_marginLeft="@dimen/l7 /* 60dp */"
      android:layout_marginRight="@dimen/l7 /* 60dp */"
      android:maxLines="1"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:layout_marginHorizontal="@dimen/l7 /* 60dp */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0"
      app:layout_constraintWidth_max="bgo" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/iw"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="iv"
      app:constraint_referenced_ids="toolbar,nickName" />
  <View
      android:id="@id/line"
      android:layout_width="match_parent"
      android:layout_height="0.5dp"
      android:background="#fff5f5f5"
      app:layout_constraintBottom_toBottomOf="@id/iw" />
  <androidx.fragment.app.FragmentContainerView
      android:id="@id/vu"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/iw" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/bd.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.core.widget.NestedScrollView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/af9"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_room_finished_0"
    android:fillViewport="true"
    android:overScrollMode="never">
  <androidx.constraintlayout.widget.ConstraintLayout
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@mipmap/ok">
    <androidx.appcompat.widget.AppCompatImageView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:background="@color/as /* #80000000 */"
        android:contentDescription="@null" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/eb"
        android:layout_width="@dimen/lv /* 82dp */"
        android:layout_height="@dimen/lv /* 82dp */"
        android:layout_marginTop="@dimen/fu /* 146dp */"
        android:scaleType="centerCrop"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/g6"
        android:layout_width="@dimen/lv /* 82dp */"
        android:layout_height="@dimen/lv /* 82dp */"
        app:d_radius="@dimen/kc /* 41dp */"
        app:drawableType="avb"
        app:layout_constraintCircle="@id/eb"
        app:solidColor="@color/a8t /* #00000000 */"
        app:strikeColor="@color/a4m /* #FF7D53FF */"
        app:strikeWidth="@dimen/h4 /* 2dp */" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/all"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:layout_marginTop="@dimen/g8 /* 16dp */"
        android:maxLength="11"
        android:drawablePadding="5dp"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toBottomOf="@id/eb" />
    <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
        android:layout_width="@dimen/iz /* 30dp */"
        android:layout_height="@dimen/em /* 1dp */"
        android:src="@mipmap/s6"
        android:contentDescription="@null"
        app:layout_constraintBottom_toBottomOf="@id/tv_title"
        app:layout_constraintEnd_toStartOf="@id/tv_title"
        app:layout_constraintTop_toTopOf="@id/tv_title" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/tv_title"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/hu /* 24dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center_horizontal"
        android:padding="@dimen/en /* 10dp */"
        android:layout_marginLeft="@dimen/k_ /* 40dp */"
        android:layout_marginTop="@dimen/gm /* 18dp */"
        android:layout_marginRight="@dimen/k_ /* 40dp */"
        android:layout_marginBottom="@dimen/k_ /* 40dp */"
        android:text="@string/ay0 /* "Live broadcast is over" */"
        android:layout_marginHorizontal="@dimen/k_ /* 40dp */"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toBottomOf="@id/all"
        app:layout_constraintWidth_max="bgo" />
    <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
        android:layout_width="@dimen/iz /* 30dp */"
        android:layout_height="@dimen/em /* 1dp */"
        android:src="@mipmap/s7"
        android:contentDescription="@null"
        app:layout_constraintBottom_toBottomOf="@id/tv_title"
        app:layout_constraintStart_toEndOf="@id/tv_title"
        app:layout_constraintTop_toTopOf="@id/tv_title" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/a20"
        android:layout_width="match_parent"
        android:layout_height="@dimen/kn /* 46dp */"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_marginLeft="@dimen/k_ /* 40dp */"
        android:layout_marginTop="@dimen/k2 /* 38dp */"
        android:layout_marginRight="@dimen/k_ /* 40dp */"
        android:text="@string/a72 /* "+ Follow" */"
        android:layout_marginHorizontal="@dimen/k_ /* 40dp */"
        app:angle="af"
        app:d_radius="@dimen/i1 /* 25dp */"
        app:drawableType="avb"
        app:iconGravity="b0i"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toBottomOf="@id/tv_title"
        app:solidColor="@color/a4m /* #FF7D53FF */" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/an1"
        android:layout_width="match_parent"
        android:layout_height="@dimen/kn /* 46dp */"
        android:textSize="@dimen/fp /* 14dp */"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_marginLeft="@dimen/k_ /* 40dp */"
        android:layout_marginTop="@dimen/io /* 28dp */"
        android:layout_marginRight="@dimen/k_ /* 40dp */"
        android:text="@string/a8 /* "Visit homepage" */"
        android:layout_marginHorizontal="@dimen/k_ /* 40dp */"
        app:d_radius="@dimen/i1 /* 25dp */"
        app:drawableType="avb"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toBottomOf="@id/a20"
        app:solidColor="@color/a8t /* #00000000 */"
        app:strikeColor="@color/a9t /* #FFFFFFFF */"
        app:strikeWidth="@dimen/em /* 1dp */" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/nu"
        android:layout_width="@dimen/hu /* 24dp */"
        android:layout_height="@dimen/hu /* 24dp */"
        android:layout_marginTop="@dimen/l7 /* 60dp */"
        android:src="@drawable/fi"
        android:layout_marginEnd="@dimen/h5 /* 20dp */"
        app:layout_constraintEnd_toEndOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/tv_more"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textStyle="bold"
        android:textColor="@color/a9t /* #FFFFFFFF */"
        android:layout_marginTop="@dimen/l2 /* 56dp */"
        android:text="@string/axz /* "More recommendations" */"
        android:layout_marginStart="@dimen/h5 /* 20dp */"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toBottomOf="@id/an1" />
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/recycler_view"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:paddingLeft="@dimen/fy /* 15dp */"
        android:paddingRight="@dimen/fy /* 15dp */"
        android:layout_marginTop="@dimen/f5 /* 12dp */"
        android:paddingHorizontal="@dimen/fy /* 15dp */"
        app:layoutManager="androidx.recyclerview.widget.GridLayoutManager"
        app:layout_constraintTop_toBottomOf="@id/tv_more"
        app:spanCount="2" />
    <androidx.constraintlayout.widget.Group
        android:id="@id/y3"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:visibility="gone"
        app:constraint_referenced_ids="tv_more,recycler_view" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</androidx.core.widget.NestedScrollView>
```

## res/layout/be.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/el /* #FF1A1410 */">
  <View
      android:id="@id/blank_time"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:src="@mipmap/gq"
      app:layout_constraintDimensionRatio="1125:1131"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="375:267"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t /* #00000000 */"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:title="@string/az4 /* "Records" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ge"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="@dimen/hg /* 22dp */"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:d_radius="@dimen/ls /* 8dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/f2 /* #FF312418 */" />
  <TextView
      android:id="@id/b4v"
      android:layout_width="0dp"
      android:layout_height="@dimen/hg /* 22dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/m3 /* #FFFFF4D8 */"
      android:gravity="center"
      app:layout_constraintBottom_toBottomOf="@id/ge"
      app:layout_constraintEnd_toStartOf="@id/a9h"
      app:layout_constraintStart_toStartOf="@id/ge"
      app:layout_constraintTop_toTopOf="@id/ge" />
  <ImageView
      android:id="@id/a9h"
      android:layout_width="@dimen/ey /* 11dp */"
      android:layout_height="@dimen/l6 /* 6dp */"
      android:src="@mipmap/su"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/ge"
      app:layout_constraintEnd_toEndOf="@id/ge"
      app:layout_constraintTop_toTopOf="@id/ge" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bg_time_list"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/ls /* 8dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/time_list"
      app:layout_constraintEnd_toEndOf="@id/ge"
      app:layout_constraintStart_toStartOf="@id/ge"
      app:layout_constraintTop_toTopOf="@id/time_list"
      app:solidColor="@color/f2 /* #FF312418 */" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/time_list"
      android:layout_width="@dimen/lh /* 70dp */"
      android:layout_height="wrap_content"
      android:paddingTop="@dimen/iy /* 3dp */"
      android:paddingBottom="@dimen/iy /* 3dp */"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:paddingVertical="@dimen/iy /* 3dp */"
      app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
      app:layout_constraintEnd_toEndOf="@id/ge"
      app:layout_constraintStart_toStartOf="@id/ge"
      app:layout_constraintTop_toBottomOf="@id/ge" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/ys"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="bg_time_list,time_list" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/blank_top">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/bf.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_play_tip_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/a4m /* #FF7D53FF */"
      app:title="@string/tm /* "Room tips" */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/iz /* 30dp */"
      android:textSize="@dimen/ze /* 12sp */"
      android:textColor="@color/a8w /* #FFCCCAD0 */"
      android:gravity="center_vertical"
      android:background="@color/mv /* #FFF6F5F7 */"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:text="@string/tl /* "tips: The user can see this tip after entering the room" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/fy /* 15dp */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/un"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:textSize="@dimen/zh /* 15sp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:textColorHint="@color/a8v /* #FF8E899A */"
      android:gravity="start"
      android:background="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/fy /* 15dp */"
      android:paddingTop="@dimen/h5 /* 20dp */"
      android:paddingRight="@dimen/fy /* 15dp */"
      android:paddingBottom="@dimen/h5 /* 20dp */"
      android:hint="@string/aok /* "Please enter content" */"
      android:maxLength="300"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/fy /* 15dp */"
      android:paddingVertical="@dimen/h5 /* 20dp */" />
</LinearLayout>
```

## res/layout/bg.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/ax2 /* "Theme" */" />
  <TextView
      android:id="@id/b4w"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:paddingTop="@dimen/l6 /* 6dp */"
      android:paddingBottom="@dimen/l6 /* 6dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      android:text="@string/qz /* "Customize" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:paddingVertical="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:padding="@dimen/l6 /* 6dp */"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/bh.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_setting_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/a4m /* #FF7D53FF */"
      app:rightTitleSize="@dimen/gg /* 17dp */"
      app:title="@string/b3o /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true"
      android:overScrollMode="never">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="wrap_content">
      <View
          android:id="@id/g1"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/aq5"
          app:layout_constraintTop_toTopOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/al5"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center"
          android:layout_marginTop="@dimen/fp /* 14dp */"
          android:text="@string/b2d /* "Room name" */"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/al3"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:textColorHint="@color/a8v /* #FF8E899A */"
          android:background="@null"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:hint="@string/aox /* "Please set the room title" */"
          android:maxLength="15"
          android:textCursorDrawable="@null"
          android:layout_marginStart="15dp"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          android:layout_toEndOf="@id/al5"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/al5"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/al5"
          app:layout_constraintTop_toTopOf="@id/al5" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/aq5"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="14dp"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center"
          android:text="@string/al7 /* "Password" */"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/aq3"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:textColorHint="@color/a8v /* #FF8E899A */"
          android:background="@null"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:hint="@string/aow /* "Please set the room password" */"
          android:maxLength="8"
          android:inputType="number"
          android:textCursorDrawable="@null"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          android:layout_toEndOf="@id/aq5"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/aq5"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/aq5"
          app:layout_constraintTop_toTopOf="@id/aq5" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/aq5" />
      <View
          android:id="@id/g2"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/as6"
          app:layout_constraintTop_toTopOf="@id/bg_layout" />
      <View
          android:id="@id/blank"
          android:layout_width="match_parent"
          android:layout_height="@dimen/fp /* 14dp */"
          app:layout_constraintTop_toBottomOf="@id/aq5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bg_layout"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:text="@string/awn /* "Theme" */"
          android:drawableEnd="@drawable/fd"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/blank" />
      <View
          android:id="@id/bg_layout_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/bg_layout" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/vn"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:text="@string/awm /* "Cover Photo of the Room" */"
          android:drawableEnd="@drawable/fd"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/bg_layout" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/vn" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_title_room_model"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:text="@string/b12 /* "Room mode" */"
          android:layout_weight="1"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toStartOf="@id/tv_room_model"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/vn" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_model"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a4m /* #FF7D53FF */"
          android:gravity="center_vertical"
          android:layout_marginEnd="@dimen/gm /* 18dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toStartOf="@id/ic_room_model"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <ImageView
          android:id="@id/ic_room_model"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@drawable/fd"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <View
          android:id="@id/room_model_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_model" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_a"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3s /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/tv_room_model" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au6"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b_a"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b_a" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_b"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3t /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_a" />
      <View
          android:id="@id/aeu"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          app:layout_constraintTop_toBottomOf="@id/b_b" />
      <TextView
          android:id="@id/tv_small_gift_effect"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:text="@string/bek /* "Small gift special effects" */"
          android:layout_weight="1"
          android:layout_centerVertical="true"
          android:layout_marginStart="15dp"
          app:layout_constraintEnd_toStartOf="@id/sb_small_gift_effect"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/aeu" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_small_gift_effect"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="#ffffffff"
          android:checked="false"
          android:layout_centerVertical="true"
          android:layout_alignParentEnd="true"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_small_gift_effect"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toT
```

## res/layout/bi.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_settings_by_audience_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:title="@string/a7g /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/b3h"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l9 /* 62dp */"
          android:background="@color/og /* #FFFCFCFC */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textStyle="bold"
          android:textColor="@color/c6 /* #FF333333 */"
          android:text="@string/b3q /* "All notifications" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/b3h"
          app:layout_constraintStart_toStartOf="@id/b3h"
          app:layout_constraintTop_toTopOf="@id/b3h" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au0"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_1"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b3h"
          app:layout_constraintEnd_toEndOf="@id/b3h"
          app:layout_constraintTop_toTopOf="@id/b3h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:text="@string/b3r /* "Lucky Gift Notification" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/beg"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au2"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_2"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/beg"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <View
          android:id="@id/beg"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/l9 /* 62dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:text="@string/b3u /* "Gift Announcement" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/ben"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au3"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_3"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/ben"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <View
          android:id="@id/ben"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/l9 /* 62dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_a"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3s /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/ben" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au6"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_4"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b_a"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b_a" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_b"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3t /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_a" />
      <View
          android:id="@id/bf8"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_b" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b6h"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3v /* "Gift special effects" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/bf8" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au4"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_5"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b6h"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b6h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b6i"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3w /* "Including gift trajectory and gift special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b6h" />
      <View
          android:id="@id/beo"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b6i" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b9m"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3x /* "Game notifications" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beo" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au5"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dime
```

## res/layout/bj.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <ImageView
      android:id="@id/a5u"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:src="@mipmap/la"
      android:scaleType="centerCrop" />
  <View
      android:id="@id/a5v"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/as /* #80000000 */" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:barBackColor="@color/a8t /* #00000000 */"
      app:hasLine="true"
      app:hasRightImg="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftImgRes="@drawable/fc"
      app:lineColor="@color/a9v /* #1AFFFFFF */"
      app:rightImageState="bfj"
      app:title="@string/aey /* "My local music" */"
      app:titleColor="@color/a9t /* #FFFFFFFF */"
      app:titleSize="@dimen/gm /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ab8"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      android:src="@mipmap/a1d"
      android:scaleType="centerCrop"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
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

## res/layout/bk.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_search_room_0">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a8s"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_gravity="center_vertical"
      android:paddingTop="@dimen/f5 /* 12dp */"
      android:paddingBottom="@dimen/f5 /* 12dp */"
      android:src="@drawable/fb"
      android:paddingStart="@dimen/h5 /* 20dp */"
      android:paddingEnd="@dimen/k9 /* 4dp */"
      android:paddingVertical="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/gg"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/gg" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/gg"
      android:layout_width="0dp"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:layout_marginTop="@dimen/ky /* 52dp */"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/a8s"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2r"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:src="@mipmap/a52"
      android:layout_marginStart="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/gg"
      app:layout_constraintStart_toStartOf="@id/gg"
      app:layout_constraintTop_toTopOf="@id/gg" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/aul"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8h /* #FF333333 */"
      android:textColorHint="@color/a8i /* #FF999999 */"
      android:ellipsize="end"
      android:background="@color/a8t /* #00000000 */"
      android:paddingLeft="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ku /* 5dp */"
      android:layout_marginLeft="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/ku /* 5dp */"
      android:hint="@string/b5c /* "Search for nick/ID/title" */"
      android:lines="1"
      android:maxLength="20"
      android:layout_weight="1"
      android:inputType="text"
      android:textCursorDrawable="@null"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginHorizontal="@dimen/ku /* 5dp */"
      android:paddingHorizontal="@dimen/ku /* 5dp */"
      android:autofillHints="@string/b5c /* "Search for nick/ID/title" */"
      app:layout_constraintBottom_toBottomOf="@id/gg"
      app:layout_constraintEnd_toStartOf="@id/tv_cancel"
      app:layout_constraintStart_toEndOf="@id/a2r"
      app:layout_constraintTop_toTopOf="@id/gg" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_cancel"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_vertical"
      android:paddingLeft="@dimen/f5 /* 12dp */"
      android:paddingRight="@dimen/f5 /* 12dp */"
      android:text="@string/anl /* "Search" */"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      android:paddingHorizontal="@dimen/f5 /* 12dp */"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/gg"
      app:layout_constraintEnd_toEndOf="@id/gg"
      app:layout_constraintTop_toTopOf="@id/gg"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/a0v"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="tv_search_history_title, iv_search_clear_history, flow_search" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_search_history_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginTop="@dimen/io /* 28dp */"
      android:text="@string/b5d /* "Historical search" */"
      android:layout_marginStart="@dimen/hg /* 22dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/aul" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_search_clear_history"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/uc"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_search_history_title"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_search_history_title" />
  <com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout
      android:id="@id/flow_search"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginLeft="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/ku /* 5dp */"
      android:layout_marginHorizontal="@dimen/ku /* 5dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_search_history_title" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/flow_search">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/recycler_view"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:overScrollMode="never" />
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/bl.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="@dimen/l1 /* 55dp */"
    android:orientation="horizontal"
    android:paddingLeft="@dimen/fy /* 15dp */"
    android:paddingRight="@dimen/fy /* 15dp */"
    android:paddingHorizontal="@dimen/fy /* 15dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_national_flag"
      android:layout_width="@dimen/i_ /* 26dp */"
      android:layout_height="@dimen/gm /* 18dp */"
      android:layout_gravity="start|center_vertical"
      android:contentDescription="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b4r"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zh /* 15sp */"
      android:textColor="@color/c6 /* #FF333333 */"
      android:layout_gravity="start|center_vertical"
      android:layout_marginStart="@dimen/k_ /* 40dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_gravity="end|center_vertical"
      android:src="@drawable/fd"
      android:contentDescription="@null" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:layout_gravity="bottom"
      android:background="@color/o2 /* #FFEBEBEB */" />
</FrameLayout>
```

## res/layout/bm.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/agp"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@android:color/transparent">
  <com.dika.mobile.room.gift.widget.GiftPagerSelector
      android:id="@id/ze"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      app:pager_selector_type="a4" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/bn.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_settings_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:title="@string/b6d /* "Setting" */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b7f"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/aaz /* "Language" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/hw"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/ab /* "Account" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/as_"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/aw0 /* "Reset Password" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/nn"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/b6h /* "Clear Cache" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <LinearLayout
      android:id="@id/al"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:paddingLeft="16dp"
      android:paddingRight="16dp"
      android:paddingHorizontal="16dp">
    <androidx.appcompat.widget.AppCompatTextView
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:gravity="center_vertical"
        android:text="@string/b6e /* "About Us" */"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bdz"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="@color/a8w /* #FFCCCAD0 */"
        android:text=""
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.AppCompatImageView
        android:layout_width="@dimen/ls /* 8dp */"
        android:layout_height="wrap_content"
        android:src="@drawable/fd"
        android:contentDescription="@null" />
  </LinearLayout>
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/n5"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/mw /* "Child Safety Policy" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bd8"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/bea /* "User Agreement" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <LinearLayout
      android:id="@id/bda"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:paddingLeft="16dp"
      android:paddingRight="16dp"
      android:visibility="gone"
      android:paddingHorizontal="16dp">
    <androidx.appcompat.widget.AppCompatTextView
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:textSize="@dimen/g8 /* 16dp */"
        android:textColor="@color/a8u /* #FF15073F */"
        android:gravity="center_vertical"
        android:text="@string/b6u /* "Context switching" */"
        android:layout_weight="1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/bd_"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="@color/a8w /* #FFCCCAD0 */"
        android:text=""
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.AppCompatImageView
        android:layout_width="@dimen/ls /* 8dp */"
        android:layout_height="wrap_content"
        android:src="@drawable/fd"
        android:contentDescription="@null" />
  </LinearLayout>
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/azv"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:visibility="gone"
      android:text="@string/b_n /* "测试工具" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/azu"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l7 /* 60dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center_vertical"
      android:paddingLeft="@dimen/g8 /* 16dp */"
      android:paddingRight="@dimen/g8 /* 16dp */"
      android:text="@string/b_p /* "Network Diagnosis" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/g8 /* 16dp */"
      app:drawableEndCompat="@drawable/fd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ag4"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kv /* 50dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:gravity="center"
      android:layout_margin="@dimen/iz /* 30dp */"
      android:text="@string/b6r /* "Sign out" */"
      app:d_radius="@dimen/i1 /* 25dp */"
      app:drawableType="avb"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
</LinearLayout>
```

## res/layout/bo.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_share_to_fans_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:title="@string/b74 /* "Share to" */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b_o"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l2 /* 56dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/og /* #FFFCFCFC */" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/uo"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:textColorHint="@color/a8w /* #FFCCCAD0 */"
      android:background="@drawable/rl"
      android:paddingLeft="@dimen/m2 /* 9dp */"
      android:paddingRight="@dimen/m2 /* 9dp */"
      android:hint="@string/b71 /* "Search by ID/Name" */"
      android:maxLength="16"
      android:drawablePadding="@dimen/m2 /* 9dp */"
      android:inputType="text"
      android:drawableStart="@mipmap/ud"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:paddingHorizontal="@dimen/m2 /* 9dp */"
      app:layout_constraintBottom_toBottomOf="@id/b_o"
      app:layout_constraintEnd_toStartOf="@id/b_n"
      app:layout_constraintStart_toStartOf="@id/b_o"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:layout_constraintTop_toTopOf="@id/b_o" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_n"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/kr /* 48dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_gravity="center_vertical"
      android:text="@string/anl /* "Search" */"
      android:paddingStart="@dimen/f5 /* 12dp */"
      android:paddingEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/uo"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/uo" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      app:layout_constraintBottom_toTopOf="@id/ba1"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b_o">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/o8"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/o6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ba1"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kv /* 50dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:padding="@dimen/el /* 0dp */"
      android:layout_marginLeft="@dimen/kn /* 46dp */"
      android:layout_marginRight="@dimen/kn /* 46dp */"
      android:layout_marginBottom="@dimen/ju /* 36dp */"
      android:text="@string/b72 /* "Share" */"
      android:alpha="0.5"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/kn /* 46dp */"
      app:d_radius="@dimen/i1 /* 25dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</androidx.constraintlayout.widget.ConstraintLayout>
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

## res/values/attrs.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <attr name="a" format="integer" />
  <attr name="b" format="reference" />
  <attr name="c" format="reference" />
  <attr name="d" format="reference" />
  <attr name="e" format="reference" />
  <attr name="f" format="reference" />
  <attr name="g" format="dimension|enum">
    <enum name="bgp" value="0" />
  </attr>
  <attr name="h" format="reference" />
  <attr name="i" format="reference" />
  <attr name="j" format="reference" />
  <attr name="k" format="reference" />
  <attr name="l" format="reference" />
  <attr name="m" format="reference" />
  <attr name="n" format="reference" />
  <attr name="o" format="reference" />
  <attr name="p" format="reference" />
  <attr name="q" format="reference" />
  <attr name="r" format="reference" />
  <attr name="s" format="reference|color" />
  <attr name="t" format="reference" />
  <attr name="u" format="reference" />
  <attr name="v" format="string" />
  <attr name="w" format="reference" />
  <attr name="x" format="reference" />
  <attr name="y" format="reference" />
  <attr name="z" format="reference" />
  <attr name="a0" format="reference" />
  <attr name="a1" format="reference" />
  <attr name="a2" format="reference" />
  <attr name="a3" format="reference" />
  <attr name="a4" format="reference" />
  <attr name="a5" format="reference" />
  <attr name="a6" format="reference" />
  <attr name="a7" format="reference" />
  <attr name="a8" format="reference" />
  <attr name="a9" format="reference" />
  <attr name="a_" format="string" />
  <attr name="aa" format="float" />
  <attr name="ab" format="string" />
  <attr name="ac" format="reference" />
  <attr name="ad" format="reference" />
  <attr name="ae" format="boolean" />
  <attr name="af" format="reference" />
  <attr name="ag" format="reference" />
  <attr name="ah" format="enum">
    <enum name="vy" value="0" />
    <enum name="vx" value="1" />
    <enum name="mk" value="2" />
    <enum name="aw7" value="3" />
    <enum name="aw6" value="4" />
    <enum name="axh" value="5" />
  </attr>
  <attr name="ai" format="enum">
    <enum name="vy" value="0" />
    <enum name="vx" value="1" />
    <enum name="mk" value="2" />
    <enum name="fo" value="3" />
    <enum name="axh" value="4" />
  </attr>
  <attr name="aj" format="boolean" />
  <attr name="ak" format="boolean" />
  <attr name="al" format="float" />
  <attr name="am" format="flags">
    <flag name="w" value="65536" />
    <flag name="n" value="4096" />
    <flag name="a" value="2" />
    <flag name="a6" value="1" />
    <flag name="ac" value="4" />
    <flag name="q" value="8" />
  </attr>
  <attr name="an" format="reference" />
  <attr name="ao" format="enum">
    <enum name="v" value="0" />
    <enum name="d" value="45" />
    <enum name="g" value="90" />
    <enum name="h" value="135" />
    <enum name="a5" value="180" />
    <enum name="ai" value="225" />
    <enum name="af" value="270" />
    <enum name="ae" value="315" />
  </attr>
  <attr name="ap" format="enum">
    <enum name="fx" value="0" />
    <enum name="nv" value="1" />
    <enum name="ns" value="2" />
    <enum name="du" value="3" />
    <enum name="oa" value="4" />
  </attr>
  <attr name="aq" format="boolean" />
  <attr name="ar" format="boolean" />
  <attr name="as" format="reference" />
  <attr name="at" format="enum">
    <enum name="avq" value="0" />
    <enum name="v6" value="1" />
  </attr>
  <attr name="au" format="reference|float" />
  <attr name="av" format="boolean" />
  <attr name="aw" format="reference" />
  <attr name="ax" format="boolean" />
  <attr name="ay" format="enum">
    <enum name="ax2" value="0" />
    <enum name="ax0" value="1" />
    <enum name="vz" value="2" />
  </attr>
  <attr name="az" format="dimension" />
  <attr name="b0" format="dimension" />
  <attr name="b1" format="string" />
  <attr name="b2" format="string" />
  <attr name="b3" format="enum">
    <enum name="ou" value="0" />
    <enum name="awp" value="1" />
  </attr>
  <attr name="b4" format="reference" />
  <attr name="b5" format="boolean" />
  <attr name="b6" format="dimension" />
  <attr name="b7" format="dimension" />
  <attr name="b8" format="reference" />
  <attr name="b9" format="dimension" />
  <attr name="b_" format="enum">
    <enum name="am7" value="0" />
    <enum name="bcz" value="1" />
  </attr>
  <attr name="ba" format="enum">
    <enum name="am7" value="0" />
    <enum name="ade" value="1" />
    <enum name="add" value="2" />
    <enum name="dl" value="3" />
    <enum name="dk" value="4" />
  </attr>
  <attr name="bb" format="reference" />
  <attr name="bc" format="color" />
  <attr name="bd" format="dimension" />
  <attr name="be" format="dimension" />
  <attr name="bf" format="dimension" />
  <attr name="bg" format="dimension" />
  <attr name="bh" format="float" />
  <attr name="bi" format="reference|color" />
  <attr name="bj" format="reference|color" />
  <attr name="bk" format="color" />
  <attr name="bl" format="enum">
    <enum name="awu" value="3" />
    <enum name="awt" value="5" />
    <enum name="aws" value="9" />
    <enum name="akh" value="14" />
    <enum name="aua" value="15" />
    <enum name="cd" value="16" />
  </attr>
  <attr name="bm" format="reference|color" />
  <attr name="bn" format="reference|color" />
  <attr name="bo" format="reference|color" />
  <attr name="bp" format="reference|color" />
  <attr name="bq" format="reference|color" />
  <attr name="br" format="enum">
    <enum name="ag" value="8388661" />
    <enum name="ah" value="8388659" />
    <enum name="e" value="8388693" />
    <enum name="f" value="8388691" />
  </attr>
  <attr name="bs" format="dimension" />
  <attr name="bt" format="reference" />
  <attr name="bu" format="color" />
  <attr name="bv" format="dimension" />
  <attr name="bw" format="dimension" />
  <attr name="bx" format="enum">
    <enum name="v" value="0" />
    <enum name="d" value="45" />
    <enum name="g" value="90" />
    <enum name="h" value="135" />
    <enum name="a5" value="180" />
    <enum name="ai" value="225" />
    <enum name="af" value="270" />
    <enum name="ae" value="315" />
  </attr>
  <attr name="by" format="color" />
  <attr name="bz" format="color" />
  <attr name="c0" format="color" />
  <attr name="c1" format="color" />
  <attr name="c2" format="dimension" />
  <attr name="c3" format="boolean" />
  <attr name="c4" format="enum">
    <enum name="ae9" value="0" />
    <enum name="arv" value="1" />
    <enum name="b25" value="2" />
    <enum name="iv" value="3" />
    <enum name="awz" value="5" />
    <enum name="u9" value="6" />
  </attr>
  <attr name="c5" format="dimension" />
  <attr name="c6" format="boolean" />
  <attr name="c7" format="boolean" />
  <attr name="c8" format="boolean" />
  <attr name="c9" format="reference|dimension" />
  <attr name="c_" format="boolean" />
  <attr name="ca" format="reference|float" />
  <attr name="cb" format="boolean" />
  <attr name="cc" format="dimension" />
  <attr name="cd" format="dimension|enum">
    <enum name="e7" value="-1" />
  </attr>
  <attr name="ce" format="flags">
    <flag name="anq" value="1" />
    <flag name="vj" value="2" />
    <flag name="a1w" value="4" />
    <flag name="avo" value="8" />
    <flag name="cn" value="-1" />
    <flag name="am7" value="0" />
  </attr>
  <attr name="cf" format="boolean" />
  <attr name="cg" format="reference" />
  <attr name="ch" format="reference" />
  <attr name="ci" format="reference" />
  <attr name="cj" format="reference" />
  <attr name="ck" format="reference" />
  <attr name="cl" format="dimension" />
  <attr name="cm" format="float" />
  <attr name="cn" format="dimension" />
  <attr name="co" format="color" />
  <attr name="cp" format="color" />
  <attr name="cq" format="color" />
  <attr name="cr" format="color" />
  <attr name="cs" format="color" />
  <attr name="ct" format="color" />
  <attr name="cu" format="dimension" />
  <attr name="cv" format="dimension" />
  <attr name="cw" format="dimension" />
  <attr name="cx" format="dimension" />
  <attr name="cy" format="dimension" />
  <attr name="cz" format="dimension" />
  <attr name="d0" format="dimension" />
  <attr name="d1" format="dimension" />
  <attr name="d2" format="reference" />
  <attr name="d3" format="reference" />
  <attr name="d4" format="boolean" />
  <attr name="d5" format="reference" />
  <attr name="d6" format="reference" />
  <attr name="d7" format="reference" />
  <attr name="d8" format="color" />
  <attr name="d9" format="enum">
    <enum name="am7" value="0" />
    <enum name="va" value="1" />
    <enum name="an7" value="2" />
  </attr>
  <attr name="d_" format="dimension" />
  <attr name="da" format="dimension" />
  <attr name="db" format="dimension" />
  <attr name="dc" format="dimension" />
  <attr name="dd" format="dimension" />
  <attr name="de" format="color" />
  <attr name="df" format="color" />
  <attr name="dg" format="dimension" />
  <attr name="dh" format="dimension" />
  <attr name="di" format="float" />
  <attr name="dj" format="enum">
    <enum name="ae9" value="1" />
    <enum name="b25" value="2" />
    <enum name="arv" value="3" />
    <enum name="iv" value="4" />
  </attr>
  <attr name="dk" format="color" />
  <attr name="dl" format="color" />
  <attr name="dm" format="dimension" />
  <attr name="dn" format="string" />
  <attr name="do" format="color" />
  <attr name="dp" format="dimension" />
  <attr name="dq" format="string" />
  <attr name="dr" format="reference" />
  <attr name="ds" format="reference" />
  <attr name="dt" format="reference" />
  <attr name="du" format="reference" />
  <attr name="dv" format="reference" />
  <attr name="dw" format="reference" />
  <attr name="dx" format="flags">
    <flag name="mo" value="16" />
    <flag name="b25" value="48" />
    <flag name="iv" value="80" />
  </attr>
  <attr name="dy" format="dimension" />
  <attr name="dz" format="reference" />
  <attr name="e0" format="reference|enum">
    <enum name="awx" value="0" />
    <enum name="bgg" value="1" />
    <enum name="a4u" value="2" />
  </attr>
  <attr name="e1" format="reference" />
  <attr name="e2" format="reference" />
  <attr name="e3" format="color" />
  <attr name="e4" format="enum">
    <enum name="awu" value="3" />
    <enum name="awt" value="5" />
    <enum name="aws" value="9" />
    <enum name="akh" value="14" />
    <enum name="aua" value="15" />
    <enum name="cd" value="16" />
  </attr>
  <attr name="e5" format="boolean" />
  <attr name="e6" format="boolean" />
  <attr name="e7" format="color" />
  <attr name="e8" format="enum">
    <enum name="mk" value="0" />
    <enum name="awz" value="2" />
    <enum name="u9" value="4" />
  </attr>
  <attr name="e9" format="color" />
  <attr name="e_" format="dimension" />
  <attr name="ea" format="enum">
    <enum name="am8" value="0" />
    <enum name="avs" value="2" />
    <enum name="bgl" value="3" />
    <enum name="au8" value="4" />
    <enum name="o1" value="5" />
  </attr>
  <attr name="eb" format="enum">
    <enum name="nb" value="0" />
    <enum name="qs" value="2" />
    <enum name="asq" value="4" />
  </attr>
  <attr name="ec" format="enum">
    <enum name="bfj" value="0" />
    <enum name="a72" value="4" />
    <enum name="a0_" value="8" />
  </attr>
  <attr name="ed" format="integer" />
  <attr name="ee" format="dimension" />
  <attr name="ef" format="enum">
    <enum name="am8" value="0" />
    <enum name="ake" value="2" />
    <enum name="akf" value="4" />
    <enum name="akg" value="8" />
  </attr>
  <attr name="eg" format="dimension" />
  <attr name="eh" format="dimension" />
  <attr name="ei" format="integer" />
  <attr name="ej" format="color" />
  <attr name="ek" format="dimension" />
  <attr name="el" format="dimension" />
  <attr name="em" format="color" />
  <attr name="en" format="dimension" />
  <attr name="eo" format="boolean" />
  <attr name="ep" format="boolean" />
  <attr name="eq" format="reference" />
  <attr name="er" format="reference" />
  <attr name="es" format="enum">
    <enum name="a72" value="4" />
    <enum name="a0_" value="8" />
  </attr>
  <attr name="et" format="reference" />
  <attr name="eu" format="reference" />
  <attr name="ev" format="boolean" />
  <attr name="ew" format="reference" />
  <attr name="ex" format="reference" />
  <attr name="ey" format="enum">
    <enum name="a6b" value="1" />
    <enum name="mh" value="2" />
  </attr>
  <attr name="ez" format="float" />
  <attr name="f0" format="float" />
  <attr name="f1" format="color" />
  <attr name="f2" format="integer" />
  <attr name="f3" format="boolean" />
  <attr name="f4" format="boolean" />
  <attr name="f5" format="reference" />
  <attr name="f6" format="color" />
  <attr name="f7" format="enum">
    <enum name="awu" value="3" />
    <enum name="awt" value="5" />
    <enum name="aws" value="9" />
    <enum name="akh" value="14" />
    <enum name="aua" value="15" />
    <enum name="cd" value="16" />
  </attr>
  <attr name="f8" format="color" />
  <attr name="f9" format="enum">
    <enum name="r" value="0" />
    <enum name="aj" value="1" />
  </attr>
  <attr name="f_" format="color" />
  <attr name="fa" format="dimension" />
  <attr name="fb" format="boolean" />
  <attr name="fc" format="reference" />
  <attr name="fd" format="string" />
  <attr name="fe" format="reference" />
  <attr name="ff" format="reference" />
  <attr name="fg" format="reference" />
  <attr name="fh" format="reference" />
  <attr name="fi" format="boolean" />
  <attr name="fj" format="enum">
    <enum name="ag" value="8388661" />
    <enum name="ah" value="8388659" />
    <enum name="e" value="8388693" />
    <enum name="f" value="8388691" />
  </attr>
  <attr name="fk" format="dimension" />
  <attr name="fl" format="dimension" />
  <attr name="fm" format="color" />
  <attr name="fn" format="boolean" />
  <attr name="fo" format="reference" />
  <attr name="fp" format="reference" />
  <attr name="fq" format="color" />
  <attr name="fr" format="dimension" />
  <attr name="fs" format="dimension" />
  <attr name="ft" format="reference" />
  <attr name="fu" format="reference" />
  <attr name="fv" format="boolean" />
  <attr name="fw" format="dimension" />
  <attr name="fx" format="color" />
  <attr name="fy" format="boolean" />
  <attr name="fz" format="dimension" />
  <attr name="g0" format="dimension" />
  <attr name="g1" format="dimension" />
  <attr name="g2" format="dimension" />
  <attr name="g3" format="dimension" />
  <attr name="g4" format="reference" />
  <attr name="g5" format="dimension" />
  <attr name="g6" format="color" />
  <attr name="g7" format="dimension" />
  <attr name="g8" format="reference" />
  <attr name="g9" format="color" />
  <attr name="g_" format="boolean" />
  <attr name="ga" format="dimension" />
  <attr name="gb" format="reference" />
  <attr name="gc" format="string" />
  <attr name="gd" format="float" />
  <attr name="ge" format="dimension" />
  <attr name="gf" format="string" />
  <attr name="gg" format="reference" />
  <attr name="gh" format="color" />
  <attr name="gi" format="boolean" />
  <attr name="gj" format="dimension" />
  <attr name="gk" format="color" />
  <attr name="gl" format="boolean" />
  <attr name="gm" format="boolean" />
  <attr name="gn" format="reference" />
  <attr name="go" format="flags">
    <flag name="b21" value="17" />
    <flag name="b2g" value="1" />
    <flag name="b2h" value="16" />
    <flag name="add" value="256" />
    <flag name="ade" value="4096" />
  </attr>
  <attr name="gp" format="boolean" />
  <attr name="gq" format="color" />
  <attr name="gr" format="color" />
  <attr name="gs" format="reference" />
  <attr name="gt" format="color" />
  <attr name="gu" format="reference" />
  <attr name="gv" format="boolean" />
  <attr name="gw" format="dimension" />
  <attr name="gx" format="dimension" />
  <attr name="gy" format="dimension" />
  <attr name="gz" format="color" />
  <attr name="h0" format="boolean" />
  <attr name="h1" format="reference" />
  <attr name="h2" format="string" />
  <attr name="h3" format="reference" />
  <attr name="h4" format="dimension" />
  <attr name="h5" format="flags">
    <flag name="b25" value="48" />
    <flag name="iv" value="80" />
    <flag name="ae9" value="3" />
    <flag name="arv" value="5" />
    <flag name="mo" value="16" />
    <flag name="v_" value="112" />
    <flag name="mn" value="1" />
    <flag name="mk" value="17" />
    <flag name="awz" value="8388611" />
    <flag name="u9" value="8388613" />
  </attr>
  <attr name="h6" format="reference" />
  <attr name="h7" format="reference|color" />
  <attr name="h8" format="reference" />
  <attr name="h9" format="reference" />
  <attr name="h_" format="reference" />
  <attr name="ha" format="reference" />
  <attr name="hb" format="reference" />
  <attr name="hc" format="color" />
  <attr name="hd" format="color" />
  <attr name="he" format="color" />
  <attr name="hf" format="color" />
  <attr name="hg" format="color" />
  <attr name="hh" format="color" />
  <attr name="hi" format="color" />
  <attr name="hj" format="color" />
  <attr name="hk" format="reference|color" />
  <attr name="hl" format="color" />
  <attr name="hm" format="reference|string|integer|boolean|color|float|dimension|fraction" />
  <attr name="hn" format="color" />
  <attr name="ho" format="color" />
  <attr name="hp" format="color" />
  <attr name="hq" format="color" />
  <attr name="hr" format="color" />
  <attr name="hs" format="color" />
  <attr name="ht" format="color" />
  <attr name="hu" format="color" />
  <attr name="hv" format="color" />
  <attr name="hw" format="color" />
  <attr name="hx" format="color" />
  <attr name="hy" format="color" />
  <attr name="hz" format="color" />
  <attr name="i0" format="color" />
  <attr name="i1" format="color" />
  <attr name="i2" format="color" />
  <attr name="i3" format="color" />
  <attr name="i4" format="color" />
  <attr name="i5" format="color" />
  <attr name="i6" format="color" />
  <attr name="i7" format="reference|enum">
    <enum name="qr" value="0" />
    <enum name="aen" value="1" />
    <enum name="e7" value="2" />
  </attr>
  <attr name="i8" format="color" />
  <attr name="i9" format="color" />
  <attr name="i_" format="color" />
  <attr name="ia" format="color" />
  <attr name="ib" format="color" />
  <attr name="ic" format="color" />
  <attr name="id" format="color" />
  <attr name="ie" format="color" />
  <attr name="if" format="color" />
  <attr name="ig" format="reference" />
  <attr name="ih" format="dimension" />
  <attr name="ii" format="enum">
    <enum name="am7" value="0" />
    <enum name="arv" value="1" />
    <enum name="ae9" value="2" />
    <enum name="bgz" value="3" />
    <enum name="bgy" value="4" />
  </attr>
  <attr name="ij" format="reference" />
  <attr name="ik" format="reference" />
  <attr name="il" format="reference" />
  <attr name="im" format="string" />
  <attr name="in" format="string" />
  <attr name="io" format="reference" />
  <attr name="ip" format="reference" />
  <attr name="iq" format="string" />
  <attr name="ir" format="dimension" />
  <attr name="is" format="dimension" />
  <attr name="it" format="dimension" />
  <attr name="iu" format="dimension" />
  <attr name="iv" format="dimension" />
  <attr name="iw" format="dimension" />
  <attr name="ix" format="dimension" />
  <attr name="iy" format="dimension" />
  <attr name="iz" format="dimension" />
  <attr name="j0" format="dimension" />
  <attr name="j1" format="dimension" />
  <attr name="j2" format="dimension" />
  <attr name="j3" format="dimension" />
  <attr name="j4" format="string" />
  <attr name="j5" format="color" />
  <attr name="j6" format="float" />
  <attr name="j7" format="reference" />
  <attr name="j8" format="reference" />
  <attr name="j9" format="enum">
    <enum name="asr" value="0" />
    <enum name="qm" value="1" />
  </attr>
  <attr name="j_" format="enum">
    <enum name="asr" value="0" />
    <enum name="qm" value="1" />
  </attr>
  <attr name="ja" forma
```

## res/values/bools.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <bool name="a">true</bool>
  <bool name="b">true</bool>
  <bool name="c">false</bool>
  <bool name="d">true</bool>
  <bool name="e">true</bool>
  <bool name="f">true</bool>
  <bool name="g">false</bool>
</resources>

```

## res/values/integers.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <integer name="a">220</integer>
  <integer name="b">150</integer>
  <integer name="c">150</integer>
  <integer name="d">150</integer>
  <integer name="e">127</integer>
  <integer name="f">150</integer>
  <integer name="g">10000</integer>
  <integer name="h">2</integer>
  <integer name="i">300</integer>
  <integer name="j">12451000</integer>
  <integer name="k">320</integer>
  <integer name="a7">300</integer>
  <integer name="a8">350</integer>
  <integer name="a9">200</integer>
  <integer name="a_">250</integer>
  <integer name="aa">75</integer>
  <integer name="ab">150</integer>
  <integer name="ac">0</integer>
  <integer name="ad">4</integer>
  <integer name="ae">100</integer>
  <integer name="af">100</integer>
  <integer name="ag">1</integer>
  <integer name="ah">1</integer>
  <integer name="ai">3</integer>
  <integer name="aj">75</integer>
  <integer name="ak">120</integer>
  <integer name="al">100</integer>
  <integer name="am">250</integer>
  <integer name="an">2</integer>
  <integer name="ao">1</integer>
  <integer name="ap">0</integer>
  <integer name="aq">200</integer>
  <integer name="ar">999</integer>
  <integer name="as">1500</integer>
</resources>

```

## res/values/arrays.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <string-array name="a">
    <item>4777</item>
    <item>7777</item>
    <item>17777</item>
    <item>77777</item>
  </string-array>
  <array name="b">
    <item>#FFFFC876</item>
    <item>#FFD1A070</item>
  </array>
  <array name="c">
    <item>@color/al</item>
    <item>@color/ar</item>
  </array>
  <string-array name="d">
    <item>↑</item>
    <item>@</item>
    <item>#</item>
    <item>A</item>
    <item>B</item>
    <item>C</item>
    <item>D</item>
    <item>E</item>
    <item>F</item>
    <item>G</item>
    <item>H</item>
    <item>I</item>
    <item>J</item>
    <item>K</item>
    <item>L</item>
    <item>M</item>
    <item>N</item>
    <item>O</item>
    <item>P</item>
    <item>Q</item>
    <item>R</item>
    <item>S</item>
    <item>T</item>
    <item>U</item>
    <item>V</item>
    <item>W</item>
    <item>X</item>
    <item>Y</item>
    <item>Z</item>
  </string-array>
  <string-array name="e">
    <item>↑</item>
    <item>#</item>
    <item>A</item>
    <item>B</item>
    <item>C</item>
    <item>D</item>
    <item>E</item>
    <item>F</item>
    <item>G</item>
    <item>H</item>
    <item>I</item>
    <item>J</item>
    <item>K</item>
    <item>L</item>
    <item>M</item>
    <item>N</item>
    <item>O</item>
    <item>P</item>
    <item>Q</item>
    <item>R</item>
    <item>S</item>
    <item>T</item>
    <item>U</item>
    <item>V</item>
    <item>W</item>
    <item>X</item>
    <item>Y</item>
    <item>Z</item>
  </string-array>
  <string-array name="f">
    <item>5</item>
    <item>10</item>
    <item>20</item>
    <item>30</item>
  </string-array>
  <string-array name="g">
    <item>270</item>
    <item>770</item>
    <item>2770</item>
    <item>17770</item>
  </string-array>
</resources>

```

## res/values/plurals.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <plurals name="a">
    <item quantity="one">%d new notification</item>
    <item quantity="other">%d new notifications</item>
  </plurals>
</resources>

```

## res/values/ids.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <item type="id" name="a" />
  <item type="id" name="b" />
  <item type="id" name="c" />
  <item type="id" name="d" />
  <item type="id" name="e" />
  <item type="id" name="f" />
  <item type="id" name="g" />
  <item type="id" name="h" />
  <item type="id" name="i" />
  <item type="id" name="j" />
  <item type="id" name="k" />
  <item type="id" name="l" />
  <item type="id" name="m" />
  <item type="id" name="n" />
  <item type="id" name="o" />
  <item type="id" name="p" />
  <item type="id" name="q" />
  <item type="id" name="r" />
  <item type="id" name="s" />
  <item type="id" name="t" />
  <item type="id" name="u" />
  <item type="id" name="v" />
  <item type="id" name="w" />
  <item type="id" name="x" />
  <item type="id" name="y" />
  <item type="id" name="z" />
  <item type="id" name="a0" />
  <item type="id" name="a1" />
  <item type="id" name="a2" />
  <item type="id" name="a3" />
  <item type="id" name="a4" />
  <item type="id" name="a5" />
  <item type="id" name="a6" />
  <item type="id" name="a7" />
  <item type="id" name="a8" />
  <item type="id" name="a9" />
  <item type="id" name="a_" />
  <item type="id" name="aa" />
  <item type="id" name="ab" />
  <item type="id" name="ac" />
  <item type="id" name="ad" />
  <item type="id" name="ae" />
  <item type="id" name="af" />
  <item type="id" name="ag" />
  <item type="id" name="ah" />
  <item type="id" name="ai" />
  <item type="id" name="aj" />
  <item type="id" name="ak" />
  <item type="id" name="al" />
  <item type="id" name="am" />
  <item type="id" name="an" />
  <item type="id" name="ao" />
  <item type="id" name="ap" />
  <item type="id" name="aq" />
  <item type="id" name="ar" />
  <item type="id" name="as" />
  <item type="id" name="at" />
  <item type="id" name="au" />
  <item type="id" name="av" />
  <item type="id" name="aw" />
  <item type="id" name="ax" />
  <item type="id" name="ay" />
  <item type="id" name="az" />
  <item type="id" name="b0" />
  <item type="id" name="b1" />
  <item type="id" name="b2" />
  <item type="id" name="b3" />
  <item type="id" name="b4" />
  <item type="id" name="b5" />
  <item type="id" name="b6" />
  <item type="id" name="b7" />
  <item type="id" name="b8" />
  <item type="id" name="b9" />
  <item type="id" name="b_" />
  <item type="id" name="ba" />
  <item type="id" name="bb" />
  <item type="id" name="bc" />
  <item type="id" name="bd" />
  <item type="id" name="be" />
  <item type="id" name="bf" />
  <item type="id" name="bg" />
  <item type="id" name="bh" />
  <item type="id" name="bi" />
  <item type="id" name="bj" />
  <item type="id" name="bk" />
  <item type="id" name="bl" />
  <item type="id" name="bm" />
  <item type="id" name="bn" />
  <item type="id" name="bo" />
  <item type="id" name="bp" />
  <item type="id" name="bq" />
  <item type="id" name="br" />
  <item type="id" name="bs" />
  <item type="id" name="bt" />
  <item type="id" name="bu" />
  <item type="id" name="bv" />
  <item type="id" name="bw" />
  <item type="id" name="bx" />
  <item type="id" name="by" />
  <item type="id" name="bz" />
  <item type="id" name="c0" />
  <item type="id" name="c1" />
  <item type="id" name="c2" />
  <item type="id" name="c3" />
  <item type="id" name="c4" />
  <item type="id" name="c5" />
  <item type="id" name="c6" />
  <item type="id" name="c7" />
  <item type="id" name="c8" />
  <item type="id" name="c9" />
  <item type="id" name="c_" />
  <item type="id" name="ca" />
  <item type="id" name="cb" />
  <item type="id" name="cc" />
  <item type="id" name="cd" />
  <item type="id" name="ce" />
  <item type="id" name="cf" />
  <item type="id" name="cg" />
  <item type="id" name="ch" />
  <item type="id" name="ci" />
  <item type="id" name="cj" />
  <item type="id" name="ck" />
  <item type="id" name="cl" />
  <item type="id" name="cm" />
  <item type="id" name="cn" />
  <item type="id" name="co" />
  <item type="id" name="cp" />
  <item type="id" name="cq" />
  <item type="id" name="cr" />
  <item type="id" name="amv1" />
  <item type="id" name="cs" />
  <item type="id" name="ct" />
  <item type="id" name="cu" />
  <item type="id" name="cv" />
  <item type="id" name="cw" />
  <item type="id" name="cx" />
  <item type="id" name="cy" />
  <item type="id" name="cz" />
  <item type="id" name="d0" />
  <item type="id" name="d1" />
  <item type="id" name="d2" />
  <item type="id" name="d3" />
  <item type="id" name="d4" />
  <item type="id" name="d5" />
  <item type="id" name="d6" />
  <item type="id" name="d7" />
  <item type="id" name="d8" />
  <item type="id" name="d9" />
  <item type="id" name="d_" />
  <item type="id" name="da" />
  <item type="id" name="db" />
  <item type="id" name="dc" />
  <item type="id" name="dd" />
  <item type="id" name="de" />
  <item type="id" name="df" />
  <item type="id" name="dg" />
  <item type="id" name="dh" />
  <item type="id" name="di" />
  <item type="id" name="dj" />
  <item type="id" name="dk" />
  <item type="id" name="dl" />
  <item type="id" name="dm" />
  <item type="id" name="dn" />
  <item type="id" name="do" />
  <item type="id" name="dp" />
  <item type="id" name="dq" />
  <item type="id" name="dr" />
  <item type="id" name="ds" />
  <item type="id" name="dt" />
  <item type="id" name="du" />
  <item type="id" name="dv" />
  <item type="id" name="dw" />
  <item type="id" name="dx" />
  <item type="id" name="dy" />
  <item type="id" name="dz" />
  <item type="id" name="e0" />
  <item type="id" name="e1" />
  <item type="id" name="e2" />
  <item type="id" name="e3" />
  <item type="id" name="e4" />
  <item type="id" name="e5" />
  <item type="id" name="e6" />
  <item type="id" name="e7" />
  <item type="id" name="e8" />
  <item type="id" name="e9" />
  <item type="id" name="e_" />
  <item type="id" name="ea" />
  <item type="id" name="eb" />
  <item type="id" name="ec" />
  <item type="id" name="ed" />
  <item type="id" name="ee" />
  <item type="id" name="ef" />
  <item type="id" name="eg" />
  <item type="id" name="eh" />
  <item type="id" name="ei" />
  <item type="id" name="ej" />
  <item type="id" name="ek" />
  <item type="id" name="el" />
  <item type="id" name="em" />
  <item type="id" name="en" />
  <item type="id" name="eo" />
  <item type="id" name="ep" />
  <item type="id" name="eq" />
  <item type="id" name="er" />
  <item type="id" name="es" />
  <item type="id" name="et" />
  <item type="id" name="eu" />
  <item type="id" name="ev" />
  <item type="id" name="ew" />
  <item type="id" name="ex" />
  <item type="id" name="ey" />
  <item type="id" name="ez" />
  <item type="id" name="f0" />
  <item type="id" name="f1" />
  <item type="id" name="f2" />
  <item type="id" name="f3" />
  <item type="id" name="f4" />
  <item type="id" name="f5" />
  <item type="id" name="f6" />
  <item type="id" name="b_reward" />
  <item type="id" name="f7" />
  <item type="id" name="f8" />
  <item type="id" name="b_task" />
  <item type="id" name="f9" />
  <item type="id" name="f_" />
  <item type="id" name="fa" />
  <item type="id" name="fb" />
  <item type="id" name="fc" />
  <item type="id" name="b_who_visit" />
  <item type="id" name="fd" />
  <item type="id" name="fe" />
  <item type="id" name="ff" />
  <item type="id" name="fg" />
  <item type="id" name="banner_view" />
  <item type="id" name="banner_view_default" />
  <item type="id" name="banner_view_loading" />
  <item type="id" name="fh" />
  <item type="id" name="fi" />
  <item type="id" name="fj" />
  <item type="id" name="fk" />
  <item type="id" name="fl" />
  <item type="id" name="fm" />
  <item type="id" name="fn" />
  <item type="id" name="fo" />
  <item type="id" name="beauty_bar_value_tv" />
  <item type="id" name="beauty_big_eyes_fcb" />
  <item type="id" name="beauty_buffing_fcb" />
  <item type="id" name="beauty_face_lift_fcb" />
  <item type="id" name="fp" />
  <item type="id" name="beauty_seek_bar" />
  <item type="id" name="beauty_skin_fcb" />
  <item type="id" name="fq" />
  <item type="id" name="fr" />
  <item type="id" name="fs" />
  <item type="id" name="ft" />
  <item type="id" name="fu" />
  <item type="id" name="fv" />
  <item type="id" name="benefactor_avatar" />
  <item type="id" name="fw" />
  <item type="id" name="fx" />
  <item type="id" name="fy" />
  <item type="id" name="fz" />
  <item type="id" name="g0" />
  <item type="id" name="g1" />
  <item type="id" name="g2" />
  <item type="id" name="bg3" />
  <item type="id" name="g3" />
  <item type="id" name="g4" />
  <item type="id" name="g5" />
  <item type="id" name="g6" />
  <item type="id" name="g7" />
  <item type="id" name="g8" />
  <item type="id" name="g9" />
  <item type="id" name="g_" />
  <item type="id" name="ga" />
  <item type="id" name="gb" />
  <item type="id" name="bg_coin" />
  <item type="id" name="bg_content" />
  <item type="id" name="gc" />
  <item type="id" name="gd" />
  <item type="id" name="bg_cp_tip" />
  <item type="id" name="ge" />
  <item type="id" name="gf" />
  <item type="id" name="gg" />
  <item type="id" name="gh" />
  <item type="id" name="bg_expand_date" />
  <item type="id" name="gi" />
  <item type="id" name="bg_free_barrages" />
  <item type="id" name="gj" />
  <item type="id" name="gk" />
  <item type="id" name="gl" />
  <item type="id" name="gm" />
  <item type="id" name="gn" />
  <item type="id" name="bg_hang_up_tip" />
  <item type="id" name="bg_head" />
  <item type="id" name="go" />
  <item type="id" name="gp" />
  <item type="id" name="gq" />
  <item type="id" name="gr" />
  <item type="id" name="bg_layout" />
  <item type="id" name="bg_layout_line" />
  <item type="id" name="gs" />
  <item type="id" name="gt" />
  <item type="id" name="gu" />
  <item type="id" name="gv" />
  <item type="id" name="gw" />
  <item type="id" name="gx" />
  <item type="id" name="gy" />
  <item type="id" name="gz" />
  <item type="id" name="bg_my_visits" />
  <item type="id" name="bg_num" />
  <item type="id" name="h0" />
  <item type="id" name="h1" />
  <item type="id" name="h2" />
  <item type="id" name="bg_online" />
  <item type="id" name="h3" />
  <item type="id" name="h4" />
  <item type="id" name="bg_point" />
  <item type="id" name="bg_preview" />
  <item type="id" name="bg_preview_blank" />
  <item type="id" name="h5" />
  <item type="id" name="h6" />
  <item type="id" name="h7" />
  <item type="id" name="h8" />
  <item type="id" name="h9" />
  <item type="id" name="h_" />
  <item type="id" name="ha" />
  <item type="id" name="hb" />
  <item type="id" name="bg_room_owner_reward" />
  <item type="id" name="bg_rule" />
  <item type="id" name="bg_search" />
  <item type="id" name="bg_second_diamond" />
  <item type="id" name="hc" />
  <item type="id" name="hd" />
  <item type="id" name="he" />
  <item type="id" name="hf" />
  <item type="id" name="hg" />
  <item type="id" name="hh" />
  <item type="id" name="hi" />
  <item type="id" name="hj" />
  <item type="id" name="hk" />
  <item type="id" name="hl" />
  <item type="id" name="hm" />
  <item type="id" name="hn" />
  <item type="id" name="bg_task" />
  <item type="id" name="bg_third_diamond" />
  <item type="id" name="bg_time_list" />
  <item type="id" name="ho" />
  <item type="id" name="hp" />
  <item type="id" name="hq" />
  <item type="id" name="bg_user_reward" />
  <item type="id" name="hr" />
  <item type="id" name="hs" />
  <item type="id" name="ht" />
  <item type="id" name="bg_wallet1" />
  <item type="id" name="bg_wallet2" />
  <item type="id" name="hu" />
  <item type="id" name="bg_who_visit" />
  <item type="id" name="hv" />
  <item type="id" name="hw" />
  <item type="id" name="hx" />
  <item type="id" name="hy" />
  <item type="id" name="hz" />
  <item type="id" name="i0" />
  <item type="id" name="blank" />
  <item type="id" name="blank1" />
  <item type="id" name="i1" />
  <item type="id" name="blank3" />
  <item type="id" name="i2" />
  <item type="id" name="i3" />
  <item type="id" name="blank_b_2" />
  <item type="id" name="blank_bottom" />
  <item type="id" name="blank_card" />
  <item type="id" name="i4" />
  <item type="id" name="i5" />
  <item type="id" name="i6" />
  <item type="id" name="blank_cp_tip" />
  <item type="id" name="blank_cp_tip_next" />
  <item type="id" name="blank_cp_tip_next_end" />
  <item type="id" name="blank_end" />
  <item type="id" name="i7" />
  <item type="id" name="i8" />
  <item type="id" name="i9" />
  <item type="id" name="i_" />
  <item type="id" name="ia" />
  <item type="id" name="ib" />
  <item type="id" name="ic" />
  <item type="id" name="id" />
  <item type="id" name="ie" />
  <item type="id" name="blank_point" />
  <item type="id" name="if" />
  <item type="id" name="ig" />
  <item type="id" name="ih" />
  <item type="id" name="ii" />
  <item type="id" name="ij" />
  <item type="id" name="ik" />
  <item type="id" name="blank_rule" />
  <item type="id" name="blank_start" />
  <item type="id" name="blank_task" />
  <item type="id" name="blank_time" />
  <item type="id" name="blank_top" />
  <item type="id" name="il" />
  <item type="id" name="im" />
  <item type="id" name="in" />
  <item type="id" name="io" />
  <item type="id" name="ip" />
  <item type="id" name="iq" />
  <item type="id" name="ir" />
  <item type="id" name="is" />
  <item type="id" name="it" />
  <item type="id" name="iu" />
  <item type="id" name="iv" />
  <item type="id" name="iw" />
  <item type="id" name="ix" />
  <item type="id" name="iy" />
  <item type="id" name="iz" />
  <item type="id" name="j0" />
  <item type="id" name="j1" />
  <item type="id" name="j2" />
  <item type="id" name="j3" />
  <item type="id" name="j4" />
  <item type="id" name="j5" />
  <item type="id" name="j6" />
  <item type="id" name="j7" />
  <item type="id" name="j8" />
  <item type="id" name="j9" />
  <item type="id" name="j_" />
  <item type="id" name="ja" />
  <item type="id" name="jb" />
  <item type="id" name="jc" />
  <item type="id" name="jd" />
  <item type="id" name="je" />
  <item type="id" name="jf" />
  <item type="id" name="jg" />
  <item type="id" name="jh" />
  <item type="id" name="ji" />
  <item type="id" name="jj" />
  <item type="id" name="btn_add" />
  <item type="id" name="jk" />
  <item type="id" name="jl" />
  <item type="id" name="jm" />
  <item type="id" name="jn" />
  <item type="id" name="jo" />
  <item type="id" name="btn_back" />
  <item type="id" name="jp" />
  <item type="id" name="jq" />
  <item type="id" name="jr" />
  <item type="id" name="btn_buy" />
  <item type="id" name="js" />
  <item type="id" name="jt" />
  <item type="id" name="btn_cancel" />
  <item type="id" name="btn_cancel_search" />
  <item type="id" name="ju" />
  <item type="id" name="jv" />
  <item type="id" name="btn_close" />
  <item type="id" name="jw" />
  <item type="id" name="btn_confirm" />
  <item type="id" name="jx" />
  <item type="id" name="jy" />
  <item type="id" name="jz" />
  <item type="id" name="k0" />
  <item type="id" name="k1" />
  <item type="id" name="k2" />
  <item type="id" name="k3" />
  <item type="id" name="k4" />
  <item type="id" name="btn_edit_clear" />
  <item type="id" name="k5" />
  <item type="id" name="btn_enter_room" />
  <item type="id" name="btn_expand" />
  <item type="id" name="k6" />
  <item type="id" name="k7" />
  <item type="id" name="k8" />
  <item type="id" name="k9" />
  <item type="id" name="k_" />
  <item type="id" name="ka" />
  <item type="id" name="kb" />
  <item type="id" name="kc" />
  <item type="id" name="kd" />
  <item type="id" name="ke" />
  <item type="id" name="kf" />
  <item type="id" name="kg" />
  <item type="id" name="kh" />
  <item type="id" name="ki" />
  <item type="id" name="kj" />
  <item type="id" name="kk" />
  <item type="id" name="kl" />
  <item type="id" name="km" />
  <item type="id" name="kn" />
  <item type="id" name="ko" />
  <item type="id" name="kp" />
  <item type="id" name="kq" />
  <item type="id" name="kr" />
  <item type="id" name="ks" />
  <item type="id" name="kt" />
  <item type="id" name="ku" />
  <item type="id" name="kv" />
  <item type="id" name="kw" />
  <item type="id" name="kx" />
  <item type="id" name="ky" />
  <item type="id" name="kz" />
  <item type="id" name="l0" />
  <item type="id" name="l1" />
  <item type="id" name="l2" />
  <item type="id" name="l3" />
  <item type="id" name="l4" />
  <item type="id" name="l5" />
  <item type="id" name="l6" />
  <item type="id" name="l7" />
  <item type="id" name="l8" />
  <item type="id" name="l9" />
  <item type="id" name="l_" />
  <item type="id" name="btn_rule" />
  <item type="id" name="la" />
  <item type="id" name="btn_search" />
  <item type="id" name="lb" />
  <item type="id" name="lc" />
  <item type="id" name="ld" />
  <item type="id" name="le" />
  <item type="id" name="lf" />
  <item type="id" name="lg" />
  <item type="id" name="lh" />
  <item type="id" name="li" />
  <item type="id" name="lj" />
  <item type="id" name="lk" />
  <item type="id" name="ll" />
  <item type="id" name="lm" />
  <item type="id" name="ln" />
  <item type="id" name="lo" />
  <item type="id" name="lp" />
  <item type="id" name="lq" />
  <item type="id" name="lr" />
  <item type="id" name="btn_wifi" />
  <item type="id" name="ls" />
  <item type="id" name="lt" />
  <item type="id" name="lu" />
  <item type="id" name="lv" />
  <item type="id" name="lw" />
  <item type="id" name="lx" />
  <item type="id" name="ly" />
  <item type="id" name="lz" />
  <item type="id" name="m0" />
  <item type="id" name="m1" />
  <item type="id" name="m2" />
  <item type="id" name="m3" />
  <item type="id" name="m4" />
  <item type="id" name="m5" />
  <item type="id" name="m6" />
  <item type="id" name="m7" />
  <item type="id" name="m8" />
  <item type="id" name="m9" />
  <item type="id" name="m_" />
  <item type="id" name="ma" />
  <item type="id" name="mb" />
  <item type="id" name="mc" />
  <item type="id" name="md" />
  <item type="id" name="me" />
  <item type="id" name="mf" />
  <item type="id" name="card_chat" />
  <item type="id" name="card_follow" />
  <item type="id" name="mg" />
  <item type="id" name="mh" />
  <item type="id" name="mi" />
  <item type="id" name="mj" />
  <item type="id" name="mk" />
  <item type="id" name="ml" />
  <item type="id" name="mm" />
  <item type="id" name="mn" />
  <item type="id" name="mo" />
  <item type="id" name="mp" />
  <item type="id" name="mq" />
  <item type="id" name="mr" />
  <item type="id" name="ms" />
  <item type="id" name="charm_ranking_bt" />
  <item type="id" name="mt" />
  <item type="id" name="mu" />
  <item type="id" name="mv" />
  <item type="id" name="mw" />
  <item type="id" name="mx" />
  <item type="id" name="my" />
  <item type="id" name="mz" />
  <item type="id" name="n0" />
  <item type="id" name="n1" />
  <item type="id" name="n2" />
  <item type="id" name="n3" />
  <item type="id" name="n4" />
  <item type="id" name="n5" />
  <item type="id" name="n6" />
  <item type="id" name="n7" />
  <item type="id" name="n8" />
  <item type="id" name="n9" />
  <item type="id" name="n_" />
  <item type="id" name="na" />
  <item type="id" name="nb" />
  <item type="id" name="nc" />
  <item type="id" name="nd" />
  <item type="id" name="ne" />
  <item type="id" name="nf" />
  <item type="id" name="ck_pos_owner" />
  <item type="id" name="ng" />
  <item type="id" name="nh" />
  <item type="id" name="ni" />
  <item type="id" name="nj" />
  <item type="id" name="nk" />
  <item type="id" name="nl" />
  <item type="id" name="nm" />
  <item type="id" name="nn" />
  <item type="id" name="no" />
  <item type="id" name="np" />
  <item type="id" name="nq" />
  <item type="id" name="nr" />
  <item type="id" name="ns" />
  <item type="id" name="nt" />
  <item type="id" name="nu" />
  <item type="id" name="nv" />
  <item type="id" name="nw" />
  <item type="id" name="nx" />
  <item type="id" name="ny" />
  <item type="id" name="nz" />
  <item type="id" name="o0" />
  <item type="id" name="o1" />
  <item type="id" name="o2" />
  <item type="id" name="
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
  <string name="ex">حظر دائم</string>
  <string name="ey">السبب:</string>
  <string name="ez">وقت الحظر:</string>
  <string name="f0">اليوم</string>
  <string name="f1">الابدا</string>
  <string name="f2">شهر واحد</string>
  <string name="f3">الاسبوع</string>
  <string name="f4">نوع الحظر:</string>
  <string name="f5">الشاشة السوداء /بث معلق</string>
  <string name="f6">سحب الوكاله</string>
  <string name="f7">آخر</string>
  <string name="f8">الهجمات الشخصية</string>
  <string name="f9">حساسة سياسيا</string>
  <string name="f_">التحرش الجنسي</string>
  <string name="fa">حظر الحساب</string>
  <string name="fb">هل أنت متأكد من أنك تريد حظر حساب هذا المستخدم؟</string>
  <string name="fc">مُحَظَّر الضيف</string>
  <string name="fd">هل أنت متأكد من الحظر لهذه القناة من البث؟</string>
  <string name="fe">منع التحدث علي الشاشة العامة</string>
  <string name="ff">تم حظر حقوقك في التحدث على الشاشة العامة. للتفاصيل ، يرجى الاتصال بالرسمية.</string>
  <string name="fg">هل أنت متأكد من أنك تريد حظر هذا المستخدم من التعليق على الشاشة العامة؟</string>
  <string name="fh">لقد تم حظرك من الشاشة العامة</string>
  <string name="fi">وقت إلغاء الحظر:</string>
  <string name="fj">منع ضع علي المايك</string>
  <string name="fk">تم حظر حق الوصول إلى الميكروفون الخاص بك. للتفاصيل ، يرجى الاتصال بالرسمية.</string>
  <string name="fl">المستخدم الذي دعوته تم حظره من استخدام الميكروفون. يرجى المحاولة مرة أخرى لاحقًا.</string>
  <string name="fm">هل أنت متأكد من أنك تريد حظر هذا المستخدم من التحدث؟</string>
  <string name="fn">لقد تم منعك من التحدث في الميكروفون</string>
  <string name="fo">إساءة</string>
  <string name="fp">نصب</string>
  <string name="fq">متأخرات الراتب</string>
  <string name="fr">المضايقة والترهيب</string>
  <string name="fs">إعادة شحن غير قانونية</string>
  <string name="ft">مضيف سجل مع حسابات متعددة</string>
  <string name="fv">الإباحية</string>
  <string name="fw">استرداد</string>
  <string name="fx">جلب المستخدم من المنتجات المنافسة</string>
  <string name="fy">اثارة الاضطراب</string>
  <string name="fz">%1s و %2s ياخذ المايك</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt; فزت ، تحصل علىPK في</string>
  <string name="g1">تجاوز طول رسالة في الشاشة الحالي %d الحد الأقصى البالغ 40</string>
  <string name="g2">تعليق لا يدعم رسالة @</string>
  <string name="g3">معلومات اساسية</string>
  <string name="g4">انقر متتالية</string>
  <string name="g5">توسيع العين</string>
  <string name="g8">تنحيف الوجه</string>
  <string name="g9">تنقية</string>
  <string name="ga">صقل</string>
  <string name="gh">ملصق</string>
  <string name="gk">تبييض</string>
  <string name="gn">احصل على عضوية SVIP</string>
  <string name="go">تصبح أرستقراطي</string>
  <string name="gr">مرسل الهدية:</string>
  <string name="i4">سجل الشحن</string>
  <string name="i5">تسجيلات الشحن</string>
  <string name="i6">تفاصيل الفاتورة</string>
  <string name="i7">دفع من متجر</string>
  <string name="i8">المصاريف %s</string>
  <string name="i9">هدايا المرسل</string>
  <string name="i_">سجل اللعبة</string>
  <string name="ia">سجل الهدية المرسلة</string>
  <string name="ib">سجل استلام الهدايا</string>
  <string name="ic">هدايا المستلم</string>
  <string name="id">تسجيلات الدعوة</string>
  <string name="ie">لا يوجد لديك سجل بعد</string>
  <string name="if">سجل الدعوة</string>
  <string name="ig">فاتورة</string>
  <string name="ih">تسجيلات السحب</string>
  <string name="ii">يُرجى التبديل إلى الحساب المعني أولاً لإكمال الطلب.</string>
  <string name="ij">تم مربوط</string>
  <string name="ik">تم مربوط</string>
  <string name="bind_facebook_msg">DIKA يريد تسجيل الدخول باستخدام Facebook.com</string>
  <string name="il">DIKA يريد تسجيل الدخول باستخدام Google.com</string>
  <string name="im">ربط رقم الهاتف</string>
  <string name="in">فشل ربط الهاتف!</string>
  <string name="io">بعد ربط رقم هاتفك ، يمكنك تسجيل الدخول باستخدام رقم هاتفك.</string>
  <string name="ip">يرجى ربط رقم هاتفك</string>
  <string name="iq">نتيجة مربوط</string>
  <string name="ir">تم إرتباط</string>
  <string name="is">سيسمح ذلك لـبرنامج والمواقع بمشاركة معلوماتك</string>
  <string name="it">عيد ميلاد</string>
  <string name="iu">الميلاد لا يمكن أن يكون فارغا!!</string>
  <string name="iv">يمكن الطرف الثاني مشغول</string>
  <string name="iw">تم الإلغاء بنجاح</string>
  <string name="ix">الطرف الثاني لغى</string>
  <string name="iy">انتهى الوقت، تم الإلغاء</string>
  <string name="iz">شبكة الطرف الثاني ضعيفة</string>
  <string name="j0">الشبكة الحالية ضعيفة، يرجى تبديل الشبكة</string>
  <string name="j1">المُنشئ لم يدخل الغرفة</string>
  <string name="j2">المستلم لم يدخل الغرفة.</string>
  <string name="j3">لقد قمت بحظر هذا المستخدم</string>
  <string name="j4">لقد تم حظرك من قبل هذا المستخدم</string>
  <string name="j5">احصل على مباراتين مجانيتين</string>
  <string name="j6">مجاني</string>
  <string name="j8">راح خصم من عدد مرات تجربتك أو الرسوم الا بعد ما يصير التطابق بنجاح</string>
  <string name="j9">جربها الآن</string>
  <string name="j_">المطابقة العشوائية</string>
  <string name="ja">إذن الدردشة الخاصة</string>
  <string name="jb">بدون شروط</string>
  <string name="jc">يرجى تكمل التحقق بالفيديو ، بعدين تقدر تشوف هذا المزية.</string>
  <string name="jd">حقوق حصرية</string>
  <string name="je">قم بتفعيل [المطابقة] واستقبل المزيد من مكالمات الفيديو!</string>
  <string name="jf">بضغطة وحدة تبدي رحلتك العشوائية الرومانسية</string>
  <string name="jg">راح نعطيك مباراتين مجانيتين.</string>
  <string name="jh">اكسب نقاطًا كل الثانية</string>
  <string name="ji">مزايا حصرية</string>
  <string name="jj">المطابقة العشوائية</string>
  <string name="jk">فيديو %s</string>
  <string name="jl">لا يوجد اتصال</string>
  <string name="jm">رفض</string>
  <string name="jn">لقد شاهدوا صفحتك الرئيسية~</string>
  <string name="jo">تطابق سريع</string>
  <string name="jp">توقف</string>
  <string name="jq">تطابق</string>
  <string name="jr">المطابقة العشوائية مستمرة أكثر من دقيقتين. تريد تعيد المطابقة؟</string>
  <string name="js">انتهت مدة المطابقة</string>
  <string name="jt">تم تشغيل المطابقة العشوائية</string>
  <string name="ju">قبول</string>
  <string name="jv">كسب</string>
  <string name="jw">دعوة لك ل مكالمة فيديو</string>
  <string name="jx">رصيدك ما يكفي، راح ينقطع الاتصال بعد %1$s ثواني</string>
  <string name="jy">مرحبا ب1v1 دردشة فيديو</string>
  <string name="jz">الاتصال تم بنجاح، راح نبدي نحسب الوقت، دردشة ممتعة!</string>
  <string name="k0">ملاحظة: اذا طلعت من الشاشة اكثر من دقيقة، راح ينقطع الاتصال تلقائياً وراح يأثر على دخلك</string>
  <string name="k1">انتهت فترة التجربة المجانية؛ وبدأت تحتسب الأجر</string>
  <string name="k3">القائمة السوداء</string>
  <string name="k5">لم يتم تعيين قائمة سوداء حاليا</string>
  <string name="k6">إزالة القائمة السوداء؟</string>
  <string name="k7">عملية ناجحة</string>
  <string name="k9">نجاح!</string>
  <string name="k_">هل تريد</string>
  <string name="kc"> تم حظر المؤثرات الخاصة للهدايا الصغيرة في هذه الغرفة</string>
  <string name="kd">تفاصيل الحصة</string>
  <string name="ke">لم تحصل على حصة الشحن</string>
  <string name="kf">نصيبي مكافأة</string>
  <string name="kh">توسيع البطاقة السفلية</string>
  <string name="kk">لا يمكن أن يكون محتوى الإذاعة فارغًا</string>
  <string name="kl">من فضلك خذ المايك أولا</string>
  <string name="km">الفاصل الزمني للإذاعة 60 ثانية ، يرجى الانتظار</string>
  <string name="kn">تم إرسال</string>
  <string name="ko">No more data</string>
  <string name="kp">load more failed</string>
  <string name="kq">Loading…</string>
  <string name="kr">شراء</string>
  <string name="ks">شراء</string>
  <string name="kt">تأكيد لإنفاق كونيزات %s لشراء %s (%s أيام)؟</string>
  <string name="ku">هل أنت متأكد من شراء قفل الغرفة؟</string>
  <string name="kv">تم شراء</string>
  <string name="kw">ردّ</string>
  <string name="kx">فيديو</string>
  <string name="ky">رفض</string>
  <string name="kz">قطع الاتصال</string>
  <string name="l0">مكالمة واردة</string>
  <string name="l1">مكالمة جارية</string>
  <string name="l2">يتم فحص المكالمة الواردة</string>
  <string name="l3">مشغول</string>
  <string name="l4">غير متصل</string>
  <string name="l5">اونلاين</string>
  <string name="l6">تبديل الكاميرا</string>
  <string name="l7">آسف ، فشل في تهيئة الكاميرا</string>
  <string name="l8">تواصل المايك</string>
  <string name="l9">لم فتح طلب تواصل المايك</string>
  <string name="l_">للا يمكن تبديل مايك المقفول!</string>
  <string name="la">الغاء</string>
  <string name="lb">إلغاء التطبيق</string>
  <string name="lc">فشل إلغاء المتابعة</string>
  <string name="ld">تم إلغاء المتابعة</string>
  <string name="le">إلغاء المتابعة لم تعد علاقة صديق هل أنت متأكد إلغاء؟</string>
  <string name="lf">ازالة من القائمة السوداء</string>
  <string name="lg">ازالة من القائمة السوداء</string>
  <string name="lh">هل أنت متأكد ترك التسجيل؟</string>
  <string name="li">تم إزالة مشرف</string>
  <string name="lj">إلغاء ترتيب المايك</string>
  <string name="lk">إلغاء المشرف</string>
  <string name="ll">لا يمكن تسجيل الصوت في الغرفة الحالية ، هل تريد إغلاق الغرفة؟</string>
  <string name="lm">KBحجم ملف الفيديو:%1$d</string>
  <string name="ln">MBحجم ملف الفيديو:%1$.2f</string>
  <string name="lo">دخولة</string>
  <string name="lp">%sمستوي</string>
  <string name="lq">تغيير رقم الهاتف المرتبط</string>
  <string name="lr">فشل تغيير الهاتف!</string>
  <string name="ls">تغيير غلاف</string>
  <string name="lt">تغيير رقم الهاتف</string>
  <string name="lu">هل أنت متأكد من التغيير إلى %d المقاعد؟ لا يمكنك التغيير مرة أخرى في هذا البث المباشر إذا قمت بتغييره</string>
  <string name="lv">تم تغيير الهاتف</string>
  <string name="lw">انقر لتغيير أو حذف الصورة. اسحب الصورة لتغيير الترتيب.</string>
  <string name="lx">تمّ إدخال %1$d حرف من إجمالي %2$d.</string>
  <string name="ly">تجاوز عدد الأحرف المسموح به %1$d من %2$d.</string>
  <string name="m0">شحن</string>
  <string name="m1">شحن&gt;&gt;</string>
  <string name="m2">إعادة شحن برمز التبديل</string>
  <string name="m3">التحقق من التفاصيل&gt;&gt;</string>
  <string name="m4">فشل بدء الشحن</string>
  <string name="m5">%.1f</string>
  <string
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
  <string name="e1">Premio</string>
  <string name="e2">Reglas del juego</string>
  <string name="e3">sage</string>
  <string name="e4">%s</string>
  <string name="e5">Iniciar PK después de %1$s s</string>
  <string name="e6">PK en progreso</string>
  <string name="e7">Dibujar</string>
  <string name="e8">Perder</string>
  <string name="e9">Victoria</string>
  <string name="e_">DESAFÍO DE SALAS</string>
  <string name="ea">Lucha por la sala</string>
  <string name="eb">Invita a otra sala y anima a la tuya</string>
  <string name="ec">Esperar que la otra parte acepte la invitación PK</string>
  <string name="ed">Por favor, espera en la fila.</string>
  <string name="ee">Tiempo de espera:%1$s s</string>
  <string name="ef">PKs Semana</string>
  <string name="eg">Un partido más.</string>
  <string name="eh">Tasa de Victoria Semanal</string>
  <string name="ei">Conectar automáticamente</string>
  <string name="ej">Avatar</string>
  <string name="ek">Error, inténtelo de nuevo</string>
  <string name="es">Volver a casa</string>
  <string name="et">Globo de confesión</string>
  <string name="eu">Banear ID:</string>
  <string name="ev">Detalles de la prohibición:</string>
  <string name="ew">Hora de Desbloqueo:</string>
  <string name="ex">Bloqueo Permanente</string>
  <string name="ey">Motivo:</string>
  <string name="ez">Duración del bloqueo:</string>
  <string name="f0">1 día</string>
  <string name="f1">Para siempre</string>
  <string name="f2">1 mes</string>
  <string name="f3">1 semana</string>
  <string name="f4">Tipo de bloqueo:</string>
  <string name="f5">Hangcasting/Blackcasting</string>
  <string name="f6">cazadores furtivos</string>
  <string name="f7">Otros</string>
  <string name="f8">Ataque personal</string>
  <string name="f9">Sensibilidad política</string>
  <string name="f_">Acoso pornográfico</string>
  <string name="fa">prohibir cuenta</string>
  <string name="fb">¿Estás seguro de que deseas prohibir la cuenta de este usuario?</string>
  <string name="fc">Prohibido Anfitrión</string>
  <string name="fd">¿Estás seguro de que deseas prohibir a este presentador de transmitir en vivo?</string>
  <string name="fe">Impedir hablar en una pantalla pública</string>
  <string name="ff">Tus derechos de hablar en la pantalla pública han sido prohibidos. Para obtener más detalles, comuníquese con la entidad oficial.</string>
  <string name="fg">¿Estás seguro de que deseas prohibir a este usuario comentar en la pantalla pública?</string>
  <string name="fh">Has sido excluido de la pantalla pública.</string>
  <string name="fi">Hora de desbloqueo:</string>
  <string name="fj">Bloqueo del micrófono</string>
  <string name="fk">Su acceso al micrófono ha sido prohibido. Para obtener más detalles, comuníquese con la entidad oficial.</string>
  <string name="fl">El usuario al que invitó ha sido prohibido el uso del micrófono. Inténtelo de nuevo más tarde.</string>
  <string name="fm">¿Estás seguro de que deseas prohibir a este usuario hablar?</string>
  <string name="fn">Te han prohibido hablar por el micrófono</string>
  <string name="fo">abusivo</string>
  <string name="fp">fraudulento</string>
  <string name="fq">salarios atrasados</string>
  <string name="fr">acoso e intimidación</string>
  <string name="fs">Recargas ilegales</string>
  <string name="ft">Registro multicuenta para anclas</string>
  <string name="fv">pornográfico</string>
  <string name="fw">reembolso</string>
  <string name="fx">Competidores furtivos</string>
  <string name="fy">crear problemas</string>
  <string name="fz">%1s y %2s Juntos al micrófono</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;ganado en PK por recibido</string>
  <string name="g1">La longitud actual del texto de barrage %1d ha superado el máximo 40 límite</string>
  <string name="g2">Las ventanas emergentes no admiten @mensajes</string>
  <string name="g3">Información básica</string>
  <string name="g4">Golpe</string>
  <string name="g5">Ojos grandes</string>
  <string name="g8">Cara delgada</string>
  <string name="g9">Filtro</string>
  <string name="ga">Pulido</string>
  <string name="gh">Pegatinas</string>
  <string name="gk">Blanqueamiento</string>
  <string name="gn">Conviértete en SVIP</string>
  <string name="go">Convertirse en VIP</string>
  <string name="gr">Regalador:</string>
  <string name="i4">Registro de recarga</string>
  <string name="i5">Registro de recarga</string>
  <string name="i6">Detalles de pago</string>
  <string name="i7">gasto en centro comercial</string>
  <string name="i8">Gastos: %s</string>
  <string name="i9">Gasto de regalo</string>
  <string name="i_">Récord del juego</string>
  <string name="ia">Registro de gastos en regalos</string>
  <string name="ib">Registros de donaciones</string>
  <string name="ic">Regalo entrante</string>
  <string name="id">Registro de invitación</string>
  <string name="ie">Usted don 't tiene ninguna factura registrada</string>
  <string name="if">Registro de Invitación</string>
  <string name="ig">Factura</string>
  <string name="ih">Registro de retiro</string>
  <string name="ii">Cambia a la cuenta correspondiente para completar el pedido.</string>
  <string name="ij">Confirmar</string>
  <string name="ik">Límite</string>
  <string name="bind_facebook_msg">DIKA desea iniciar sesión con Facebook.com</string>
  <string name="il">DIKA desea iniciar sesión con Google.com</string>
  <string name="im">vincular teléfono</string>
  <string name="in">¡Error en el teléfono de enlace!</string>
  <string name="io">Después de vincular su número de teléfono, puede iniciar sesión con su número de teléfono.</string>
  <string name="ip">Por favor, ata primero tu número de teléfono.</string>
  <string name="iq">Resultado vinculante</string>
  <string name="ir">Éxito de la vinculación</string>
  <string name="is">Esto permitirá que la APLICACIÓN y los sitios web compartan su información</string>
  <string name="it">Cumpleaños</string>
  <string name="iu">La fecha de nacimiento no puede estar vacía!</string>
  <string name="iv">La otra persona podría estar ocupada</string>
  <string name="iw">Cancelación exitosa</string>
  <string name="ix">La otra persona ha cancelado</string>
  <string name="iy">Tiempo de espera agotado, cancelado</string>
  <string name="iz">La red de la otra persona es deficiente</string>
  <string name="j0">Conexión de red deficiente, por favor cambie de red</string>
  <string name="j1">El iniciador no ha entrado en la habitación</string>
  <string name="j2">El receptor no ha entrado a la sala.</string>
  <string name="j3">Has bloqueado a este usuario</string>
  <string name="j4">Has sido bloqueado por este usuario</string>
  <string name="j5">Consigue 2 partidos gratis</string>
  <string name="j6">gratis</string>
  <string name="j8">Las sesiones de prueba o las tarifas solo se descontarán después de que se haya encontrado un candidato adecuado.</string>
  <string name="j9">Vívelo ahora</string>
  <string name="j_">Coincidencia aleatoria</string>
  <string name="ja">Chat privado</string>
  <string name="jb">Sin umbral</string>
  <string name="jc">Por favor, complete la verificación en video antes de ver este beneficio.</string>
  <string name="jd">Derechos exclusivos</string>
  <string name="je">Activa [Coincidencia] y recibe más videollamadas!</string>
  <string name="jf">Comienza tu romance espontáneo con un solo clic.</string>
  <string name="jg">Te regalaremos 2 partidos gratis.</string>
  <string name="jh">Gana puntos por segundo</string>
  <string name="ji">Beneficios exclusivos</string>
  <string name="jj">match aleatorio</string>
  <string name="jk">Vídeo %s</string>
  <string name="jl">Sin conexión</string>
  <string name="jm">Rechazar</string>
  <string name="jn">Han visto tu página de inicio~</string>
  <string name="jo">Match rápido</string>
  <string name="jp">detener</string>
  <string name="jq">Match</string>
  <string name="jr">El emparejamiento aleatorio lleva más de 2 minutos en curso. ¿Quieres volver a emparejarte?</string>
  <string name="js">Tiempo de espera coincidente</string>
  <string name="jt">Emparejamiento aleatorio activado</string>
  <string name="ju">Aceptar</string>
  <string name="jv">Ganar</string>
  <string name="jw">Te invito a una llamada de video</string>
  <string name="jx">El saldo es insuficiente, %1$ss Colgará después</string>
  <string name="jy">Bienvenido al videochat 1v1</string>
  <string name="jz">¡Se ha conectado con éxito, se ha comenzado a facturar y el chat es agradable!</string>
  <string name="k0">Nota: cortar la imagen durante más de un minuto colgará automáticamente, lo que afectará los ingresos.</string>
  <string name="k1">Su período de prueba gratuito ha finalizado; se ha iniciado el cobro.</string>
  <string name="k3">Lista negra</string>
  <string name="k5">Todavía no se ha establecido ninguna lista negra</string>
  <string name="k6">¿Eliminar la lista negra?</string>
  <string name="k7">Operación correcta</string>
  <string name="k9">Éxito!</string>
  <string name="k_">¿Lo hará?</string>
  <string name="kc">  Esta habitación está bloqueada para efectos de regalo</string>
  <string name="kd">Dividir en detalles</string>
  <string name="ke">Usted 't tiene una puntuación de recarga todavía.</string>
  <string name="kf">Mi recompensa por acciones</string>
  <string name="kh">Desplegar hasta la mitad</string>
  <string name="kk">El contenido de difusión no puede estar vacío！</string>
  <string name="kl">Por favor, coge el micrófono primero</string>
  <string name="km">El intervalo de transmisión de la transmisión es de 60 segundos, espere un momento.</string>
  <string name="kn">Enviado correctamente</string>
  <string name="kr">Compra</string>
  <string name="ks">Comprar</string>
  <string name="kt">Confirmación de gasto de %s de oro en %s (%s días)？</string>
  <string name="ku">¿Comprar la cerradura de la habitación?</string>
  <string name="kv">Éxito de la compra</string>
  <string name="kw">Responder</string>
  <string name="kx">Vídeo</string>
  <string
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
  <string name="ec">منتظر بمانید تا طرف مقابل دعوت نامه PK را بپذیرد</string>
  <string name="ed">لطفاً در صف منتظر بمانید.</string>
  <string name="ee">زمان انتظار: %1$s s</string>
  <string name="ef">شماره pk این هفته</string>
  <string name="eg">یه دور دیگه</string>
  <string name="eh">نرخ برد این هفته</string>
  <string name="ei">اتصال خودکار</string>
  <string name="ej">آواتار</string>
  <string name="ek">خطا، لطفا دوباره امتحان کنید</string>
  <string name="es">بازگشت به خانه</string>
  <string name="et">بالون</string>
  <string name="eu">شناسه ممنوعیت</string>
  <string name="ev">:جزئیات ممنوعیت</string>
  <string name="ew">:زمان لغو ممنوعیت</string>
  <string name="ex">ممنوعیت دائمی</string>
  <string name="ey">:ممنوعیت دلیل</string>
  <string name="ez">:ممنوعیت زمان</string>
  <string name="f0">1 روز</string>
  <string name="f1">برای همیشه</string>
  <string name="f2">1 ماه</string>
  <string name="f3">1 هفته</string>
  <string name="f4">:نوع ممنوعیت</string>
  <string name="f5">صفحه سیاه/بدون نمایش</string>
  <string name="f6">دعوت کننده</string>
  <string name="f7">دلیل دیگر</string>
  <string name="f8">سوء استفاده شخصی</string>
  <string name="f9">موضوع حساس سیاسی</string>
  <string name="f_">آزار و اذیت جنسی</string>
  <string name="fa">حساب کاربری را ممنوع کنید</string>
  <string name="fb">آیا مطمئنید که می خواهید حساب این کاربر را مسدود کنید؟</string>
  <string name="fc">لنگر را ممنوع کنید</string>
  <string name="fd">آیا مطمئنید که می خواهید این پخش کننده را از پخش جریانی ممنوع کنید؟</string>
  <string name="fe">ممنوعیت سخنرانی عمومی</string>
  <string name="ff">حقوق صحبت کردن روی صفحه عمومی شما ممنوع شده است. برای جزئیات، لطفا با مسئول تماس بگیرید.</string>
  <string name="fg">آیا مطمئن هستید که می خواهید این کاربر را از اظهار نظر در عموم منع کنید؟</string>
  <string name="fh">شما از نمایش عمومی منع شده اید</string>
  <string name="fi">:زمان لغو ممنوعیت</string>
  <string name="fj">ممنوع کردن میکروفون</string>
  <string name="fk">دسترسی میکروفون شما ممنوع شده است. برای جزئیات، لطفا با مسئول تماس بگیرید.</string>
  <string name="fl">کاربری که دعوت کردید از استفاده از میکروفون منع شده است. لطفاً بعداً دوباره امتحان کنید.</string>
  <string name="fm">آیا مطمئن هستید که می خواهید این کاربر را از صحبت کردن منع کنید؟</string>
  <string name="fn">شما از صحبت با میکروفون منع شده اید</string>
  <string name="fo">سوء استفاده</string>
  <string name="fp">کلاهبرداری</string>
  <string name="fq">تاخیر در حقوق</string>
  <string name="fr">آزار دادن</string>
  <string name="fs">شارژ غیر قانونی</string>
  <string name="ft">حساب کاربری چندگانه</string>
  <string name="fv">پورن</string>
  <string name="fw">بازپرداخت</string>
  <string name="fx">کاربر را دور کنید</string>
  <string name="fy">مشکل ساز</string>
  <string name="fz">%1s و %2s به صورت جفت وارد شده اند</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt; در PK با دریافت برنده شد</string>
  <string name="g1">طول متن رگبار فعلی %1d از حداکثر 40 حد فراتر رفته است</string>
  <string name="g2">پیام @ باراژ پشتیبانی نمی کند</string>
  <string name="g3">اطلاعات اولیه</string>
  <string name="g4">ضربه بزنید</string>
  <string name="g5">چشمان درشت</string>
  <string name="g8">صورت لاغر</string>
  <string name="g9">فیلتر کنید</string>
  <string name="ga">بو کردن</string>
  <string name="gh">استیکر</string>
  <string name="gk">سفید کردن</string>
  <string name="gn">تبدیل به SVIP</string>
  <string name="go">VIP شوید</string>
  <string name="gr">نیکوکار</string>
  <string name="i4">رکورد شارژ مجدد</string>
  <string name="i5">رکورد شارژ</string>
  <string name="i6">جزئیات پرداخت</string>
  <string name="i7">پرداخت مرکز خرید</string>
  <string name="i8">مخارج: %s</string>
  <string name="i9">خرج کردن هدیه</string>
  <string name="i_">رکورد بازی</string>
  <string name="ia">سابقه هدیه هزینه</string>
  <string name="ib">رکورد هدیه درآمد</string>
  <string name="ic">هدیه دریافتی</string>
  <string name="id">سابقه دعوت</string>
  <string name="ie">هیچ صورت حسابی ثبت نشده است</string>
  <string name="if">رکورد دعوت</string>
  <string name="ig">لایحه</string>
  <string name="ih">سابقه برداشت</string>
  <string name="ii">لطفاً ابتدا به حساب مربوطه بروید و سفارش را تکمیل کنید.</string>
  <string name="ij">تایید کنید</string>
  <string name="ik">مقید</string>
  <string name="bind_facebook_msg">DIKA می خواهد با استفاده از Facebook.com وارد سیستم شود</string>
  <string name="il">DIKA می خواهد با استفاده از Google.com وارد سیستم شود</string>
  <string name="im">شماره موبایل الزام آور</string>
  <string name="in">اتصال تلفن انجام نشد!</string>
  <string name="io">پس از اتصال شماره تلفن خود، می توانید با شماره تلفن خود وارد شوید.</string>
  <string name="ip">لطفا ابتدا شماره تلفن خود را وارد کنید.</string>
  <string name="iq">نتیجه الزام آور</string>
  <string name="ir">موفقیت الزام آور</string>
  <string name="is">این به APP و وب سایت ها اجازه می دهد اطلاعات شما را به اشتراک بگذارند</string>
  <string name="it">تولد</string>
  <string name="iu">تاریخ تولد نمی تواند خالی باشد</string>
  <string name="iv">طرف دیگر ممکن است مشغول باشد.</string>
  <string name="iw">لغو موفق شد</string>
  <string name="ix">طرف دیگر لغو کرده است</string>
  <string name="iy">زمان پایان، لغو شده</string>
  <string name="iz">شبکه طرف دیگر ضعیف است.</string>
  <string name="j0">اتصال شبکه ضعیف، لطفا شبکه ها را تغییر دهید</string>
  <string name="j1">شخصی که شروع کرده هنوز وارد اتاق نشده است</string>
  <string name="j2">پاسخ‌دهنده وارد اتاق نشده است</string>
  <string name="j3">شما این کاربر را مسدود کرده‌اید</string>
  <string name="j4">شما توسط این کاربر مسدود شده‌اید</string>
  <string name="j5">۲ تا مسابقه رایگان بگیرید</string>
  <string name="j6">رایگان</string>
  <string name="j8">جلسات آزمایشی یا هزینه‌های شما فقط پس از یک مسابقه موفق کسر می‌شود.</string>
  <string name="j9">همین حالا تجربه کنید</string>
  <string name="j_">تطبیق تصادفی</string>
  <string name="ja">اجازه چت خصوصی</string>
  <string name="jb">بدون آستانه</string>
  <string name="jc">لطفاً قبل از مشاهده این مزیت، تأیید ویدیویی را تکمیل کنید.</string>
  <string name="jd">حقوق انحصاری</string>
  <string name="je">[تطابق] را فعال کنید و تماس‌های ویدیویی بیشتری دریافت کنید</string>
  <string name="jf">عاشقانه تصادفی خود را با یک کلیک شروع کنید</string>
  <string name="jg">ما به شما 2 تا کبریت رایگان میدهیم.</string>
  <string name="jh">کسب امتیاز در هر ثانیه</string>
  <string name="ji">مزایای انحصاری</string>
  <string name="jj">تطبیق تصادفی</string>
  <string name="jk">ویدئو %s</string>
  <string name="jl">بدون اتصال</string>
  <string name="jm">رد کردن</string>
  <string name="jn">آنها صفحه اصلی شما را مشاهده کردند~</string>
  <string name="jo">تطابق سریع</string>
  <string name="jp">متوقف کردن</string>
  <string name="jq">تطبیق</string>
  <string name="jr">تطبیق تصادفی بیش از ۲ دقیقه در حال انجام است. آیا می‌خواهید دوباره تطبیق دهید؟</string>
  <string name="js">تایم اوت تطبیق</string>
  <string name="jt">تطابق تصادفی فعال شد</string>
  <string name="ju">پذیرش</string>
  <string name="jv">درآوردن</string>
  <string name="jw">cuộc‌خواهم شما را به یک میتماس ویدیویی دعوت کنم</string>
  <string name="jx">عدم توازن، %1$ss بعد آویزان خواهد شد</string>
  <string name="jy">به چت ویدیویی 1v1 خوش آمدید</string>
  <string name="jz">اتصال موفق شد، شروع به حسابداری، چت لذت ببرید!</string>
  <string name="k0">توجه: برش صفحه بیش از یک دقیقه به طور خودکار آویزان خواهد شد و بر درآمد تأثیر خواهد گذاشت</string>
  <string name="k1">دوره آزمایشی رایگان شما به پایان رسیده است؛ پرداخت صورتحساب آغاز شده است.</string>
  <string name="k3">لیست سیاه</string>
  <string name="k5">هنوز لیست سیاهی تنظیم نشده است</string>
  <string name="k6">لیست سیاه حذف شود؟</string>
  <string name="k7">عملیات موفقیت آمیز</string>
  <string name="k9">موفقیت!</string>
  <string name="k_">آیا آن را</string>
  <string name="kc">جلوه های ویژه هدایای کوچک در این اتاق مسدود شده است</string>
  <string name="kd">به جزئیات تقسیم کنید</string>
  <string name="ke">هنوز نمره شارژ نگرفته‌اید.</string>
  <string name="kf">پاداش سهم من</string>
  <string name="kh">گسترده کردن تا نیمه</string>
  <string name="kk">محتوای پخش شده نمی تواند خالی باشد!</string>
  <string name="kl">لطفا اول یک میکروفون بگیرید</string>
  <string name="km">فاصله ارسال پخش 60 ثانیه است، لطفاً یک لحظه صبر کنید.</string>
  <string name="kn">با موفقیت ارسال شد</string>
  <string name="kr">خرید</string>
  <string name="ks">خرید کنید</string>
  <string name="kt">تأیید می کنید که سکه های %s برای خرید %s (%s روز) خرج کنید؟</string>
  <string name="ku">قفل اتاق را بخرید؟</string>
  <string name="kv">موفقیت در خرید</string>
  <string name="kw">پاسخ دادن</string>
  <string name="kx">ویدیو</string>
  <string name="ky">رد کردن</string>
  <string name="kz">قطع تماس</string>
  <string name="l0">تماس ورودی</string>
  <string name="l1">تماس درحال انجام</string>
  <string name="l2">درحال غربال کردن تماس ورودی</string>
  <string name="l3">مشغول</string>
  <string name="l4">آفلاین</string>
  <string name="l5">آنلاین</string>
  <string name="l6">دوربین را تغییر دهید</string>
  <string name="l7">متأسفیم، راه اندازی اولیه دوربین انجام نشد</string>
  <string name="l8">مهمان زنده</string>
  <string name="l9">باز نشده درخواست کنید</string>
  <string name="l_">میکروفون قفل شده قابل تعویض نیست</string>
  <string name="la">لغو</string>
  <string name="lb">لغو کنید</string>
  <string name="lc">لغو دنبال نشد</string>
  <string name="ld">عدم دنبال کردن موفقیت</string>
  <string name="le">لغو فالو دیگر یک رابطه دوستانه نخواهد بود. برای لغو فالو تایید کنید؟</string>
  <string name="lf">لغو بک لیست</string>
  <string name="lg">لغو لیست سیاه</string>
  <string name="li">تنظیم مدیر با موفقیت انجام شد</string>
  <string name="lj">لغو مرتب سازی میکروفون</string>
  <string name="lk">سرپرست تنظیم نشده است</string>
  <string name="ll">در حال حاضر نمی‌توانید در اتاق ضبط کنید، آیا اتاق را ببندید؟</string>
  <string name="lm">%1$dKB, :اندازه فایل ویدئویی</string>
  <string name="ln">%1$.2fMB, :اندازه فایل ویدئویی</string>
  <string name="lo">سوار شوید</string>
  <string name="lp">سطح %s</string>
  <string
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
  <string name="e7">Menggambar</string>
  <string name="e8">Kehilangan</string>
  <string name="e9">Kemenangan</string>
  <string name="e_">TANTANGAN RUANGAN</string>
  <string name="ea">Bertarung demi Ruangan</string>
  <string name="eb">Undang ruangan lain dan berikan dukungan untuk ruanganmu sendiri</string>
  <string name="ec">Tunggu pihak lain menerima undangan PK</string>
  <string name="ed">Silakan mengantre.</string>
  <string name="ee">Waktu tunggu: %1$s s</string>
  <string name="ef">PK Mingguan</string>
  <string name="eg">Satu ronde lagi</string>
  <string name="eh">Win Rate Mingguan</string>
  <string name="ei">Terhubung Secara Otomatis</string>
  <string name="ej">Avatar</string>
  <string name="ek">Kesalahan, coba lagi</string>
  <string name="es">Kembali ke beranda</string>
  <string name="et">Balloon</string>
  <string name="eu">Ban ID:</string>
  <string name="ev">Perincian Ban:</string>
  <string name="ew">Waktu Pembukaan:</string>
  <string name="ex">Pemblokiran Permanent</string>
  <string name="ey">Alasan:</string>
  <string name="ez">Waktu larangan:</string>
  <string name="f0">1 hari</string>
  <string name="f1">Selamanya</string>
  <string name="f2">1 bulan</string>
  <string name="f3">1 minggu</string>
  <string name="f4">Jenis Larangan:</string>
  <string name="f5">Parkun/Siaran hitam</string>
  <string name="f6">poach user</string>
  <string name="f7">lainnya</string>
  <string name="f8">Serangan pribadi</string>
  <string name="f9">sensitif politik</string>
  <string name="f_">pelecehan seksual</string>
  <string name="fa">Blokir akun</string>
  <string name="fb">Apakah Anda yakin ingin melarang akun pengguna ini?</string>
  <string name="fc">Diblokir Penyelenggara</string>
  <string name="fd">Apakah Anda yakin ingin melarang penyiar ini dari streaming?</string>
  <string name="fe">Larang berbicara di depan umum</string>
  <string name="ff">Hak berbicara Anda di layar publik telah diblokir. Silakan hubungi pihak resmi untuk detailnya.</string>
  <string name="fg">Apakah Anda yakin ingin melarang pengguna ini untuk berkomentar di layar publik?</string>
  <string name="fh">Anda telah dilarang dari layar publik</string>
  <string name="fi">Waktu Blokir:</string>
  <string name="fj">Larangan gandum</string>
  <string name="fk">Akses mikrofon Anda telah diblokir. Silakan hubungi pihak resmi untuk detailnya.</string>
  <string name="fl">Pengguna yang Anda undang telah diblokir dari penggunaan mikrofon. Silakan coba lagi nanti.</string>
  <string name="fm">Apakah Anda yakin ingin melarang pengguna ini dari berbicara?</string>
  <string name="fn">Anda telah dilarang berbicara di mikrofon</string>
  <string name="fo">Menyinggung</string>
  <string name="fp">Tipuan</string>
  <string name="fq">Tunggakan gaji</string>
  <string name="fr">Pelecehan dan intimidasi</string>
  <string name="fs">Isi ulang ilegal</string>
  <string name="ft">Daftarkan jangkar dengan banyak akun</string>
  <string name="fv">pornografi</string>
  <string name="fw">Pengembalian dana</string>
  <string name="fx">Perburuan dari produk pesaing</string>
  <string name="fy">Masalah</string>
  <string name="fz">%1s dan %2s up mic bersama-sama</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="g1">Panjang teks rentetan saat ini %1d telah melebihi batas maksimum 40</string>
  <string name="g2">Barrage tidak mendukung pesan @</string>
  <string name="g3">Informasi dasar</string>
  <string name="g4">Memukul</string>
  <string name="g5">Mata besar</string>
  <string name="g8">Wajah kurus</string>
  <string name="g9">Saring</string>
  <string name="ga">Menggosok</string>
  <string name="gh">Stiker</string>
  <string name="gk">Memutihkan</string>
  <string name="gn">Menjadi SVIP</string>
  <string name="go">Jadi VIP</string>
  <string name="gr">dermawan:</string>
  <string name="i4">catatan isi</string>
  <string name="i5">Isi ulang catatan</string>
  <string name="i6">Rincian pembayaran</string>
  <string name="i7">belanja mal</string>
  <string name="i8">Pengeluaran: %s</string>
  <string name="i9">Membelanjakan Hadiah</string>
  <string name="i_">Catatan permainan</string>
  <string name="ia">Catatan hadiah pengeluaran</string>
  <string name="ib">Catatan hadiah pendapatan</string>
  <string name="ic">Hadiah yang masuk</string>
  <string name="id">Catatan undangan</string>
  <string name="ie">Anda tidak memiliki catatan tagihan apa pun</string>
  <string name="if">catatan undangan</string>
  <string name="ig">Tagihan</string>
  <string name="ih">Catatan penarikan</string>
  <string name="ii">Silakan beralih ke akun terkait untuk menyelesaikan pesanan.</string>
  <string name="ij">Konfirmasi</string>
  <string name="ik">Terikat</string>
  <string name="bind_facebook_msg">DIKA ingin masuk menggunakan Facebook.com</string>
  <string name="il">DIKA ingin masuk menggunakan Google.com</string>
  <string name="im">Mengikat nomor ponsel</string>
  <string name="in">Pengikatan ponsel gagal!</string>
  <string name="io">Setelah Anda mengikat nomor telepon Anda, Anda dapat login dengan nomor telepon Anda.</string>
  <string name="ip">Harap ikat nomor telepon Anda terlebih dahulu.</string>
  <string name="iq">Hasil mengikat</string>
  <string name="ir">sukses yang mengikat</string>
  <string name="is">Ini akan memungkinkan APP dan situs web untuk berbagi informasi Anda</string>
  <string name="it">Ulang tahun</string>
  <string name="iu">tanggal lahir tidak boleh kosong</string>
  <string name="iv">Pihak lain mungkin sedang sibuk</string>
  <string name="iw">Pembatalan berhasil</string>
  <string name="ix">Pihak lain telah membatalkan</string>
  <string name="iy">Waktu habis, dibatalkan</string>
  <string name="iz">Jaringan pihak lain buruk</string>
  <string name="j0">Koneksi jaringan buruk, silakan ganti jaringan</string>
  <string name="j1">Pemulai belum masuk ruang</string>
  <string name="j2">Penerima belum masuk ruangan.</string>
  <string name="j3">Anda telah memblokir pengguna ini</string>
  <string name="j4">Anda telah diblokir oleh pengguna ini</string>
  <string name="j5">Dapatkan 2 pertandingan gratis</string>
  <string name="j6">bebas</string>
  <string name="j8">Sesi percobaan atau biaya Anda hanya akan dipotong setelah terjadi kecocokan yang berhasil.</string>
  <string name="j9">Rasakan sekarang juga!</string>
  <string name="j_">Pencocokan acak</string>
  <string name="ja">Izin obrolan pribadi</string>
  <string name="jb">Tak terbatas</string>
  <string name="jc">Harap selesaikan verifikasi video sebelum menikmati manfaat ini.</string>
  <string name="jd">Hak eksklusif</string>
  <string name="je">Aktifkan [Pencocokan] dan terima lebih banyak panggilan video!</string>
  <string name="jf">Mulailah kisah romantis acak Anda hanya dengan satu klik.</string>
  <string name="jg">Kami akan memberikan Anda 2 pertandingan gratis.</string>
  <string name="jh">Dapatkan poin per detik</string>
  <string name="ji">Manfaat eksklusif</string>
  <string name="jj">Pencocokan acak</string>
  <string name="jk">Video %s</string>
  <string name="jl">Tidak ada koneksi</string>
  <string name="jm">Menolak</string>
  <string name="jn">Mereka telah melihat halaman beranda Anda~</string>
  <string name="jo">Cocok Cepat</string>
  <string name="jp">berhenti</string>
  <string name="jq">Pencocokan</string>
  <string name="jr">Pencocokan acak telah berlangsung selama lebih dari 2 menit. Apakah Anda ingin melakukan pencocokan ulang?</string>
  <string name="js">Waktu habis pencocokan</string>
  <string name="jt">Pencocokan acak telah diaktifkan</string>
  <string name="ju">Terima</string>
  <string name="jv">Mengambil</string>
  <string name="jw">Mengundang Anda melakukan panggilan video</string>
  <string name="jx">Saldo yang kurang, %1$ss Setelah itu akan digantung</string>
  <string name="jy">Selamat datang di 1v1 Video Chat</string>
  <string name="jz">Sudah terhubung dengan sukses, mulai penagihan, chat menyenangkan!</string>
  <string name="k0">Catatan: Memotong gambar lebih dari satu menit akan otomatis tergantung, mempengaruhi keuntungan oh</string>
  <string name="k1">Masa uji coba gratis Anda telah berakhir; penagihan telah dimulai.</string>
  <string name="k3">Daftar hitam</string>
  <string name="k5">Belum ada daftar hitam yang ditetapkan</string>
  <string name="k6">Hapus daftar hitam?</string>
  <string name="k7">Operasi berhasil</string>
  <string name="k9">Berhasil!</string>
  <string name="k_">Apakah itu</string>
  <string name="kc"> Efek khusus untuk hadiah kecil di ruangan ini telah diblokir</string>
  <string name="kd">Bagi menjadi detail</string>
  <string name="ke">Anda belum mendapatkan skor isi ulang.</string>
  <string name="kf">Hadiah pembagian saya</string>
  <string name="kh">Luaskan setengah</string>
  <string name="kk">Konten siaran tidak boleh kosong！</string>
  <string name="kl">Silakan ambil mikrofon dulu</string>
  <string name="km">Interval transmisi siaran adalah 60 detik,harap tunggu sebentar.</string>
  <string name="kn">Berhasil dikirim</string>
  <string name="kr">Membeli</string>
  <string name="ks">Beli</string>
  <string name="kt">Konfirmasi menghabiskan %s koin emas untuk membeli %s (%s hari)?</string>
  <string name="ku">Beli kunci kamar?</string>
  <string name="kv">Pembelian sukses</string>
  <string name="kw">Jawab</string>
  <string name="kx">Video</string>
  <string name="ky">Tolak</string>
  <string name="kz">Tutup</string>
  <string name="l0">Panggilan masuk</string>
  <string name="l1">Panggilan sedang berlangsung</string>
  <string name="l2">Menyaring panggilan masuk</string>
  <string name="l3">Sibuk</string>
  <string name="l4">Offline</string>
  <string name="l5">Secara online</string>
  <string name="l6">Ganti kamera</string>
  <string name="l7">Maaf, gagal menginisialisasi kamera</string>
  <string name="l8">Tamu live</string>
  <string name="l9">Penerapan Tidak Dibuka</string>
  <string name="l_">Tidak dapat mengganti posisi mikrofon yang terkunci</stri
```

## res/values-land/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-land: 3 entries) -->
<resources>
  <style name="wm" parent="g0">
    <item name="a9c">mk</item>
    <item name="a9p">vl</item>
  </style>
  <style name="a26" parent="w9">
    <item name="android:textAppearance">?attr/a_v</item>
    <item name="android:textColor">?attr/hq</item>
    <item name="android:ellipsize">end</item>
    <item name="android:maxLines">@integer/ah</item>
  </style>
  <style name="a29" parent="gl">
    <item name="android:layout_gravity">start|bottom</item>
  </style>
</resources>

```

## res/values-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="c">48dp</dimen>
  <dimen name="be">12dp</dimen>
  <dimen name="bg">14dp</dimen>
  <dimen name="sh">450dp</dimen>
  <dimen name="si">600dp</dimen>
  <dimen name="sm">24dp</dimen>
  <dimen name="sp">24dp</dimen>
  <dimen name="u3">20dp</dimen>
  <dimen name="u5">4dp</dimen>
  <dimen name="u9">96dp</dimen>
  <dimen name="ub">0dp</dimen>
  <dimen name="uc">0dp</dimen>
  <dimen name="ud">104dp</dimen>
  <dimen name="ul">68dp</dimen>
  <dimen name="un">28dp</dimen>
  <dimen name="uo">64dp</dimen>
  <dimen name="up">32dp</dimen>
  <dimen name="uq">24dp</dimen>
  <dimen name="ur">32dp</dimen>
</resources>

```

## res/values-large/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-large: 4 entries) -->
<resources>
  <style name="bl" parent="bj">
  </style>
  <style name="bs" parent="bq">
  </style>
  <style name="c7" parent="c5">
  </style>
  <style name="cg" parent="ce">
  </style>
</resources>

```

## res/values-large/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="x">440dp</dimen>
</resources>

```

## res/values-night/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-night: 23 entries) -->
<resources>
  <style name="oq" parent="oo">
  </style>
  <style name="or" parent="oo">
  </style>
  <style name="os" parent="ox">
  </style>
  <style name="ot" parent="oy">
  </style>
  <style name="ou" parent="oz">
  </style>
  <style name="ov" parent="p0">
  </style>
  <style name="ow" parent="p9">
  </style>
  <style name="q8" parent="q4">
  </style>
  <style name="q9" parent="q5">
  </style>
  <style name="q_" parent="q6">
  </style>
  <style name="qa" parent="q4">
  </style>
  <style name="qb" parent="q6">
  </style>
  <style name="qc" parent="qn">
  </style>
  <style name="qd" parent="qo">
  </style>
  <style name="qe" parent="qp">
  </style>
  <style name="qf" parent="qq">
  </style>
  <style name="qg" parent="qr">
  </style>
  <style name="qh" parent="qs">
  </style>
  <style name="qi" parent="qt">
  </style>
  <style name="qj" parent="qu">
  </style>
  <style name="qk" parent="qv">
  </style>
  <style name="ql" parent="rd">
  </style>
  <style name="qm" parent="re">
  </style>
</resources>

```

## res/values-pt/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-pt: 2682 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Parabéns por se tornar um hospedeiro explorer  n</string>
  <string name="b">Navegar para a página inicial</string>
  <string name="c">Navegar para cima</string>
  <string name="d">Mais opções</string>
  <string name="e">Concluído</string>
  <string name="f">Ver tudo</string>
  <string name="g">Selecionar um app</string>
  <string name="h">DESATIVADO</string>
  <string name="i">ATIVADO</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">delete</string>
  <string name="m">enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">espaço</string>
  <string name="r">Sym+</string>
  <string name="s">Menu+</string>
  <string name="t">Pesquisar…</string>
  <string name="u">Limpar consulta</string>
  <string name="v">Consulta de pesquisa</string>
  <string name="w">Pesquisar</string>
  <string name="x">Enviar consulta</string>
  <string name="y">Pesquisa por voz</string>
  <string name="z">Compartilhar com</string>
  <string name="a0">Compartilhar com %s</string>
  <string name="a1">Recolher</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Voz Dika, tão boa que ficará grávida</string>
  <string name="a4">Dika</string>
  <string name="a5">Version %s</string>
  <string name="a6">Acima</string>
  <string name="a7">Banido com sucesso</string>
  <string name="a8">Visite a página inicial</string>
  <string name="a9">O comprimento da conta é maior que 12 dígitos</string>
  <string name="aa">Número de conta:</string>
  <string name="ab">Conta</string>
  <string name="ac">Divisão Acumulativa</string>
  <string name="ad">Centro de Eventos</string>
  <string name="ae">Regras de atividade</string>
  <string name="af">Sucesso, ele não pode enviar uma mensagem para você</string>
  <string name="ag">adicionar</string>
  <string name="ah">Adicionar o seguinte</string>
  <string name="ai">Feijão+%d</string>
  <string name="aj">Foi colocado na lista negra pelo administrador</string>
  <string name="ak">Adicionar à lista negra com sucesso</string>
  <string name="al">Junte-se</string>
  <string name="am">Se deve pagar %s moedas de ouro para se tornar um membro da sala</string>
  <string name="an">Adicionar à lista negra</string>
  <string name="ao">Adicionar à lista negra? Ele não poderá entrar nesta sala após ingressar em</string>
  <string name="ap">Tem certeza de que deseja adicionar %s à lista negra?</string>
  <string name="aq">Adicionar à lista bloquear pessoal</string>
  <string name="ar">Tem certeza que deseja adicionar à lista bloquear? Ele não pode enviar uma mensagem para você após adicionar</string>
  <string name="as">Tem certeza de que adiciona à lista bloquear de salas? Ele não pode entrar após adicionar</string>
  <string name="at">Junte-se bloquear</string>
  <string name="au">Sucesso, ele não poderá entrar</string>
  <string name="av">adicionar %d moedas em</string>
  <string name="ax">Você não tem espaço para gerenciar</string>
  <string name="ay">Grupo Avançado</string>
  <string name="az">Após %d segundos para clicar nele</string>
  <string name="b0">Dados do grémio</string>
  <string name="b1">Agente</string>
  <string name="b2">Dispositivo desligado, tente novamente</string>
  <string name="b3">Concordo</string>
  <string name="b4">&amp;</string>
  <string name="b5">Ao se inscrever, você concorda com nossos</string>
  <string name="b6">我 </string>
  <string name="b7">Álbuns</string>
  <string name="b8">Este tipo é tão preguiçoso, que ainda não carregou nenhuma foto!</string>
  <string name="b9">Tudos</string>
  <string name="b_">Todos os amigos</string>
  <string name="ba">Todos na sala</string>
  <string name="bb">Farinha completa</string>
  <string name="bc">tudo</string>
  <string name="bd">Todos os utilizadores do quarto</string>
  <string name="be">Tudo</string>
  <string name="bf">Você iniciou este tipo de sala ao vivo.</string>
  <string name="bg">Atualmente, você tem uma sala de áudio que está transmitindo. Tem certeza que deseja fechar a sala de áudio e iniciar a sala de vídeo?</string>
  <string name="bh">Lista negra de outra parte</string>
  <string name="bi">Recebido</string>
  <string name="bj">já recebido</string>
  <string name="bk">Manhã</string>
  <string name="bl">O anfitrião que você gosta ainda não foi transmitido ao vivo,  n vá ver outro anfitrião primeiro</string>
  <string name="bm">Salário do host</string>
  <string name="bn">O anfitrião não aceita hóspedes morando</string>
  <string name="bo">O host voltará em breve</string>
  <string name="bp">e apresentado a</string>
  <string name="bq">Senha</string>
  <string name="br">Chave de acesso</string>
  <string name="bt">Receba presentes e moedas de devolução?</string>
  <string name="bu">Desculpe, o programa está errado e será fechado.</string>
  <string name="bv">Dika</string>
  <string name="bw">Ir para atualizar</string>
  <string name="bx">Existe alguma versão mais recente detectada, devo actualizá-la?</string>
  <string name="by">O registo significa que leu e concordou com o Acordo de Utilizador do Dika</string>
  <string name="c0">Aplicando</string>
  <string name="c1">%s está aplicando</string>
  <string name="c2">Aprovado</string>
  <string name="c3">Dê as permissões necessárias para fazer o programa funcionar.</string>
  <string name="c4">Dê permissão ao álbum do aplicativo para que ele possa ser usado normalmente.</string>
  <string name="c5">A área de bate-papo está fechada e o recurso não está disponível</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">atenção</string>
  <string name="c8">Foco no fracasso</string>
  <string name="c9">Foco no Sucesso</string>
  <string name="c_">Seguiu você</string>
  <string name="ca">Iniciar um leilão</string>
  <string name="cb">Seu preço não pode ser inferior ao preço inicial mínimo</string>
  <string name="cc">Preço do lance mais alto atual</string>
  <string name="cd">Você já deu um lance</string>
  <string name="ce">Você também precisa dar um lance</string>
  <string name="cf">em descrição do leilão</string>
  <string name="cg">Para exceder o preço máximo do lance</string>
  <string name="ch">Seu preço não pode ser inferior ao preço máximo atual</string>
  <string name="ci">Rodada atual de configurações de leilão</string>
  <string name="cj">Iniciar lance</string>
  <string name="ck">Preço inicial:</string>
  <string name="cl">Preço inicial atual</string>
  <string name="cm">Pedir Microfone</string>
  <string name="cn">O anfitrião não está aceitando candidaturas para usar o microfone no momento.</string>
  <string name="co">Participe da discussão e fale livremente com todos.</string>
  <string name="cp">Pedidos de microfone desativados.</string>
  <string name="cq">Ainda não há pedidos de microfone.</string>
  <string name="cr">Lista de solicitações</string>
  <string name="cs">Após a abertura da candidatura para usar o microfone, o público poderá se candidatar para usar o microfone, e o anfitrião/gerente da sala convidará o usuário a se comunicar pelo microfone após a aprovação da candidatura.</string>
  <string name="ct">Candidatar-se para usar o microfone</string>
  <string name="cu">Inscrição em andamento.</string>
  <string name="cv">Desligado</string>
  <string name="cw">Não foi possível usar o microfone, não há vaga disponível.</string>
  <string name="cx">Você quer sair da sala atual e entrar na página ao vivo?</string>
  <string name="cy">Você está atrasado, combinando você com um novo candidato</string>
  <string name="cz">iniciou um desafio</string>
  <string name="d0">Na fila, aguarde</string>
  <string name="d1">Retorne à posição padrão do microfone</string>
  <string name="d2">Não foi possível encontrar o adversário, tente novamente mais tarde</string>
  <string name="d3">PK</string>
  <string name="d4">Clique para cancelar a partida</string>
  <string name="d5">exter</string>
  <string name="d6">Convida você para uma partida de PK!</string>
  <string name="d7">guru</string>
  <string name="d8">Classificação da sala</string>
  <string name="d9">Não há amigos que possam ser convidados no momento</string>
  <string name="d_">Sala de amigo convidável: %d</string>
  <string name="da">Exibir apenas salas de amigos disponíveis para PK no momento</string>
  <string name="db">Por favor, não saiam enquanto o pk estiver a decorrer</string>
  <string name="dc">Concordo</string>
  <string name="dd">Convite encerrado</string>
  <string name="de">Convidar amigos</string>
  <string name="df">O destinatário ainda não aceitou</string>
  <string name="dg">Rejeitar</string>
  <string name="dh">O convite expirou</string>
  <string name="di">Correspondência automática</string>
  <string name="dj">Buscando uma sala compatível</string>
  <string name="dk">Prepare-se e torça pela sua sala!</string>
  <string name="dl">Os oponentes estão prontos.</string>
  <string name="dm">Partida bem-sucedida</string>
  <string name="dn">Combinação...</string>
  <string name="do">%1$s iniciou um PK.\nVamos participar do PK!</string>
  <string name="dp">Não participa das recompensas de PK</string>
  <string name="dq">Pts.</string>
  <string name="dr">Ptds.</string>
  <string name="ds">Tx Vit.</string>
  <string name="dt">Falha na correspondência</string>
  <string name="du">pontos+</string>
  <string name="dv">Após o início, a competição é baseada no valor do presente recebido</string>
  <string name="dw">%1$s pontos</string>
  <string name="dx">Contribuidor N.º1</string>
  <string name="dy">Placar da partida atual</string>
  <string name="dz">Moedas</string>
  <string name="e0">Pontos</string>
  <string name="e1">Recompensa</string>
  <string name="e2">Regras do jogo</string>
  <string name="e3">sage</string>
  <string name="e4">%s</string>
  <string name="e5">Iniciar PK após %1$s s</string>
  <string name="e6">PK em andamento</string>
  <string name="e7">Empate</string>
  <string name="e8">Perder</string>
  <string name="e9">Vitória</string>
  <string name="e_">DESAFIO DE SALA</string>
  <string name="ea">Batalhe pela sala</string>
  <string name="eb">Convide outra sala e torça pela sua própria sala</string>
  <string name="ec">Aguardando que o oponente aceite o convite do PK</string>
  <string name="ed">Por favor, aguarde na fila.</string>
  <string name="ee">Tempo de espera:%1$s s</string>
  <string name="ef">PKs Semanal</string>
  <string name="eg">Mais um jogo</string>
  <string name="eh">Taxa de Vitória Semanal</string>
  <string name="ei">conectar automaticamente</string>
  <string name="ej">Avatar</string>
  <string name="ek">Erro, tente novamente</string>
  <string name="es">De volta para casa</string>
  <string name="et">Balões</string>
  <string name="eu">Banir ID:</string>
  <string name="ev">Detalhes do Ban:</string>
  <string name="ew">Hora de Desbloqueio:</string>
  <string name="ex">Banimento Permanente</string>
  <string name="ey">Razão:</string>
  <string name="ez">Tempo de banimento:</string>
  <string name="f0">1 dia</string>
  <string name="f1">Para sempre</string>
  <string name="f2">1 lua</string>
  <string name="f3">1 semana</string>
  <string name="f4">Tipo de proibição:</string>
  <string name="f5">Transmissão suspensa/transmissão preta</string>
  <string name="f6">caça furtiva anchor</string>
  <string name="f7">outras razões</string>
  <string name="f8">Ataques pessoais</string>
  <string name="f9">politically sensitive</string>
  <string name="f_">assédio sexual</string>
  <string name="fa">Banimento de contas</string>
  <string name="fb">Você tem certeza de que deseja banir a conta deste usuário?</string>
  <string name="fc">Banido Anfitrião</string>
  <string name="fd">Tem certeza de que deseja banir este apresentador de transmitir ao vivo?</string>
  <string name="fe">Bloqueio de falar em tela pública</string>
  <string name="ff">Seus direitos de fala na tela pública foram banidos. Para detalhes, por favor, contate a entidade oficial.</string>
  <string name="fg">Você tem certeza de que deseja banir este usuário de comentar na tela pública?</string>
  <string name="fh">Você foi banido da tela pública</string>
  <string name="fi">Horário de Banimento:</string>
  <string name="fj">Bloqueio do microfone</string>
  <string name="fk">Seu acesso ao microfone foi banido. Para detalhes, por favor, contate a entidade oficial.</string>
  <string name="fl">O usuário que você convidou foi banido de usar o microfone. Por favor, tente novamente mais tarde.</string>
  <string name="fm">Você tem certeza de que deseja banir este usuário de falar?</string>
  <string name="fn">Você foi proibido de falar ao microfone</string>
  <string name="fo">Insulto</string>
  <string name="fp">Fraude</string>
  <string name="fq">Atrasos de salários</string>
  <string name="fr">Assédio e intimidação</string>
  <string name="fs">Recarga ilegal</string>
  <string name="ft">Registre âncora com várias contas</string>
  <string name="fv">pornografia</string>
  <string name="fw">Reembolso</string>
  <string name="fx">Caça furtiva de produtos concorrentes</string>
  <string name="fy">Dificuldade</string>
  <string name="fz">%1s e %2s Vamos de microfone juntos</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;ganhou em PK por recebido</string>
  <string name="g1">O comprimento do texto barragem atual %1d excedeu o limite máximo de 40</string>
  <string name="g2">Barrage não suporta @ mensagem</string>
  <string name="g3">Informações básicas</string>
  <string name="g4">sucesso</string>
  <string name="g5">Olhos grandes</string>
  <string name="g8">Rosto fino</string>
  <string name="g9">Filtro</string>
  <string name="ga">Lustrando</string>
  <string name="gh">Adesivo</string>
  <string name="gk">Murchando</string>
  <string name="gn">Torne-se SVIP</string>
  <string name="go">Usuário VIP</string>
  <string name="gr">benfeitor:</string>
  <string name="i4">Registo de Recarga</string>
  <string name="i5">Registo de Recarga</string>
  <string name="i6">Detalhes da facturação</string>
  <string name="i7">Despesas do centro comercial</string>
  <string name="i8">Despesa: %s</string>
  <string name="i9">Presentes de despesas</string>
  <string name="i_">Notas do jogo</string>
  <string name="ia">Registo das despesas com presentes</string>
  <string name="ib">Registos de Presentes de Rendimento</string>
  <string name="ic">Presentes de receita</string>
  <string name="id">Registo de Convite</string>
  <string name="ie">Ainda não tem registo!</string>
  <string name="if">Registo de Convite</string>
  <string name="ig">Faturas</string>
  <string name="ih">Registos de levantamento de dinheiro</string>
  <string name="ii">Mude para a conta correspondente para concluir o pedido.</string>
  <string name="ij">Confirmar</string>
  <string name="ik">Vinculado</string>
  <string name="bind_facebook_msg">Dika deseja fazer login usando Facebook.com</string>
  <string name="il">DIKA deseja fazer login usando Google.com</string>
  <string name="im">Vincular telefone</string>
  <string name="in">Falha na ligação do telefone!</string>
  <string name="io">Depois de vincular seu número de telefone, você pode fazer login com seu número de telefone.</string>
  <string name="ip">Vincule seu número de telefone primeiro.</string>
  <string name="iq">Resultado da vinculação</string>
  <string name="ir">Encadernação bem sucedida</string>
  <string name="is">Isso permitirá que APP e sites compartilhem suas informações</string>
  <string name="it">Data de nascimento</string>
  <string name="iu">Os aniversários não podem estar vazios!</string>
  <string name="iv">A outra parte pode estar ocupada</string>
  <string name="iw">Cancelamento realizado com sucesso</string>
  <string name="ix">A outra parte cancelou</string>
  <string name="iy">Tempo limite excedido, cancelado</string>
  <string name="iz">A rede da outra parte está ruim</string>
  <string name="j0">Conexão de rede ruim, por favor, troque de rede</string>
  <string name="j1">O iniciador não entrou na sala</string>
  <string name="j2">O receptor não entrou na sala.</string>
  <string name="j3">Você bloqueou este usuário</string>
  <string name="j4">Você foi bloqueado por este usuário</string>
  <string name="j5">Ganhe 2 partidas grátis</string>
  <string name="j6">livre</string>
  <string name="j8">As sessões ou taxas de teste só serão deduzidas após uma correspondência bem-sucedida.</string>
  <string name="j9">Experimente agora mesmo</string>
  <string name="j_">Combinação aleatória</string>
  <string name="ja">Chat privado</string>
  <string name="jb">Sem limite</string>
  <string name="jc">Por favor, complete a verificação em vídeo antes de visualizar este benefício.</string>
  <string name="jd">Direitos exclusivos</string>
  <string name="je">Ative [Correspondência] e receba mais chamadas de vídeo!</string>
  <string name="jf">Comece seu romance aleatório com um clique</string>
  <string name="jg">Vamos te dar 2 partidas grátis.</string>
  <string name="jh">Ganhe pontos por segundo</string>
  <string name="ji">Benefícios exclusivos</string>
  <string name="jj">Match aleatório</string>
  <string name="jk">Vídeo %s</string>
  <string name="jl">Nenhuma conexão</string>
  <string name="jm">Recusar</string>
  <string name="jn">Eles visualizaram sua página inicial~</string>
  <string name="jo">Match Rápido</string>
  <string name="jp">parar</string>
  <string name="jq">Match</string>
  <string name="jr">O pareamento aleatório está em andamento há mais de 2 minutos. Deseja tentar novamente?</string>
  <string name="js">tempo limite de correspondência</string>
  <string name="jt">Correspondência aleatória ativada</string>
  <string name="ju">Aceitar</string>
  <string name="jv">Ganhar</string>
  <string name="jw">Convido você para uma chamada de vídeo</string>
  <string name="jx">Desculpe, seu crédito está diminuindo, %1$ss Mais tarde, ele será desligado</string>
  <string name="jy">Bem-vindo à conversa de vídeo 1v1</string>
  <string name="jz">Conectado com sucesso, a contagem começou. Tenha uma conversa agradável!</string>
  <string name="k0">Atenção: Se a tela for cortada por mais de um minuto, ela vai desligar automaticamente, o que vai afetar o lucro</string>
  <string name="k1">Seu período de teste gratuito terminou; a cobrança foi iniciada.</string>
  <string name="k3">Lista negra</string>
  <string name="k5">Nenhuma lista negra foi definida ainda</string>
  <string name="k6">Remover a lista negra?</string>
  <string name="k7">Operação bem-sucedida</string>
  <string name="k9">Sucesso!</string>
  <string name="k_">Será que</string>
  <string name="kc"> Os efeitos especiais de pequenos presentes nesta sala foram bloqueados</string>
  <string name="kd">Divida em detalhes</string>
  <string name="ke">Você ainda não obteve uma pontuação de recarga.</string>
  <string name="kf">Meu prêmio em ações</string>
  <string name="kk">O conteúdo da transmissão não pode estar vazio！</string>
  <string name="kl">Pegue um microfone primeiro</string>
  <string name="km">O intervalo de transmissão é de 60 segundos, por favor aguarde</string>
  <string name="kn">Enviado com sucesso</string>
  <string name="kr">Compra</string>
  <string name="ks">Compra</string>
  <string name="kt">Confirmar para gastar %s moedas de ouro para comprar %s (%s dias)?</string>
  <string name="ku">Comprar a fechadura do quarto?</string>
  <string name="kv">Compra bem sucedida</string>
  <string name="kw">Atender</string>
  <string name="kx">Vídeo</string>
  <string name="ky">Recusar</string>
  <string name="kz">Desligar</string>
  <string name="l0">Chamada recebida</string>
  <string name="l1">Chamada em andamento</string>
  <string name="l2">Filtrando uma ligação recebida</string>
  <string name="l3">Ocupado</string>
  <string name="l4">Desconectado</str
```

## res/values-small/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="sm">24dp</dimen>
  <dimen name="sp">24dp</dimen>
</resources>

```

## res/values-sw600dp/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-sw600dp: 1 entries) -->
<resources>
  <style name="wm" parent="g0">
    <item name="a9c">mk</item>
    <item name="a9p">vl</item>
  </style>
</resources>

```

## res/values-sw600dp/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="a">24dp</dimen>
  <dimen name="b">80dp</dimen>
  <dimen name="c">64dp</dimen>
  <dimen name="d">8dp</dimen>
  <dimen name="e">8dp</dimen>
  <dimen name="x">580dp</dimen>
  <dimen name="be">16dp</dimen>
  <dimen name="bg">20dp</dimen>
  <dimen name="dp">320dp</dimen>
  <dimen name="ds">0dp</dimen>
  <dimen name="du">2dp</dimen>
  <dimen name="dw">24dp</dimen>
  <dimen name="dx">576dp</dimen>
  <dimen name="dy">320dp</dimen>
  <dimen name="e4">160dp</dimen>
  <dimen name="t4">64dp</dimen>
  <dimen name="xo">64dp</dimen>
</resources>

```

## res/values-th/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-th: 2752 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">ยินดีด้วยที่ได้เป็นวีเจการผจญภัย\n</string>
  <string name="b">นำทางไปหน้าแรก</string>
  <string name="c">กลับ</string>
  <string name="d">ตัวเลือกอื่น</string>
  <string name="e">เสร็จ</string>
  <string name="f">ดูทั้งหมด</string>
  <string name="g">เลือกแอป</string>
  <string name="h">ปิด</string>
  <string name="i">เปิด</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">ลบ</string>
  <string name="m">Enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">Space</string>
  <string name="r">Sym+</string>
  <string name="s">เมนู+</string>
  <string name="t">ค้นหา…</string>
  <string name="u">ล้างคำค้นหา</string>
  <string name="v">คำค้นหา</string>
  <string name="w">ค้นหา</string>
  <string name="x">ส่งคำค้นหา</string>
  <string name="y">ค้นหาด้วยเสียง</string>
  <string name="z">แชร์กับ</string>
  <string name="a0">แชร์ทาง %s</string>
  <string name="a1">ยุบ</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dikaออดิโอ เสียงดีมาก</string>
  <string name="a4">Dika</string>
  <string name="a5">Version %s</string>
  <string name="a6">ข้างบน</string>
  <string name="a7">บล็อกสำเร็จ</string>
  <string name="a8">ชมหน้าแรก</string>
  <string name="a9">ความยาวบัญชีมากกว่า 12 คำ</string>
  <string name="aa">บัญชี:</string>
  <string name="ab">บัญชี</string>
  <string name="ac">ปันผลสะสม</string>
  <string name="ad">ศูนย์กิจกรรม</string>
  <string name="ae">กฎกิจกรรม</string>
  <string name="af">เพิ่มบัญชีดำส่วนตัวสำเร็จแล้ว เขาจะไม่สามารถแชทกับคุณแบบส่วนตัวได้</string>
  <string name="ag">เพิ่ม</string>
  <string name="ah">เพิ่มความน่าสนใจ</string>
  <string name="ai">เหรียญถั่ว+%d</string>
  <string name="aj">คุณถูกผู้จัดการขึ้นบัญชีดำ</string>
  <string name="ak">เพิ่มในบัญชีดำเรียบร้อยแล้ว</string>
  <string name="al">เพิ่มเข้าไป</string>
  <string name="am">จะจ่าย %s ทองเพื่อเป็นสมาชิกห้องหรือไม่</string>
  <string name="an">เพิ่มในบัญชีดำ</string>
  <string name="ao">เพิ่มในบัญชีดำหรือไม่? หลังจากขึ้นเข้าร่วมแล้วจะไม่สามารถเข้าห้องนี้ได้</string>
  <string name="ap">คุณแน่ใจต้องการบล็อก %s？</string>
  <string name="aq">เพิ่มบัญชีดำส่วนตัว</string>
  <string name="ar">คุณต้องการเพิ่มผู้ใช้รายนี้เข้าในบัญชีดำส่วนตัวหรือไม่? หลังจากเข้าร่วมเขาจะไม่สามารถแชทกับคุณแบบส่วนตัวได้</string>
  <string name="as">คุณต้องการเพิ่มผู้ใช้รายนี้ในบัญชีดำของห้องหรือไม่? ดึงเข้ามาแล้วจะเข้าห้องนี้ไม่ได้</string>
  <string name="at">เข้าร่วมบัญชีดำของห้อง</string>
  <string name="au">ติดบัญชีดำสำเร็จ เข้าห้องไม่ได้</string>
  <string name="av">เพิ่มหีบสมบัติ%d</string>
  <string name="ax">ไม่มีที่ว่างให้จัดการ</string>
  <string name="ay">กลุ่มระดับสูง</string>
  <string name="az">กดหลังจาก %d วินาที</string>
  <string name="b0">ข้อมูลกิลด์</string>
  <string name="b1">สังกัด</string>
  <string name="b2">อุปกรณ์ถูกตัดการเชื่อมต่อโปรดลองอีกครั้ง</string>
  <string name="b3">ตกลง</string>
  <string name="b4">&amp;</string>
  <string name="b5">การเข้าสู่ระบบแสดงว่าคุณยอมรับ</string>
  <string name="b6">ฉัน </string>
  <string name="b7">อัลบั้ม</string>
  <string name="b8">คนนี้ขี้เกียจมาก ยังไม่ได้ลงรูปเลย！</string>
  <string name="b9">ทั้งหมด</string>
  <string name="b_">เพื่อนทุกคน</string>
  <string name="ba">ผู้ใช้ทั้งหมดในห้อง</string>
  <string name="bb">ไมโครโฟนเต็ม</string>
  <string name="bc">ครบ</string>
  <string name="bd">ผู้ใช้ห้องทั้งหมด</string>
  <string name="be">ทุกคน</string>
  <string name="bf">คุณเคยเริ่มถ่ายทอดสดประเภทนี้แล้ว.</string>
  <string name="bg">ขณะนี้คุณมีห้องบันทึกเสียงกำลังแพร่ภาพอยู่ คุณแน่ใจว่าต้องการปิดห้องเสียงและเริ่มห้องวิดีโอหรือไม่</string>
  <string name="bh">อยู่ในบัญชีดำของอีกฝ่ายแล้ว</string>
  <string name="bi">ได้รับแล้ว</string>
  <string name="bj">รับไปแล้ว</string>
  <string name="bk">ตอนเช้า</string>
  <string name="bl">วีเจที่คุณชอบยังไม่ได้เริ่มไลฟ์สด \n ไปดูคนอื่นก่อน~</string>
  <string name="bm">เงินเดือนสมอ</string>
  <string name="bn">ขณะนี้ผู้วีเจไม่รับการขอเชี่ยมต่อไมค์</string>
  <string name="bo">วีเจจะกลับมาเร็วๆนี้</string>
  <string name="bp">ส่งให้</string>
  <string name="bq">รหัสผ่าน</string>
  <string name="br">พาสคีย์</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">ขออภัย โปรแกรมมีข้อยกเว้นและกำลังจะออก</string>
  <string name="bv">Dika</string>
  <string name="bw">ไปอัพเดทครับ</string>
  <string name="bx">ตรวจพบมีการอัปเดตเวอร์ชันล่าสุดหรือไม่</string>
  <string name="by">คุณได้อ่านและตกลงการลงทะเบียน《Dika ข้อตกลงการใช้》</string>
  <string name="c0">กำลังดำเนินการขอลิงก์ออดิโอ</string>
  <string name="c1">%sในขอเชื่อมต่อไมค์อยู่</string>
  <string name="c2">ตกลง</string>
  <string name="c3">โปรดให้สิทธิ์ที่จำเป็นแก่แอปเพื่อให้โปรแกรมทำงานได้อย่างถูกต้อง</string>
  <string name="c4">โปรดให้สิทธิ์อัลบั้มรูปภาพของแอปเพื่อให้ใช้งานได้ตามปกติ</string>
  <string name="c5">หน้าจอสาธารณะปิดอยู่ ไม่สามารถใช้ฟังก์ชันนี้ได้</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">ติดตาม</string>
  <string name="c8">ติดตามล้มเหลว</string>
  <string name="c9">ติดตามความสำเร็จ</string>
  <string name="c_">ติดตามคุณ</string>
  <string name="ca">เริ่มการประมูล</string>
  <string name="cb">คุณไม่สามารถเสนอราคาต่ำกว่าราคาเริ่มต้นขั้นต่ำได้</string>
  <string name="cc">ราคาประมูลสูงสุดในปัจจุบัน</string>
  <string name="cd">คุณมีการเสนอราคา</string>
  <string name="ce">คุณยังต้องเสนอราคา</string>
  <string name="cf">ยังไม่มีคำอธิบายการประมูล</string>
  <string name="cg">เพื่อให้เกินราคาเสนอสูงสุด</string>
  <string name="ch">คุณไม่สามารถเสนอราคาต่ำกว่าราคาสูงที่สุดในปัจจุบันได้</string>
  <string name="ci">การตั้งค่าการประมูลปัจจุบัน</string>
  <string name="cj">เริ่มการประมูล</string>
  <string name="ck">ราคาเริ่มต้น:</string>
  <string name="cl">ราคาเริ่มต้นปัจจุบัน</string>
  <string name="cm">ขอขึ้นไมค์</string>
  <string name="cn">พิธีกรไม่รับสมัครเป็นพิธีกรในขณะนี้</string>
  <string name="co">เข้าร่วมการสนทนาและพูดคุยกับทุกคนอย่างอิสระ</string>
  <string name="cp">ปิดการขอไมค์</string>
  <string name="cq">ยังไม่มีคำขอขึ้นไมค์</string>
  <string name="cr">รายการคำขอ</string>
  <string name="cs">หลังจากเปิดใบสมัครเป็นพิธีกรแล้ว ผู้ฟังสามารถสมัครเป็นพิธีกรได้ และพิธีกร/ผู้จัดการห้องจะเชิญผู้ใช้ให้สื่อสารผ่านไมโครโฟนหลังจากใบสมัครได้รับการอนุมัติ</string>
  <string name="ct">สมัครเป็นพิธีกร</string>
  <string name="cu">กำลังดำเนินการสมัคร</string>
  <string name="cv">ออฟไลฟ์</string>
  <string name="cw">ไม่สามารถเชื่อมต่อได้ ไม่มีสล็อตว่าง</string>
  <string name="cx">ต้องการออกจากห้องปัจจุบันและเข้าสู่หน้าไลฟ์สดหรือไม่?</string>
  <string name="cy">คุณมาสาย กำลังจับคู่คุณกับผู้สมัครรายใหม่</string>
  <string name="cz">เริ่มการท้าทาย</string>
  <string name="d0">เข้าคิวแล้ว กรุณารอสักครู่</string>
  <string name="d1">กลับไปยังไมโครโฟนเริ่มต้น</string>
  <string name="d2">ไม่พบคู่ต่อสู้ โปรดลองอีกครั้งในภายหลัง</string>
  <string name="d3">PK</string>
  <string name="d4">คลิกเพื่อยกเลิกการแข่งขัน</string>
  <string name="d5">ภายนอก</string>
  <string name="d6">เชิญคุณเข้าร่วมการแข่งขัน PK!</string>
  <string name="d7">المعلم</string>
  <string name="d8">อันดับห้อง</string>
  <string name="d9">ขณะนี้ไม่มีเพื่อนที่สามารถเชิญได้</string>
  <string name="d_">ห้องของเพื่อนที่เชิญได้: %d</string>
  <string name="da">แสดงเฉพาะห้องของเพื่อนที่สามารถเข้าร่วม PK ได้ในขณะนี้</string>
  <string name="db">ใน pk กรุณาอย่าออกจาก</string>
  <string name="dc">เห็นด้วย</string>
  <string name="dd">คำเชิญสิ้นสุดลงแล้ว</string>
  <string name="de">เชิญเพื่อน ๆ</string>
  <string name="df">ผู้รับยังไม่ได้ตอบรับ</string>
  <string name="dg">ปฏิเสธ</string>
  <string name="dh">คำเชิญหมดเวลาแล้ว</string>
  <string name="di">การจับคู่อัตโนมัติ</string>
  <string name="dj">กำลังค้นหาห้องที่เหมาะสม</string>
  <string name="dk">เตรียมตัวให้พร้อมแล้วมาส่งเสียงเชียร์ห้องของคุณกัน!</string>
  <string name="dl">คู่ต่อสู้พร้อมแล้ว</string>
  <string name="dm">จับคู่ได้สำเร็จ</string>
  <string name="dn">การจับคู่...</string>
  <string name="do">%1$s ได้เริ่มการท้าดวล (PK) แล้ว\nมาร่วมสนุกกับ PK กันเลย!</string>
  <string name="dp">ไม่มีส่วนร่วมในรางวัล PK</string>
  <string name="dq">คะแนน</string>
  <string name="dr">การแข่งขัน</string>
  <string name="ds">อัตราการชนะ</string>
  <string name="dt">จับคู่ไม่สำเร็จ</string>
  <string name="du">คะแนน+</string>
  <string name="dv">หลังจากเริ่มต้นการแข่งขันจะพิจารณาจากมูลค่าของของขวัญที่ได้รับ</string>
  <string name="dw">%1$s คะแนน</string>
  <string name="dx">ผู้มีส่วนร่วมอันดับ 1</string>
  <string name="dy">คะแนนการแข่งขันนี้</string>
  <string name="dz">เนื้อเข็ม</string>
  <string name="e0">คะแนน</string>
  <string name="e1">รางวัล</string>
  <string name="e2">กฎของเกม</string>
  <string name="e3">ปราชญ์</string>
  <string name="e4">%s</string>
  <string name="e5">เริ่ม PK หลังจาก %1$s วินาที</string>
  <string name="e6">พีเคอยู่ระหว่างดำเนินการ</string>
  <string name="e7">วาด</string>
  <string name="e8">สูญเสีย</string>
  <string name="e9">ชัยชนะ</string>
  <string name="e_">ท้าดวลระหว่างห้อง</string>
  <string name="ea">ร่วมศึกระหว่างห้อง</string>
  <string name="eb">เชิญห้องอื่นมาประชันและร่วมเชียร์ห้องของคุณเอง</string>
  <string name="ec">รอให้อีกฝ่ายยอมรับคำเชิญ PK</string>
  <string name="ed">กรุณารอต่อแถว</string>
  <string name="ee">เวลารอ: %1$s s</string>
  <string name="ef">จำนวน PK ในสัปดาห์นี้</string>
  <string name="eg">อีกรอบหนึ่ง</string>
  <string name="eh">อัตราการชนะในสัปดาห์นี้</string>
  <string name="ei">เชื่อมต่ออัตโนมัติ</string>
  <string name="ej">รูปโปรไฟล์</string>
  <string name="ek">ที่อยู่รูปภาพผิดปกติ โปรดลองอีกครั้ง！</string>
  <string name="es">กลับมาหน้าแรก</string>
  <string name="et">ลูกโป่งสารภาพ</string>
  <string name="eu">แบนไอดี:</string>
  <string name="ev">รายละเอียดห้าม:</string>
  <string name="ew">เวลาปลดล็อก:</string>
  <string name="ex">บล็อกถาวร</string>
  <string name="ey">เหตุผล:</string>
  <string name="ez">เวลาห้าม:</string>
  <string name="f0">1 วัน</string>
  <string name="f1">ตลอดไป</string>
  <string name="f2">1 ดวงจันทร์</string>
  <string name="f3">1 สัปดาห์</string>
  <string name="f4">ประเภทของการปิดผนึก:</string>
  <string name="f5">วางสาย/หน้าจอดำ</string>
  <string name="f6">การรุกล้ำ</string>
  <string name="f7">อ่ื่น</string>
  <string name="f8">การใส่ร้ายป้ายสี</string>
  <string name="f9">อ่อนไหวทางการเมือง</string>
  <string name="f_">ล่วงละเมิดทางเพศ</string>
  <string name="fa">บัญชีแบน</string>
  <string name="fb">คุณแน่ใจหรือไม่ว่าต้องการห้ามบัญชีผู้ใช้นี้?</string>
  <string name="fc">บัญชาผู้โฮสต์</string>
  <string name="fd">คุณแน่ใจหรือไม่ที่จะห้ามผู้โชว์นี้สตรีม?</string>
  <string name="fe">ห้ามการพูดในที่สาธารณะ</string>
  <string name="ff">คุณถูกห้ามพูดในหน้าจอสาธารณะ ติดต่อเจ้าหน้าที่สำหรับข้อมูลเพิ่มเติม</string>
  <string name="fg">คุณแน่ใจหรือไม่ว่าต้องการห้ามผู้ใช้นี้แสดงความคิดเห็นในหน้าจอสาธารณะ?</string>
  <string name="fh">คุณถูกแบนจากหน้าจอสาธารณะ</string>
  <string name="fi">เวลาปลดการห้าม:</string>
  <string name="fj">ห้ามข้าวสาลี</string>
  <string name="fk">คุณถูกห้ามใช้ไมโครโฟน ติดต่อเจ้าหน้าที่สำหรับข้อมูลเพิ่มเติม</string>
  <string name="fl">ผู้ใช้ที่คุณเชิญถูกห้ามใช้ไมโครโฟน กรุณาลองอีกครั้งในภายหลัง</string>
  <string name="fm">คุณแน่ใจหรือไม่ว่าต้องการห้ามผู้ใช้นี้ใช้ไมโครโฟน?</string>
  <string name="fn">คุณถูกห้ามไม่ให้พูดทางไมโครโฟน</string>
  <string name="fo">หยาบคาย</string>
  <string name="fp">การหลอกลวง</string>
  <string name="fq">ค้างชำระค่าจ้าง</string>
  <string name="fr">การข่มขู่คุกคาม</string>
  <string name="fs">การเติมเงินผิดกฎหมาย</string>
  <string name="ft">ลงทะเบียนผู้ประกาศข่าวหลายบัญชี</string>
  <string name="fv">หนังโป๊</string>
  <string name="fw">การคืนเงิน</string>
  <string name="fx">การแข่งขันขุดคน</string>
  <string name="fy">ก่อกวน</string>
  <string name="fz">%1s กับ %2s ไปเข้าไมค์กัน</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;ชนะในการ PKและได้รับ]</string>
  <string name="g1">ความยาวข้อความเขื่อนกั้นน้ำปัจจุบัน %d เกินขีดจำกัดสูงสุด 40</string>
  <string name="g2">เขื่อนกั้นน้ำไม่รองรับ ข้อความจาก@</string>
  <string name="g3">ข้อมูลพื้นฐาน</string>
  <string name="g4">ปะทะ</string>
  <string name="g5">ตาโต</string>
  <string name="g8">หน้าบาง</string>
  <string name="g9">กรอง</string>
  <string name="ga">เรียบ</string>
  <string name="gh">สติเกอร์</string>
  <string name="gk">ไวท์เทนนิ่ง</string>
  <string name="gn">เป็นสมาชิก SVIP</string>
  <string name="go">กายเป็นวีไอพี</string>
  <string name="gr">ผู้ให้ของขวัญ:</string>
  <string name="i4">บันทึกรายจ่าย</string>
  <string name="i5">บันทึกค่าใช้จ่าย</string>
  <string name="i6">รายละเอียดของบิล</string>
  <string name="i7">รายจ่ายรวม</string>
  <string name="i8">รายจ่าย: %s</string>
  <string name="i9">รายจ่ายของขวัญ</string>
  <string name="i_">บันทึกเลิ่นเกม</string>
  <string name="ia">บันทึกของขวัณที่รายจ่าย</string>
  <string name="ib">บันทึกของขวัญที่รับ</string>
  <string name="ic">รายได้ของขวัญ</string>
  <string name="id">บันทึกเชิญ</string>
  <string name="ie">คุณยังไม่มีบันทึก</string>
  <string name="if">บันทึกการชวน</string>
  <string name="ig">บิล</string>
  <string name="ih">บันทึกการถอน</string>
  <string name="ii">โปรดสลับไปยังบัญชีที่เกี่ยวข้องเพื่อดำเนินการสั่งซื้อให้เสร็จสิ้น</string>
  <string name="ij">การผูกเสร็จสมบูรณ์</string>
  <string name="ik">ผูกมัด</string>
  <string name="bind_facebook_msg">DIKA จะต้องการเข้าสู่ระบบด้วย Facebook.com</string>
  <string name="il">DIKA จะต้องการเข้าสู่ระบบด้วย Google.com</string>
  <string name="im">ผูกหมายเลขโทรศัพท์</string>
  <string name="in">ไม่สามารถผูกโทรศัพท์ได้!</string>
  <string name="io">หลังจากผูกหมายเลขโทรศัพท์แล้ว คุณสามารถใช้หมายเลขโทรศัพท์เพื่อเข้าสู่ระบบได้</string>
  <string name="ip">กรุณาผูกหมายเลขโทรศัพท์ของคุณก่อน。</string>
  <string name="iq">ผลลัพธ์การผูก</string>
  <string name="ir">ผูกสำเร็จ</string>
  <string name="is">ซึ่งจะสามารถทำให้แอปและเว็บไซต์แบ่งปันข้อมูลของคุณ</string>
  <string name="it">วันเกิด</string>
  <string name="iu">วันเกิดห้ามเว้นว่าง!</string>
  <string name="iv">อีกฝ่ายอาจไม่ว่าง</string>
  <string name="iw">ยกเลิกสำเร็จ</string>
  <string name="ix">อีกฝ่ายได้ยกเลิกแล้ว</string>
  <string name="iy">หมดเวลา ยกเลิกแล้ว</string>
  <string name="iz">เครือข่ายของอีกฝ่ายไม่ดี</string>
  <string name="j0">การเชื่อมต่อเครือข่ายไม่ดี โปรดเปลี่ยนเครือข่าย</string>
  <string name="j1">ผู้เริ่มยังไม่เข้า phòng</string>
  <string name="j2">ผู้รับสายยังไม่เข้าห้อง</string>
  <string name="j3">คุณได้บล็อกผู้ใช้คนนี้แล้ว</string>
  <string name="j4">คุณถูกบล็อกโดยผู้ใช้คนนี้</string>
  <string name="j5">รับฟรี 2 แมตช์</string>
  <string name="j6">ฟรี</string>
  <string name="j8">ค่าทดลองใช้หรือค่าธรรมเนียมของคุณจะถูกหักหลังจากจับคู่สำเร็จเท่านั้น</string>
  <string name="j9">สัมผัสประสบการณ์นี้ได้เลยตอนนี้</string>
  <string name="j_">การจับคู่แบบสุ่ม</string>
  <string name="ja">ขออนุญาตแชทส่วนตัว</string>
  <string name="jb">ไม่มีเกณฑ์</string>
  <string name="jc">โปรดทำการยืนยันตัวตนผ่านวิดีโอให้เสร็จสิ้นก่อนจึงจะสามารถรับชมสิทธิประโยชน์นี้ได้</string>
  <string name="jd">สิทธิ์แต่เพียงผู้เดียว</string>
  <string name="je">เปิดใช้งาน [การจับคู่] และรับการโทรวิดีโอมากขึ้น!</string>
  <string name="jf">เริ่มต้นความรักแบบสุ่มของคุณได้ง่ายๆ เพียงคลิกเดียว</string>
  <string name="jg">เราจะให้คุณเล่นฟรี 2 แมตช์</string>
  <string name="jh">รับคะแนนทุกวินาที</string>
  <string name="ji">สิทธิประโยชน์สุดพิเศษ</string>
  <string name="jj">การจับคู่แบบสุ่ม</string>
  <string name="jk">วิดีโอ %s</string>
  <string name="jl">ไม่มีการเชื่อมต่อ</string>
  <string name="jm">ปฏิเสธ</string>
  <string name="jn">พวกเขาได้เข้าชมโฮมเพจของคุณแล้ว~</string>
  <string name="jo">จับคู่ด่วน</string>
  <string name="jp">หยุด</string>
  <string name="jq">การจับคู่</string>
  <string name="jr">ระบบได้เริ่มการจับคู่แบบสุ่มมานานกว่า 2 นาทีแล้ว คุณต้องการจับคู่ใหม่หรือไม่?</string>
  <string name="js">หมดเวลาการจับคู่</string>
  <string name="jt">เปิดการสุ่มแมตช์แล้ว</string>
  <string name="ju">ยอมรับ</string>
  <string name="jv">ได้รับเงิน</string>
  <string name="jw">แอปพลิเคชันเชิญคุณโทรศัพท์วิดีโอ</string>
  <string name="jx">ยอดคงเหลือไม่เพียงพอ %1$ss จะวางหลังจาก</string>
  <string name="jy">ยินดีต้อนรับสู่ วิดีโอแชท 1v1</string>
  <string name="jz">เชื่อมต่อเรียบร้อยแล้ว เริ่มเรียกเก็บเงิน แชทสนุก!</string>
  <string name="k0">หมายเหตุ: ตัดภาพมากกว่าหนึ่งนาทีจะถูกวางสายโดยอัตโนมัติส่งผลกระทบต่อรายได้ O</string>
  <string name="k1">ช่วงทดลองใช้งานฟรีของคุณสิ้นสุดลงแล้ว ระบบจะเริ่มเรียกเก็บเงิน</string>
  <string name="k3">บัญชีดำ</string>
  <string name="k5">ยังไม่ได้ตั้งค่าบัญชีดำ</string>
  <string name="k6">ลบบัญชีดำ?</string>
  <string name="k7">ดำเนินการสำเร็จ</string>
  <string name="k9">ต่ออายุสำเร็จ</string>
  <string name="k_">จะ</string>
  <string name="kc"> เอฟเฟกต์ของขวัญเล็กๆ ในห้องนี้ถูกบล็อก</string>
  <string name="kd">รายละเอียดโบนัส</string>
  <string name="ke">คุณยังไม่ได้รับโปนัสการเติมเงิน</string>
  <string name="kf">โบนัสปันผลของฉัน</string>
  <string name="kh">ขยายรายการครึ่งหนึ่ง</string>
  <string name="kk">เนื้อหาการออกอากาศต้องว่างเปล่า!</string>
  <string name="kl">โปรดไปที่ไมค์ก่อน</string>
  <string name="km">ช่วงเวลาออกอากาศ 60 วินาที โปรดรอสักครู่</string>
  <string name="kn">ส่งสำเร็จ</string>
  <string name="kr">ซื้อ</string>
  <string name="ks">ซื้อ</string>
  <string name="kt">ยืนยันที่จะใช้เหรียญทอง %s เพื่อซื้อ %s (%s วัน)?</string>
  <string name="ku">คุณแน่ใจหรือไม่ว่าต้องการซื้อล็อกห้อง</string>
  <string name="kv">ซื้อสำเร็จ</string>
  <string name="kw">รับสาย</string>
  <string name="kx">วิดีโอ</string>
  <string name="ky">ปฏิเสธ</string>
  <string name="kz">วางสาย</string>
  <string name="l0">สายเรียกเข้า</string>
  <string name="l1">สายที่สนทนาอยู่</string>
  <string name="l2">กำลังสกรีนสายเรียกเข้า</string>
  <string name="l3">ไม่ว่าง</string>
  <string name="l4">ออฟไลน์</string>
  <string name="l5">ออนไลน์</string>
  <string name="l6">พลิก</string>
  <string name="l7">ขออภัย ไม่สามารถเริ่มต้นกล้องได้</string>
  <string name="l8">เชื่อมต่อไมค์</string>
  <string name="l9">ยังไม่เปิดเชี่อมต่อไมค์</string>
  <string name="l_">ไม่สามารถเปลี่ยนตำแหน่งไมค์ที่ถูกล็อกได้!!</string>
  <string name="la">ยกเลิก</string>
  <string name="lb">ยกเลิกการขอ</string>
  <string name="lc">เลิกติดตามล้อบเหล</string>
  <string name="ld">เลิกติดตามความสำเร็จ</string>
  <string name="le">เลิกติดตามจะไม่ใช่ความสัมพันธ์แบบเพื่อนอีกต่อไป คุณแน่ใจว่าต้องการเลิกติดตามหรือไม่ ？</string>
  <string name="lf">ยกเลิกการบล็อก</string>
  <string name="lg">ยกเลิกบล็อก</string>
  <string name="lh">แน่ใจว่าต้องการยกเลิกการลงทะเบียนหรือไม่</string>
  <string name="li">ยกเลิกผู้จัดการเรียบร้อยแล้ว</string>
  <string name="lj">ยกเลิกการจัดไมค์</string>
  <string name="lk">ยกเลิกผู้จัดการ</string>
  <string name="ll">ห้องปัจจุบันไม่สามารถบันทึกเสียงได้ จะปิดห้องหรือไม่</string>
  <string name="lm">ขนาดไฟล์วิดีโอคือ: %1$dKB,</string>
  <string name="ln">ขนาดไฟล์วิดีโอคือ: %1$.2fMB,</string>
  <string name="lo">เอฟเฟค</string>
  <string name="lp">ระดับ %s</string>
  <string name="lq">เปลี่ยนหมายเลขโทรศัพท์ที่ผูก</string>
  <string name="lr">เปลี่ยนผูกโทรศัพท์ไม่สำเร็จ!</string>
  <string name="ls">เปลี่ยนหน้าปก</string>
  <string name="lt">เปลี่ยนโทรศัพท์</string>
  <string name="lu">ต้องการเปลี่ยนเป็น %d ที่นั่งหรือไม่? คุณไม่สามารถเปลี่ยนกลับในการถ่ายทอดสดนี้ได้หากคุณเปลี่ยนไป</string>
  <string name="lv">เปลี่ยนโทรศัพท์และผูกสำเร็จแล้ว</string>
  <string name="lw">คลิกเพื่อเปลี่ยนหรือลบรูปภาพ ลากรูปภาพเพื่อเปลี่ยนลำดับ</string>
  <string name="lx">ป้อนอักขระแล้ว %1$d จาก %2$d ตัว</string>
  <string name="ly">เกินจำนวนอักขระสูงสุด %1$d จาก %2$d</string>
  <string name="m0">เติมเงิน</string>
  <string name="m1">เติมเงิน&gt;&gt;</string>
  <string name="m2">เติมเงินรหัสแลกเปลี่ยน</string>
  <string name="m3">ตรวจสอบรายละเอียด&gt;&gt;</string>
  <string name="m4">เริ่มต้
```

## res/values-tr/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-tr: 2756 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Keşif barındırıcısı olduğunuz için tebrikler\n</string>
  <string name="b">Eve gidiş yolunu göster</string>
  <string name="c">Yukarı git</string>
  <string name="d">Diğer seçenekler</string>
  <string name="e">Bitti</string>
  <string name="f">Tümünü göster</string>
  <string name="g">Bir uygulama seçin</string>
  <string name="h">KAPAT</string>
  <string name="i">AÇ</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">sil</string>
  <string name="m">enter</string>
  <string name="n">Function+</string>
  <string name="o">Meta+</string>
  <string name="p">Üst Karakter+</string>
  <string name="q">boşluk</string>
  <string name="r">Sym+</string>
  <string name="s">Menü+</string>
  <string name="t">Ara…</string>
  <string name="u">Sorguyu temizle</string>
  <string name="v">Arama sorgusu</string>
  <string name="w">Ara</string>
  <string name="x">Sorguyu gönder</string>
  <string name="y">Sesli arama</string>
  <string name="z">Şununla paylaş:</string>
  <string name="a0">%s ile paylaş</string>
  <string name="a1">Daralt</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika sesli sohbet, çok kaliteli ses</string>
  <string name="a4">Dika</string>
  <string name="a5">Sürüm %s</string>
  <string name="a6">Üstünde</string>
  <string name="a7">Başarıyla yasaklandı</string>
  <string name="a8">Ana sayfayı ziyaret edin</string>
  <string name="a9">Hesap uzunluğu 12 haneden fazla</string>
  <string name="aa">hesap numarası:</string>
  <string name="ab">Hesap</string>
  <string name="ac">Birikimli Bölüm</string>
  <string name="ad">Etkinlik Merkezi</string>
  <string name="ae">Etkinlik Kuralları</string>
  <string name="af">Başarılı, sana mesaj gönderemiyor</string>
  <string name="ag">Eklemek</string>
  <string name="ah">Takip edenleri ekle</string>
  <string name="ai">Fasulye+%d</string>
  <string name="aj">Admin tarafından kara listeye alındınız</string>
  <string name="ak">Kara listeye başarıyla eklendi</string>
  <string name="al">Katılmak</string>
  <string name="am">Oda üyesi olmak için %s altın para ödeyip ödemeyeceğiniz</string>
  <string name="an">Kara liste listesine ekle</string>
  <string name="ao">Karalisteye ekle? Katıldıktan sonra bu odaya giremeyecek</string>
  <string name="ap">%s'yi kara listeye eklediğinizden emin misiniz?</string>
  <string name="aq">Kişisel kara listeye ekle</string>
  <string name="ar">Kara listeye eklediğinizden emin misiniz? Ekledikten sonra size mesaj gönderemez</string>
  <string name="as">Oda kara listesine eklediğinizden emin misiniz? Ekledikten sonra giremez.</string>
  <string name="at">Oda kara listesine ekle</string>
  <string name="au">Başarılı, giremeyecek</string>
  <string name="av">içine %d jeton ekle</string>
  <string name="ax">Yönetecek yeriniz yok</string>
  <string name="ay">Gelişmiş ekip</string>
  <string name="az">Üzerine tıklamak için %d saniye sonra</string>
  <string name="b0">Ajans verileri</string>
  <string name="b1">Ajans</string>
  <string name="b2">Cihaz bağlantısı kesildi, lütfen tekrar deneyin</string>
  <string name="b3">Kabul etmek</string>
  <string name="b4">Ve;</string>
  <string name="b5">Kaydolarak şunları kabul etmiş olursunuz:</string>
  <string name="b6">Ben</string>
  <string name="b7">Albüm</string>
  <string name="b8">Bu adam tembel ve henüz fotoğraf yüklemedi!</string>
  <string name="b9">TÜM</string>
  <string name="b_">Tüm arkadaşlar</string>
  <string name="ba">Hepsi Odada</string>
  <string name="bb">Tüm mikrofon</string>
  <string name="bc">Tüm</string>
  <string name="bd">Tüm Oda Kullanıcısı</string>
  <string name="be">Tüm</string>
  <string name="bf">Bu tür canlı oda yayını yapmaya başladınız.</string>
  <string name="bg">Şu anda yayın yapan bir ses odanız var. Ses odasını kapatıp video odasını başlatmak istediğinizden emin misiniz?</string>
  <string name="bh">Bu kullanıcı arkadaş doğrulamayı etkinleştirdi ve yalnızca arkadaşlar mesaj gönderebilir.</string>
  <string name="bi">Kabul edilmiş</string>
  <string name="bj">Zaten alındı</string>
  <string name="bk">AM</string>
  <string name="bl">Beğendiğiniz sunucu henüz canlı yayınlanmadı,\n önce diğer sunucuyu görmeye gidin</string>
  <string name="bm">Gelirim</string>
  <string name="bn">Ev sahibi misafir konaklamasını kabul etmiyor</string>
  <string name="bo">Ev sahibi yakında geri gelecek</string>
  <string name="bp">ve ona ver</string>
  <string name="bq">Şifre</string>
  <string name="br">Şifre anahtarı</string>
  <string name="bt">Şarj etmeyle ilgili sorunuz var mı?</string>
  <string name="bu">Üzgünüz, program bir hatadır ve kapatılacaktır.</string>
  <string name="bv">Dika</string>
  <string name="bw">Güncellemeye git</string>
  <string name="bx">En son sürümün güncellenip güncellenmediği algılandı</string>
  <string name="by">《Dika Sözleşmesini》 kabul etmek için oturum açın</string>
  <string name="c0">Başvuruyor</string>
  <string name="c1">%s başvuruyor</string>
  <string name="c2">Onaylı</string>
  <string name="c3">Lütfen programın çalışması için gerekli izinleri verin.</string>
  <string name="c4">Lütfen uygulama albümüne normal şekilde kullanılabilmesi için izin verin.</string>
  <string name="c5">Sohbet alanı kapalı ve özellik kullanılamıyor</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">Takip etmek</string>
  <string name="c8">Takip etme başarısız oldu</string>
  <string name="c9">Başarıyı takip edin</string>
  <string name="c_">Seni takip</string>
  <string name="ca">Açık artırma başlat</string>
  <string name="cb">Fiyatınız minimum başlangıç fiyatından düşük olamaz</string>
  <string name="cc">Mevcut en yüksek teklif fiyatı</string>
  <string name="cd">Zaten teklif verdiniz</string>
  <string name="ce">Ayrıca teklif vermeniz gerekiyor</string>
  <string name="cf">Açık artırma açıklaması yok</string>
  <string name="cg">Maksimum teklif fiyatını aşmak için</string>
  <string name="ch">Fiyatınız mevcut maksimum fiyattan düşük olamaz</string>
  <string name="ci">Mevcut açık artırma turu ayarları</string>
  <string name="cj">Teklif vermeye başlayın</string>
  <string name="ck">Başlangıç ​​fiyatı:</string>
  <string name="cl">Güncel başlangıç fiyatı</string>
  <string name="cm">Mikrofon İste</string>
  <string name="cn">Ev sahibi şu anda mikrofonda olma isteklerini kabul etmiyor.</string>
  <string name="co">Tartışmaya katılın ve herkesle özgürce konuşun.</string>
  <string name="cp">Mikrofon istekleri kapalı.</string>
  <string name="cq">Henüz mikrofon talebi yok.</string>
  <string name="cr">Başvuru Listesi</string>
  <string name="cs">Mikrofon isteği açıldıktan sonra, izleyiciler mikrofonda olmak için başvuruda bulunabilir. Ev sahibi/oda yöneticisi, istek onaylandıktan sonra kullanıcıyı mikrofonda olmaya davet edecektir.</string>
  <string name="ct">Mikrofon için başvuruda bulunun</string>
  <string name="cu">Başvuru devam ediyor.</string>
  <string name="cv">Çevrimdışı</string>
  <string name="cw">Bağlantı başarısız oldu, mikrofon yok.</string>
  <string name="cx">Mevcut odadan çıkıp canlı sayfaya girmek istiyor musunuz?</string>
  <string name="cy">Gecikme için özür dileriz. Şu anda sizi yeni bir adayla eşleştiriyoruz.</string>
  <string name="cz">Bir meydan okuma başlat.</string>
  <string name="d0">Lütfen sırada bekleyin.</string>
  <string name="d1">Dönüş varsayılan mikrofon konumu</string>
  <string name="d2">Rakip bulunamadı, lütfen daha sonra tekrar deneyin</string>
  <string name="d3">PK</string>
  <string name="d4">Maçı iptal etmek için tıklayın</string>
  <string name="d5">dış</string>
  <string name="d6">Sizi bir PK maçına davet ediyor!</string>
  <string name="d7">guru</string>
  <string name="d8">Oda sıralaması</string>
  <string name="d9">Şu an davet edilebilecek arkadaş yok</string>
  <string name="d_">Davet Edilebilir Arkadaş Odası: %d</string>
  <string name="da">Şu an yalnızca PK için uygun olan arkadaş odalarını göster</string>
  <string name="db">Lütfen pk devam ederken ayrılmayın</string>
  <string name="dc">Kabul etmek</string>
  <string name="dd">Davet sona erdi</string>
  <string name="de">arkadaşları davet etmek</string>
  <string name="df">Alıcı henüz kabul etmedi</string>
  <string name="dg">Reddetmek</string>
  <string name="dh">Davetin süresi doldu</string>
  <string name="di">Otomatik eşleştirme</string>
  <string name="dj">Eşleşecek bir oda aranıyor</string>
  <string name="dk">Hazırlanın ve kendi odanızı destekleyin!</string>
  <string name="dl">Rakipler hazır.</string>
  <string name="dm">Başarıyla eşleştir</string>
  <string name="dn">Eşleştirme...</string>
  <string name="do">%1$s bir PK başlattı. \nHadi PK'ye katılalım!</string>
  <string name="dp">PK ödüllerine katılmaz</string>
  <string name="dq">Puan</string>
  <string name="dr">Maçlar</string>
  <string name="ds">Kazanma Oranı</string>
  <string name="dt">Eşleşme Başarısız</string>
  <string name="du">puan+</string>
  <string name="dv">Başlangıçtan sonra yarışma, alınan hediyenin değerine göre belirlenir.</string>
  <string name="dw">%1$s puan</string>
  <string name="dx">1 Numaralı Katkıda Bulunan</string>
  <string name="dy">Bu Maçın Skoru</string>
  <string name="dz">Paralar</string>
  <string name="e0">Puanlar</string>
  <string name="e1">Ödül</string>
  <string name="e2">Oyun Kuralları</string>
  <string name="e3">adaçayı</string>
  <string name="e4">%s</string>
  <string name="e5">%1$s saniye sonra PK'yi başlatın</string>
  <string name="e6">PK devam ediyor</string>
  <string name="e7">Beraberlik</string>
  <string name="e8">Kaybet</string>
  <string name="e9">Zafer</string>
  <string name="e_">ODA MEYDAN OKUMASI</string>
  <string name="ea">Oda için mücadele et</string>
  <string name="eb">Başka bir odayı davet et ve kendi odanı destekle</string>
  <string name="ec">Karşı tarafın PK davetini kabul etmesini bekleyin</string>
  <string name="ed">Lütfen sırada bekleyin.</string>
  <string name="ee">Bekleme süresi: %1$s s</string>
  <string name="ef">Haftalık PK</string>
  <string name="eg">Bir raund daha</string>
  <string name="eh">Haftalık Kazanç Oranı</string>
  <string name="ei">Otomatik Bağlan</string>
  <string name="ej">avatar</string>
  <string name="ek">Hata, lütfen tekrar deneyin</string>
  <string name="es">Eve geri dön</string>
  <string name="et">Balon</string>
  <string name="eu">ID Yasaklama:</string>
  <string name="ev">Yasaklama ayrıntıları:</string>
  <string name="ew">Çözme Zamanı:</string>
  <string name="ex">Kalıcı Yasaklama</string>
  <string name="ey">Yasaklama nedeni:</string>
  <string name="ez">Yasaklanma süresi:</string>
  <string name="f0">1 gün</string>
  <string name="f1">kalıcı</string>
  <string name="f2">1 ay</string>
  <string name="f3">1 hafta</string>
  <string name="f4">Yasak türü:</string>
  <string name="f5">Siyah ekran/Gösterilmedi</string>
  <string name="f6">Davet eden</string>
  <string name="f7">Diğer sebep</string>
  <string name="f8">Kişisel istismar</string>
  <string name="f9">Siyasi açıdan hassas bir konu</string>
  <string name="f_">Cinsel taciz</string>
  <string name="fa">Hesabı yasakla</string>
  <string name="fb">Bu kullanıcının hesabını yasaklamak istediğinizden emin misiniz?</string>
  <string name="fc">Yasaklanan Ev Sahibi</string>
  <string name="fd">Bu yayıncının yayın yapmayı yasaklamak istediğinizden emin misiniz?</string>
  <string name="fe">Topluluk önünde konuşmayı yasaklayın</string>
  <string name="ff">Haklarınız genel ekran konuşması için yasaklandı. Detaylar için resmi ile iletişim kurunuz.</string>
  <string name="fg">Bu kullanıcının genel ekranda yorum yapmayı yasaklamak istediğinizden emin misiniz?</string>
  <string name="fh">Herkese açık ekrandan yasaklandınız</string>
  <string name="fi">Zaman açılması:</string>
  <string name="fj">Buğday yasağı</string>
  <string name="fk">Mikrofon erişiminiz yasaktır. Ayrıntılı bilgi için resmi ile iletişime geçiniz.</string>
  <string name="fl">Kullanıcı mikrofonu kullanmaktan yasaklandı. Lütfen daha sonra tekrar deneyin.</string>
  <string name="fm">Bu kullanıcının konuşmasını yasaklamak istediğinizden emin misiniz?</string>
  <string name="fn">Mikrofonda konuşmanız yasaklandı</string>
  <string name="fo">Taciz etmek</string>
  <string name="fp">Dolandırıcılık</string>
  <string name="fq">Maaş gecikmesi</string>
  <string name="fr">Rahatsız etmek</string>
  <string name="fs">Yasadışı şarj</string>
  <string name="ft">Çoklu hesap</string>
  <string name="fv">Porno</string>
  <string name="fw">Geri ödemek</string>
  <string name="fx">Kullanıcıyı çalmak</string>
  <string name="fy">Sorun yapan</string>
  <string name="fz">%1s ve %2s çift olarak girdiler</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;PK'de alınanlar tarafından kazanıldı</string>
  <string name="g1">Mevcut baraj metni uzunluğu %1d maksimum 40 sınırını aştı</string>
  <string name="g2">Baraj @ mesajını desteklemiyor</string>
  <string name="g3">Temel bilgiler</string>
  <string name="g4">Vurmak</string>
  <string name="g5">Büyük gözler</string>
  <string name="g8">Zayıf yüz</string>
  <string name="g9">Filtre</string>
  <string name="ga">Parlatma</string>
  <string name="gh">Etiket</string>
  <string name="gk">Solma</string>
  <string name="gn">SVIP Ol</string>
  <string name="go">VIP ol</string>
  <string name="gr">hayırsever:</string>
  <string name="i4">Şarj kaydı</string>
  <string name="i5">Şarj kaydı</string>
  <string name="i6">Ödeme detayları</string>
  <string name="i7">Alışveriş merkezi ödemesi</string>
  <string name="i8">harcama: %s</string>
  <string name="i9">Hediye Harcama</string>
  <string name="i_">Oyun kaydı</string>
  <string name="ia">Gider hediye kaydı</string>
  <string name="ib">Gelir hediye kaydı</string>
  <string name="ic">Gelen Hediye</string>
  <string name="id">Davet kaydı</string>
  <string name="ie">Kayıtlı faturanız yok</string>
  <string name="if">Davet kaydı</string>
  <string name="ig">Fatura</string>
  <string name="ih">Para çekme kaydı</string>
  <string name="ii">Siparişi tamamlamak için lütfen ilgili hesaba geçin.</string>
  <string name="ij">Onaylamak</string>
  <string name="ik">Ciltli</string>
  <string name="bind_facebook_msg">Dika Facebook.com'u kullanarak giriş yapmak istiyor</string>
  <string name="il">Dika Google.com'u kullanarak giriş yapmak istiyor</string>
  <string name="im">TEL NUM bağlanması</string>
  <string name="in">Telefon bağlama işlemi başarısız oldu!</string>
  <string name="io">Telefon numaranızı bağladıktan sonra telefon numaranız ile giriş yapabilirsiniz.</string>
  <string name="ip">Lütfen önce telefon numaranızı bağlayın.</string>
  <string name="iq">Bağlayıcı sonuç</string>
  <string name="ir">Bağlayıcı başarı</string>
  <string name="is">Bu, APP'nin ve web sitelerinin bilgilerinizi paylaşmasına olanak tanıyacaktır</string>
  <string name="it">Doğum günü</string>
  <string name="iu">Doğum tarihi boş olamaz!</string>
  <string name="iv">Karşı taraf meşgul olabilir.</string>
  <string name="iw">İptal başarılı</string>
  <string name="ix">Karşı taraf iptal etti</string>
  <string name="iy">Zaman aşımı, iptal edildi</string>
  <string name="iz">Karşı tarafın ağ bağlantısı zayıf.</string>
  <string name="j0">Mevcut ağ bağlantısı zayıf, lütfen ağ değiştirin</string>
  <string name="j1">Başlatan odaya girmedi</string>
  <string name="j2">Arayan kişi odaya girmemiştir.</string>
  <string name="j3">Bu kullanıcıyı engellediniz</string>
  <string name="j4">Bu kullanıcı tarafından engellendiniz</string>
  <string name="j5">2 ücretsiz maç kazanın</string>
  <string name="j6">özgür</string>
  <string name="j8">Deneme seanslarınız veya ücretleriniz, ancak başarılı bir eşleşmenin ardından düşülecektir.</string>
  <string name="j9">Şimdi deneyimleyin</string>
  <string name="j_">Rastgele eşleştirme</string>
  <string name="ja">Özel sohbet izni</string>
  <string name="jb">Eşik yok</string>
  <string name="jc">Bu avantajdan yararlanmadan önce lütfen video doğrulamasını tamamlayın.</string>
  <string name="jd">Münhasır haklar</string>
  <string name="je">[Eşleşme] özelliğini açın ve daha fazla görüntülü arama alın!</string>
  <string name="jf">Tek tıkla rastgele romantik ilişkinize başlayın</string>
  <string name="jg">Size 2 ücretsiz maç hediye edeceğiz.</string>
  <string name="jh">Saniye başına puan kazanın</string>
  <string name="ji">Ayrıcalıklı avantajlar</string>
  <string name="jj">Rastgele eşleş</string>
  <string name="jk">Video %s</string>
  <string name="jl">Bağlantı kurulamadı</string>
  <string name="jm">Reddet</string>
  <string name="jn">Ana sayfanızı görüntülediler.</string>
  <string name="jo">Hızlı maç</string>
  <string name="jp">durmak</string>
  <string name="jq">Maç</string>
  <string name="jr">Rastgele eşleştirme 2 dakikadan fazla süredir devam ediyor. Yeniden eşleştirmek ister misiniz?</string>
  <string name="js">Eşleşme molası</string>
  <string name="jt">Rastgele eşleşme etkinleştirildi</string>
  <string name="ju">Kabul</string>
  <string name="jv">Kazan</string>
  <string name="jw">Sizi bir video aramasına davet ediyorum</string>
  <string name="jx">Yetersiz bakiye. %1$s saniye içinde bağlantı kesilecektir.</string>
  <string name="jy">1v1 görüntülü sohbete hoş geldiniz!</string>
  <string name="jz">Bağlantı başarılı. Faturalandırma başladı. Sohbetinizin keyfini çıkarın！</string>
  <string name="k0">Not: Bir dakikadan fazla süreyle görüş alanından çıkarsanız, bağlantınız otomatik olarak sonlandırılacak ve bu durum kazançlarınızı etkileyecektir.</string>
  <string name="k1">Ücretsiz deneme süreniz sona erdi; faturalandırma başladı.</string>
  <string name="k3">Kara liste</string>
  <string name="k5">Henüz kara liste belirlenmedi</string>
  <string name="k6">Kara liste kaldırılsın mı?</string>
  <string name="k7">Başarılı operasyon</string>
  <string name="k9">Başarılı!</string>
  <string name="k_">Olacak mı</string>
  <string name="kc"> Bu odadaki küçük hediyelere yönelik özel efektler engellendi</string>
  <string name="kd">Ayrıntılara bölün</string>
  <string name="ke">Henüz bir şarj puanınız yok.</string>
  <string name="kf">Paylaşım ödülüm</string>
  <string name="kh">Yarım genişlet</string>
  <string name="kk">Yayın içeriği boş olamaz！</string>
  <string name="kl">Lütfen önce bir mikrofon alın</string>
  <string name="km">Yayın aktarım aralığı 60 saniyedir, lütfen biraz bekleyin.</string>
  <string name="kn">Başarıyla gönderildi</string>
  <string name="kr">Satın almak</string>
  <string name="ks">Satın al</string>
  <string name="kt">%s (%s gün) satın almak için %s jeton harcamayı onaylıyor musunuz?</string>
  <string name="ku">Oda kilidini satın mı aldınız?</string>
  <string name="kv">Satın alma başarısı</string>
  <string name="kw">Yanıtla</string>
  <string name="kx">Video</string>
  <string name="ky">Reddet</string>
  <string name="kz">Kapat</string>
  <string name="l0">Gelen arama</string>
  <string name="l1">Devam eden arama</string>
  <string name="l2">Gelen arama süzülüyor</string>
  <string name="l3">Meşgul</string>
  <string name="l4">Çevrimdışı</string>
  <string name="l5">Çevrimiçi</string>
  <string name="l6">Kamerayı değiştir</string>
  <string name="l7">Üzgünüz, kamera başlatılamadı</string>
  <string name="l8">Konuk canlı</string>
  <string name="l9">Açılmamış Başvuru</string>
  <string name="l_">değiştirilemeyen kilitli mikrofon</string>
  <string name="la">İptal etmek</string>
  <string name="lb">İptal etmek</string>
  <string name="lc">takibi bırakma başarısız oldu</string>
  <string name="ld">Takibi bırak</string>
  <string name="le">Takibi bırakmak artık bir arkadaş ilişkisi olmayacak，Takibi bırakmayı onayla？</string>
  <string name="lf">Yedek Listeyi İptal Et</string>
  <string name="lg">Kara Listeyi İptal Et</string>
  <string name="lh">Kaydı iptal etmek istediğinizden emin misiniz
```

## res/values-v25/themes.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Themes extracted from resources.arsc (values-v25: 2 entries) -->
<resources>
  <style name="ip" parent="android:Theme.Material.Light.NoActionBar">
  </style>
  <style name="iq" parent="android:Theme.Material.Light.NoActionBar">
  </style>
</resources>

```

## res/values-v25/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-v25: 2 entries) -->
<resources>
  <style name="ie" parent="ip">
  </style>
  <style name="if" parent="iq">
  </style>
</resources>

```

## res/values-v26/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-v26: 8 entries) -->
<resources>
  <style name="bf" parent="e3">
  </style>
  <style name="bm" parent="e4">
  </style>
  <style name="e3" parent="dx">
    <item name="hk">?android:attr/colorError</item>
  </style>
  <style name="e4" parent="dy">
    <item name="hk">?android:attr/colorError</item>
  </style>
  <style name="e5" parent="ee">
    <item name="android:touchscreenBlocksFocus">true</item>
    <item name="android:keyboardNavigationCluster">true</item>
  </style>
  <style name="fy" parent="e5">
  </style>
  <style name="kv" parent="i4">
    <item name="android:windowBackground">@drawable/eg</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowFullscreen">true</item>
    <item name="android:windowTranslucentStatus">false</item>
    <item name="android:elevation">false</item>
    <item name="af6">true</item>
  </style>
  <style name="we" parent="android:Widget">
    <item name="android:background">?attr/i1</item>
    <item name="android:stateListAnimator">@animator/b</item>
    <item name="android:touchscreenBlocksFocus">true</item>
    <item name="android:keyboardNavigationCluster">true</item>
  </style>
</resources>

```

## res/values-v28/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-v28: 20 entries) -->
<resources>
  <style name="bf" parent="e6">
  </style>
  <style name="bm" parent="e7">
  </style>
  <style name="dj" parent="rr">
    <item name="android:backgroundDimAmount">0.32</item>
    <item name="android:checkedTextViewStyle">@style/a1a</item>
    <item name="android:dialogCornerRadius">@null</item>
    <item name="af">@style/ho</item>
    <item name="dr">@style/a13</item>
    <item name="ds">@style/a13</item>
    <item name="dt">@style/a14</item>
    <item name="du">@style/a13</item>
    <item name="z0">@style/hp</item>
    <item name="z1">@integer/ao</item>
  </style>
  <style name="e6" parent="e3">
    <item name="ko">?android:attr/dialogCornerRadius</item>
  </style>
  <style name="e7" parent="e4">
    <item name="ko">?android:attr/dialogCornerRadius</item>
  </style>
  <style name="n6" parent="lc">
    <item name="android:textSize">16sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9h</item>
    <item name="android:letterSpacing">0.0313</item>
    <item name="android:lineHeight">24sp</item>
    <item name="ok">@string/a9h</item>
    <item name="xk">24sp</item>
  </style>
  <style name="n7" parent="lb">
    <item name="android:textSize">14sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9h</item>
    <item name="android:letterSpacing">0.0179</item>
    <item name="android:lineHeight">20sp</item>
    <item name="ok">@string/a9h</item>
    <item name="xk">20sp</item>
  </style>
  <style name="n8" parent="le">
    <item name="android:textSize">12sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9h</item>
    <item name="android:letterSpacing">0.0333</item>
    <item name="android:lineHeight">16sp</item>
    <item name="ok">@string/a9h</item>
    <item name="xk">16sp</item>
  </style>
  <style name="n9" parent="lh">
    <item name="android:textSize">57sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">-0.0044</item>
    <item name="android:lineHeight">64sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">64sp</item>
  </style>
  <style name="n_" parent="lg">
    <item name="android:textSize">45sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">52sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">52sp</item>
  </style>
  <style name="na" parent="lf">
    <item name="android:textSize">36sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">44sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">44sp</item>
  </style>
  <style name="nb" parent="lf">
    <item name="android:textSize">32sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">40sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">40sp</item>
  </style>
  <style name="nc" parent="lj">
    <item name="android:textSize">28sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">36sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">36sp</item>
  </style>
  <style name="nd" parent="m0">
    <item name="android:textSize">24sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">32sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">32sp</item>
  </style>
  <style name="ne" parent="lb">
    <item name="android:textSize">14sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9g</item>
    <item name="android:letterSpacing">0.0071</item>
    <item name="android:lineHeight">20sp</item>
    <item name="ok">@string/a9g</item>
    <item name="xk">20sp</item>
  </style>
  <style name="nf" parent="le">
    <item name="android:textSize">12sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9g</item>
    <item name="android:letterSpacing">0.0417</item>
    <item name="android:lineHeight">16sp</item>
    <item name="ok">@string/a9g</item>
    <item name="xk">16sp</item>
  </style>
  <style name="ng" parent="le">
    <item name="android:textSize">11sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9g</item>
    <item name="android:letterSpacing">0.0455</item>
    <item name="android:lineHeight">16sp</item>
    <item name="ok">@string/a9g</item>
    <item name="xk">16sp</item>
  </style>
  <style name="nh" parent="m0">
    <item name="android:textSize">22sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9f</item>
    <item name="android:letterSpacing">0</item>
    <item name="android:lineHeight">28sp</item>
    <item name="ok">@string/a9f</item>
    <item name="xk">28sp</item>
  </style>
  <style name="ni" parent="ly">
    <item name="android:textSize">16sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9g</item>
    <item name="android:letterSpacing">0.0094</item>
    <item name="android:lineHeight">24sp</item>
    <item name="ok">@string/a9g</item>
    <item name="xk">24sp</item>
  </style>
  <style name="nj" parent="ly">
    <item name="android:textSize">14sp</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textAllCaps">false</item>
    <item name="android:fontFamily">@string/a9g</item>
    <item name="android:letterSpacing">0.0071</item>
    <item name="android:lineHeight">20sp</item>
    <item name="ok">@string/a9g</item>
    <item name="xk">20sp</item>
  </style>
</resources>

```

## res/values-v31/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-v31: 1 entries) -->
<resources>
  <style name="kv" parent="i4">
    <item name="android:windowBackground">@drawable/eg</item>
    <item name="android:statusBarColor">@color/a4m</item>
    <item name="android:windowSplashScreenBackground">@drawable/eg</item>
    <item name="android:windowSplashScreenAnimatedIcon">@mipmap/l7</item>
    <item name="android:windowSplashScreenAnimationDuration">20</item>
    <item name="android:windowSplashScreenBrandingImage">@null</item>
  </style>
</resources>

```

## res/values-vi/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-vi: 168 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="b">Chỉ đường về nhà</string>
  <string name="c">Di chuyển lên</string>
  <string name="d">Tùy chọn khác</string>
  <string name="e">Xong</string>
  <string name="f">Xem tất cả</string>
  <string name="g">Chọn một ứng dụng</string>
  <string name="h">TẮT</string>
  <string name="i">BẬT</string>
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
  <string name="t">Tìm kiếm…</string>
  <string name="u">Xóa truy vấn</string>
  <string name="v">Truy vấn tìm kiếm</string>
  <string name="w">Tìm kiếm</string>
  <string name="x">Gửi truy vấn</string>
  <string name="y">Tìm kiếm bằng giọng nói</string>
  <string name="z">Chia sẻ với</string>
  <string name="a0">Chia sẻ với %s</string>
  <string name="a1">Thu gọn</string>
  <string name="bq">Mật khẩu</string>
  <string name="br">Khoá truy cập</string>
  <string name="kh">Mở rộng một nửa</string>
  <string name="kw">Trả lời</string>
  <string name="kx">Video</string>
  <string name="ky">Từ chối</string>
  <string name="kz">Kết thúc</string>
  <string name="l0">Cuộc gọi đến</string>
  <string name="l1">Cuộc gọi đang thực hiện</string>
  <string name="l2">Đang sàng lọc cuộc gọi đến</string>
  <string name="lx">Đã nhập %1$d trong số %2$d ký tự</string>
  <string name="ly">Đã vượt quá giới hạn ký tự %1$d/%2$d</string>
  <string name="na">Xóa văn bản</string>
  <string name="nz">Bật</string>
  <string name="o0">%1$s sẽ không hoạt động nếu bạn không bật dịch vụ của Google Play.</string>
  <string name="o1">Bật dịch vụ của Google Play</string>
  <string name="o2">Cài đặt</string>
  <string name="o3">%1$s sẽ không chạy nếu không có dịch vụ của Google Play. Thiết bị của bạn bị thiếu dịch vụ này.</string>
  <string name="o4">Cài đặt dịch vụ của Google Play</string>
  <string name="o5">Phạm vi cung cấp Dịch vụ Google Play</string>
  <string name="o6">Lỗi dịch vụ của Google Play</string>
  <string name="o7">%1$s đang gặp sự cố với Dịch vụ Google Play. Hãy thử lại.</string>
  <string name="o8">%1$s sẽ không chạy nếu không có Dịch vụ Google Play. Thiết bị của bạn không hỗ trợ các dịch vụ này.</string>
  <string name="o9">Cập nhật</string>
  <string name="o_">%1$s sẽ không chạy trừ khi bạn cập nhật Dịch vụ Google Play.</string>
  <string name="oa">Cập nhật dịch vụ của Google Play</string>
  <string name="ob">%1$s sẽ không chạy nếu không có dịch vụ của Google Play. Dịch vụ này hiện đang cập nhật.</string>
  <string name="oc">Cần phiên bản mới của dịch vụ Google Play. Dịch vụ sẽ sớm tự động cập nhật.</string>
  <string name="od">Mở trên điện thoại</string>
  <string name="oj">Đăng nhập</string>
  <string name="ok">Đăng nhập bằng Google</string>
  <string name="pp">Đã sao chép đường liên kết vào bảng nhớ tạm</string>
  <string name="tp">Lỗi</string>
  <string name="u9">Hiển thị menu thả xuống</string>
  <string name="uh">Sao chép đường liên kết</string>
  <string name="ui">Mở trong trình duyệt</string>
  <string name="uj">Chia sẻ liên kết</string>
  <string name="a26">Biểu tượng hộp thoại</string>
  <string name="a5a">Thẻ</string>
  <string name="a_r">Chọn SA hoặc CH</string>
  <string name="a_s">Chọn giờ</string>
  <string name="a_t">%1$s giờ</string>
  <string name="a_u">Chọn phút</string>
  <string name="a_v">%1$s phút</string>
  <string name="aa3">SA</string>
  <string name="aa4">Chuyển sang chế độ đồng hồ để nhập thời gian.</string>
  <string name="aa5">Giờ</string>
  <string name="aa6">Phút</string>
  <string name="aa7">CH</string>
  <string name="aa8">Chọn thời gian</string>
  <string name="aa9">Chuyển sang chế độ nhập văn bản để nhập thời gian.</string>
  <string name="adi">Thông báo mới</string>
  <string name="adj">Xóa %1$s</string>
  <string name="adk">Hơn %1$d thông báo mới</string>
  <string name="adm">Chuyển sang tháng tiếp theo</string>
  <string name="adn">Chuyển về tháng trước</string>
  <string name="ado">Lựa chọn hiện tại: %1$s</string>
  <string name="adr">%1$s</string>
  <string name="ads">Chọn ngày</string>
  <string name="adt">Ngày đã chọn</string>
  <string name="adu">Cột ngày: %1$s</string>
  <string name="adv">Định dạng không hợp lệ.</string>
  <string name="adw">Ví dụ: %1$s</string>
  <string name="adx">Sử dụng: %1$s</string>
  <string name="ady">Phạm vi không hợp lệ.</string>
  <string name="adz">Chuyển tới năm %1$s</string>
  <string name="ae0">Nằm ngoài phạm vi: %1$s</string>
  <string name="ae1">Ngày bắt đầu – %1$s</string>
  <string name="ae2">%1$s – Ngày kết thúc</string>
  <string name="ae3">%1$s – %2$s</string>
  <string name="ae4">Chọn dải ô</string>
  <string name="ae5">Ngày bắt đầu – Ngày kết thúc</string>
  <string name="ae6">Lưu</string>
  <string name="ae7">Ngày</string>
  <string name="ae8">Ngày kết thúc</string>
  <string name="ae9">Ngày bắt đầu</string>
  <string name="ae_">d</string>
  <string name="aea">m</string>
  <string name="aeb">y</string>
  <string name="aec">Chuyển sang chế độ nhập lịch</string>
  <string name="aed">Nhấn để chuyển sang chế độ chọn một ngày</string>
  <string name="aee">Chuyển sang chế độ nhập văn bản</string>
  <string name="aef">Nhấn để chuyển sang chế độ chọn một năm</string>
  <string name="al_">Hiện mật khẩu</string>
  <string name="apc">Tất cả âm thanh</string>
  <string name="ape">Bạn có thể ghi lại âm thanh bằng cách ghi hệ thống</string>
  <string name="apg">Nhận được sự cho phép của hệ thống camera</string>
  <string name="aph">Camera cuộn</string>
  <string name="api">%1$s (%2$d)</string>
  <string name="apj">Hủy bỏ</string>
  <string name="apn">Đã hoàn thành</string>
  <string name="apo">Được rồi</string>
  <string name="app">Tháng này</string>
  <string name="apq">Tuần này</string>
  <string name="apt">Ảnh gốc</string>
  <string name="apw">Soạnthảo</string>
  <string name="apx">Bạn có thể sử dụng máy ảnh để chụp ảnh hoặc quay video</string>
  <string name="aq1">gif</string>
  <string name="aq3">Đọc thẻ nhớ bị từ chối</string>
  <string name="aq4">Được rồi</string>
  <string name="aq5">Hình dài</string>
  <string name="aq6">Bạn có thể chọn tối đa%1$sâm thanh</string>
  <string name="aq7">Bạn có thể chọn tối đa%1$shình ảnh</string>
  <string name="aq8">Bạn có thể chọn tối đa%1$s video</string>
  <string name="aq9">Không thể chọn âm thanh tối thiểu dưới %1$s</string>
  <string name="aq_">Lựa chọn tối thiểu của hình ảnh không được ít hơn%1$s</string>
  <string name="aqa">Lựa chọn video tối thiểu phải có ít nhất%1$s</string>
  <string name="aqc">Ảnh gốc (%1$s)</string>
  <string name="aqe">Chụp ảnh</string>
  <string name="aqh">Vui lòng chọn</string>
  <string name="aqi">Xem trước</string>
  <string name="aqj">%1$d/%2$d</string>
  <string name="aqk">Xem trước(%1$d)</string>
  <string name="aql">Gợi ý</string>
  <string name="aqm">Cần lấy tập tin âm thanh？</string>
  <string name="aqn">Có lưu ảnh vào điện thoại không？</string>
  <string name="aqo">Lưu video vào tập ảnh？</string>
  <string name="aqq">Quay video</string>
  <string name="aqr">Không thể chọn hình ảnh hoặc video cùng một lúc</string>
  <string name="aqs">Lỗi tải tập tin âm thanh</string>
  <string name="aqt">Lỗi tiết kiệm image</string>
  <string name="aqu">Hình ảnh được lưu vào</string>
  <string name="aqv">Lỗi tiết kiệm video</string>
  <string name="aqx">Chọn tiếng lớn hơn %1$d giây</string>
  <string name="aqy">Chọn tiếng dưới %1$d giây</string>
  <string name="aqz">Tập tin đã chọn lớn hơn %1$s</string>
  <string name="ar0">Tập tin đã chọn ít hơn %1$s</string>
  <string name="ar1">Kiểu chọn không được sắp xếp</string>
  <string name="ar2">Chọn đoạn video lớn hơn %1$d giây</string>
  <string name="ar3">Chọn đoạn phim ít hơn %1$d giây</string>
  <string name="ar7">Bắn</string>
  <string name="ar8">Ghi âm</string>
  <string name="ar9">Dùng máy ảnh</string>
  <string name="ar_">Dùng chức năng ghi âm</string>
  <string name="ard">webp</string>
  <string name="b5f">Tìm kiếm</string>
  <string name="b84">999+</string>
  <string name="bci">Editar foto</string>
  <string name="bcj">Original</string>
  <string name="bck">Recortar</string>
  <string name="bcm">Kiểu cắt chưa sắp xếp</string>
</resources>

```

## res/values-vi-rVN/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-vi-rVN: 2583 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">Chúc mừng bạn đã trở thành streamer thám hiểm\n</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika chat bằng âm thanh，vui tai cực</string>
  <string name="a4">Dika</string>
  <string name="a5">Phiên bản %s</string>
  <string name="a6">trở lên</string>
  <string name="a7">Đã cấm thành công</string>
  <string name="a8">Truy cập trang chủ</string>
  <string name="a9">Số TK chứa từ 12 ký tự trở lên</string>
  <string name="aa">Nick:</string>
  <string name="ab">TK</string>
  <string name="ac">Tiền thưởng tích lũy</string>
  <string name="ad">Trung tâm sự kiện</string>
  <string name="ae">Quy tắc hoạt động</string>
  <string name="af">Thành công, anh ấy/chị ấy không thể gửi tin nhắn cho bạn</string>
  <string name="ag">Thêm vào</string>
  <string name="ah">Theo dõi</string>
  <string name="ai">Đậu+%d</string>
  <string name="aj">Bạn đã bị quản trị viên đưa vào danh sách chặn</string>
  <string name="ak">Thêm vào danh sách chặn thành công</string>
  <string name="al">Tham gia</string>
  <string name="am">Có trả %s đồng vàng để trở thành thành viên của phòng hay không</string>
  <string name="an">Thêm vào danh sách chặn</string>
  <string name="ao">Thêm vào danh sách chặn? Anh ấy sẽ không thể vào được phòng này</string>
  <string name="ap">Bạn có chắc chắn thêm %s vào danh sách chặn không?</string>
  <string name="aq">Thêm vào danh sách chặn cá nhân</string>
  <string name="ar">Thêm vào danh sách chặn không? Không thể gửi tin nhắn cho bạn sau khi thêm</string>
  <string name="as">Thêm vào danh sách chặn của phòng không? Không thể vào phòng sau khi thêm</string>
  <string name="at">Thêm vào danh sách chặn của phòng</string>
  <string name="au">Thêm vào danh sách chặn thành công, anh ấy/chị ấy sẽ không thể vào phòng nữa</string>
  <string name="av">Thêm %d đồng vào</string>
  <string name="ax">Bạn không có phòng để quản lý</string>
  <string name="ay">Nhóm cao cấp</string>
  <string name="az">Sau %d giây mới có thể nhận</string>
  <string name="b0">Dữ liệu agency</string>
  <string name="b1">Agent</string>
  <string name="b2">Thiết bị bị ngắt kết nối, vui lòng thử lại</string>
  <string name="b3">Đồng ý</string>
  <string name="b4">&amp;</string>
  <string name="b5">Bằng cách đăng ký, bạn đồng ý với</string>
  <string name="b6">Tôi </string>
  <string name="b7">Album</string>
  <string name="b8">Thằng này lười biếng và chưa tải ảnh lên!</string>
  <string name="b9">Tất cả</string>
  <string name="b_">Tất cả bạn bè</string>
  <string name="ba">Tất cả trong phòng</string>
  <string name="bb">Tất cả micrô</string>
  <string name="bc">Tất cả</string>
  <string name="bd">Tất cả user trong phòng</string>
  <string name="be">Tất cả</string>
  <string name="bf">You have started broadcasting this type of live room.</string>
  <string name="bg">You currently have a audio room is broadcasting. Are you sure you want to close the audio room and start the video room?</string>
  <string name="bh">user này đã bật xác thực kết bạn và chỉ bạn bè mới có thể gửi tin nhắn.</string>
  <string name="bi">Đã nhận</string>
  <string name="bj">Đã nhận</string>
  <string name="bk">Buổi sáng</string>
  <string name="bl">Streamer bạn thích chưa livestream,  n trước tiên hãy đi gặp streamer khác</string>
  <string name="bm">lương neo</string>
  <string name="bn">Host does not accept guest living Streamer không nhận yêu cầu</string>
  <string name="bo">Streamer sẽ quay lại sớm</string>
  <string name="bp">và tặng cho</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">Xin lỗi, chương trình bị lỗi và sẽ đóng lại.</string>
  <string name="bv">Dika</string>
  <string name="bw">Đi tới cập nhật</string>
  <string name="bx">Kiểm tra và phát hiện phiên bản mới nhất, Có cập nhật không</string>
  <string name="by">Đăng ký có nghĩa là bạn đã đọc và đồng ý với Thỏa thuận user Dika</string>
  <string name="c0">đang xin kết nối</string>
  <string name="c1">%s đang xin kết nối</string>
  <string name="c2">Đã đồng ý</string>
  <string name="c3">Vui lòng cung cấp các quyền hạn cần thiết để ứng dụng hoạt động bình thường.</string>
  <string name="c4">Vui lòng cấp quyền hạn cho ứng dụng album để nó có thể được sử dụng bình thường</string>
  <string name="c5">Khu vực trò chuyện bị đóng và tính năng này không thể sử dụng</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">Theo dõi</string>
  <string name="c8">Theo dõi thất bại</string>
  <string name="c9">Theo dõi thành công</string>
  <string name="c_">Đã theo dõi bạn</string>
  <string name="ca">Bắt đầu một cuộc đấu giá</string>
  <string name="cb">Giá của bạn không được thấp hơn giá khởi điểm tối thiểu</string>
  <string name="cc">Giá thầu cao nhất hiện tại</string>
  <string name="cd">Bạn đã đặt giá thầu</string>
  <string name="ce">Bạn cũng cần đặt giá thầu</string>
  <string name="cf">Không có mô tả đấu giá</string>
  <string name="cg">Để vượt quá giá đấu thầu tối đa</string>
  <string name="ch">Giá của bạn không được thấp hơn giá tối đa hiện tại</string>
  <string name="ci">Cài đặt vòng đấu giá này</string>
  <string name="cj">Bắt đầu đấu giá</string>
  <string name="ck">Giá khởi điểm:</string>
  <string name="cl">Giá khởi điểm hiện tại</string>
  <string name="cm">Xin lên mic</string>
  <string name="cn">Hiện tại, người dẫn chương trình không chấp nhận đơn xin được sử dụng micrô</string>
  <string name="co">Tham gia thảo luận và nói chuyện thoải mái với mọi người</string>
  <string name="cp">Yêu cầu mic đã tắt.</string>
  <string name="cq">Chưa có yêu cầu lên mic.</string>
  <string name="cr">Danh sách đơn đăng ký</string>
  <string name="cs">Sau khi đơn xin được sử dụng micrô được mở, khán giả có thể nộp đơn xin được sử dụng micrô và người dẫn chương trình/quản lý phòng sẽ mời người dùng giao tiếp qua micrô sau khi đơn xin được chấp thuận.</string>
  <string name="ct">Nộp đơn xin được sử dụng micrô</string>
  <string name="cu">Đang xử lý đơn xin</string>
  <string name="cv">Offline</string>
  <string name="cw">Không kết nối được, không có khe cắm khả dụng</string>
  <string name="cx">Do you want to exit the current room and enter the live page?</string>
  <string name="cy">Bạn đến muộn. Chúng tôi đang ghép đôi bạn với một ứng viên mới.</string>
  <string name="cz">đã khởi tạo thử thách.</string>
  <string name="d0">Đang xếp hàng, vui lòng đợi.</string>
  <string name="d1">Trở về vị trí mặc định của mic</string>
  <string name="d2">Không tìm được đối thủ, vui lòng thử lại sau</string>
  <string name="d3">PK</string>
  <string name="d4">Bấm để hủy trận đấu</string>
  <string name="d5">bên ngoài</string>
  <string name="d6">Mời bạn tham gia một trận đấu PK!</string>
  <string name="d7">đạo sư</string>
  <string name="d8">Xếp hạng phòng</string>
  <string name="d9">Hiện không có bạn bè nào để mời</string>
  <string name="d_">Phòng của bạn bè có thể mời: %d</string>
  <string name="da">Chỉ hiển thị các phòng của bạn bè hiện có thể tham gia PK</string>
  <string name="db">Trong pk, không nên rời đi</string>
  <string name="dc">Đồng ý</string>
  <string name="dd">Lời mời đã kết thúc</string>
  <string name="de">mời bạn bè</string>
  <string name="df">Người nhận vẫn chưa chấp nhận</string>
  <string name="dg">Từ chối</string>
  <string name="dh">Lời mời đã hết hạn</string>
  <string name="di">Tự động khớp</string>
  <string name="dj">Đang tìm kiếm phòng phù hợp</string>
  <string name="dk">Hãy chuẩn bị tinh thần và cổ vũ cho phòng của bạn!</string>
  <string name="dl">Các đối thủ đã sẵn sàng.</string>
  <string name="dm">Trận đấu thành công</string>
  <string name="dn">Kết hợp...</string>
  <string name="do">%1$s đã bắt đầu một trận PK. \nHãy cùng tham gia PK nào!</string>
  <string name="dp">Không tham gia phần thưởng PK</string>
  <string name="dq">Điểm</string>
  <string name="dr">Trận</string>
  <string name="ds">Tỷ lệ thắng</string>
  <string name="dt">Không khớp</string>
  <string name="du">điểm+</string>
  <string name="dv">Sau khi bắt đầu, cuộc thi dựa trên giá trị quà tặng nhận được</string>
  <string name="dw">%1$s điểm</string>
  <string name="dx">Người đóng góp Top1</string>
  <string name="dy">Tỷ số trận này</string>
  <string name="dz">Đồng tiền</string>
  <string name="e0">Điểm</string>
  <string name="e1">Thưởng</string>
  <string name="e2">Quy tắc trò chơi</string>
  <string name="e3">Hiền nhân</string>
  <string name="e4">%s</string>
  <string name="e5">Bắt đầu PK sau %1$s giây</string>
  <string name="e6">Đang tiến hành PK</string>
  <string name="e7">Vẽ tranh</string>
  <string name="e8">Thua</string>
  <string name="e9">Chiến thắng</string>
  <string name="e_">THỬ THÁCH GIỮA CÁC PHÒNG</string>
  <string name="ea">Tranh đấu giữa các phòng</string>
  <string name="eb">Mời phòng khác tham gia và cổ vũ cho phòng của bạn</string>
  <string name="ec">Chờ đối phương chấp nhận lời mời PK</string>
  <string name="ed">Vui lòng xếp hàng chờ.</string>
  <string name="ee">Thời gian chờ: %1$s s</string>
  <string name="ef">PK Tuần</string>
  <string name="eg">Hơn một vòng</string>
  <string name="eh">Tỷ Lệ Thắng Tuần</string>
  <string name="ei">Tự động kết nối</string>
  <string name="ej">hình đại diện</string>
  <string name="ek">Lỗi. Vui lòng thử lại</string>
  <string name="es">Trở về trang chủ</string>
  <string name="et">Quả bóng bay</string>
  <string name="eu">Cấm ID:</string>
  <string name="ev">Chi tiết cấm:</string>
  <string name="ew">Thời Gian Mở Khóa:</string>
  <string name="ex">Cấm Vĩnh Viễn</string>
  <string name="ey">lý do:</string>
  <string name="ez">Thời gian cấm:</string>
  <string name="f0">1 ngày</string>
  <string name="f1">Mãi mãi</string>
  <string name="f2">1 mặt trăng</string>
  <string name="f3">1 tuần</string>
  <string name="f4">Loại cấm:</string>
  <string name="f5">Treo mặt</string>
  <string name="f6">săn trộm</string>
  <string name="f7">Khác</string>
  <string name="f8">Tấn công cá nhân</string>
  <string name="f9">nhạy cảm về mặt chính trị</string>
  <string name="f_">quây rôi tinh dục</string>
  <string name="fa">Cấm tài khoản</string>
  <string name="fb">Bạn có chắc chắn muốn cấm tài khoản người dùng này không?</string>
  <string name="fc">Cấm Trình chỉ dẫn</string>
  <string name="fd">Bạn có chắc chắn muốn cấm người phát trực tiếp này không?</string>
  <string name="fe">Cấm nói trước công chúng</string>
  <string name="ff">Quyền phát biểu trên màn hình công cộng của bạn đã bị cấm. Vui lòng liên hệ với chính thức để biết thêm chi tiết.</string>
  <string name="fg">Bạn có chắc chắn muốn cấm người dùng này phát biểu trên màn hình công cộng không?</string>
  <string name="fh">Bạn đã bị cấm khỏi màn hình công cộng</string>
  <string name="fi">Thời gian mở khóa:</string>
  <string name="fj">Cấm lúa mì</string>
  <string name="fk">Truy cập của bạn đến micro đã bị cấm. Vui lòng liên hệ với chính thức để biết thêm chi tiết.</string>
  <string name="fl">Người dùng bạn mời đã bị cấm sử dụng micro. Vui lòng thử lại sau.</string>
  <string name="fm">Bạn có chắc chắn muốn cấm người dùng này nói chuyện không?</string>
  <string name="fn">Bạn đã bị cấm phát biểu trên micro</string>
  <string name="fo">Sự sỉ nhục</string>
  <string name="fp">Lừa đảo</string>
  <string name="fq">Thiếu tiền lương</string>
  <string name="fr">Quấy rối và đe dọa</string>
  <string name="fs">Nạp tiền bất hợp pháp</string>
  <string name="ft">Đăng ký neo với nhiều tài khoản</string>
  <string name="fv">nội dung khiêu dâm</string>
  <string name="fw">Đền bù</string>
  <string name="fx">Săn trộm từ các sản phẩm cạnh tranh</string>
  <string name="fy">Rắc rối</string>
  <string name="fz">%1s and %2s have entered as a pair</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="g1">Độ dài văn bản Barrage hiện tại %1d đã vượt quá giới hạn 40 tối đa</string>
  <string name="g2">Barrage không hỗ trợ tin nhắn @</string>
  <string name="g3">Thông tin cơ bản</string>
  <string name="g4">Đánh</string>
  <string name="g5">Phóng to</string>
  <string name="g8">Nâng cơ mặt</string>
  <string name="g9">Bộ lọc</string>
  <string name="ga">Làm mịn</string>
  <string name="gh">Nhãn dán</string>
  <string name="gk">Làm trắng</string>
  <string name="gn">Trở thành SVIP</string>
  <string name="go">Become VIP</string>
  <string name="gr">Người tặng:</string>
  <string name="i4">Lịch sử nạp tiền</string>
  <string name="i5">Lịch sử nạp tiền</string>
  <string name="i6">Chi tiết thanh toán</string>
  <string name="i7">Chi cửa hàng</string>
  <string name="i8">Chi tiêu: %s</string>
  <string name="i9">Quà tặng tặng ra</string>
  <string name="i_">Game record</string>
  <string name="ia">Lịch sử quà tặng được tặng</string>
  <string name="ib">Lịch sử quà tặng nhận được</string>
  <string name="ic">Quà tặng nhận được</string>
  <string name="id">Lịch sử lời mời</string>
  <string name="ie">Bạn không có hóa đơn nào được ghi lại</string>
  <string name="if">Lịch sử mời vào phòng</string>
  <string name="ig">Hóa đơn</string>
  <string name="ih">Lịch sử rút tiền</string>
  <string name="ii">Vui lòng chuyển sang tài khoản tương ứng để hoàn tất đơn hàng.</string>
  <string name="ij">Hoàn thành liên kết</string>
  <string name="ik">Đã liên kết</string>
  <string name="bind_facebook_msg">DIKA muốn đăng nhập bằng Facebook.com</string>
  <string name="il">DIKA muốn đăng nhập bằng Google.com</string>
  <string name="im">liên kết SĐT</string>
  <string name="in">Điện thoại liên kết thất bại!</string>
  <string name="io">Sau khi liên kết SĐT, bạn có thể đăng nhập bằng SĐT của mình.</string>
  <string name="ip">Vui lòng liên kết SĐT của bạn trước.</string>
  <string name="iq">Kết quả liên kết</string>
  <string name="ir">liên kết thành công</string>
  <string name="is">Điều này sẽ cho phép app và các trang web chia sẻ thông tin của bạn</string>
  <string name="it">Sinh nhật</string>
  <string name="iu">Ngày sinh không được để trống</string>
  <string name="iv">Bên kia có thể đang bận</string>
  <string name="iw">Hủy thành công</string>
  <string name="ix">Bên kia đã hủy</string>
  <string name="iy">Hết thời gian chờ, đã hủy</string>
  <string name="iz">Mạng của bên kia yếu</string>
  <string name="j0">Kết nối mạng kém, vui lòng chuyển mạng</string>
  <string name="j1">Người khởi tạo chưa vào phòng</string>
  <string name="j2">Người nhận chưa vào phòng.</string>
  <string name="j3">Bạn đã chặn người dùng này</string>
  <string name="j4">Bạn đã bị người dùng này chặn</string>
  <string name="j5">Nhận 2 trận đấu miễn phí</string>
  <string name="j6">miễn phí</string>
  <string name="j8">Các buổi tập thử hoặc phí của bạn sẽ chỉ được khấu trừ sau khi tìm được người phù hợp.</string>
  <string name="j9">Trải nghiệm ngay bây giờ!</string>
  <string name="j_">Ghép ngẫu nhiên</string>
  <string name="ja">Nhắn riêng</string>
  <string name="jb">Vô hạn</string>
  <string name="jc">Vui lòng hoàn tất xác minh video trước khi xem quyền lợi này.</string>
  <string name="jd">Quyền độc quyền</string>
  <string name="je">Hãy bật tính năng Ghép đôi để nhận thêm cuộc gọi video!</string>
  <string name="jf">Bắt đầu cuộc phiêu lưu tình yêu bất ngờ của bạn chỉ với một cú nhấp chuột.</string>
  <string name="jg">Chúng tôi sẽ tặng bạn 2 trận đấu miễn phí.</string>
  <string name="jh">Kiếm điểm mỗi giây</string>
  <string name="ji">Quyền lợi độc quyền</string>
  <string name="jj">Ghép ngẫu nhiên</string>
  <string name="jk">Video %s</string>
  <string name="jl">Không kết nối</string>
  <string name="jm">Từ chối</string>
  <string name="jn">Họ đã xem trang chủ của bạn~</string>
  <string name="jo">Kết hợp nhanh</string>
  <string name="jp">dừng lại</string>
  <string name="jq">Phối hợp</string>
  <string name="jr">Quá trình ghép trận ngẫu nhiên đã diễn ra hơn 2 phút. Bạn có muốn ghép trận lại không?</string>
  <string name="js">Thời gian chờ khớp</string>
  <string name="jt">Đã bật ghép đôi ngẫu nhiên</string>
  <string name="ju">Chấp nhận</string>
  <string name="jv">Kiếm được</string>
  <string name="jw">Mời bạn gọi điện thoại video</string>
  <string name="jx">Số dư không đủ, %1$ss Sau đó sẽ treo</string>
  <string name="jy">Chào mừng bạn đến Trò chuyện video 1v1</string>
  <string name="jz">Đã kết nối thành công, bắt đầu tính phí, nói chuyện vui vẻ!</string>
  <string name="k0">Lưu ý: cắt ra hình ảnh hơn một phút sẽ tự động treo, ảnh hưởng đến lợi nhuận</string>
  <string name="k1">Thời gian dùng thử miễn phí của bạn đã kết thúc; quá trình tính phí đã bắt đầu.</string>
  <string name="k3">Danh sách đen</string>
  <string name="k5">Hiện không có danh sách chặn nào được thiết lập</string>
  <string name="k6">Xóa danh sách chặn?</string>
  <string name="k7">Hoạt động thành công</string>
  <string name="k9">Thành công!</string>
  <string name="k_">Nó sẽ</string>
  <string name="kc"> Special effects for small gifts in this room have been blocked</string>
  <string name="kd">Chi tiết tiền thưởng</string>
  <string name="ke">Bạn chưa có tiền thưởng nạp tiền</string>
  <string name="kf">Tiền thưởng của tôi</string>
  <string name="kk">Nội dung livestream không được để trống!</string>
  <string name="kl">Trước tiên hãy cầm micrô lên</string>
  <string name="km">Khoảng thời gian truyền livestream là 60 giây, vui lòng đợi trong giây lát.</string>
  <string name="kn">Đã gửi thành công</string>
  <string name="kr">Mua</string>
  <string name="ks">Mua</string>
  <string name="kt">Xác nhận chi %s xu mua %s(%s ngày )?</string>
  <string name="ku">Mua cái khóa phòng?</string>
  <string name="kv">Mua hàng thành công</string>
  <string name="l3">Bận rộn</string>
  <string name="l4">Ngoại tuyến</string>
  <string name="l5">Trực tuyến</string>
  <string name="l6">Chuyển máy ảnh</string>
  <string name="l7">Xin lỗi, không thể khởi chạy máy ảnh</string>
  <string name="l8">Khách live</string>
  <string name="l9">Ứng dụng cho liên kết micrô chưa được bật</string>
  <string name="l_">Không thể chuyển đổi vị trí micrô bị khóa!</string>
  <string name="la">Huỷ bỏ</string>
  <string name="lb">hủy xin</string>
  <string name="lc">Bỏ theo dõi thất bại</string>
  <string name="ld">Bỏ theo dõi thành công</string>
  <string name="le">Bỏ theo dõi sẽ không còn là quan hệ bạn bè, Xác nhận bỏ theo dõi?</string>
  <string name="lf">xóa khỏi danh sách chặn</string>
  <string name="lg">Xóa khỏi danh sách chặn</string>
  <string name="lh">Bạn có chắc chắn muốn hủy đăng ký không?</string>
  <string name="li">Xóa quản trị viên thành công</string>
  <string name="lj">Hủy live khách</string>
  <string name="lk">Xóa quản trị viên</string>
  <string name="ll">Hiện tại không thể ghi âm trong phòng, bạn có muốn đóng cửa phòng không?</string>
  <string name="lm">Kích thước tệp video là: %1$dKB,</string>
  <string name="ln">Kích thước tệp video là:%1$.2fMB,</string>
  <string name="lo">xe</string>
  <string name="lp">Cấp độ %s</string>
  <string name="lq">Thay đổi SĐT</string>
  <string name="lr">Gỡ cài đặt thất bại</string>
  <string name="ls">Đổi trang bìa</string>
  <string name="lt">Thay đổi SĐT</string>
  <string name="lu">Bạn chắc chắn muốn đổi thành %d chỗ ngồi? Bạn không thể thay đổi lại trong chương trình phát sóng trực tiếp này nếu bạn đã thay đổi.</string>
  <string name="lv">Đã thay đổi điện thoại thành công</string>
  <string name="lw">Click to change or delete photo. Drag photo to change order.</string>
  <string name="m0">Nạp điện</string>
  <string name="m1">Nạp tiền&gt;&gt;</string>
  <string name="m2">Nạp tiền bằng mã redeem</string>
  <string name="m3">kiểm tra chi tiết&gt;&gt;</string>
  <string name="m4">Không thể bắt đầu nạp tiền</string>
  <string name="m5">%.1f</string>
  <string name="m6">Thanh toán</string>
  <string name="m7">Mẹo: Bạn chỉ có thể nhận phần thưởng cho một cấp độ!</string>
  <string name="m8">Giá cả%s</string>
  <string name="m9">Nhận quà siê
```

## res/values-w320dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="cj">24dp</dimen>
  <dimen name="rj">36dp</dimen>
</resources>

```

## res/values-w360dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="tv">4dp</dimen>
  <dimen name="tx">18dp</dimen>
  <dimen name="ty">40dp</dimen>
  <dimen name="tz">2dp</dimen>
  <dimen name="u1">2dp</dimen>
  <dimen name="u2">40dp</dimen>
  <dimen name="u3">40dp</dimen>
  <dimen name="uf">4dp</dimen>
</resources>

```

## res/values-w480dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="tv">0dp</dimen>
  <dimen name="tx">22dp</dimen>
  <dimen name="ty">48dp</dimen>
  <dimen name="u2">48dp</dimen>
  <dimen name="u3">48dp</dimen>
  <dimen name="uf">0dp</dimen>
</resources>

```

## res/values-w600dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="cj">64dp</dimen>
</resources>

```

## res/values-watch/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values-watch: 3 entries) -->
<resources>
  <style name="bh" parent="dl">
    <item name="android:windowIsFloating">false</item>
    <item name="android:windowElevation">0dp</item>
  </style>
  <style name="bo" parent="dn">
    <item name="android:windowIsFloating">false</item>
    <item name="android:windowElevation">0dp</item>
  </style>
  <style name="cp" parent="ds">
    <item name="android:windowIsFloating">false</item>
    <item name="android:windowElevation">0dp</item>
  </style>
</resources>

```

## res/values-watch/colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <color name="qz">#90000000</color>
  <color name="r1">#90000000</color>
  <color name="r2">#DE000000</color>
  <color name="r5">#DEFFFFFF</color>
  <color name="r7">#DEFFFFFF</color>
</resources>

```

## res/values-watch/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="yn">128dp</dimen>
  <dimen name="yo">103dp</dimen>
  <dimen name="yp">34dp</dimen>
  <dimen name="yq">28dp</dimen>
  <dimen name="ys">90dp</dimen>
  <dimen name="yt">72dp</dimen>
</resources>

```

## res/values-zh/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-zh: 5 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="bv">Dika</string>
  <string name="ko">No more data</string>
  <string name="kp">load more failed</string>
  <string name="kq">Loading…</string>
  <string name="ra">标题</string>
</resources>

```

## res/values-zh-rCN/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-zh-rCN: 2735 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">恭喜你成为探险主播\n</string>
  <string name="b">转到首页</string>
  <string name="c">转到上一层级</string>
  <string name="d">更多选项</string>
  <string name="e">完成</string>
  <string name="f">查看全部</string>
  <string name="g">选择应用</string>
  <string name="h">关闭</string>
  <string name="i">开启</string>
  <string name="j">Alt+</string>
  <string name="k">Ctrl+</string>
  <string name="l">Delete 键</string>
  <string name="m">Enter 键</string>
  <string name="n">Fn+</string>
  <string name="o">Meta+</string>
  <string name="p">Shift+</string>
  <string name="q">空格键</string>
  <string name="r">Sym+</string>
  <string name="s">Menu+</string>
  <string name="t">搜索…</string>
  <string name="u">清除查询</string>
  <string name="v">搜索查询</string>
  <string name="w">搜索</string>
  <string name="x">提交查询</string>
  <string name="y">语音搜索</string>
  <string name="z">分享对象</string>
  <string name="a0">与%s分享</string>
  <string name="a1">收起</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika语音，好听到耳朵怀孕</string>
  <string name="a4">Dika</string>
  <string name="a5">Version %s</string>
  <string name="a6">以上</string>
  <string name="a7">封禁成功</string>
  <string name="a8">访问主页</string>
  <string name="a9">账号长度大于12位数</string>
  <string name="aa">账号:</string>
  <string name="ab">账号</string>
  <string name="ac">累计分成</string>
  <string name="ad">活动中心</string>
  <string name="ae">活动规则</string>
  <string name="af">加入个人黑名单成功，他将无法与你私聊</string>
  <string name="ag">添加</string>
  <string name="ah">加关注</string>
  <string name="ai">豆币+%d</string>
  <string name="aj">您已被管理员加入黑名单</string>
  <string name="ak">加入黑名单成功</string>
  <string name="al">加入</string>
  <string name="am">是否支付%s金币成为房间成员</string>
  <string name="an">加入黑名单</string>
  <string name="ao">加入黑名单？加入后他将无法进入此房间</string>
  <string name="ap">确定要拉黑 %s 吗？</string>
  <string name="aq">加入个人黑名单</string>
  <string name="ar">是否将该用户拉入个人黑名单？加入后他将无法与你私聊</string>
  <string name="as">是否将该用户拉入房间黑名单？拉入后他将无法进入此房间</string>
  <string name="at">加入房间黑名单</string>
  <string name="au">加入黑名单成功，他将无法进入该房间</string>
  <string name="av">给宝箱追加了%d</string>
  <string name="ax">暂无管理的房间</string>
  <string name="ay">高级群</string>
  <string name="az">%d秒后才能领取</string>
  <string name="b0">公会数据</string>
  <string name="b1">公会榜</string>
  <string name="b2">设备连接断开，请重试</string>
  <string name="b3">同意</string>
  <string name="b4">&amp;</string>
  <string name="b5">登陆即表示您同意我们的</string>
  <string name="b6">我 </string>
  <string name="b7">相册</string>
  <string name="b8">这家伙很懒，还没有上传相片哦！</string>
  <string name="b9">全部</string>
  <string name="b_">所有好友</string>
  <string name="ba">全部在房间内的用户</string>
  <string name="bb">全麦</string>
  <string name="bc">全</string>
  <string name="bd">全房间用户</string>
  <string name="be">所有人</string>
  <string name="bf">您已开播该类型的直播间.</string>
  <string name="bg">You currently have a audio room is broadcasting. Are you sure you want to close the audio room and start the video room?</string>
  <string name="bh">已在对方黑名单</string>
  <string name="bi">已拥有</string>
  <string name="bj">已领取</string>
  <string name="bk">上午</string>
  <string name="bl">您喜欢的主播都还没有开播噢 \n 先去看看其他人的吧~</string>
  <string name="bm">主播薪资</string>
  <string name="bn">主播目前暂不接受连麦申请</string>
  <string name="bo">主播马上回来</string>
  <string name="bp">并赠送给</string>
  <string name="bq">密码</string>
  <string name="br">通行密钥</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">很抱歉,程序出现异常,即将退出.</string>
  <string name="bv">Dika</string>
  <string name="bw">前往更新</string>
  <string name="bx">检测到有最新的版本是否更新</string>
  <string name="by">注册代表你已阅读并同意《Dika 用户协议》</string>
  <string name="c0">语音连麦申请中</string>
  <string name="c1">%s连麦申请中</string>
  <string name="c2">已同意</string>
  <string name="c3">请给予应用必要权限，让程序可正常工作。</string>
  <string name="c4">请给予应用相册权限，以便可以正常使用。</string>
  <string name="c5">公屏已关闭，无法使用该功能</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">关注</string>
  <string name="c8">关注失败</string>
  <string name="c9">关注成功</string>
  <string name="c_">关注了你</string>
  <string name="ca">发起竞拍</string>
  <string name="cb">您出的价格不能少于最低起拍价</string>
  <string name="cc">当前最高竞拍价</string>
  <string name="cd">您已出价</string>
  <string name="ce">您还需出价</string>
  <string name="cf">暂无竞拍描述</string>
  <string name="cg">才能超过最高竞拍价</string>
  <string name="ch">您出的价格不能少于当前最高价</string>
  <string name="ci">本轮竞拍设置</string>
  <string name="cj">开始竞拍</string>
  <string name="ck">起拍价:</string>
  <string name="cl">当前起拍价</string>
  <string name="cm">申请上麦</string>
  <string name="cn">房主暂时不接受上麦申请</string>
  <string name="co">加入讨论，与大家畅所欲言</string>
  <string name="cp">未开启上麦申请</string>
  <string name="cq">暂无人发起上麦申请</string>
  <string name="cr">申请列表</string>
  <string name="cs">开启上麦申请后，观众可申请上麦，由房主/房管通过申请后，邀请用户上麦交流。</string>
  <string name="ct">申请上麦</string>
  <string name="cu">上麦申请中</string>
  <string name="cv">Offline</string>
  <string name="cw">上麦失败，暂无空余麦位</string>
  <string name="cx">Do you want to exit the current room and enter the live page?</string>
  <string name="cy">来晚啦，正在为你匹配新的人选</string>
  <string name="cz">发起了挑战</string>
  <string name="d0">排队中，请稍等</string>
  <string name="d1">回到默认麦位</string>
  <string name="d2">Failed to find opponent,please try again later</string>
  <string name="d3">PK</string>
  <string name="d4">Click to cancel match</string>
  <string name="d5">exter</string>
  <string name="d6">Invites you to a PK match!</string>
  <string name="d7">guru</string>
  <string name="d8">Room ranking</string>
  <string name="d9">目前没有可邀请的朋友</string>
  <string name="d_">可邀请好友房间：%d</string>
  <string name="da">仅显示当前可进行PK的好友房间</string>
  <string name="db">pk中，请勿离开</string>
  <string name="dc">Agree</string>
  <string name="dd">邀请已结束</string>
  <string name="de">Invite friends</string>
  <string name="df">被邀請人尚未接受</string>
  <string name="dg">Reject</string>
  <string name="dh">邀请已超时</string>
  <string name="di">Random match</string>
  <string name="dj">寻找正在匹配的房间</string>
  <string name="dk">准备好为你的房间加油！</string>
  <string name="dl">对手已经准备好了</string>
  <string name="dm">Match successfully</string>
  <string name="dn">Matching...</string>
  <string name="do">%1$s已发起PK。\n让我们加入PK吧！</string>
  <string name="dp">不参与pk奖励</string>
  <string name="dq">积分</string>
  <string name="dr">场次</string>
  <string name="ds">胜率</string>
  <string name="dt">匹配失败</string>
  <string name="du">points+</string>
  <string name="dv">After the start, the competition is based on the value of the gift received</string>
  <string name="dw">%1$s points</string>
  <string name="dx">Top1 贡献者</string>
  <string name="dy">本场比分</string>
  <string name="e2">游戏规则</string>
  <string name="e3">sage</string>
  <string name="e4">%s</string>
  <string name="e5">Start PK after %1$s s</string>
  <string name="e6">PK in progress</string>
  <string name="e7">Draw</string>
  <string name="e8">Lose</string>
  <string name="e9">Victory</string>
  <string name="e_">房间挑战</string>
  <string name="ea">为房间而战</string>
  <string name="eb">邀请另一个房间，为自己的房间加油</string>
  <string name="ec">等待对方接受PK邀请</string>
  <string name="ed">请排队等候。</string>
  <string name="ee">等待时间:%1$s s</string>
  <string name="eg">再来一局</string>
  <string name="ei">Automatically Connect</string>
  <string name="ej">头像</string>
  <string name="ek">图片地址异常，请重试！</string>
  <string name="es">返回首页</string>
  <string name="et">告白气球</string>
  <string name="eu">封禁ID:</string>
  <string name="ev">封禁详情:</string>
  <string name="ew">解封时间:</string>
  <string name="ex">永久封禁</string>
  <string name="ey">封禁原因:</string>
  <string name="ez">封禁时间:</string>
  <string name="f0">1天</string>
  <string name="f1">永久</string>
  <string name="f2">1月</string>
  <string name="f3">1周</string>
  <string name="f4">封禁类型:</string>
  <string name="f5">挂播/黑播</string>
  <string name="f6">挖人</string>
  <string name="f7">其他</string>
  <string name="f8">人身攻击</string>
  <string name="f9">政治敏感</string>
  <string name="f_">色情骚扰</string>
  <string name="fa">封禁账号</string>
  <string name="fb">确定要封禁该用户账号吗</string>
  <string name="fc">封禁主播</string>
  <string name="fd">确定要封禁该主播开播吗</string>
  <string name="fe">封禁公屏发言</string>
  <string name="ff">您的公屏发言权限已被封禁，详情请联系官方</string>
  <string name="fg">确定要禁止该用户在公屏发言吗</string>
  <string name="fh">您已被禁止公屏发言</string>
  <string name="fi">解封时间:</string>
  <string name="fj">封禁上麦</string>
  <string name="fk">您的上麦权限已被封禁，详情请联系官方</string>
  <string name="fl">您邀请的用户已被封禁上麦，请稍后再试</string>
  <string name="fm">确定要禁止该用户上麦吗</string>
  <string name="fn">您已被禁止上麦发言</string>
  <string name="fo">辱骂</string>
  <string name="fp">诈骗</string>
  <string name="fq">拖欠工资</string>
  <string name="fr">骚扰恐吓</string>
  <string name="fs">非法充值</string>
  <string name="ft">多账号注册主播</string>
  <string name="fv">色情</string>
  <string name="fw">退款</string>
  <string name="fx">竞品挖人</string>
  <string name="fy">闹事</string>
  <string name="fz">%1s 和 %2s 一起上麦了</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;在PK中获得了胜利，得到</string>
  <string name="g1">当前弹幕文本长度%d已超过最大40限制</string>
  <string name="g2">弹幕不支持@消息</string>
  <string name="g3">基本资料</string>
  <string name="g4">连击</string>
  <string name="g5">大眼</string>
  <string name="g8">瘦脸</string>
  <string name="g9">滤镜</string>
  <string name="ga">磨皮</string>
  <string name="gh">贴纸</string>
  <string name="gk">美白</string>
  <string name="gn">Become SVIP</string>
  <string name="go">Become VIP</string>
  <string name="gr">送礼人:</string>
  <string name="i4">充值记录</string>
  <string name="i5">充值记录</string>
  <string name="i6">账单明细</string>
  <string name="i7">商城支出</string>
  <string name="i8">支出: %s</string>
  <string name="i9">支出礼物</string>
  <string name="i_">游戏记录</string>
  <string name="ia">支出礼物记录</string>
  <string name="ib">收入礼物记录</string>
  <string name="ic">收入礼物</string>
  <string name="id">邀请记录</string>
  <string name="ie">您还没有记录喔</string>
  <string name="if">邀请记录</string>
  <string name="ig">账单</string>
  <string name="ih">提现记录</string>
  <string name="ii">请先切换至对应账号完成该订单。</string>
  <string name="ij">完成绑定</string>
  <string name="ik">已绑定</string>
  <string name="bind_facebook_msg">Dika 想要使用 Facebook.com 登录</string>
  <string name="il">Dika 想要使用 Google.com 登录</string>
  <string name="im">绑定手机号码</string>
  <string name="in">绑定手机失败!</string>
  <string name="io">绑定手机号码后，即可使用手机号码 登录</string>
  <string name="ip">请先绑定您的电话号码。</string>
  <string name="iq">绑定结果</string>
  <string name="ir">绑定成功</string>
  <string name="is">这将允许App和网站共享您的信息</string>
  <string name="it">生日</string>
  <string name="iu">生日不能为空!</string>
  <string name="iv">對方也許忙碌</string>
  <string name="iw">取消成功</string>
  <string name="ix">對方已取消</string>
  <string name="iy">超時，已取消</string>
  <string name="iz">对方网络不佳</string>
  <string name="j0">当前网络不佳，请切换网络</string>
  <string name="j1">发起人未进房</string>
  <string name="j2">接听者未进房</string>
  <string name="j3">對方在黑名單内</string>
  <string name="j4">已被對方拉黑</string>
  <string name="j5">获得2次免费匹配</string>
  <string name="j6">免费</string>
  <string name="j8">匹配成功后才开始扣除您的体验次数或者费用</string>
  <string name="j9">马上体验</string>
  <string name="j_">随机匹配</string>
  <string name="ja">私聊权限</string>
  <string name="jb">无门槛</string>
  <string name="jc">请完成视频认证之后再查看该权益</string>
  <string name="jd">专属权益</string>
  <string name="je">开启【匹配】,接到更多的视频通话！</string>
  <string name="jf">一键开启随机的缘分</string>
  <string name="jg">我们给你赠送2次免费匹配</string>
  <string name="jh">按秒赚取积点</string>
  <string name="ji">专属福利</string>
  <string name="jj">随机匹配</string>
  <string name="jk">视频 %s</string>
  <string name="jl">无接通</string>
  <string name="jm">拒绝</string>
  <string name="jn">他们查看了你的主页</string>
  <string name="jo">快速匹配</string>
  <string name="jp">停止</string>
  <string name="jq">匹配</string>
  <string name="jr">随机匹配已超2分钟，是否要重新匹配</string>
  <string name="js">匹配超时</string>
  <string name="jt">已开启随机匹配</string>
  <string name="ju">接听</string>
  <string name="jv">赚取</string>
  <string name="jw">邀请你视频电话</string>
  <string name="jx">余额不足，%1$ss后将挂断</string>
  <string name="jy">欢迎使用1v1视频聊天</string>
  <string name="jz">已接通成功，开始计费，聊天愉快！</string>
  <string name="k0">注意：切出画面超过一分钟将自动挂断，影响收益哦</string>
  <string name="k1">免费时长已体验完毕，开始计费</string>
  <string name="k3">黑名单</string>
  <string name="k5">暂没有设置黑名单</string>
  <string name="k6">移除黑名单列表？</string>
  <string name="k7">操作成功</string>
  <string name="k9">成功！</string>
  <string name="k_">是否将</string>
  <string name="kc"> 已屏蔽该房间小礼物特效</string>
  <string name="kd">分成明细</string>
  <string name="ke">你还没有获得充值分成</string>
  <string name="kf">我的分成奖励</string>
  <string name="kh">展开到一半高度</string>
  <string name="kk">广播内容不能为空！</string>
  <string name="kl">请先上麦</string>
  <string name="km">广播发送间隔为60秒，请稍等</string>
  <string name="kn">发送成功</string>
  <string name="kr">购买</string>
  <string name="ks">购买</string>
  <string name="kt">确认花%s 金币 购买%s(%s天)？</string>
  <string name="ku">确定购买房间锁吗？</string>
  <string name="kv">购买成功</string>
  <string name="kw">接听</string>
  <string name="kx">视频通话</string>
  <string name="ky">拒接</string>
  <string name="kz">挂断</string>
  <string name="l0">来电</string>
  <string name="l1">正在通话</string>
  <string name="l2">正在过滤来电</string>
  <string name="l3">忙碌</string>
  <string name="l4">离线</string>
  <string name="l5">在线</string>
  <string name="l6">翻转</string>
  <string name="l7">抱歉，初始化摄像头失败</string>
  <string name="l8">连麦</string>
  <string name="l9">未开启连麦申请</string>
  <string name="l_">不可切换锁定的麦位!</string>
  <string name="la">取消</string>
  <string name="lb">取消申请</string>
  <string name="lc">取消关注失败</string>
  <string name="ld">取消关注成功</string>
  <string name="le">取消关注将不再是好友关系，确定取消关注？</string>
  <string name="lf">取消拉黑</string>
  <string name="lg">已取消拉黑</string>
  <string name="lh">确定要放弃注册吗？</string>
  <string name="li">取消管理员成功</string>
  <string name="lj">取消排麦</string>
  <string name="lk">取消管理员</string>
  <string name="ll">当前正在房间无法录音，是否关闭房间？</string>
  <string name="lm">视频文件大小为: %1$dKB,</string>
  <string name="ln">视频文件大小为: %1$.2fMB,</string>
  <string name="lo">座驾</string>
  <string name="lp">等级 %s</string>
  <string name="lq">更换绑定手机号码</string>
  <string name="lr">换绑手机失败!</string>
  <string name="ls">更换封面</string>
  <string name="lt">手机换绑</string>
  <string name="lu">Sure to change to %d seats? You can not change back again in this live broadcast if you changed it.</string>
  <string name="lv">手机换绑成功</string>
  <string name="lw">Click to change or delete photo. Drag photo to change order.</string>
  <string name="lx">输入了 %1$d 个字符（上限为 %2$d 个）</string>
  <string name="ly">超出字符数限制（共 %1$d 个，上限为 %2$d 个）</string>
  <string name="m0">充值</string>
  <string name="m1">充值&gt;&gt;</string>
  <string name="m2">兑换码充值</string>
  <string name="m3">查看详情&gt;&gt;</string>
  <string name="m4">发起充值失败</string>
  <string name="m5">%.1f</string>
  <string name="m6">支付</string>
  <string name="m7">Tips：只能领取一个档位的奖励哦！</string>
  <string name="m8">档位%s</string>
  <string name="m9">领价值%s礼包！</string>
  <string name="m_">恭喜！您已成功领取本月首充大礼包，别忘了次月可继续参与哦~</string>
  <string name="ma">充值%1$s就送价值%2$s豪华大礼包</string>
  <string name="mb">恭喜！您已完成新人首充，本次充值是您当月的首充，Dika额外再送您以下奖励！</string>
  <string name="mc">去参与月首充</string>
  <string name="md">确认充值</string>
  <string name="me">若您在充值时遇到任何问题，可点击这里联系客服</string>
  <string name="mf">请选择充值金额</string>
  <string name="mg">账号: %s</string>
  <string name="mh">首冲送20金币</string>
  <string name="mi">前往背包查看</string>
  <string name="mj">魅力榜</string>
  <string name="mk">参加</string>
  <string name="ml">魅力榜</string>
  <string name="mm">魅力榜单</string>
  <string name="mn">魅力值PK</string>
  <string name="mo">魅力值PK结果为：%d</string>
  <string name="mp">进入聊天室失败，请重试</string>
  <string name="mq">立即聊天</string>
  <string name="mr">闲聊</string>
  <string name="ms">聊天信息</string>
  <string name="mt">图片审核失败，请上传另一张图片</string>
  <string name="mu">签到领取</string>
  <string name="mv">绑定邀请人成功</string>
  <string name="mw">儿童安全政策</string>
  <string name="my">选择头像</string>
  <string name="mz">选择您的生日</string>
  <string name="n0">选择性别</string>
  <string name="n1">请选择提现额度</string>
  <string name="n2">选取</string>
  <string name="n3">从手机相册选择</string>
  <string name="n5">经典1</string>
  <string name="n6">经典2</string>
  <string name="n7">经典2</string>
  <string name="n8">清空</string>
  <string name="n9">确定要清除魅力值嘛？</string>
  <string name="n_">重置魅力值</string>
  <string name="na">清除文字</string>
  <string name="nb">你确定要清空所有观看记录吗?</string>
  <string name="nc">清空</string>
  <string name="nd">点击返回房间</string>
  <string name="ne">点击或者下拉尝试刷新</string>
  <string name="nf">点击刷新</string>
  <string name="ng">点击设置</string>
  <string name="nh">点击试驾</string>
  <string name="ni">金币，点击前往围观！</string>
  <string name="nj">点击使用</string>
  <string name="nk">关闭</string>
  <string name="nl">关闭动画</string>
  <string name="nm">关闭大作战</string>
  <string name="nn">关</string>
  <string name="no">关闭</string>
  <string name="np"> 关闭了房间内聊天</string>
  <string name="nq">布</string>
  <string name="ns">金币</string>
  <string name="nt">返币</string>
  <string name="nx">您即将与主播进行连麦</string>
  <string name="ny">取消</string>
  <string name="nz">启用</string>
  <string name="o0">您必须先启用 Google Play 服务，然后才能运行%1$s。</string>
  <string name="o1">启用 Google Play 服务</string>
  <string name="o2">安装</string>
  <string name="o3">您的设备没有安装 Google Play 服务，因此无法运行%1$s。</string>
  <string name="o4">获取 Google Play 服务</string>
  <string name="o5">Google Play 服务的适用范围</string>
  <string name="o6">Google Play服务出错</string>
  <string name="o7">%1$s无法访问 Google Play 服务，请重试。</string>
  <string name="o8">您的设备不支持 Google Play 服务，因此无法运行%1$s。</string>
  <string name="o9">更新</string>
  <string name="o_">您必须先更新 Google Play 服务，然后才能运行%1$s。</string>
  <string name="oa">更新 Google Play 服务</string>
  <string name="ob">Google Play 服务当前正在更新，因此您无法运行%1$s。</string>
  <string name="oc">必须使用新版 Google Play 服务。该服务很快就会自行更新。</string>
  <string name="od">在手机上打开</string>
  <string name="oe">取消分享</string>
  <string name="of">Dika语音交友速配处CP，你想要的我们都有。</string>
  <string name="og">分享失败，请重试</string>
  <string name="oh">分享成功</string>
  <string name="oi">Dika，语音交友神器！</string>
  <string name="oj">登录</string>
  <string name="ok">使用 Google 账号登录</string>
  <string name="ol">补全</string>
  <string name="om">完成</string>
  <string name="on">补全信息失败，请稍后再试！</string>
  <string name="oo">全部加载完成</string>
  <string name="op">完善资料</string>
  <string name="os">确认</string>
  <string name="ou">请再次输入密码</string>
  <string name="ow">确认</string>
  <string name="ox">确定要结束当前PK吗？</string>
  <string name="oy">确定要取消PK匹配吗？</string>
  <string name="oz">Are you sure you want to delete the selected photos?</string>
  <string name="p0">去验证</string>
  <string name="p1">恭喜你！</string>
  <string name="p2">恭喜你成为探险者</string>
  <string name="p3">恭喜您获得</string>
  <string name="p4">congratulations to get\n%d times coins back.</string>
  <string name="p5">恭喜主播：</string>
  <string name="p6">恭喜你</string>
  <string name="p7">Connect</string>
  <string name="p8">连接失败，已退出</string>
  <string name="p9">与主播连线互动</string>
  <string name="p_">与主播连麦中，无法进行房间跳转</string>
  <string name="pa">无法连接视频设备 ，请稍候再试</string>
  <string name="pb">Connecting…</string>
  <string name="pc">正在连线互动中</string>
  <string name="pe">消耗失败，因为不是自己的商品</string>
  <string name="pf">联系人选择器</string>
  <string name="pg">阿语:</string>
  <string name="ph">英语:</string>
  <string name="pi">请添加WhatsApp,联系我们</string>
  <string name="pj">继续</string>
  <string name="pk">继续购买</string>
  <string name="pl">贡献榜</string>
  <string name="pm">贡献榜</string>
  <string name="pn">房间贡献榜</string>
  <string name="po">复 制</string>
  <string name="pp">链接已复制到剪贴板</string>
  <string name="pq">%sD</string>
  <string name="pr">%sH</string>
  <string name="ps">%sM</string>
  <string name="pt">%sS</string>
  <string name="pu">国家/地区</string>
  <string name="pv">国家/地区:</string>
  <string name="pw">Hot</string>
  <string name="px">请选择所在的国家或地区，如需修改可前往个人资料页面</string>
  <string name="py">您的修改次数已达上限
```

## res/values-zh-rTW/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-zh-rTW: 2704 strings, 13523 R.* symbols mapped) -->
<resources>
  <string name="a">恭喜您成為探索者主播\n</string>
  <string name="b">瀏覽首頁</string>
  <string name="c">向上瀏覽</string>
  <string name="d">更多選項</string>
  <string name="e">完成</string>
  <string name="f">查看全部</string>
  <string name="g">選擇應用程式</string>
  <string name="h">關閉</string>
  <string name="i">開啟</string>
  <string name="j">Alt +</string>
  <string name="k">Ctrl +</string>
  <string name="l">Delete 鍵</string>
  <string name="m">Enter 鍵</string>
  <string name="n">Fn +</string>
  <string name="o">Meta +</string>
  <string name="p">Shift +</string>
  <string name="q">空格鍵</string>
  <string name="r">Sym +</string>
  <string name="s">Menu +</string>
  <string name="t">搜尋…</string>
  <string name="u">清除查詢</string>
  <string name="v">搜尋查詢</string>
  <string name="w">搜尋</string>
  <string name="x">提交查詢</string>
  <string name="y">語音搜尋</string>
  <string name="z">分享對象</string>
  <string name="a0">與「%s」分享</string>
  <string name="a1">收合</string>
  <string name="a2">Dika Technology Co., Ltd.</string>
  <string name="a3">Dika 視頻聊天，非常細膩的聲音</string>
  <string name="a4">Dika</string>
  <string name="a5">版本 %s</string>
  <string name="a6">以上</string>
  <string name="a7">禁止成功</string>
  <string name="a8">訪問主頁</string>
  <string name="a9">賬戶長度大於 12 位</string>
  <string name="aa">賬號：</string>
  <string name="ab">賬戶</string>
  <string name="ac">累計除法</string>
  <string name="ad">活動中心</string>
  <string name="ae">活動規則</string>
  <string name="af">成功，他不能給你發消息</string>
  <string name="ag">添加</string>
  <string name="ah">添加以下內容</string>
  <string name="ai">豆幣+%d</string>
  <string name="aj">您已被管理員列入黑名單</string>
  <string name="ak">加入黑名單成功</string>
  <string name="al">加入</string>
  <string name="am">是否支付%s金幣成為房間會員</string>
  <string name="an">加入黑名單</string>
  <string name="ao">加入黑名單？加入後他將無法進入這個房間</string>
  <string name="ap">您確定將 %s 添加到黑名單中嗎？</string>
  <string name="aq">加入個人黑名單</string>
  <string name="ar">您確定要加入黑名單嗎？添加後他不能給你發消息</string>
  <string name="as">你確定加到房間黑名單嗎？加後他進不去</string>
  <string name="at">加入房間黑名單</string>
  <string name="au">成功，他將無法進入</string>
  <string name="av">將 %d 個金幣加入</string>
  <string name="ax">您沒有空間管理</string>
  <string name="ay">高級團隊</string>
  <string name="az">在%d秒後才能領取</string>
  <string name="b0">公會數據</string>
  <string name="b1">公會榜</string>
  <string name="b2">設備連接斷開，請重試</string>
  <string name="b3">同意</string>
  <string name="b4">&amp;</string>
  <string name="b5">註冊即表示您同意我們的</string>
  <string name="b6">我 </string>
  <string name="b7">專輯</string>
  <string name="b8">這傢伙很懶，還沒上傳照片！</string>
  <string name="b9">所有</string>
  <string name="b_">所有朋友</string>
  <string name="ba">房間內的一切</string>
  <string name="bb">全麥</string>
  <string name="bc">所有</string>
  <string name="bd">所有房間用戶</string>
  <string name="be">所有</string>
  <string name="bf">您已開播該類型的直播間.</string>
  <string name="bg">您當前有一個正在直播的語音房。您確定要關閉語音房並啟動視頻房嗎?</string>
  <string name="bh">該用戶開啟好友驗證，只有好友可以發送消息。</string>
  <string name="bi">已收到</string>
  <string name="bj">已經收到</string>
  <string name="bk">AM</string>
  <string name="bl">你喜歡的主播還沒直播，\n先去看其他主播</string>
  <string name="bm">主播薪資</string>
  <string name="bn">主播目前暫不接受連麥申請</string>
  <string name="bo">主播很快就會回來</string>
  <string name="bp">並給它</string>
  <string name="bq">密碼</string>
  <string name="br">密碼金鑰</string>
  <string name="bt">Any question about recharge?</string>
  <string name="bu">抱歉，程序出錯，將關閉。</string>
  <string name="bv">Dika</string>
  <string name="bw">前往更新</string>
  <string name="bx">檢測最新版本是否更新</string>
  <string name="by">登錄同意《Dika協議》</string>
  <string name="c0">語音連麥申請中</string>
  <string name="c1">%s 正在申請</string>
  <string name="c2">已批准</string>
  <string name="c3">請授予程序運行所需的權限。</string>
  <string name="c4">請給應用相冊權限，以便它可以正常使用。</string>
  <string name="c5">聊天區關閉，功能不可用</string>
  <string name="c6">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="c7">關注</string>
  <string name="c8">關注失敗</string>
  <string name="c9">關注成功</string>
  <string name="c_">關注你</string>
  <string name="ca">發起拍賣</string>
  <string name="cb">您的價格不能低於最低起拍價</string>
  <string name="cc">當前最高出價</string>
  <string name="cd">您已經出價</string>
  <string name="ce">您還需要出價</string>
  <string name="cf">無拍賣說明</string>
  <string name="cg">超過最高出價</string>
  <string name="ch">您的價格不能低於當前最高價格</string>
  <string name="ci">本輪拍賣設置</string>
  <string name="cj">開始出價</string>
  <string name="ck">起始價格：</string>
  <string name="cl">當前起始價格</string>
  <string name="cm">申請上麥</string>
  <string name="cn">房主暫時不接受上麥申請</string>
  <string name="co">加入討論，與大家暢所欲言</string>
  <string name="cp">未開啓上麥申請</string>
  <string name="cq">暫無人發起上麥申請</string>
  <string name="cr">申請列表</string>
  <string name="cs">開啓上麥申請后，觀衆可申請上麥，由房主/房管通過申請后，邀請用戶上麥交流。</string>
  <string name="ct">申請上麥</string>
  <string name="cu">上麥申請中</string>
  <string name="cv">離線</string>
  <string name="cw">上麥失敗，暫無空餘麥位</string>
  <string name="cx">Do you want to exit the current room and enter the live page?</string>
  <string name="cy">來晚啦，正在爲你匹配新的人選</string>
  <string name="cz">發起了挑戰</string>
  <string name="d0">排隊中，請稍等</string>
  <string name="d1">回到默認麥位</string>
  <string name="d2">Failed to find opponent,please try again later</string>
  <string name="d3">PK</string>
  <string name="d4">Click to cancel match</string>
  <string name="d5">exter</string>
  <string name="d6">Invites you to a PK match!</string>
  <string name="d7">guru</string>
  <string name="d8">Room ranking</string>
  <string name="d9">目前沒有可邀請的朋友</string>
  <string name="d_">可邀請好友房間：%d</string>
  <string name="da">僅顯示當前可進行PK的好友房間</string>
  <string name="db">Please don't leave while pk is in progress</string>
  <string name="dc">Agree</string>
  <string name="dd">邀請已結束</string>
  <string name="de">Invite friends</string>
  <string name="df">被邀請人尚未接受</string>
  <string name="dg">Reject</string>
  <string name="dh">邀請已超時</string>
  <string name="di">Random match</string>
  <string name="dj">尋找正在匹配的房間</string>
  <string name="dk">準備好為你的房間加油！</string>
  <string name="dl">對手已經準備好了</string>
  <string name="dm">Match successfully</string>
  <string name="dn">Matching...</string>
  <string name="do">%1$s已發起PK。\n讓我們加入PK吧！</string>
  <string name="dp">不參與PK獎勵</string>
  <string name="dq">積分</string>
  <string name="dr">場次</string>
  <string name="ds">勝率</string>
  <string name="dt">匹配失敗</string>
  <string name="du">points+</string>
  <string name="dv">After the start, the competition is based on the value of the gift received</string>
  <string name="dw">%1$s points</string>
  <string name="dx">Top1貢獻者</string>
  <string name="dy">本場比分</string>
  <string name="dz">金幣</string>
  <string name="e0">積分</string>
  <string name="e1">獎勵</string>
  <string name="e2">游戲規則</string>
  <string name="e3">sage</string>
  <string name="e4">%s</string>
  <string name="e5">Start PK after %1$s s</string>
  <string name="e6">PK in progress</string>
  <string name="e7">Draw</string>
  <string name="e8">Lose</string>
  <string name="e9">Victory</string>
  <string name="e_">房間挑戰</string>
  <string name="ea">為房間而戰</string>
  <string name="eb">邀請另一個房間，為自己的房間加油</string>
  <string name="ec">Wait for the other party to accept the PK invitation</string>
  <string name="ed">請排隊等候。</string>
  <string name="ee">Waiting time: %1$s s</string>
  <string name="ef">本周pk數</string>
  <string name="eg">One more round</string>
  <string name="eh">本周勝率</string>
  <string name="ei">自動連接</string>
  <string name="ej">頭像</string>
  <string name="es">返回首頁</string>
  <string name="et">氣球</string>
  <string name="eu">封禁ID:</string>
  <string name="ev">封禁詳情:</string>
  <string name="ew">解封時間:</string>
  <string name="ex">永久封禁</string>
  <string name="ey">封禁原因:</string>
  <string name="ez">封禁時間:</string>
  <string name="f0">1天</string>
  <string name="f1">永久</string>
  <string name="f2">1月</string>
  <string name="f3">1周</string>
  <string name="f4">封禁類型:</string>
  <string name="f5">挂播/黑播</string>
  <string name="f6">挖人</string>
  <string name="f7">其他</string>
  <string name="f8">人身攻击</string>
  <string name="f9">政治敏感</string>
  <string name="f_">色情骚扰</string>
  <string name="fa">封禁賬號</string>
  <string name="fb">確定要封禁該用戶賬號嗎</string>
  <string name="fc">封禁主播</string>
  <string name="fd">確定要封禁該主播開播嗎</string>
  <string name="fe">封禁公屏發言</string>
  <string name="ff">您的公屏發言權限已被封禁，詳情請聯係官方</string>
  <string name="fg">確定要禁止該用戶在公屏發言嗎</string>
  <string name="fh">您已被禁止公屏發言</string>
  <string name="fi">解封時間:</string>
  <string name="fj">封禁上麥</string>
  <string name="fk">您的上麥權限已被封禁，詳情請聯係官方</string>
  <string name="fl">您邀請的用戶已被封禁上麥，請稍後再試</string>
  <string name="fm">確定要禁止該用戶上麥嗎</string>
  <string name="fn">您已被禁止上麥發言</string>
  <string name="fo">辱駡</string>
  <string name="fp">詐騙</string>
  <string name="fq">拖欠工資</string>
  <string name="fr">騷擾恐嚇</string>
  <string name="fs">非法充值</string>
  <string name="ft">多賬號注冊主播</string>
  <string name="fv">色情</string>
  <string name="fw">退款</string>
  <string name="fx">競品挖人</string>
  <string name="fy">鬧事</string>
  <string name="fz">%1s 和 %2s 一起上麥了</string>
  <string name="g0">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="g1">當前彈幕文本長度 %1d 已超過最大40限制</string>
  <string name="g2">彈幕不支持@消息</string>
  <string name="g3">基本信息</string>
  <string name="g4">連擊</string>
  <string name="g5">大眼睛</string>
  <string name="g8">瘦臉</string>
  <string name="g9">濾鏡</string>
  <string name="ga">磨皮</string>
  <string name="gh">貼紙</string>
  <string name="gk">美白</string>
  <string name="gn">Become SVIP</string>
  <string name="go">成為會員</string>
  <string name="gr">捐助者：</string>
  <string name="i4">充值記錄</string>
  <string name="i5">充值記錄</string>
  <string name="i6">付款明細</string>
  <string name="i7">商城支出</string>
  <string name="i8">支出: %s</string>
  <string name="i9">消費禮物</string>
  <string name="i_">遊戲記錄</string>
  <string name="ia">費用禮品記錄</string>
  <string name="ib">收入贈與記錄</string>
  <string name="ic">收到的禮物</string>
  <string name="id">邀請記錄</string>
  <string name="ie">您沒有任何帳單記錄</string>
  <string name="if">邀請記錄</string>
  <string name="ig">賬單</string>
  <string name="ih">提款記錄</string>
  <string name="ii">請先切換至對應賬號完成該訂單</string>
  <string name="ij">確認</string>
  <string name="ik">綁定</string>
  <string name="bind_facebook_msg">Dika 想使用 Facebook.com 登錄</string>
  <string name="il">Dika 想使用 Google.com 登錄</string>
  <string name="im">綁定手機號</string>
  <string name="in">綁定手機失敗！</string>
  <string name="io">綁定手機號後，即可使用手機號登錄。</string>
  <string name="ip">請先綁定手機號</string>
  <string name="iq">綁定結果</string>
  <string name="ir">綁定成功</string>
  <string name="is">這將允許 APP 和網站共享您的信息</string>
  <string name="it">生日</string>
  <string name="iu">生日不能為空！</string>
  <string name="iv">对方也许忙碌中</string>
  <string name="iw">取消成功</string>
  <string name="ix">对方已取消</string>
  <string name="iy">超时，已取消</string>
  <string name="iz">對方網絡不佳</string>
  <string name="j0">當前網絡不佳，請切換網絡</string>
  <string name="j1">發起人未進房</string>
  <string name="j2">接聽者未進房</string>
  <string name="j3">对方在黑名单内</string>
  <string name="j4">已被对方拉黑</string>
  <string name="j5">獲得2次免費匹配</string>
  <string name="j6">免費</string>
  <string name="j8">匹配成功後才開始扣除您的體驗次數或者費用</string>
  <string name="j9">馬上體驗</string>
  <string name="j_">隨機匹配</string>
  <string name="ja">私聊權限</string>
  <string name="jb">無門檻</string>
  <string name="jc">請完成視頻認證之後再查看該權益</string>
  <string name="jd">專屬權益</string>
  <string name="je">開啟【匹配】,接到更多的視頻通話！</string>
  <string name="jf">一鍵開啟隨機的緣分</string>
  <string name="jg">我們給你贈送2次免費匹配</string>
  <string name="jh">按秒賺取積點</string>
  <string name="ji">專屬福利</string>
  <string name="jj">隨機匹配</string>
  <string name="jk">視頻 %s</string>
  <string name="jl">無接通</string>
  <string name="jm">拒絕</string>
  <string name="jn">他們查看了你的主頁</string>
  <string name="jo">快速匹配</string>
  <string name="jp">停止</string>
  <string name="jq">匹配</string>
  <string name="jr">隨機匹配已超2分鐘，是否要重新匹配</string>
  <string name="js">匹配超時</string>
  <string name="jt">已開啓隨機匹配</string>
  <string name="ju">接聽</string>
  <string name="jv">賺取</string>
  <string name="jw">邀請您視頻電話</string>
  <string name="jx">餘額不足，%1$ss后將挂斷</string>
  <string name="jy">歡迎使用1v1視頻聊天</string>
  <string name="jz">已接通成功，開始計費，聊天愉快！</string>
  <string name="k0">注意：切出畫面超過一分鐘將自動挂斷，影響收益哦！</string>
  <string name="k1">免費時長已體驗完畢，開始計費</string>
  <string name="k3">黑名單</string>
  <string name="k5">尚未設置黑名單</string>
  <string name="k6">刪除黑名單？</string>
  <string name="k7">操作成功</string>
  <string name="k9">成功！</string>
  <string name="k_">會嗎</string>
  <string name="kc"> 已屏蔽該房間小禮物特效</string>
  <string name="kd">細化</string>
  <string name="ke">您還沒有獲得充值分數。</string>
  <string name="kf">我的分享獎勵</string>
  <string name="kh">展開一半</string>
  <string name="kk">廣播內容不能為空！</string>
  <string name="kl">請先拿麥克風</string>
  <string name="km">廣播傳輸間隔為60秒，請稍等。</string>
  <string name="kn">發送成功</string>
  <string name="kr">購買</string>
  <string name="ks">購買</string>
  <string name="kt">确认花%s 金币 购买%s(%s天)？</string>
  <string name="ku">購買房密碼？</string>
  <string name="kv">購買成功</string>
  <string name="kw">接聽</string>
  <string name="kx">視訊</string>
  <string name="ky">拒接</string>
  <string name="kz">掛斷</string>
  <string name="l0">來電</string>
  <string name="l1">通話中</string>
  <string name="l2">正在過濾來電</string>
  <string name="l3">忙碌</string>
  <string name="l4">離綫</string>
  <string name="l5">在綫</string>
  <string name="l6">切換相機</string>
  <string name="l7">抱歉，初始化相機失敗</string>
  <string name="l8">嘉賓直播</string>
  <string name="l9">未開封的申請</string>
  <string name="l_">不可切換鎖定的麥位!</string>
  <string name="la">取消</string>
  <string name="lb">取消</string>
  <string name="lc">取消關注失敗</string>
  <string name="ld">取消關注成功</string>
  <string name="le">取消關注將不再是好友關係，確認取消關注？</string>
  <string name="lf">取消後備清單</string>
  <string name="lg">取消黑名單</string>
  <string name="lh">您確定要取消註冊嗎？</string>
  <string name="li">成功取消管理員設置</string>
  <string name="lj">取消排麥</string>
  <string name="lk">取消管理員設置</string>
  <string name="ll">目前無法在房間錄音，是否關閉房間？</string>
  <string name="lm">視頻文件大小為：%1$dKB,</string>
  <string name="ln">視頻文件大小為：%1$.2fMB,</string>
  <string name="lo">座駕</string>
  <string name="lp">等級 %s</string>
  <string name="lq">更改手機號碼</string>
  <string name="lr">手機卸載失敗！</string>
  <string name="ls">更換封面</string>
  <string name="lt">更改電話號碼</string>
  <string name="lu">確定要改成%d席嗎？如果您更改了它，您將無法在此直播中再次更改</string>
  <string name="lv">手機更換成功</string>
  <string name="lw">點擊更改或刪除照片。拖動照片以更改順序。</string>
  <string name="lx">已輸入 %1$d 個字元 (上限為 %2$d 個字元)</string>
  <string name="ly">超過字元限制 (共 %1$d 字元，上限 %2$d 字元)</string>
  <string name="m0">充值</string>
  <string name="m1">充值&gt;&gt;</string>
  <string name="m2">兌換碼充值</string>
  <string name="m3">查看詳情&gt;&gt;</string>
  <string name="m4">發起充值失敗</string>
  <string name="m5">%.1f</string>
  <string name="m6">支付</string>
  <string name="m7">Tips：只能領取一個檔位的獎勵哦！</string>
  <string name="m8">檔位%s</string>
  <string name="m9">領價值%s禮包！</string>
  <string name="m_">恭喜！您已成功領取本月首充大禮包，別忘了次月可繼續參與哦~</string>
  <string name="ma">充值%1$s就送價值%2$s豪華大禮包</string>
  <string name="mb">恭喜！您已完成新人首充，本次充值是您當月的首充，Dika額外再送您以下獎勵！</string>
  <string name="mc">去參與月首充</string>
  <string name="md">確認充值</string>
  <string name="me">充值過程中遇到任何問題，可以點擊這里聯系官方客服。</string>
  <string name="mf">請選擇充值金額</string>
  <string name="mg">賬號：%s</string>
  <string name="mh">首次充值獎勵20金幣</string>
  <string name="mi">前往背包查看</string>
  <string name="mj">魅力榜</string>
  <string name="mk">加入</string>
  <string name="ml">魅力</string>
  <string name="mm">魅力榜單</string>
  <string name="mn">領取禮物pk</string>
  <string name="mo">領取禮物PK結果：%d</string>
  <string name="mp">進入聊天室失敗，請重試</string>
  <string name="mr">聊天</string>
  <string name="ms">聊天信息</string>
  <string name="mt">圖片審核失敗，請上傳另一張圖片</string>
  <string name="mu">簽到</string>
  <string name="mv">邀請人綁定成功</string>
  <string name="my">選擇頭像</string>
  <string name="mz">選擇你的生日</string>
  <string name="n0">選擇性別</string>
  <string name="n1">請選擇提款金額</string>
  <string name="n2">選擇</string>
  <string name="n3">從手機相冊中選擇</string>
  <string name="n5">經典 1</string>
  <string name="n6">經典2</string>
  <string name="n7">經典 3</string>
  <string name="n8">清空</string>
  <string name="n9">你確定清除魅力嗎？</string>
  <string name="n_">重置魅力</string>
  <string name="na">清除文字</string>
  <string name="nb">你確定要清空所有觀看記錄嗎?</string>
  <string name="nc">清空</string>
  <string name="nd">點擊進入房間</string>
  <string name="ne">點擊或下拉嘗試刷新</string>
  <string name="nf">點擊刷新</string>
  <string name="ng">點擊設置</string>
  <string name="nh">點擊試駕</string>
  <string name="ni">金幣，去查看！</string>
  <string name="nj">點擊使用</string>
  <string name="nk">關閉</string>
  <string name="nl">關閉效果</string>
  <string name="nm">收官戰</string>
  <string name="nn">關閉</string>
  <string name="no">關閉</string>
  <string name="np"> 關閉了房間內聊天</string>
  <string name="nq">紙</string>
  <string name="ns">金幣</string>
  <string name="nt">返還</string>
  <string name="nx">您正在與主播連接</string>
  <string name="ny">取消</string>
  <string name="nz">啟用</string>
  <string name="o0">您必須啟用 Google Play 服務，才能執行「%1$s」。</string>
  <string name="o1">啟用 Google Play 服務</string>
  <string name="o2">安裝</string>
  <string name="o3">您的裝置並未安裝 Google Play 服務，因此無法執行「%1$s」。</string>
  <string name="o4">取得 Google Play 服務</string>
  <string name="o5">Google Play 服務可用性</string>
  <string name="o6">Google Play 服務發生錯誤</string>
  <string name="o7">「%1$s」無法存取 Google Play 服務，請再試一次。</string>
  <string name="o8">您的裝置不支援 Google Play 服務，因此無法執行「%1$s」。</string>
  <string name="o9">更新</string>
  <string name="o_">您必須更新 Google Play 服務，才能執行「%1$s」。</string>
  <string name="oa">更新 Google Play 服務</string>
  <string name="ob">執行「%1$s」所需的 Google Play 服務正在更新。</string>
  <string name="oc">必須使用新版 Google Play 服務。該服務稍後就會自動更新。</string>
  <string name="od">在手機上開啟</string>
  <string name="oe">取消分享</string>
  <string name="of">Dika，視頻交友CP，你想要的我們都有。</string>
  <string name="og">分享失敗，重試</string>
  <string name="oh">分享成功</string>
  <string name="oi">Dika，視頻約會</string>
  <string name="oj">登入</string>
  <string name="ok">使用 Google 帳戶登入</string>
  <string name="ol">互補</string>
  <string name="om">已完成</string>
  <string name="on">完成信息失敗，請稍後重試！</string>
  <string name="oo">完成加載</string>
  <string name="op">完整信息</string>
  <string name="os">確認</string>
  <string name="ou">請再次輸入您的密碼</string>
  <string name="ow">確認</string>
  <string name="ox">確定要結束當前PK嗎？</string>
  <string name="oy">確定要取消PK匹配嗎</string>
  <string name="oz">您確定要刪除所選照片嗎？</string>
  <string name="p0">去验证</string>
  <string name="p1">恭喜！</string>
  <string name="p2">恭喜您成為探險家</string>
  <string name="p3">恭喜獲得</string>
  <string name="p4">恭喜你獲得了\n%d倍的金幣。</string>
  <string name="p5">恭喜主播：</string>
  <string name="p6">恭喜</string>
  <string name="p7">連接</string>
  <string name="p8">連接失敗</string>
  <string name="p9">與主播連接</string>
  <string name="p_">與主播連麥中，無法進行房間跳轉</string>
  <string name="pa">無法連接到視頻設備，請稍後再試</string>
  <string name="pb">正在連接</string>
  <string name="pc">正在連線互動中</string>
  <string name="pe">消費失敗因為這不是自己得產品</string>
  <string name="pf">選擇聯繫人</string>
  <string name="pg">阿語:</string>
  <string name="ph">英語:</string>
  <string name="pi">請添加WhatsApp，聯係我們</string>
  <string name="pj">繼續</string>
  <string name="pk">重新購買</string>
  <string name="pl">貢獻列表</string>
  <string name="pm">貢獻榜</string>
  <string name="pn">房間貢獻列表</string>
  <string name="po">複製</string>
  <string name="pp">已將連結複製到剪貼簿</string>
  <string name="pq">%sD</string>
  <string name="pr">%sH</string>
  <string name="ps">%sM</string>
  <string name="pt">%sS</string>
  <string name="pu">國家/地區</string>
  <string name="pv">國家/地區：</string>
  <string name="pw">Hot</string>
  <string name="px">請選擇您所在的國家或地區，如需修改</string>
  <string name="py">您的編輯已達到限制，請在 %s 天后再次修改</string>
  <string name="pz">您確定要編輯國家或地區信息嗎？ 15天可以修改一次</string>
  <string name="q1">你還沒有CP哦，快去送禮綁定吧。</string>
  <string name="q2">解除綁定</string>
  <string name="q3">CP榜</string>
  <string n
```

## Drawables, Mipmaps, Fonts & Assets Index (250 files)
- `res/drawable-ar-xhdpi/t_.png`
- `res/drawable-ar-xxhdpi/e0.webp`
- `res/drawable-hdpi/hd.png`
- `res/drawable-hdpi/he.png`
- `res/drawable-hdpi/hf.png`
- `res/drawable-hdpi/hg.png`
- `res/drawable-hdpi/hh.png`
- `res/drawable-hdpi/ke.png`
- `res/drawable-hdpi/kr.png`
- `res/drawable-hdpi/kz.png`
- `res/drawable-hdpi/l1.png`
- `res/drawable-hdpi/l2.png`
- `res/drawable-hdpi/l5.png`
- `res/drawable-hdpi/l6.png`
- `res/drawable-hdpi/l7.png`
- `res/drawable-hdpi/l8.png`
- `res/drawable-hdpi/l9.png`
- `res/drawable-hdpi/l_.png`
- `res/drawable-hdpi/le.png`
- `res/drawable-hdpi/lf.png`
- `res/drawable-hdpi/li.jpg`
- `res/drawable-hdpi/lk.png`
- `res/drawable-hdpi/ll.png`
- `res/drawable-hdpi/lr.png`
- `res/drawable-hdpi/ls.png`
- `res/drawable-hdpi/lv.png`
- `res/drawable-hdpi/m4.png`
- `res/drawable-hdpi/ma.png`
- `res/drawable-hdpi/mb.png`
- `res/drawable-hdpi/mf.png`
- `res/drawable-hdpi/mj.png`
- `res/drawable-hdpi/mk.png`
- `res/drawable-hdpi/mm.png`
- `res/drawable-hdpi/mo.png`
- `res/drawable-hdpi/mp.png`
- `res/drawable-hdpi/mq.png`
- `res/drawable-hdpi/n0.png`
- `res/drawable-hdpi/n2.png`
- `res/drawable-hdpi/n9.png`
- `res/drawable-hdpi/n_.png`
- `res/drawable-hdpi/ni.png`
- `res/drawable-vi-xxhdpi/e0.webp`
- `res/drawable-watch/ai.xml`
- `res/drawable-watch/gn.xml`
- `res/drawable-watch/gp.xml`
- `res/drawable-watch/gs.xml`
- `res/drawable-xhdpi/gw.webp`
- `res/drawable-xhdpi/gx.webp`
- `res/drawable-xhdpi/ia.webp`
- `res/drawable-xhdpi/ib.webp`
- `res/drawable-xhdpi/ic.webp`
- `res/drawable-xhdpi/id.webp`
- `res/drawable-xhdpi/ie.webp`
- `res/drawable-xhdpi/if.webp`
- `res/drawable-xhdpi/ig.webp`
- `res/drawable-xhdpi/ih.webp`
- `res/drawable-xhdpi/ii.webp`
- `res/drawable-xhdpi/ij.webp`
- `res/drawable-xhdpi/ir.webp`
- `res/drawable-xhdpi/iw.webp`
- `res/drawable-xhdpi/ix.webp`
- `res/drawable-xhdpi/iy.webp`
- `res/drawable-xhdpi/j2.png`
- `res/drawable-xhdpi/j4.png`
- `res/drawable-xhdpi/j6.webp`
- `res/drawable-xhdpi/j7.png`
- `res/drawable-xhdpi/jd.png`
- `res/drawable-xhdpi/jf.webp`
- `res/drawable-xhdpi/ka.png`
- `res/drawable-xhdpi/kg.png`
- `res/drawable-xhdpi/kh.png`
- `res/drawable-xhdpi/ki.png`
- `res/drawable-xhdpi/kk.png`
- `res/drawable-xhdpi/kl.png`
- `res/drawable-xhdpi/km.png`
- `res/drawable-xhdpi/lb.png`
- `res/drawable-xhdpi/lu.png`
- `res/drawable-xhdpi/m3.png`
- `res/drawable-xhdpi/mh.png`
- `res/drawable-xhdpi/mi.png`
- `res/drawable-xhdpi/t_.png`
- `res/drawable-xxhdpi/c5.webp`
- `res/drawable-xxhdpi/c6.webp`
- `res/drawable-xxhdpi/c7.png`
- `res/drawable-xxhdpi/cu.webp`
- `res/drawable-xxhdpi/cv.webp`
- `res/drawable-xxhdpi/cx.webp`
- `res/drawable-xxhdpi/cy.webp`
- `res/drawable-xxhdpi/df.png`
- `res/drawable-xxhdpi/dj.webp`
- `res/drawable-xxhdpi/dk.webp`
- `res/drawable-xxhdpi/dl.webp`
- `res/drawable-xxhdpi/dm.webp`
- `res/drawable-xxhdpi/dn.webp`
- `res/drawable-xxhdpi/do.webp`
- `res/drawable-xxhdpi/dp.webp`
- `res/drawable-xxhdpi/dq.webp`
- `res/drawable-xxhdpi/dr.webp`
- `res/drawable-xxhdpi/ds.webp`
- `res/drawable-xxhdpi/dv.webp`
- `res/drawable-xxhdpi/dx.png`
- `res/drawable-xxhdpi/dy.webp`
- `res/drawable-xxhdpi/e0.webp`
- `res/drawable-xxhdpi/e1.webp`
- `res/drawable-xxhdpi/ed.webp`
- `res/drawable-xxhdpi/em.webp`
- `res/drawable-xxhdpi/en.webp`
- `res/drawable-xxhdpi/eo.webp`
- `res/drawable-xxhdpi/ep.webp`
- `res/drawable-xxhdpi/fu.xml`
- `res/drawable-xxhdpi/fv.xml`
- `res/drawable-xxhdpi/fx.xml`
- `res/drawable-xxhdpi/ho.webp`
- `res/drawable-xxhdpi/hp.webp`
- `res/drawable-xxhdpi/hw.png`
- `res/drawable-xxhdpi/hz.webp`
- `res/drawable-xxhdpi/i0.webp`
- `res/drawable-xxhdpi/i1.webp`
- `res/drawable-xxhdpi/i2.webp`
- `res/drawable-xxhdpi/i4.webp`
- `res/drawable-xxhdpi/i5.png`
- `res/drawable-xxhdpi/i_.webp`
- `res/drawable-xxhdpi/il.png`
- `res/drawable-xxhdpi/im.png`
- `res/drawable-xxhdpi/iv.png`
- `res/drawable-xxhdpi/iz.webp`
- `res/drawable-xxhdpi/j3.webp`
- `res/drawable-xxhdpi/j5.png`
- `res/drawable-xxhdpi/j8.webp`
- `res/drawable-xxhdpi/j9.png`
- `res/drawable-xxhdpi/lm.png`
- `res/drawable-xxhdpi/ln.png`
- `res/drawable-xxhdpi/lo.png`
- `res/drawable-xxhdpi/lq.png`
- `res/drawable-xxhdpi/np.png`
- `res/drawable-xxhdpi/nq.png`
- `res/drawable-xxhdpi/nr.png`
- `res/drawable-xxhdpi/ns.png`
- `res/drawable-xxhdpi/nt.png`
- `res/drawable-xxhdpi/nu.png`
- `res/drawable-xxhdpi/nv.png`
- `res/drawable-xxhdpi/nw.png`
- `res/drawable-xxhdpi/nx.png`
- `res/drawable-xxhdpi/ny.png`
- `res/drawable-xxhdpi/nz.png`
- `res/drawable-xxhdpi/o0.png`
- `res/drawable-xxhdpi/o1.png`
- `res/drawable-xxhdpi/o2.png`
- `res/drawable-xxhdpi/o3.png`
- `res/drawable-xxhdpi/o4.png`
- `res/drawable-xxhdpi/o5.png`
- `res/drawable-xxhdpi/o6.png`
- `res/drawable-xxhdpi/o7.png`
- `res/drawable-xxhdpi/o8.png`
- `res/drawable-xxhdpi/o9.png`
- `res/drawable-xxhdpi/o_.png`
- `res/drawable-xxhdpi/oa.png`
- `res/drawable-xxhdpi/ob.png`
- `res/drawable-xxhdpi/oc.png`
- `res/drawable-xxhdpi/od.png`
- `res/drawable-xxhdpi/ox.png`
- `res/drawable-xxhdpi/oy.png`
- `res/drawable-xxhdpi/oz.png`
- `res/drawable-xxhdpi/p0.png`
- `res/drawable-xxhdpi/p1.png`
- `res/drawable-xxhdpi/p2.png`
- `res/drawable-xxhdpi/p4.png`
- `res/drawable-xxhdpi/p5.png`
- `res/drawable-xxhdpi/p6.png`
- `res/drawable-xxhdpi/p7.png`
- `res/drawable-xxhdpi/p8.png`
- `res/drawable-xxhdpi/p_.png`
- `res/drawable-xxhdpi/pa.png`
- `res/drawable-xxhdpi/pe.png`
- `res/drawable-xxhdpi/pf.png`
- `res/drawable-xxhdpi/pg.png`
- `res/drawable-xxhdpi/ph.png`
- `res/drawable-xxhdpi/pi.png`
- `res/drawable-xxhdpi/pj.png`
- `res/drawable-xxhdpi/pk.png`
- `res/drawable-xxhdpi/pl.png`
- `res/drawable/a.xml`
- `res/drawable/a1.xml`
- `res/drawable/a2.xml`
- `res/drawable/a3.xml`
- `res/drawable/a4.xml`
- `res/drawable/a7.xml`
- `res/drawable/a8.xml`
- `res/drawable/a9.xml`
- `res/drawable/a_.xml`
- `res/drawable/ae.xml`
- `res/drawable/af.xml`
- `res/drawable/ah.xml`
- `res/drawable/ai.xml`
- `res/drawable/aj.xml`
- `res/drawable/ak.xml`
- `res/drawable/al.xml`
- `res/drawable/am.xml`
- `res/drawable/ao.xml`
- `res/drawable/ap.xml`
- `res/drawable/aq.xml`
- `res/drawable/ar.xml`
- `res/drawable/as.xml`
- `res/drawable/at.xml`
- `res/drawable/au.xml`
- `res/drawable/av.xml`
- `res/drawable/aw.xml`
- `res/drawable/ax.xml`
- `res/drawable/ay.xml`
- `res/drawable/az.xml`
- `res/drawable/b.xml`
- `res/drawable/b5.xml`
- `res/drawable/b6.xml`
- `res/drawable/b9.xml`
- `res/drawable/b_.xml`
- `res/drawable/bc.xml`
- `res/drawable/bd.xml`
- `res/drawable/be.xml`
- `res/drawable/bk.xml`
- `res/drawable/bl.xml`
- `res/drawable/bm.xml`
- `res/drawable/bo.xml`
- `res/drawable/bp.xml`
- `res/drawable/bq.xml`
- `res/drawable/br.xml`
- `res/drawable/bt.xml`
- `res/drawable/bv.xml`
- `res/drawable/c.xml`
- `res/drawable/c3.xml`
- `res/drawable/c4.xml`
- `res/drawable/c8.xml`
- `res/drawable/c9.xml`
- `res/drawable/c_.xml`
- `res/drawable/cl.xml`
- `res/drawable/cm.xml`
- `res/drawable/cn.xml`
- `res/drawable/co.xml`
- `res/drawable/cp.xml`
- `res/drawable/cq.xml`
- `res/drawable/cr.xml`
- `res/drawable/cs.xml`
- `res/drawable/ct.xml`
- `res/drawable/cw.xml`
- `res/drawable/cz.xml`
- `res/drawable/d.xml`
- `res/drawable/d0.xml`
- `res/drawable/d1.xml`
- `res/drawable/d2.xml`
- `res/drawable/d3.xml`
- `res/drawable/d4.xml`

## Complete `.svga`, Animation, VIP, Store (Frames & Entrances), Bomb & Gift Assets Index (`assets/` + `res/raw/`)
- **`.svga` / `.pag` / Animation Refs (150)**:
| Asset / Code Ref | Size | Role | Placement |
| --- | ---: | --- | --- |
| `assets/giftCount/10.svga` | 100.5 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/1314.svga` | 979.3 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/188.svga` | 199.4 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/520.svga` | 269.0 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/66.svga` | 27.1 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/99.svga` | 76.4 KB | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/loading/loading_audio_pk_matching.svga` | 0.6 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/local_resource.json` | 39.3 KB | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/login/login_welcome.svga` | 2014.2 KB | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyPound/level_1_100.json` | 14.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_45.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_60.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_70.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_80.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_90.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_boom.svga` | 343.4 KB | Bomb / LuckyBox / Red-Packet Effect | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `assets/luckyPound/level_2_100.json` | 14.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_45.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_60.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_70.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_80.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_90.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_100.json` | 14.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_45.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_60.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_70.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_80.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_90.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_100.json` | 14.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_25.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_35.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_45.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_60.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_70.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_80.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_90.json` | 20.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_100.json` | 14.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_45.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_60.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_70.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_80.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_90.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_100.json` | 14.1 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_45.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_60.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_70.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_80.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_90.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_100.json` | 14.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_15.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_25.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_35.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_45.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_5.json` | 20.0 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_60.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_70.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_80.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_90.json` | 20.2 KB | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |

- **VIP / Noble Assets (2)**: `assets/sticker/sticker_pk_lose/pic/broken_crown.png`, `assets/sticker/sticker_pk_win/pic/crown.png`
- **Bomb / LuckyBox Assets (9)**: `assets/images/blue_gift_bomb2_1x.png`, `assets/images/gift_bomb_1x.png`, `assets/images/green_gift_bomb2_1x.png`, `assets/images/orange_gift_bomb2_1x.png`, `assets/images/pink_gift_bomb2_1x.png`, `assets/images/purple_gift_bomb2_1x.png`, `assets/images/red_gift_bomb2_1x.png`, `assets/images/yellow_gift_bomb2_1x.png`, `assets/luckyPound/level_1_boom.svga`
- **Gift Assets (45)**: `assets/giftCount/10.svga`, `assets/giftCount/1314.svga`, `assets/giftCount/188.svga`, `assets/giftCount/520.svga`, `assets/giftCount/66.svga`, `assets/giftCount/99.svga`, `assets/images/blue_gift_bomb2_1x.png`, `assets/images/gift_bomb_1x.png`, `assets/images/green_gift_bomb2_1x.png`, `assets/images/orange_gift_bomb2_1x.png`, `assets/images/pink_gift_bomb2_1x.png`, `assets/images/purple_gift_bomb2_1x.png`, `assets/images/red_gift_bomb2_1x.png`, `assets/images/yellow_gift_bomb2_1x.png`, `assets/loading/loading_audio_pk_matching.svga`, `assets/login/login_welcome.svga`, `assets/luckyGift/lucky_big_win.mp4`, `assets/luckyPound/level_1_boom.svga`, `assets/microredwave.svga`, `assets/minimizeState/audio.svga`, `assets/onlineState/microredwave.svga`, `assets/roomGift/gift_tick_level_1.mp4`, `assets/roomGift/gift_tick_level_2.mp4`, `assets/roomGift/gift_tick_level_3.mp4`, `assets/roomGift/gift_tick_level_4.mp4`, `assets/roomGift/gift_tick_level_5.mp4`, `assets/roomGift/gift_tick_level_6.mp4`, `assets/roomGift/gift_tick_level_banner_2.mp4`, `assets/roomGift/gift_tick_level_banner_3.mp4`, `assets/roomGift/gift_tick_level_banner_4.mp4`, `assets/roomGift/gift_tick_level_banner_5.mp4`, `assets/roomGift/gift_tick_level_banner_6.mp4`, `assets/roomGift/gift_tick_level_banner_7.mp4`, `assets/roomGift/ic_room_gift.svga`, `assets/roomMode/birthday_gift_open.mp4`, `assets/roomMode/room_pair_success.svga`, `assets/roomPk/audio_pk_touzi.svga`, `assets/roomPk/ic_pk_result_wait.svga`, `assets/roomPk/pk_approach_countdown.svga`, `assets/roomPk/pk_approach_start.svga`, `assets/roomPlant/plantbean.svga`, `assets/roomPlant/plantbeanreward.svga`, `assets/slaveLoading/slave_enter_room_loading.svga`, `assets/user/video_call.svga`, `res/raw/lucky_gift_notice.aac`
- **All `assets/` Files (285 total, top 100)**:
  - `assets/com/appsflyer/internal/41e388df0b2f8898a-` (7 KB)
  - `assets/com/appsflyer/internal/4fc712844b5d0709b-` (13 KB)
  - `assets/com/appsflyer/internal/6bfef82f3e0351f3d-` (3 KB)
  - `assets/com/appsflyer/internal/d239b3e9136392bc-` (6 KB)
  - `assets/dexopt/baseline.prof` (3 KB)
  - `assets/dexopt/baseline.profm` (0 KB)
  - `assets/emoji/default/emoji_00.webp` (1 KB)
  - `assets/emoji/default/emoji_01.webp` (1 KB)
  - `assets/emoji/default/emoji_02.webp` (1 KB)
  - `assets/emoji/default/emoji_03.webp` (1 KB)
  - `assets/emoji/default/emoji_04.webp` (1 KB)
  - `assets/emoji/default/emoji_05.webp` (1 KB)
  - `assets/emoji/default/emoji_06.webp` (1 KB)
  - `assets/emoji/default/emoji_07.webp` (1 KB)
  - `assets/emoji/default/emoji_08.webp` (1 KB)
  - `assets/emoji/default/emoji_09.webp` (1 KB)
  - `assets/emoji/default/emoji_10.webp` (1 KB)
  - `assets/emoji/default/emoji_100.webp` (1 KB)
  - `assets/emoji/default/emoji_101.webp` (0 KB)
  - `assets/emoji/default/emoji_102.webp` (1 KB)
  - `assets/emoji/default/emoji_103.webp` (1 KB)
  - `assets/emoji/default/emoji_104.webp` (1 KB)
  - `assets/emoji/default/emoji_105.webp` (0 KB)
  - `assets/emoji/default/emoji_106.webp` (1 KB)
  - `assets/emoji/default/emoji_107.webp` (1 KB)
  - `assets/emoji/default/emoji_108.webp` (1 KB)
  - `assets/emoji/default/emoji_109.webp` (1 KB)
  - `assets/emoji/default/emoji_11.webp` (1 KB)
  - `assets/emoji/default/emoji_110.webp` (1 KB)
  - `assets/emoji/default/emoji_111.webp` (1 KB)
  - `assets/emoji/default/emoji_112.webp` (1 KB)
  - `assets/emoji/default/emoji_113.webp` (1 KB)
  - `assets/emoji/default/emoji_114.webp` (1 KB)
  - `assets/emoji/default/emoji_115.webp` (2 KB)
  - `assets/emoji/default/emoji_12.webp` (1 KB)
  - `assets/emoji/default/emoji_13.webp` (1 KB)
  - `assets/emoji/default/emoji_14.webp` (1 KB)
  - `assets/emoji/default/emoji_145.webp` (1 KB)
  - `assets/emoji/default/emoji_15.webp` (1 KB)
  - `assets/emoji/default/emoji_16.webp` (1 KB)
  - `assets/emoji/default/emoji_160.webp` (1 KB)
  - `assets/emoji/default/emoji_161.webp` (1 KB)
  - `assets/emoji/default/emoji_162.webp` (1 KB)
  - `assets/emoji/default/emoji_163.webp` (1 KB)
  - `assets/emoji/default/emoji_164.webp` (1 KB)
  - `assets/emoji/default/emoji_165.webp` (1 KB)
  - `assets/emoji/default/emoji_166.webp` (2 KB)
  - `assets/emoji/default/emoji_167.webp` (1 KB)
  - `assets/emoji/default/emoji_17.webp` (1 KB)
  - `assets/emoji/default/emoji_18.webp` (1 KB)
  - `assets/emoji/default/emoji_19.webp` (1 KB)
  - `assets/emoji/default/emoji_20.webp` (1 KB)
  - `assets/emoji/default/emoji_21.webp` (1 KB)
  - `assets/emoji/default/emoji_22.webp` (1 KB)
  - `assets/emoji/default/emoji_23.webp` (1 KB)
  - `assets/emoji/default/emoji_24.webp` (1 KB)
  - `assets/emoji/default/emoji_25.webp` (1 KB)
  - `assets/emoji/default/emoji_26.webp` (1 KB)
  - `assets/emoji/default/emoji_27.webp` (1 KB)
  - `assets/emoji/default/emoji_28.webp` (1 KB)
  - `assets/emoji/default/emoji_29.webp` (1 KB)
  - `assets/emoji/default/emoji_30.webp` (1 KB)
  - `assets/emoji/default/emoji_31.webp` (1 KB)
  - `assets/emoji/default/emoji_32.webp` (1 KB)
  - `assets/emoji/default/emoji_33.webp` (1 KB)
  - `assets/emoji/default/emoji_34.webp` (1 KB)
  - `assets/emoji/default/emoji_35.webp` (1 KB)
  - `assets/emoji/default/emoji_36.webp` (1 KB)
  - `assets/emoji/default/emoji_37.webp` (1 KB)
  - `assets/emoji/default/emoji_38.webp` (1 KB)
  - `assets/emoji/default/emoji_39.webp` (2 KB)
  - `assets/emoji/default/emoji_40.webp` (1 KB)
  - `assets/emoji/default/emoji_41.webp` (0 KB)
  - `assets/emoji/default/emoji_42.webp` (1 KB)
  - `assets/emoji/default/emoji_43.webp` (1 KB)
  - `assets/emoji/default/emoji_44.webp` (1 KB)
  - `assets/emoji/default/emoji_45.webp` (1 KB)
  - `assets/emoji/default/emoji_46.webp` (1 KB)
  - `assets/emoji/default/emoji_47.webp` (1 KB)
  - `assets/emoji/default/emoji_48.webp` (2 KB)
  - `assets/emoji/default/emoji_49.webp` (1 KB)
  - `assets/emoji/default/emoji_50.webp` (1 KB)
  - `assets/emoji/default/emoji_51.webp` (1 KB)
  - `assets/emoji/default/emoji_52.webp` (1 KB)
  - `assets/emoji/default/emoji_53.webp` (0 KB)
  - `assets/emoji/default/emoji_54.webp` (1 KB)
  - `assets/emoji/default/emoji_55.webp` (1 KB)
  - `assets/emoji/default/emoji_56.webp` (2 KB)
  - `assets/emoji/default/emoji_57.webp` (1 KB)
  - `assets/emoji/default/emoji_58.webp` (0 KB)
  - `assets/emoji/default/emoji_59.webp` (1 KB)
  - `assets/emoji/default/emoji_60.webp` (1 KB)
  - `assets/emoji/default/emoji_61.webp` (1 KB)
  - `assets/emoji/default/emoji_62.webp` (1 KB)
  - `assets/emoji/default/emoji_63.webp` (1 KB)
  - `assets/emoji/default/emoji_64.webp` (1 KB)
  - `assets/emoji/default/emoji_65.webp` (1 KB)
  - `assets/emoji/default/emoji_66.webp` (1 KB)
  - `assets/emoji/default/emoji_67.webp` (1 KB)
  - `assets/emoji/default/emoji_68.webp` (1 KB)


## Audio / Voice Room Complete Settings, Slot-by-Slot Icons & XML Layouts (39 layouts total)

### 2. Audio Room Settings & RTC Audio Controls (15)
| Setting / Control | Type | Label / Text | File |
| --- | --- | --- | --- |
| `roomPwd` | Java Room Config | - | `RoomSettingsActivity` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `enableAudioVolumeIndication` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setChannelProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setAudioProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `RtcEngineManager` |
| `startAudioMixing` | RTC Audio SDK | - | `RtcEngineManager` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `startAudioMixing` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `roomPwd` | Java Room Config | - | `RoomSettingsModel` |
| `roomNotice` | Java Room Config | - | `RoomSettingsModel` |
| `roomPwd` | Java Room Config | - | `RoomSettingsPresenter` |

### 3. Audio Room Icons & Drawables by UI Slot (75)
- **1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) (12)**:
  - `@mipmap/a11` (WebP Bitmap) -> `res/mipmap-xxhdpi/a11.webp` *(in MultiMicroApplyListFragment.java, MultiMicroInviteListFragment.java)*
  - `@mipmap/a5_` (WebP Bitmap) -> `res/mipmap-xxhdpi/a5_.webp` *(in MultiMicroApplyAdapter.java, RoomRankHeadView.java, MultiRoomInviteAdapter.java)*
  - `@mipmap/a5a` (WebP Bitmap) -> `res/mipmap-xxhdpi/a5a.webp` *(in MultiMicroApplyAdapter.java, RoomRankHeadView.java, MultiRoomInviteAdapter.java)*
  - `@mipmap/o5` (PNG Bitmap) -> `res/mipmap-xxhdpi/o5.png` *(in m6.xml, MultiMicroApplySettingsDialog.java)*
  - `@mipmap/o6` (PNG Bitmap) -> `res/mipmap-xxhdpi/o6.png` *(in MultiMicroApplySettingsDialog.java)*
  - `@mipmap/oa` (PNG Bitmap) -> `res/mipmap-xxhdpi/oa.png` *(in MultiMicroApplySettingsDialog.java)*
  - `@mipmap/od` (WebP Bitmap) -> `res/mipmap-xxhdpi/od.webp` *(in MultiMicroApplySettingsDialog.java)*
  - `@mipmap/oe` (Shape XML) -> `res/mipmap-xxhdpi/oe.webp` *(in m6.xml, MultiMicroApplySettingsDialog.java)*
  - `@mipmap/of` (WebP Bitmap) -> `res/mipmap-xxhdpi/of.webp` *(in MultiMicroApplySettingsDialog.java)*
  - `@mipmap/og` (Drawable XML) -> `res/mipmap-xxhdpi/og.png` *(in MultiMicroApplySettingsDialog.java)*
  - `@mipmap/oh` (Shape XML) -> `res/mipmap-xxhdpi/oh.png` *(in m6.xml, MultiMicroApplySettingsDialog.java)*
  - `@mipmap/oi` (Selector XML) -> `res/mipmap-xxhdpi/oi.png` *(in MultiMicroApplySettingsDialog.java)*
- **2) الشريط العلوي (Top Bar / Minimize / Close / Rank) (2)**:
  - `@mipmap/j4` (WebP Bitmap) -> `res/mipmap-xxhdpi/j4.webp` *(in CustomRoomBackgroundActivity.java)*
  - `@mipmap/uw` (WebP Bitmap) -> `res/mipmap-xxhdpi/uw.webp` *(in a8.xml, CustomRoomBackgroundActivity.java)*
- **3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) (3)**:
  - `@mipmap/a0n` (WebP Bitmap) -> `res/mipmap-xxhdpi/a0n.webp` *(in RoomModelMusicModeDialog.java)*
  - `@mipmap/a0o` (WebP Bitmap) -> `res/mipmap-xxhdpi/a0o.webp` *(in ej.xml, RoomModelMusicModeDialog.java)*
  - `@mipmap/a0p` (WebP Bitmap) -> `res/mipmap-xxhdpi/a0p.webp` *(in RoomModelMusicModeDialog.java)*
- **5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) (58)**:
  - `@mipmap/a0q` (WebP Bitmap) -> `res/mipmap-xxhdpi/a0q.webp` *(in qn.xml)*
  - `@mipmap/a10` (WebP Bitmap) -> `res/mipmap-xxhdpi/a10.webp` *(in qa.xml)*
  - `@mipmap/a4a` (WebP Bitmap) -> `res/mipmap-xxhdpi/a4a.webp` *(in ei.xml)*
  - `@mipmap/a55` (PNG Bitmap) -> `res/mipmap-xxhdpi/a55.png` *(in vn.xml)*
  - `@mipmap/a59` (PNG Bitmap) -> `res/mipmap-xxhdpi/a59.png` *(in j3.xml)*
  - `@mipmap/a5i` (PNG Bitmap) -> `res/mipmap-xxhdpi/a5i.png` *(in a8.xml, eo.xml)*
  - `@mipmap/a5j` (PNG Bitmap) -> `res/mipmap-xxhdpi/a5j.png` *(in a8.xml)*
  - `@mipmap/a5l` (PNG Bitmap) -> `res/mipmap-xxhdpi/a5l.png` *(in a8.xml)*
  - `@mipmap/a5m` (PNG Bitmap) -> `res/mipmap-xxhdpi/a5m.png` *(in a8.xml)*
  - `@mipmap/a68` (WebP Bitmap) -> `res/mipmap-xxhdpi/a68.webp` *(in x2.xml)*
  - `@mipmap/a6b` (WebP Bitmap) -> `res/mipmap-xxhdpi/a6b.webp` *(in qt.xml, q9.xml, x2.xml)*
  - `@drawable/d5` (Shape XML · r=@dimen/ff) -> `res/mipmap-xxhdpi/d5.webp` *(in qc.xml)*
  - `@mipmap/d_` (Shape XML · r=@dimen/ff) -> `res/mipmap-xxhdpi/d_.png` *(in qa.xml)*
  - `@drawable/dc` (Shape XML) -> `res/mipmap-xxhdpi/dc.webp` *(in ej.xml)*
  - `@drawable/er` (Drawable XML) -> `res/mipmap-xxhdpi/er.webp` *(in qq.xml)*
  - `@drawable/es` (Drawable XML) -> `res/mipmap-xxhdpi/es.webp` *(in g5.xml, d0.xml, d4.xml, di.xml)*
  - `@drawable/fd` (Drawable XML) -> `res/mipmap-xxhdpi/fd.webp` *(in bh.xml)*
  - `@drawable/fh` (Drawable XML) -> `res/mipmap-xxhdpi/fh.webp` *(in qq.xml, g5.xml)*
  - `@mipmap/fq` (Drawable XML) -> `res/mipmap-xxhdpi/fq.webp` *(in x2.xml)*
  - `@mipmap/fr` (Drawable XML) -> `res/mipmap-xxhdpi/fr.webp` *(in x2.xml)*
  - `@mipmap/fs` (Drawable XML) -> `res/mipmap-xxhdpi/fs.webp` *(in x2.xml)*
  - `@mipmap/gv` (PNG Bitmap) -> `res/mipmap-xxhdpi/gv.png` *(in me.xml)*
  - `@drawable/gz` (Shape XML · #ffefa83c) -> `res/mipmap-xxhdpi/gz.webp` *(in o7.xml)*
  - `@drawable/h8` (Shape XML · r=@dimen/ls) -> `res/mipmap-xxhdpi/h8.png` *(in eo.xml)*
  - `@mipmap/hh` (WebP Bitmap) -> `res/mipmap-xxhdpi/hh.webp` *(in gr.xml)*

- **Voice Room Wave / SVGA Animations**: `assets/loading/loading_audio_pk_matching.svga`, `assets/microredwave.svga`, `assets/minimizeState/audio.svga`, `assets/onlineState/microredwave.svga`, `assets/roomPk/audio_pk_touzi.svga`

- **Voice Room UI Strings**: `y`: "Voice search" | `a3`: "Dika voice chat，very delicate voice" | `am`: "Whether to pay %s gold coins to become a room member" | `ao`: "Add to blacklist? He will not be able to enter this room after joining" | `as`: "Are you sure add to room blacklist?He can not enter after adding" | `at`: "Add to the room blacklist" | `ax`: "You have no room to manage" | `ba`: "All In The Room" | `bb`: "All mic" | `bd`: "All Room User" | `bf`: "You have started broadcasting this type of live room." | `bq`: "Password" | `c0`: "Applying" | `c1`: "%s is applying" | `cm`: "Request Mic" | `cn`: "The host is not accepting applications to be on the microphone for the time being" | `cp`: "Mic requests are disabled." | `cq`: "No mic requests yet." | `ct`: "Apply to be on the microphone" | `cx`: "Do you want to exit the current room and enter the live page?" | `d1`: "Return to Default Mic Position" | `d8`: "Room ranking" | `d_`: "Invitable Friend Room：%d" | `da`: "Only show friend rooms available for PK now" | `dj`: "Searching for a matching room" | `dk`: "Get ready and cheer for your room!" | `e_`: "ROOM CHALLENGE" | `ea`: "Fight for the Room" | `eb`: "Invite another room and cheer for your own room" | `fj`: "Ban up mic" | `fk`: "Your microphone access has been banned. For details, please contact the official." | `fl`: "The user you invited has been banned from using the microphone. Please try again later." | `fn`: "You have been banned from speaking on the microphone" | `hn`: "bg_room_game_func" | `j1`: "The initiator has not entered the room" | `j2`: "The recipient has not entered the room." | `j3`: "You have blocked this user" | `j4`: "You have been blocked by this user" | `kc`: "Special effects for small gifts in this room have been blocked" | `kl`: "Please take a mic first"

### 4. Additional Audio Room XML Layouts Guaranteed Included (36 layouts preserved past top-75 cutoff)

#### res/layout/c4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="@dimen/io /* 28dp */"
    android:layout_height="@dimen/iz /* 30dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/i_ /* 26dp */"
      android:layout_height="@dimen/i_ /* 26dp */"
      android:layout_gravity="bottom|center_horizontal" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a7h"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_gravity="center_horizontal"
      android:contentDescription="@null" />
</FrameLayout>
```

#### res/layout/d0.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/dialog_audio_pk_invite_to_pk_0">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/l4 /* 58dp */"
      android:text="@string/de /* "Invite friends" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/a5d" />
  <ImageView
      android:id="@id/a5d"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_gravity="center"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toTopOf="@id/ok"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a5g"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_gravity="center"
      android:src="@mipmap/xv"
      app:layout_constraintCircle="@id/a5d" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/ok"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginBottom="@dimen/l6 /* 6dp */"
      app:fakeBoldText="true"
      app:layout_constraintBottom_toTopOf="@id/b71"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.PrettyIDView
      android:id="@id/b71"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:singleLine="true"
      android:layout_marginStart="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toTopOf="@id/bas"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:piv_noLevelColor="@color/a_2 /* #80FFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bas"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/hg /* 22dp */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingRight="@dimen/hg /* 22dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginBottom="@dimen/g5 /* 156dp */"
      android:paddingHorizontal="@dimen/hg /* 22dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/ig /* 27dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="bgo"
      app:solidColor="@color/a9v /* #1AFFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b0d"
      android:layout_width="0dp"
      android:layout_height="@dimen/kh /* 42dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/lm /* 75dp */"
      android:text="@string/dg /* "Reject" */"
      android:layout_marginStart="@dimen/hn /* 23dp */"
      app:d_radius="@dimen/ha /* 21dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b04"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a9w /* #26FFFFFF */"
      app:strikeColor="@color/a9x /* #33FFFFFF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b04"
      android:layout_width="0dp"
      android:layout_height="@dimen/kh /* 42dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/lm /* 75dp */"
      android:text="@string/dc /* "Agree" */"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      android:layout_marginEnd="@dimen/hn /* 23dp */"
      app:d_radius="@dimen/ha /* 21dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/b0d"
      app:solidColor="@color/a9u /* #CCFFFFFF */"
      app:strikeColor="@color/a9t /* #FFFFFFFF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/d4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:text="@string/dn /* "Matching..." */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/bb9" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bb9"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a_2 /* #80FFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/k_ /* 40dp */"
      android:text="@string/ed /* "Please wait in line." */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/ec" />
  <ImageView
      android:id="@id/ec"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toTopOf="@id/alm"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a1m"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:src="@mipmap/xv"
      app:layout_constraintCircle="@id/ec" />
  <TextView
      android:id="@id/alm"
      android:layout_width="@dimen/fm /* 136dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginBottom="@dimen/k_ /* 40dp */"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/p5"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <View
      android:id="@id/blank"
      android:layout_width="@dimen/k0 /* 375dp */"
      android:layout_height="@dimen/k0 /* 375dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/p5"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/lz /* 86dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      app:fakeBoldText="true"
      app:layout_constraintCircle="@id/blank" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/di.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:text="@string/de /* "Invite friends" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/bb9"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bb9"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a_2 /* #80FFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/kf /* 415dp */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/btn_back"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:src="@mipmap/ij"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/kf /* 415dp */"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/ei.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k0 /* 375dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:leftTopRadius="@dimen/g8 /* 16dp */"
      app:rightTopRadius="@dimen/g8 /* 16dp */"
      app:solidColor="@color/ak /* #FF000000 */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/h5 /* 20dp */"
      android:paddingBottom="@dimen/h5 /* 20dp */"
      android:text="@string/b1j /* "Default music" */"
      android:textDirection="locale"
      android:paddingVertical="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/kf"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:layout_margin="@dimen/h5 /* 20dp */"
      android:src="@mipmap/a4a"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/at3"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/ej.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/dc"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:paddingTop="@dimen/hu /* 24dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/b1k /* "Mode control" */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/hd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a4i"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      app:layout_constraintBottom_toBottomOf="@id/hd"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd"
      app:layout_constraintTop_toTopOf="@id/hd" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/agy"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/hd"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd"
      app:layout_constraintTop_toTopOf="@id/hd"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hd"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al0"
      app:layout_constraintEnd_toStartOf="@id/he"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al0"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1g /* "Default" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd" />
  <ImageView
      android:id="@id/a4j"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:src="@mipmap/a0o"
      app:layout_constraintBottom_toBottomOf="@id/he"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he"
      app:layout_constraintTop_toTopOf="@id/he" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/agz"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/he"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he"
      app:layout_constraintTop_toTopOf="@id/he"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/he"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al1"
      app:layout_constraintEnd_toStartOf="@id/hf"
      app:layout_constraintStart_toEndOf="@id/hd"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1h /* "Lyrical" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he" />
  <ImageView
      android:id="@id/a4k"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      app:layout_constraintBottom_toBottomOf="@id/hf"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf"
      app:layout_constraintTop_toTopOf="@id/hf" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ah0"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/hf"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf"
      app:layout_constraintTop_toTopOf="@id/hf"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hf"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al2"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/he"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1i /* "Rock" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_cancel"
      android:layout_width="132dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/kv /* 50dp */"
      android:text="@string/la /* "Cancel" */"
      android:textDirection="locale"
      app:d_radius="@dimen/i_ /* 26dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/kl"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/mv /* #FFF6F5F7 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/kl"
      android:layout_width="132dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:text="@string/os /* "Confirm" */"
      app:d_radius="@dimen/i_ /* 26dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/btn_cancel"
      app:layout_constraintTop_toTopOf="@id/btn_cancel"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/eo.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/asm"
    android:layout_width="@dimen/ip /* 280dp */"
    android:layout_height="wrap_content"
    android:gravity="center_horizontal"
    android:layout_gravity="center"
    android:orientation="vertical"
    android:background="@drawable/h8"
    android:minHeight="156dp">
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/eo /* 100dp */"
      android:layout_marginTop="@dimen/k_ /* 40dp */"
      android:src="@mipmap/a5i" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gg /* 17dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginTop="8dp"
      android:text="@string/bdw /* "Upload success" */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/nl /* #FFABB4BC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="8dp"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/bdx"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/je"
      android:layout_width="@dimen/f6 /* 120dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/iz /* 30dp */"
      android:text="@string/ajv /* "Confirm" */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</LinearLayout>
```

#### res/layout/g5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/fragment_audio_pk_create_pk_dialog_0">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      android:layout_marginTop="-16dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a5k"
      app:shapeAppearanceOverlay="@style/ub" />
  <ImageView
      android:id="@id/a5k"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:src="@mipmap/yh"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toTopOf="@id/b37"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/btn_close"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:padding="@dimen/k9 /* 4dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:src="@mipmap/ht"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2_"
      android:layout_width="@dimen/ll /* 74dp */"
      android:layout_height="@dimen/ll /* 74dp */"
      android:src="@mipmap/xj"
      android:layout_marginEnd="@dimen/iz /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/b39"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b37" />
  <TextView
      android:id="@id/b37"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      android:text="@string/e_ /* "ROOM CHALLENGE" */"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      app:layout_constraintBottom_toTopOf="@id/b38"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/b38"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/hu /* 24dp */"
      android:textStyle="bold|italic"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/h4 /* 2dp */"
      android:paddingRight="@dimen/h4 /* 2dp */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/k9 /* 4dp */"
      android:text="@string/ea /* "Fight for the Room" */"
      android:shadowColor="@color/dp /* #FF002DFB */"
      android:shadowRadius="10"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      android:paddingHorizontal="@dimen/h4 /* 2dp */"
      app:endColor="@color/dj /* #CCF8FAFF */"
      app:fakeBoldText="true"
      app:layout_constraintBottom_toTopOf="@id/b39"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani"
      app:startColor="@color/a9t /* #FFFFFFFF */" />
  <TextView
      android:id="@id/b39"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/io /* 28dp */"
      android:text="@string/eb /* "Invite another room and cheer for your own room" */"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      app:layout_constraintBottom_toTopOf="@id/aep"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani" />
  <View
      android:id="@id/aep"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/fc /* #FF3F569C */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num_1" />
  <View
      android:id="@id/aeq"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:background="@color/fc /* #FF3F569C */"
      app:layout_constraintBottom_toBottomOf="@id/aes"
      app:layout_constraintStart_toStartOf="@id/tv_num_title_2"
      app:layout_constraintTop_toTopOf="@id/aep" />
  <View
      android:id="@id/aer"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:background="@color/fc /* #FF3F569C */"
      app:layout_constraintBottom_toBottomOf="@id/aes"
      app:layout_constraintEnd_toEndOf="@id/tv_num_title_2"
      app:layout_constraintTop_toTopOf="@id/aep" />
  <TextView
      android:id="@id/tv_num_1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num_title_1"
      app:layout_constraintEnd_toStartOf="@id/tv_num_2"
      app:layout_constraintStart_toStartOf="ani" />
  <TextView
      android:id="@id/tv_num_2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/tv_num_title_2"
      app:layout_constraintEnd_toStartOf="@id/b8l"
      app:layout_constraintStart_toEndOf="@id/tv_num_1" />
  <TextView
      android:id="@id/b8l"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      android:layout_marginEnd="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/b8r"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_num_2" />
  <TextView
      android:id="@id/tv_num_title_1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/dq /* "Scores" */"
      android:singleLine="true"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toStartOf="@id/tv_num_title_2"
      app:layout_constraintStart_toStartOf="ani" />
  <TextView
      android:id="@id/tv_num_title_2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/dr /* "Matches" */"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toStartOf="@id/b8r"
      app:layout_constraintStart_toEndOf="@id/tv_num_title_1" />
  <TextView
      android:id="@id/b8r"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/ds /* "Win Rate" */"
      android:singleLine="true"
      android:layout_marginEnd="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_num_title_2" />
  <View
      android:id="@id/aes"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/fc /* #FF3F569C */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/g5" />
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/g5"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l4 /* 58dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      android:alpha="0.15"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/gi"
      app:solidColor="@color/h3 /* #FF9AAFF7 */" />
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/gi"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l4 /* 58dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:alpha="0.15"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/id"
      app:solidColor="@color/h3 /* #FF9AAFF7 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2d"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:src="@mipmap/ou"
      android:layout_marginEnd="@dimen/gg /* 17dp */"
      app:layout_constraintBottom_toBottomOf="@id/g5"
      app:layout_constraintEnd_toEndOf="@id/g5"
      app:layout_constraint
```

#### res/layout/g8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.dika.mobile.room.avroom.widget.room.RoomConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/nk"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/abg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="visible"
      android:src="@mipmap/la"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.ui.widget.AnimationPlayerView
      android:id="@id/do"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      android:contentDescription="@null"
      app:iconAsPlaceholder="true"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:loops="0"
      app:scaleType="vk" />
  <androidx.legacy.widget.Space
      android:id="@id/awg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.micro.AudioMicroView
      android:id="@id/aj3"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/ait"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.movie.YoutubeView
      android:id="@id/bhb"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bbk"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="end"
      android:paddingLeft="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ku /* 5dp */"
      android:alpha="0.4"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      android:paddingHorizontal="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/ku /* 5dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg"
      app:solidColor="@color/ar /* #66000000 */" />
  <com.dika.mobile.room.avroom.widget.bottom.AudioBottomView
      android:id="@id/iz"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l1 /* 55dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/a07"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal"
      app:layout_constraintGuide_percent="0.4" />
  <View
      android:id="@id/sp_msg_blank"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@color/pt /* #CCFA3C55 */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/a07" />
  <View
      android:id="@id/sp_msg_top"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      app:layout_constraintBottom_toBottomOf="@id/aj3"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.legacy.widget.Space
      android:id="@id/aw3"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/f6"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="b25"
      app:constraint_referenced_ids="sp_msg_blank,sp_msg_top" />
  <com.dika.mobile.room.avroom.widget.room.AudioRoomSlideLayout
      android:id="@id/avr"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:layout_marginTop="118dp"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.msg.MessageView
      android:id="@id/ait"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      android:layout_marginVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/aw3"
      app:layout_constraintTop_toBottomOf="@id/aj3" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/nl"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintTop_toTopOf="ani">
    <com.dika.mobile.room.avroom.widget.audioPk.AudioPkFloatView
        android:id="@id/e5"
        android:layout_width="@dimen/kv /* 50dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/ku /* 5dp */"
        android:scaleType="fitXY"
        android:contentDescription="@null"
        android:layout_marginEnd="@dimen/fy /* 15dp */"
        app:layout_constraintBottom_toTopOf="@id/agi"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.game.LudoGameFloatView
        android:id="@id/agi"
        android:layout_width="@dimen/l1 /* 55dp */"
        android:layout_height="@dimen/l1 /* 55dp */"
        android:padding="@dimen/ku /* 5dp */"
        android:visibility="gone"
        android:scaleType="fitXY"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/fy /* 15dp */"
        android:layout_marginEnd="@dimen/l6 /* 6dp */"
        app:layout_constraintBottom_toTopOf="@id/ag9"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView
        android:id="@id/ag9"
        android:layout_width="@dimen/l7 /* 60dp */"
        android:layout_height="@dimen/l7 /* 60dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ls /* 8dp */"
        app:layout_constraintBottom_toTopOf="@id/b2r"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView
        android:id="@id/b2r"
        android:layout_width="@dimen/lh /* 70dp */"
        android:layout_height="wrap_content"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/age"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView
        android:id="@id/age"
        android:layout_width="@dimen/lh /* 70dp */"
        android:layout_height="@dimen/lt /* 80dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/asc"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView
        android:id="@id/asc"
        android:layout_width="@dimen/la /* 64dp */"
        android:layout_height="@dimen/la /* 64dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/a3u"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager
        android:id="@id/a3u"
        android:layout_width="@dimen/kr /* 48dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/g8 /* 16dp */"
        app:bvp_indicator_radius="@dimen/ku /* 5dp */"
        app:bvp_indicator_slide_mode="bgl"
        app:bvp_indicator_style="nb"
        app:bvp_page_style="akg"
        app:bvp_scroll_duration="450"
        app:layout_constraintBottom_toTopOf="@id/a3y"
        app:layout_constraintEnd_toEndOf="ani" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/a3y"
        android:layout_width="@dimen/kr /* 48dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:src="@mipmap/ua"
        android:layout_marginEnd="@dimen/g8 /* 16dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintEnd_toEndOf="ani" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.dika.mobile.room.avroom.widget.audioPk.AudioPkPanelView
      android:id="@id/e6"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.msg.MessageOperationView
      android:id="@id/air"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.dika.mobile.room.avroom.widget.enter.ComingMsgView
      android:id="@id/nw"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_
```

#### res/layout/gr.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/fragment_layout_room_rank_list_0">
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kv /* 50dp */"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@color/a4m /* #FF7D53FF */"
      app:layout_constraintBottom_toTopOf="@id/ax9"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@mipmap/hh"
      android:visibility="gone"
      app:layout_constraintTop_toBottomOf="@id/blank_top" />
  <com.dika.mobile.ui.widget.RoomRankHeadView
      android:id="@id/a1g"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:id="@id/ax9"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:orientation="vertical"
      android:background="@color/a9t /* #FFFFFFFF */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/g0">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/i9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ku /* 5dp */">
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintDimensionRatio="328:580"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/d4 /* #1AAB92F7 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/icon"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:src="@mipmap/s2"
      app:layout_constraintBottom_toTopOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b1g"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      android:text="@string/awv /* "More themes" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/icon" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/j3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ku /* 5dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/abg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:padding="@dimen/em /* 1dp */"
      android:scaleType="fitXY"
      app:layout_constraintDimensionRatio="328:580"
      app:layout_constraintTop_toTopOf="ani"
      app:shapeAppearance="@style/ko"
      app:strokeColor="@color/a9t /* #FFFFFFFF */"
      app:strokeWidth="@dimen/h4 /* 2dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a_s"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/hu /* 24dp */"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:adjustViewBounds="true"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ac2"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:src="@mipmap/a59"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:drawablePadding="@dimen/iy /* 3dp */"
      android:drawableStart="@mipmap/s3"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/fp /* 14dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/bp /* #3315073F */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/m5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_apply_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/magic_indicator"
      app:leftTopRadius="@dimen/gm /* 18dp */"
      app:rightTopRadius="@dimen/gm /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aby"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:src="@mipmap/o7"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/magic_indicator"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/magic_indicator" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/magic_indicator"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/kv /* 50dp */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/jv /* 360dp */"
      android:layout_marginStart="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewpager"
      android:layout_width="match_parent"
      android:layout_height="@dimen/jv /* 360dp */"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/magic_indicator" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/m6.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_settings_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:leftTopRadius="@dimen/f5 /* 12dp */"
      app:rightTopRadius="@dimen/f5 /* 12dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:paddingTop="@dimen/io /* 28dp */"
      android:paddingBottom="@dimen/io /* 28dp */"
      android:layout_marginBottom="@dimen/lg /* 7dp */"
      android:text="@string/b6d /* "Setting" */"
      android:textDirection="locale"
      android:paddingVertical="@dimen/io /* 28dp */"
      app:layout_constraintBottom_toTopOf="@id/b3r" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kn /* 46dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/k6 /* 39dp */"
      android:layout_marginRight="@dimen/k6 /* 39dp */"
      android:layout_marginBottom="@dimen/io /* 28dp */"
      android:text="@string/b50 /* "Save" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/k6 /* 39dp */"
      app:d_radius="@dimen/ig /* 27dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abv"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/ob"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7a /* "4 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abv"
      app:layout_constraintEnd_toEndOf="@id/abv"
      app:layout_constraintStart_toStartOf="@id/abv" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abx"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/oh"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintEnd_toStartOf="@id/abw"
      app:layout_constraintStart_toEndOf="@id/abv" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_s"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7d /* "6 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abx"
      app:layout_constraintEnd_toEndOf="@id/abx"
      app:layout_constraintStart_toStartOf="@id/abx" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abw"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/oe"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintEnd_toEndOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_r"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7c /* "9 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abw"
      app:layout_constraintEnd_toEndOf="@id/abw"
      app:layout_constraintStart_toStartOf="@id/abw" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_t"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b3g /* "Room Seat" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/abv"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a9v"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/o5"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/b3u"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b3r" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3r"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginBottom="@dimen/ku /* 5dp */"
      android:text="@string/ei /* "Automatically Connect" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/b3u"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3u"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:layout_marginBottom="@dimen/kh /* 42dp */"
      android:text="@string/ba2 /* "The audience in your room can connect freely" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/k_ /* 40dp */"
      app:layout_constraintBottom_toTopOf="@id/b_t"
      app:layout_constraintEnd_toStartOf="@id/a9v"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/mc.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/layout_dialog_room_movie_list_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="538dp"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio=".66"
      app:leftTopRadius="@dimen/g8 /* 16dp */"
      app:rightTopRadius="@dimen/g8 /* 16dp */"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <TextView
      android:id="@id/b8j"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <ImageView
      android:id="@id/k0"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/tk"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/b8j"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b8j" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:orientation="vertical"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toTopOf="@id/ll"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b8j"
      app:layout_goneMarginBottom="@dimen/iz /* 30dp */">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ll"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/ju /* 36dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/i_ /* 26dp */"
      android:paddingRight="@dimen/i_ /* 26dp */"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/iz /* 30dp */"
      android:text="@string/b0q /* "upload" */"
      android:drawablePadding="@dimen/en /* 10dp */"
      android:drawableStart="@mipmap/o2"
      android:paddingHorizontal="@dimen/i_ /* 26dp */"
      app:d_radius="@dimen/ju /* 36dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/me.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/ho"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ho"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:src="@mipmap/tq"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/blank_top"
      app:layout_constraintDimensionRatio="375:96" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a95"
      android:layout_width="@dimen/kn /* 46dp */"
      android:layout_height="@dimen/kn /* 46dp */"
      android:padding="@dimen/ey /* 11dp */"
      android:layout_marginBottom="-10dp"
      android:src="@mipmap/tp"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/k9 /* 4dp */"
      app:layout_constraintBottom_toTopOf="@id/ho"
      app:layout_constraintEnd_toEndOf="ani" />
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="343:18"
      app:layout_constraintTop_toTopOf="@id/ay3" />
  <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
      android:id="@id/ay3"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/gv"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="375:368">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/atc"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:overScrollMode="never" />
  </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/mt.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/jf /* 33dp */"
    android:tag="layout/layout_mic_apply_tips_0">
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="0dp"
      android:layout_height="@dimen/jf /* 33dp */"
      app:drawableType="a0g"
      app:endColor="#ff922ce2"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftBottomRadius="@dimen/fy /* 15dp */"
      app:leftTopRadius="@dimen/fy /* 15dp */"
      app:startColor="#ffc44dfa" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bbc"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/ku /* 5dp */"
      android:text="@string/a73 /* "Living apply" */"
      android:layout_marginHorizontal="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:padding="@dimen/mc /* 0.5dp */"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:shapeAppearance="@style/km"
      app:strokeColor="@color/a9t /* #FFFFFFFF */"
      app:strokeWidth="@dimen/em /* 1dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/n3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lh /* 70dp */"
    android:paddingTop="@dimen/l6 /* 6dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/kc /* 41dp */"
      android:layout_height="@dimen/kc /* 41dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/av_"
      android:layout_width="@dimen/fp /* 14dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/b7s"
      app:layout_constraintEnd_toStartOf="@id/tv_reject"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b7s"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:padding="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/auc /* "Reject" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b4f"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b4f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/p7 /* "Connect" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/tv_cancel"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_cancel"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/la /* "Cancel" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/o3 /* #FFECECEC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/n4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lh /* 70dp */"
    android:orientation="vertical"
    android:paddingTop="@dimen/l6 /* 6dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/kc /* 41dp */"
      android:layout_height="@dimen/kc /* 41dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/av_"
      android:layout_width="@dimen/fp /* 14dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar" />
  <TextView
      android:id="@id/b7u"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/en /* 10dp */"
      android:layout_marginRight="@dimen/en /* 10dp */"
      android:singleLine="true"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b78"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b78"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="visible"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/a4x /* "Invite" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:layout_alignParentEnd="true"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b7b"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b7b"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <View
      android:id="@id/bez"
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/o3 /* #FFECECEC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/o7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <View
      android:id="@id/ang"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/at /* #99000000 */"
      android:focusable="true"
      android:clickable="true" />
  <FrameLayout
      android:id="@id/ox"
      android:layout_width="match_parent"
      android:layout_height="match_parent">
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/gw"
        android:layout_width="match_parent"
        android:layout_height="@dimen/la /* 64dp */"
        android:layout_gravity="top"
        app:angle="af"
        app:drawableType="a0g"
        app:endColor="@color/a8t /* #00000000 */"
        app:startColor="@color/at /* #99000000 */" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/gv"
        android:layout_width="match_parent"
        android:layout_height="@dimen/la /* 64dp */"
        android:layout_gravity="bottom"
        app:angle="g"
        app:drawableType="a0g"
        app:endColor="@color/a8t /* #00000000 */"
        app:startColor="@color/at /* #99000000 */" />
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="@dimen/f5 /* 12dp */"
        android:layout_marginEnd="@dimen/kj /* 44dp */">
      <com.dika.mobile.room.avroom.widget.rank.MarqueeTextView
          android:id="@id/tv_title"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textStyle="bold"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:ellipsize="marquee"
          android:layout_gravity="top"
          android:focusable="true"
          android:focusableInTouchMode="true"
          android:layout_marginTop="@dimen/ls /* 8dp */"
          android:text="DIKA"
          android:lines="1"
          android:singleLine="true"
          android:freezesText="true"
          android:marqueeRepeatLimit="-1"
          android:importantForAccessibility="no"
          android:textDirection="locale" />
    </FrameLayout>
    <LinearLayout
        android:id="@id/xu"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center"
        android:layout_gravity="center_vertical"
        android:orientation="vertical"
        android:visibility="gone">
      <ImageView
          android:id="@id/ic_hint"
          android:layout_width="@dimen/hu /* 24dp */"
          android:layout_height="@dimen/hu /* 24dp */"
          android:layout_gravity="center"
          android:src="@mipmap/nw" />
      <TextView
          android:id="@id/tv_hint"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/hk /* #FFBCB6B4 */"
          android:gravity="center"
          android:layout_marginLeft="@dimen/g8 /* 16dp */"
          android:layout_marginTop="@dimen/ls /* 8dp */"
          android:layout_marginRight="@dimen/g8 /* 16dp */"
          android:text="@string/b11 /* "Video loading timed out. Please disable your proxy settings." */"
          android:layout_marginHorizontal="@dimen/g8 /* 16dp */" />
    </LinearLayout>
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/ls"
        android:layout_width="@dimen/kh /* 42dp */"
        android:layout_height="@dimen/kh /* 42dp */"
        android:layout_gravity="center"
        android:visibility="invisible"
        android:clickable="true" />
    <LinearLayout
        android:id="@id/xc"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom"
        android:orientation="horizontal"
        android:layout_marginBottom="@dimen/m2 /* 9dp */">
      <com.dika.mobile.room.avroom.widget.movie.YoutubePlayerSeekbar
          android:id="@id/auz"
          android:layout_width="0dp"
          android:layout_height="wrap_content"
          android:layout_gravity="center"
          android:paddingLeft="@dimen/h4 /* 2dp */"
          android:paddingTop="@dimen/l6 /* 6dp */"
          android:paddingRight="@dimen/h4 /* 2dp */"
          android:paddingBottom="@dimen/l6 /* 6dp */"
          android:maxHeight="@dimen/h4 /* 2dp */"
          android:progressDrawable="@drawable/gz"
          android:minHeight="@dimen/h4 /* 2dp */"
          android:layout_weight="1"
          android:paddingHorizontal="@dimen/h4 /* 2dp */"
          android:paddingVertical="@dimen/l6 /* 6dp */" />
      <TextView
          android:id="@id/bas"
          android:layout_width="@dimen/l7 /* 60dp */"
          android:layout_height="@dimen/fy /* 15dp */"
          android:textSize="@dimen/ls /* 8dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:gravity="center_vertical"
          android:layout_gravity="center"
          android:autoSizeTextType="1"
          android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
          android:autoSizeMinTextSize="@dimen/l6 /* 6dp */"
          android:autoSizeMaxTextSize="@dimen/ls /* 8dp */" />
      <ImageView
          android:id="@id/lq"
          android:layout_width="@dimen/h5 /* 20dp */"
          android:layout_height="@dimen/h5 /* 20dp */"
          android:layout_gravity="center"
          android:padding="@dimen/k9 /* 4dp */"
          android:src="@mipmap/x5"
          android:layout_marginEnd="@dimen/f5 /* 12dp */" />
    </LinearLayout>
    <androidx.appcompat.widget.AppCompatSeekBar
        android:id="@id/bfr"
        style="@style/hz"
        android:layout_width="@dimen/eo /* 100dp */"
        android:layout_height="@dimen/iz /* 30dp */"
        android:layout_gravity="end|bottom"
        android:focusable="true"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/lh /* 70dp */"
        android:maxHeight="@dimen/h4 /* 2dp */"
        android:max="100"
        android:progress="60"
        android:progressDrawable="@drawable/gz"
        android:minHeight="@dimen/h4 /* 2dp */"
        android:thumb="@mipmap/o1"
        android:thumbOffset="0dp"
        android:layout_weight="1"
        android:rotation="270"
        android:layout_marginEnd="-27dp" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/ke"
        android:layout_width="@dimen/h5 /* 20dp */"
        android:layout_height="@dimen/h5 /* 20dp */"
        android:layout_gravity="end|top"
        android:layout_marginTop="@dimen/ls /* 8dp */"
        android:src="@mipmap/ny"
        android:layout_marginEnd="@dimen/f5 /* 12dp */" />
    <com.dika.mobile.ui.widget.OrbitLoadingView
        android:id="@id/a3a"
        android:layout_width="@dimen/lt /* 80dp */"
        android:layout_height="@dimen/lt /* 80dp */"
        android:layout_gravity="center"
        android:visibility="gone"
        app:olv_color="@color/a9t /* #FFFFFFFF */"
        app:olv_size="40dp"
        app:olv_speed="1500" />
  </FrameLayout>
  <com.dika.mobile.room.avroom.widget.movie.YoutubePlayerProgressbar
      android:id="@id/apd"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:layout_gravity="bottom"
      android:alpha="0" />
</FrameLayout>
```

#### res/layout/q8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:alpha="0.3"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="a0g"
      app:endColor="@color/f5 /* #FF3356DF */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:startColor="@color/ht /* #FFC33D47 */" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginLeft="@dimen/ls /* 8dp */"
      android:layout_marginRight="@dimen/ls /* 8dp */"
      android:minHeight="@dimen/kh /* 42dp */"
      android:text="@string/do /* "%1$s has initiated a PK.\nLet's join the PK!" */"
      android:layout_marginHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:layout_constraintEnd_toStartOf="@id/kd"
      app:layout_constraintStart_toEndOf="@id/bdb"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/bdb"
      android:layout_width="@dimen/ja /* 32dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_gravity="center"
      android:scaleType="centerCrop"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <ImageView
      android:id="@id/bdf"
      android:layout_width="@dimen/ja /* 32dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_gravity="center"
      android:src="@mipmap/xv"
      android:scaleType="centerCrop"
      app:layout_constraintCircle="@id/bdb" />
  <ImageView
      android:id="@id/kd"
      android:layout_width="@dimen/kr /* 48dp */"
      android:layout_height="@dimen/h5 /* 20dp */"
      android:layout_gravity="center"
      android:src="@mipmap/i1"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/q9.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ls /* 8dp */">
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:text="@string/d3 /* "PK" */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <TextView
      android:id="@id/ba8"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_reward_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/li /* #FFFFE181 */"
      android:text="@string/du /* "points+" */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/ba8" />
  <TextView
      android:id="@id/tv_point"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/li /* #FFFFE181 */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/tv_reward_title" />
  <ImageView
      android:id="@id/a5n"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      android:layout_gravity="center"
      android:src="@mipmap/a6b"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/adu"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/adu" />
  <com.dika.mobile.room.avroom.widget.audioPk.AudioPkProgressBarLayout
      android:id="@id/adu"
      android:layout_width="@dimen/fd /* 128dp */"
      android:layout_height="@dimen/fy /* 15dp */"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:common_pb_height="15dp"
      app:layout_constraintStart_toEndOf="@id/a5n"
      app:layout_constraintTop_toBottomOf="@id/tv_title"
      app:showNum="true" />
  <ImageView
      android:id="@id/a5m"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      android:layout_gravity="center"
      android:src="@mipmap/a6b"
      android:scaleType="centerCrop"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintStart_toEndOf="@id/adu"
      app:layout_constraintTop_toTopOf="@id/a5n" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/q_.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <com.tongdaxing.erban.libcommon.widget.EmojiNickNameView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/yl /* 14sp */"
      android:textStyle="bold"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:lineSpacingExtra="@dimen/em /* 1dp */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/ls /* 8dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a_e"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/k9 /* 4dp */" />
</LinearLayout>
```

#### res/layout/qa.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="@mipmap/d_"
    android:paddingLeft="@dimen/en /* 10dp */"
    android:paddingRight="@dimen/en /* 10dp */"
    android:paddingHorizontal="@dimen/en /* 10dp */">
  <TextView
      android:id="@id/tv_content"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:text="1111111111111111111"
      android:layout_marginEnd="@dimen/lm /* 75dp */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/icon"
      android:layout_width="@dimen/lc /* 66dp */"
      android:layout_height="@dimen/lc /* 66dp */"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:src="@mipmap/a10"
      android:layout_marginVertical="@dimen/h4 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

#### res/layout/qb.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.juxiao.androidx.widget.EmojiTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/tv_content"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textSize="@dimen/yk /* 12sp */"
    android:textStyle="bold"
    android:textColor="@color/hb /* #FFFFA8A8 */"
    android:padding="@dimen/ls /* 8dp */"
    android:lineSpacingExtra="@dimen/em /* 1dp */"
    android:textDirection="locale" />
```


## res/values/strings.xml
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
  <string name="mi">Go to the bag to check</string>
  <string name="mj">Charm</string>
  <string name="mk">Join</string>
  <string name="ml">Charm</string>
  <string name="mm">Charm Rankings</string>
  <string name="mn">Receive gifts pk</string>
  <string name="mo">Receive gifts pk result：%d</string>
  <string name="mp">Failed to enter chat room, please try again</string>
  <string name="mq">Chat Now</string>
  <string name="mr">Chat</string>
  <string name="ms">Chat information</string>
  <string name="mt">The picture review failed,please upload another picture.</string>
  <string name="mu">Check in</string>
  <string name="mv">Successful binding to the Inviter</string>
  <string name="mw">Child Safety Policy</string>
  <string name="mx">Chip text</string>
  <string name="my">Choose avatar</string>
  <string name="mz">Choose your birthday</string>
  <string name="n0">Choose gender</string>
  <string name="n1">Please select the withdrawal amount</string>
  <string name="n2">Choose</string>
  <string name="n3">Choose from a mobile photo album</string>
  <string name="n4">ckwahdrccynbbxml</string>
  <string name="n5">Classic 1</string>
  <string name="n6">Classic 2</string>
  <string name="n7">Classic 3</string>
  <string name="n8">Empty</string>
  <string name="n9">Are you sure clear the Charisma?</string>
  <string name="n_">Reset Charisma</string>
  <string name="na">Clear text</string>
  <string name="nb">Are you sure to clear all viewing history?</string>
  <string name="nc">Clear</string>
  <string name="nd">Tap to enter room</string>
  <string name="ne">Click or drop down to try to refresh</string>
  <string name="nf">Click to refresh</string>
  <string name="ng">Click to set</string>
  <string name="nh">Click test drive</string>
  <string name="ni">Coins, go to view!</string>
  <string name="nj">Click to use</string>
  <string name="nk">Close</string>
  <string name="nl">Close Effect</string>
  <string name="nm">Close big battle</string>
  <string name="nn">OFF</string>
  <string name="no">Close</string>
  <string name="np"> Closed the chat in the room</string>
  <string name="nq">Paper</string>
  <string name="nr">sqkmeppmrdljwjls</string>
  <string name="ns">Coins</string>
  <string name="nt">coins back in lucky gift event</string>
  <string name="com.google.firebase.crashlytics.mapping_file_id">4936c6d3e107443bbcef4f8419650875</string>
  <string name="nu">repositories {\n  system: GIT\n  local_root_path: &quot;$PROJECT_DIR&quot;\n  revision: &quot;52225c75af083d0338d1ebc026f29df38ef6c72b&quot;\n}\n</string>
  <string name="nx">You are connecting with the host</string>
  <string name="ny">Cancel</string>
  <string name="nz">Enable</string>
  <string name="o0">%1$s won't work unless you enable Google Play services.</string>
  <string name="o1">Enable Google Play services</string>
  <string name="o2">Install</string>
  <string name="o3">%1$s won't run without Google Play services, which are missing from your device.</string>
  <string name="o4">Get Google Play services</string>
  <string name="o5">Google Play services availability</string>
  <string name="o6">Google Play services error</string>
  <string name="o7">%1$s is having trouble with Google Play services. Please try again.</string>
  <string name="o8">%1$s won't run without Google Play services, which are not supported by your device.</string>
  <string name="o9">Update</string>
  <string name="o_">%1$s won't run unless you update Google Play services.</string>
  <string name="oa">Update Google Play services</string>
  <string name="ob">%1$s won't run without Google Play services, which are currently updating.</string>
  <string name="oc">New version of Google Play services needed. It will update itself shortly.</string>
  <string name="od">Open on phone</string>
  <string name="oe">cancel share</string>
  <string name="of">Dika Voice dating match CP，we have whatever you want。</string>
  <string name="og">share failed, try again</string>
  <string name="oh">share success</string>
  <string name="oi">Dika, Voice dating</string>
  <string name="oj">Sign in</string>
  <string name="ok">Sign in with Google</string>
  <string name="ol">complemented</string>
  <string name="om">Completed</string>
  <string name="on">Completion information failed, please try again later!</string>
  <string name="oo">Complete loading</string>
  <string name="op">complete information</string>
  <string name="os">Confirm</string>
  <string name="ou">Enter your password again</string>
  <string name="ow">Confirm</string>
  <string name="ox">Exiting the PK game early will be judged as a failure. Are you sure to exit?</string>
  <string name="oy">Are you sure want to cancel the pk match?</string>
  <string name="oz">Are you sure you want to delete the selected photos?</string>
  <string name="p0">to verify</string>
  <string name="p1">Congratulations！</string>
  <string name="p2">Congratulations on becoming an explorer</string>
  <string name="p3">Congratulations on getting</string>
  <string name="p4">congratulations to get\n%d times coins back.</string>
  <string name="p5">Congratulations the host：</string>
  <string name="p6">Congratulations</string>
  <string name="p7">Connect</string>
  <string name="p8">Connection failed</string>
  <string name="p9">Guest living</string>
  <string name="p_">Cannot jump to the room when connecting with the host</string>
  <string name="pa">Unable to connect to video device, please try again later</string>
  <string name="pb">Connecting…</string>
  <string name="pc">is Living</string>
  <string name="pe">Consumption fails because it is not its own good</string>
  <string name="pf">Select contact</string>
  <string name="pg">Arabic:</string>
  <string name="ph">English:</string>
  <string name="pi">Please kindly contact us via Whatsapp</string>
  <string name="pj">continue_to</string>
  <string name="pk">Rebuy</string>
  <string name="pl">Contribution list</string>
  <string name="pm">Contribution list</string>
  <string name="pn">Room contribution list</string>
  <string name="po">Copy</string>
  <string name="pp">Link copied to clipboard</string>
  <string name="pq">%sD</string>
  <string name="pr">%sH</string>
  <string name="ps">%sM</string>
  <string name="pt">%sS</string>
  <string name="pu">Country/Region</string>
  <string name="pv">Country/Region:</string>
  <string name="pw">Hot</string>
  <string name="px">Please select your country or region, if you need to modify</string>
  <string name="py">your edit have reach the limits,modify again in %s days</string>
  <string name="pz">Are you sure you want to edit country or territory information? can be modify once in 15 days</string>
  <string name="q0">vhnmcwpnbnojxmvf</string>
  <string name="q1">You don't have a CP yet, go to send gifts and bind it.</string>
  <string name="q2">unbind</string>
  <string name="q3">CP List</string>
  <string name="q4">Cancel Topping</string>
  <string name="q5">Are you sure you want to remove %s from the top?</string>
  <string name="q6">Cancel Top CP</string>
  <string name="q7">Topping</string>
  <string name="q8">Are you sure you want to place %s at the top?</string>
  <string name="q9">Top CP</string>
  <string name="q_">Newest</string>
  <string name="qa">CP Rank</string>
  <string name="qb">Create</string>
  <string name="qc">Create an advanced group</string>
  <string name="qd">Start Room Lucky Bag</string>
  <string name="qe">Create my room</string>
  <string name="qf">Hurry to create your own room.</string>
  <string name="qg">Create group</string>
  <string name="qh">Creation failed</string>
  <string name="qi">Created successfully</string>
  <string name="qj">Create</string>
  <string name="qk">Created</string>
  <string name="ql">Crop</string>
  <string name="qm">You have been put down</string>
  <string name="qn">Coins back：</string>
  <string name="qo">Apply:%d</string>
  <string name="qp">Current is on free mic mode，you can click the up mic freely</string>
  <string name="qq">Top 1</string>
  <string name="qr">Connecting to the microphone, operation failed</string>
  <string name="qs">Sorry,because it is currently in pk,the linking microphone function cannot be used !</string>
  <string name="qt">Currently in pk ,the room charging mode cannot be turned on!</string>
  <string name="qu">Locking the room, operation failed</string>
  <string name="qv">There are no gift records yet.</string>
  <string name="qw">Current is freely on up mic mode</string>
  <string name="qx">Current is up mic mode non free</string>
  <string name="qy">The user is not on the mic and you cannot give gifts</string>
  <string name="qz">Customize</string>
  <string name="r0">Customize theme</string>
  <string name="r1">Invite you to the host's room</string>
  <string name="r2">Custom message</string>
  <string name="r3">Daily</string>
  <string name="r4">Daily check in</string>
  <string name="r5">Dance</string>
  <string name="r6">Error getting data, please click retry</string>
  <string name="r7">Data error</string>
  <string name="r8">Choose date</string>
  <string name="r9">One day</string>
  <string name="r_">Default</string>
  <string name="ra">Title</string>
  <string name="rb">8 seats</string>
  <string name="default_web_client_id">368385853583-2927b6l3kb1n97lh56d9e9ouj2slq672.apps.googleusercontent.com</string>
  <string name="rc">Are you sure want to delete the room member ?</string>
  <string name="rd">Do you want to delete the room administrator?</string>
  <string name="re">Delete member successfully</string>
  <string name="rf">Do you want to delete the room member?</string>
  <string name="rg">Do you want to delete user application message?</string>
  <string name="rh">Delete failed, Error code:</string>
  <string name="ri">Delete</string>
  <string name="rj">Delete the chat (Server Only)</string>
  <string name="rk">Delete Success</string>
  <string name="rl">All the guests on the mic</string>
  <string name="rm">Notice</string>
  <string name="rn">Fans：%d</string>
  <string name="ro">Report</string>
  <string name="rp">Diamond balance:</string>
  <string name="rq">Diamonds can be used to exchange coins or withdraw cash</string>
  <string name="rr">Login Dika web</string>
  <string name="rs">Dika Rank</string>
  <string name="rt">Disagree</string>
  <string name="ru">Dissolve the group</string>
  <string name="rv">Dissolving group failed</string>
  <string name="rw">Group has been dissolved</string>
  <string name="rx">Next rank %d</string>
  <string name="ry">You don't have VIP\n VIP is a symbol of the noble status in this room</string>
  <string name="rz">Member</string>
  <string name="s0">(Divided into %s gold coins today)</string>
  <string name="s1">Inviting Friends to Register and Recharge</string>
  <string name="s2">Verification code not received</string>
  <string name="s3">times coins back and get</string>
  <string name="s4">leave the mic</string>
  <string name="s5">Download successful</string>
  <string name="s6">Image download failed</string>
  <string name="s7">%1$s（%2$s/%3$s）</string>
  <string name="s8">Downloading video</string>
  <string name="s9">Download video failed, please try again</string>
  <string name="s_">Long press, drag and drop to reorder picture, and the first picture will serve as your background wall picture</string>
  <string name="sa">Activity</string>
  <string name="sb">Grade</string>
  <string name="sc">Mall</string>
  <string name="sd">Previewing</string>
  <string name="se">Swipe to preview more</string>
  <string name="sf">Hello!</string>
  <string name="sg">Nice to meet you!</string>
  <string name="sh">Cosmetic items can be purchased from the Store or obtained by participating in activities.</string>
  <string name="si">Specific cosmetic items obtained through activities cannot be purchased or renewed in the Store; they can only be obtained by participating in the relevant activities.</string>
  <string name="sj">Wealth Level required for some items.</string>
  <string name="sk">You can view and equip the cosmetic items you own on the Inventory page.</string>
  <string name="sl">Entry effects</string>
  <string name="sm">Floating homepage</string>
  <string name="sn">Chat bubbles</string>
  <string name="so">Theme UI</string>
  <string name="sp">Profile decoration</string>
  <string name="sq">Homepage Decoration</string>
  <string name="sr">Microphone Sound Wave</string>
  <string name="ss">Success!</string>
  <string name="st">Edit</string>
  <string name="su">Edit greeting</string>
  <string name="sv">You haven't uploaded photos yet…</string>
  <string name="sw">Edit entry notice from here</string>
  <string name="sx">0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~`!@#$^*()-_+=&gt;,.&gt;?/;:'</string>
  <string name="sy">Edit</string>
  <string name="sz">%1s%2s</string>
  <string name="t0">%1s * %2s days</string>
  <string name="t1">%s gold coins</string>
  <string name="t3">Leave the mic</string>
  <string name="t4">You have been picked up by the homeowner or administrator, but the microphone is not turned on. If you need to talk, please turn on the microphone.</string>
  <string name="t6">Text display not supported</string>
  <string name="t8">Haven't watched the live broadcast recently</string>
  <string name="t9">End broadcast</string>
  <string name="t_">End broadcast?</string>
  <string name="ta">Confirm</string>
  <string name="tb">Confirm binding</string>
  <string name="tc">Confirm purchase</string>
  <string name="td">Are you sure to purchase %1s %2s days?</string>
  <string name="te">Confirm to Unfollow？</string>
  <string name="tf">Confirm replacement</string>
  <string name="tg">Confirm</string>
  <string name="th">Are you sure you want to renew %1s %2s days?</string>
  <string name="ti">Enter my room</string>
  <string name="tj">Enter Room</string>
  <string name="tk">Enter room…</string>
  <string name="tl">tips: The user can see this tip after entering the room</string>
  <string name="tm">Room tips</string>
  <string name="tn">Enter the agency</string>
  <string name="to">Entering room…</string>
  <string name="tp">Error</string>
  <string name="tq">Unfortunately, no explosion</string>
  <string name="tr">Tips: After 5 errors are entered every day, the system will stop your redemption code recharge function on the same day.</string>
  <string name="ts">Redemption details</string>
  <string name="tt">Transaction Failed</string>
  <string name="tu">Balance</string>
  <string name="tv">Please bind the phone first</string>
  <string name="tw">Confirm exchange</string>
  <string name="tx">Please enter the number of diamonds redeemed</string>
  <string name="ty">The number of diamonds is less than the amount</string>
  <string name="tz">Please enter the number of diamonds to redeem</string>
  <string name="u0">The redeemed diamond must be an integer multiple of 10.</string>
  <string name="u1">Loading</string>
  <string name="u2">0</string>
  <string name="u3">Exchange success</string>
  <string name="u4">Diamonds can be exchanged for gold coins, the exchange ratio: 10 diamonds = 10 gold coins, The number of diamonds must be an integer multiple of 10.</string>
  <string name="u5">Redeem Gold coins</string>
  <string name="u6">Exit live</string>
  <string name="u7">Exit</string>
  <string name="u8">Exit the room</string>
  <string name="u9">Show dropdown menu</string>
  <string name="u_">com.google.android.material.transformation.FabTransformationScrimBehavior</string>
  <string name="ua">com.google.android.material.transformation.FabTransformationSheetBehavior</string>
  <string name="ub">This sticker effect is temporarily unavailable.</string>
  <string name="uc">Punishment period, stickers disabled</string>
  <string name="ud">SVIP2 and above can use</string>
  <string name="ue">Exclusive SVIP stickers unlocked</string>
  <string name="facebook">Facebook</string>
  <string name="uf">Beauty plugin loading (%1$s%%).</string>
  <string name="ug">Failed to find opponent, please try again later</string>
  <string name="uh">Copy link</string>
  <string name="ui">Open in browser</string>
  <string name="uj">Share link</string>
  <string name="uk">Join this Guild</string>
  <string name="ul">You do not belong in any Guild yet, hurry and join a Guild!</string>
  <string name="um">No Guilds created yet</string>
  <string name="un">Guild</string>
  <string name="uo">Fans</string>
  <string name="up">Invitation</string>
  <string name="uq">New fans</string>
  <string name="ur">Miscellaneous</string>
  <string name="us">%s Coins</string>
  <string name="ut">Feedback content</string>
  <string name="uu">Please describe your problem and situation in detail, thank you for your valuable comments..</string>
  <string name="uv">jshdmnvdxraayeqi</string>
  <string name="uw">lqlndvzoqoqenltd</string>
  <string name="ux">Female</string>
  <string name="uy">File</string>
  <string name="uz">Downloaded</string>
  <string name="v0">Undownload</string>
  <string name="v1">Fill in the basic information</string>
  <string name="v4">Discover new versions</string>
  <string name="v5">Discover</string>
  <string name="v6">Server Broadcast</string>
  <string name="v7">Not found yet</string>
  <string name="v8">Record</string>
  <string name="v9">'s room</string>
  <string name="v_">All</string>
  <string name="va">Game</string>
  <string name="vb">Star Gift</string>
  <string name="vc">Lucky Bags</string>
  <string name="vd">Lucky Gift</string>
  <string name="ve">Bomb</string>
  <string name="vf">Lucky Box</string>
  <string name="vg">Big Gift</string>
  <string name="vh">Event</string>
  <string name="vi">get</string>
  <string name="vj">in</string>
  <string name="vk">more&gt;&gt;</string>
  <string name="vl">Enter&gt;&gt;</string>
  <string name="vm">No activity at the moment</string>
  <string name="vn">send</string>
  <string name="vo">Expired</string>
  <string name="vp">In Progress</string>
  <string name="vq">Permanent</string>
  <string name="vr">Limited</string>
  <string name="vs">Permanent event</string>
  <string name="vt">Limited-time event</string>
  <string name="vu">Finish</string>
  <string name="firebase_database_url">https://dika-eee6a-default-rtdb.firebaseio.com</string>
  <string name="vv">Recharge discount</string>
  <string name="vw">First Pay Reward</string>
  <string name="vy">Follow into the room</string>
  <string name="vz">You haven't follow the room yet~</string>
  <string name="w0">Following</string>
  <string name="w1">for getting</string>
  <string name="w2">Mute Mic</string>
  <string name="w3">Forget password</string>
  <string name="w4">Forward to one</string>
  <string name="w5">Forward to group</string>
  <string name="w6">Insufficient free times, please complete the task first</string>
  <string name="w7">friday</string>
  <string name="w8">Friend</string>
  <string name="w9">%s's best friend application</string>
  <string name="w_">Friend verification</string>
  <string name="wa">(After turning this feature on, only friends can chat with you)</string>
  <string name="wd">galery invalid</string>
  <string name="we">Game</string>
  <string name="wf">Fruit Loops</string>
  <string name="wg">Congratulations</string>
  <string name="wh">get %s</string>
  <string name="wi">win %s coins</string>
  <string name="wj">Season Active</string>
  <string name="wk">Welcome to the game, go and start your jorney now~</string>
  <string name="wl">1.Fruit Loops Rank shows the total coins won by users, and arranged from high to low.\n2. If two users break the same record, the user with higher ranking in the Wealth List will become the record holder.</string>
  <string name="wm">1.Teen Patti Rank shows the total coins won by users, and arranged from high to low.\n2.If two users break the same record, the user with higher ranking in the Wealth List will become the record holder.</string>
  <string name="wn">1.The ranking list shows the highest record of coins-earning in a single game.\n2.If two user 
```
