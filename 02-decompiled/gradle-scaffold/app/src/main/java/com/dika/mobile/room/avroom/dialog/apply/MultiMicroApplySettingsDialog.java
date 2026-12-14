package com.dika.mobile.room.avroom.dialog.apply;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.LayoutDialogMultiMicroSettingsBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomVideoMultiModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomVideoMultiModelView;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٢١١.C٣٥١٠;
import p٢٨٤.AbstractC٣٨٦٨;
import अईय़ल.ॺलऎऑ;

@CreatePresenter(RoomVideoMultiModelPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplySettingsDialog, multiMicroApplySettingsDialog
 */
public final class MultiMicroApplySettingsDialog extends AbstractKeyEventCallbackC١٤٤٤<IRoomVideoMultiModelView, RoomVideoMultiModelPresenter> implements IRoomVideoMultiModelView {

    public static final C٣٥١٠ f٤٤٢٥;

    public static final /* synthetic */ ऴइवम[] f٤٤٢٦;

    public boolean f٤٤٢٩;

    public boolean f٤٤٣١;

    public final षग़य़ख f٤٤٣٠ = new षग़य़ख(LayoutDialogMultiMicroSettingsBinding.class, this);

    public int f٤٤٢٧ = 4;

    public int f٤٤٢٨ = 4;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MultiMicroApplySettingsDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiMicroSettingsBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٢٦ = new ऴइवम[]{propertyReference1Impl};
        f٤٤٢٥ = new C٣٥١٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.m6;
    }

    public final void initiate() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            dismiss();
            return;
        }
        boolean zIsFreeMicroState = currentRoomInfo.isFreeMicroState();
        this.f٤٤٣١ = zIsFreeMicroState;
        this.f٤٤٢٩ = zIsFreeMicroState;
        m٤٢٥٢().ivFreeMicroSwitch.setImageResource(this.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
        this.f٤٤٢٧ = currentRoomInfo.getSeats();
        this.f٤٤٢٨ = currentRoomInfo.getSeats();
        int seats = currentRoomInfo.getSeats();
        if (seats == 4) {
            m٤٢٥٠(m٤٢٥٢().ivSeatFour, m٤٢٥٢().tvSeatFourName, R.mipmap.oa);
            return;
        }
        if (seats == 6) {
            m٤٢٥٠(m٤٢٥٢().ivSeatFour, m٤٢٥٢().tvSeatFourName, R.mipmap.oa);
            m٤٢٥٠(m٤٢٥٢().ivSeatSix, m٤٢٥٢().tvSeatSixName, R.mipmap.og);
        } else {
            if (seats != 9) {
                return;
            }
            m٤٢٥٠(m٤٢٥٢().ivSeatFour, m٤٢٥٢().tvSeatFourName, R.mipmap.oa);
            m٤٢٥٠(m٤٢٥٢().ivSeatSix, m٤٢٥٢().tvSeatSixName, R.mipmap.og);
            m٤٢٥٠(m٤٢٥٢().ivSeatNine, m٤٢٥٢().tvSeatNineName, R.mipmap.od);
        }
    }

    public final void onSetListener() {
        final int i = 0;
        m٤٢٥٢().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final ?? r6 = this.f١٢٨٣٣;
                switch (i) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i2 = r6.f٤٤٢٨;
                        final int i3 = r6.f٤٤٢٧;
                        if (i2 != i3 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i2 == i3) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i3, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i3)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i3, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m٤٢٥٢().ivSeatsSettingsClose.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i2) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i3 = r6.f٤٤٢٨;
                        final int i4 = r6.f٤٤٢٧;
                        if (i3 != i4 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i3 == i4) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i4, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i4)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i4, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        m٤٢٥٢().ivFreeMicroSwitch.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i3) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i4 = r6.f٤٤٢٨;
                        final int i5 = r6.f٤٤٢٧;
                        if (i4 != i5 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i4 == i5) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i5, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i5)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i5, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        m٤٢٥٢().ivSeatFour.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i4) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i5 = r6.f٤٤٢٨;
                        final int i6 = r6.f٤٤٢٧;
                        if (i5 != i6 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i5 == i6) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i6, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i6)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i6, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i5 = 4;
        m٤٢٥٢().ivSeatSix.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i5) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i6 = r6.f٤٤٢٨;
                        final int i7 = r6.f٤٤٢٧;
                        if (i6 != i7 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i6 == i7) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i7, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i7)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i7, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i6 = 5;
        m٤٢٥٢().ivSeatNine.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i6) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i7 = r6.f٤٤٢٨;
                        final int i8 = r6.f٤٤٢٧;
                        if (i7 != i8 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i7 == i8) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i8, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i8)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i8, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
        final int i7 = 6;
        m٤٢٥٢().dtSave.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.अधबह

            public final /* synthetic */ MultiMicroApplySettingsDialog f١٢٨٣٣;

            {
                this.f١٢٨٣٣ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) {
                final MultiMicroApplySettingsDialog r6 = this.f١٢٨٣٣;
                switch (i7) {
                    case 0:
                        C٣٥١٠ r0 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 1:
                        C٣٥١٠ r1 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.dismiss();
                        break;
                    case 2:
                        r6.f٤٤٢٩ = !r6.f٤٤٢٩;
                        r6.m٤٢٥٢().ivFreeMicroSwitch.setImageResource(r6.f٤٤٢٩ ? R.mipmap.o6 : R.mipmap.o5);
                        break;
                    case 3:
                        C٣٥١٠ r2 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(4);
                        break;
                    case 4:
                        C٣٥١٠ r3 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(6);
                        break;
                    case 5:
                        C٣٥١٠ r4 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                        r6.m٤٢٥٣(9);
                        break;
                    default:
                        int i8 = r6.f٤٤٢٨;
                        final int i9 = r6.f٤٤٢٧;
                        if (i8 != i9 || r6.f٤٤٣١ != r6.f٤٤٢٩) {
                            final boolean z = r6.f٤٤٢٩;
                            if (i8 == i9) {
                                r6.getDialogManager().अधबह();
                                ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r6).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i9, z);
                            } else {
                                r6.getDialogManager().ऍरछय(r6.getString(R.string.changed_multi_seats_count_tips, Integer.valueOf(i9)), false, new ॺलऎऑ() { // from class: ऱॴषड.छऎएध
                                    public final void m١٠٣٤٣() {
                                        C٣٥١٠ r5 = MultiMicroApplySettingsDialog.f٤٤٢٥;
                                        MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = r6;
                                        multiMicroApplySettingsDialog.getDialogManager().अधबह();
                                        ((com.tongdaxing.erban.libcommon.base.षग़य़ख) multiMicroApplySettingsDialog).ॿशऔठ.ओथऱछ().changeMultiVideoRoomMode(i9, z);
                                    }
                                });
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void m٤٢٥٠(AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, int i) {
        if (appCompatImageView != null) {
            appCompatImageView.setClickable(false);
        }
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(AbstractC٣٨٦٨.getColor(this.f٤١٧٩, R.color.nw));
        }
    }

    public final void m٤٢٥١() {
        int i = this.f٤٤٢٨;
        if (i == 4) {
            m٤٢٥٢().ivSeatSix.setImageResource(this.f٤٤٢٧ == 6 ? R.mipmap.oi : R.mipmap.oh);
            m٤٢٥٢().tvSeatSixName.setTextColor(AbstractC٣٨٦٨.getColor(this.f٤١٧٩, this.f٤٤٢٧ == 6 ? R.color.cm : R.color.np));
            m٤٢٥٢().ivSeatNine.setImageResource(this.f٤٤٢٧ == 9 ? R.mipmap.of : R.mipmap.oe);
            m٤٢٥٢().tvSeatNineName.setTextColor(AbstractC٣٨٦٨.getColor(this.f٤١٧٩, this.f٤٤٢٧ == 9 ? R.color.cm : R.color.np));
            return;
        }
        if (i == 6) {
            m٤٢٥٢().ivSeatNine.setImageResource(this.f٤٤٢٧ == 9 ? R.mipmap.of : R.mipmap.oe);
            m٤٢٥٢().tvSeatNineName.setTextColor(AbstractC٣٨٦٨.getColor(this.f٤١٧٩, this.f٤٤٢٧ == 9 ? R.color.cm : R.color.np));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayoutDialogMultiMicroSettingsBinding m٤٢٥٢() {
        return this.f٤٤٣٠.ओथऱछ(this, f٤٤٢٦[0]);
    }

    public final void m٤٢٥٣(int i) {
        if (this.f٤٤٢٧ == i) {
            return;
        }
        this.f٤٤٢٧ = i;
        if (i == 4) {
            m٤٢٥١();
        } else if (i == 6) {
            m٤٢٥١();
        } else {
            if (i != 9) {
                return;
            }
            m٤٢٥١();
        }
    }
}