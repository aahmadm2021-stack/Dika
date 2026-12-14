package com.dika.mobile.room.dialog;

import android.view.View;
import androidx.room.C٠٩٤٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import kotlin.jvm.internal.Intrinsics;
import p٢٤٢.C٣٦٨٥;
import ॽएऐल.सग़मब;

public final /* synthetic */ class C١٥٩٤ implements BaseQuickAdapter.OnItemClickListener, मॻईऍ.ॿशऔठ, मॻईऍ.रझॵऋ {

    public final /* synthetic */ int f٥٨٠٢;

    public final /* synthetic */ Object f٥٨٠٣;

    public /* synthetic */ C١٥٩٤(Object obj, int i) {
        this.f٥٨٠٢ = i;
        this.f٥٨٠٣ = obj;
    }

    public void accept(Object obj) {
        Object obj2 = this.f٥٨٠٣;
        switch (this.f٥٨٠٢) {
            case 2:
                C٣٦٨٥ r1 = UserInfoDialog.f٥٦٥٢;
                ((C٠٩٤٨) obj2).invoke(obj);
                break;
            default:
                C٣٦٨٥ r2 = UserInfoDialog.f٥٦٥٢;
                ((C٠٩٤٨) obj2).invoke(obj);
                break;
        }
    }

    public Object apply(Object obj) {
        Object obj2 = this.f٥٨٠٣;
        switch (this.f٥٨٠٢) {
            case 1:
                C٣٦٨٥ r2 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٦٠١) obj2).invoke(obj);
            case 2:
            case 3:
            default:
                C٣٦٨٥ r3 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٦٠١) obj2).invoke(obj);
            case 4:
                C٣٦٨٥ r4 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٦٠١) obj2).invoke(obj);
            case 5:
                C٣٦٨٥ r5 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٥٩٦) obj2).invoke(obj);
            case 6:
                C٣٦٨٥ r6 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٦٠١) obj2).invoke(obj);
            case 7:
                C٣٦٨٥ r7 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(obj, "p0");
                return (सग़मब) ((C١٦٠١) obj2).invoke(obj);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ऱॠटऄ.ॺलऎऑ r1 = C١٦٠٧.f٥٨٣٩;
        ((C١٦٠٧) this.f٥٨٠٣).m٥٤٨٩(i);
    }
}