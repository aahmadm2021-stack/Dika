package com.dika.mobile.ui.example.lazyFragment;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC٠٦٨٣;
import androidx.work.impl.model.C١٠٥٨;
import com.dika.mobile.ui.me.user.activity.C١٦٦٠;
import com.tongdaxing.erban.databinding.ActivityDebugLazyFragmentBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٦١.C٣٢٢١;
import p١٦١.C٣٢٢٣;
import p١٧٨.C٣٣١٢;
import p٣١٤.C٤٠٨٩;
import औठशन.ओथऱछ;
import लनघय.षग़य़ख;

@Metadata
public final class DebugLazyFragmentActivity extends BaseMvvmActivity implements षग़य़ख {

    public static final /* synthetic */ int f٦٢٥٦ = 0;

    public C٤٠٨٩ f٦٢٥٧;

    public final Object f٦٢٥٨ = new Object();

    public boolean f٦٢٥٩ = false;

    public volatile ॾॴगऩ.षग़य़ख f٦٢٦٠;

    public DebugLazyFragmentActivity() {
        addOnContextAvailableListener(new C١٦٦٠(this, 8));
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return ActivityDebugLazyFragmentBinding.class;
    }

    @Override // androidx.activity.AbstractActivityC٠٠٣٣, androidx.lifecycle.InterfaceC٠٧٠٩
    public final InterfaceC٠٦٨٣ getDefaultViewModelProviderFactory() {
        return ओथऱछ.ढऒॶख़(this, super.getDefaultViewModelProviderFactory());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() {
        getMBinding().toolbar.setOnBackBtnListener(new ViewOnClickListenerC٣١٣٥(this, 7));
        ArrayList arrayList = new ArrayList(6);
        C٣٢٢١ r1 = new C٣٢٢١();
        C٣٢٢٣ r2 = C١٠٥٨.m٣٠٥٢("1");
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        r1.f١٢٠٠٣ = r2;
        arrayList.add(r1);
        C٣٢٢١ r3 = new C٣٢٢١();
        C٣٢٢٣ r4 = C١٠٥٨.m٣٠٥٢("2");
        Intrinsics.checkNotNullParameter(r4, "<set-?>");
        r3.f١٢٠٠٣ = r4;
        arrayList.add(r3);
        C٣٢٢١ r5 = new C٣٢٢١();
        C٣٢٢٣ r6 = C١٠٥٨.m٣٠٥٢("3");
        Intrinsics.checkNotNullParameter(r6, "<set-?>");
        r5.f١٢٠٠٣ = r6;
        arrayList.add(r5);
        C٣٢٢١ r7 = new C٣٢٢١();
        C٣٢٢٣ r8 = C١٠٥٨.m٣٠٥٢("4");
        Intrinsics.checkNotNullParameter(r8, "<set-?>");
        r7.f١٢٠٠٣ = r8;
        arrayList.add(r7);
        C٣٢٢١ r9 = new C٣٢٢١();
        C٣٢٢٣ r10 = C١٠٥٨.m٣٠٥٢("5");
        Intrinsics.checkNotNullParameter(r10, "<set-?>");
        r9.f١٢٠٠٣ = r10;
        arrayList.add(r9);
        C٣٢٢١ r11 = new C٣٢٢١();
        C٣٢٢٣ r12 = C١٠٥٨.m٣٠٥٢("6");
        Intrinsics.checkNotNullParameter(r12, "<set-?>");
        r11.f١٢٠٠٣ = r12;
        arrayList.add(r11);
        getMBinding().viewPager.setAdapter(new C٣٣١٢(getSupportFragmentManager(), arrayList, 0));
        getMBinding().viewPager.setOffscreenPageLimit(arrayList.size());
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣, p٠٧٢.AbstractActivityC٢٧٩٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof षग़य़ख) {
            C٤٠٨٩ r2 = m٥٨٣٨().षग़य़ख();
            this.f٦٢٥٧ = r2;
            if (r2.m١١٢٢٦()) {
                this.f٦٢٥٧.f١٤١٧٧ = getDefaultViewModelCreationExtras();
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, p٠٢٠.AbstractActivityC٢٤٩٤, androidx.fragment.app.AbstractActivityC٠٦٤٤
    public final void onDestroy() {
        super.onDestroy();
        C٤٠٨٩ r0 = this.f٦٢٥٧;
        if (r0 != null) {
            r0.f١٤١٧٧ = null;
        }
    }

    public final ॾॴगऩ.षग़य़ख m٥٨٣٨() {
        if (this.f٦٢٦٠ == null) {
            synchronized (this.f٦٢٥٨) {
                try {
                    if (this.f٦٢٦٠ == null) {
                        this.f٦٢٦٠ = new ॾॴगऩ.षग़य़ख(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f٦٢٦٠;
    }

    public final Object m٥٨٣٩() {
        return m٥٨٣٨().ढऒॶख़();
    }
}