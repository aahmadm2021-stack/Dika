package com.turingfd.sdk.pri_mini;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class C٠١١٣ {

    public Object f٣٣١;

    public Object f٣٣٢;

    public long f٣٣٣;

    public Object f٣٣٤;

    public Object f٣٣٥;

    public Object f٣٣٦;

    public static ViewPager2 m٣٦٠(RecyclerView recyclerView) throws IllegalStateException {
        ViewPager2 parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public void m٣٦١(boolean z) throws IllegalStateException, ClassCastException {
        int currentItem;
        Fragment fragment;
        धढ़ऐब.षग़य़ख r0 = (धढ़ऐब.षग़य़ख) this.f٣٣٢;
        androidx.fragment.app.एग़ड़इ r1 = r0.ॿशऔठ;
        if (!r1.घॻऎॠ() && ((ViewPager2) this.f٣٣١).getScrollState() == 0) {
            androidx.collection.ळउॷठ r2 = r0.ळउॷठ;
            if (r2.ॺटॸऎ() == 0 || r0.getItemCount() == 0 || (currentItem = ((ViewPager2) this.f٣٣١).getCurrentItem()) >= r0.getItemCount()) {
                return;
            }
            long j = currentItem;
            if ((j != this.f٣٣٣ || z) && (fragment = (Fragment) r2.ॺलऎऑ(j)) != null && fragment.isAdded()) {
                this.f٣٣٣ = j;
                androidx.fragment.app.ओथऱछ r13 = android.support.v4.media.session.इॡॵग.ॺलऎऑ(r1, r1);
                ArrayList arrayList = new ArrayList();
                int i = 0;
                Fragment fragment2 = null;
                for (int i2 = 0; i2 < r2.ॺटॸऎ(); i2++) {
                    long j2 = r2.ईॽॺड(i2);
                    Fragment fragment3 = (Fragment) r2.छकवध(i2);
                    if (fragment3.isAdded()) {
                        if (j2 != this.f٣٣٣) {
                            r13.छकवध(fragment3, Lifecycle.State.STARTED);
                            ञठऐॻ.ळउॷठ r9 = r0.ऍरछय;
                            r9.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = ((CopyOnWriteArrayList) r9.ॿशऔठ).iterator();
                            if (it.hasNext()) {
                                throw com.netease.nimlib.abtest.ईॽॺड.ॺलऎऑ(it);
                            }
                            arrayList.add(arrayList2);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(j2 == this.f٣٣٣);
                    }
                }
                if (fragment2 != null) {
                    r13.छकवध(fragment2, Lifecycle.State.RESUMED);
                    ञठऐॻ.ळउॷठ r3 = r0.ऍरछय;
                    r3.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = ((CopyOnWriteArrayList) r3.ॿशऔठ).iterator();
                    if (it2.hasNext()) {
                        throw com.netease.nimlib.abtest.ईॽॺड.ॺलऎऑ(it2);
                    }
                    arrayList.add(arrayList3);
                }
                if (((androidx.fragment.app.घढ़ऄऐ) r13).ओथऱछ.isEmpty()) {
                    return;
                }
                if (((androidx.fragment.app.घढ़ऄऐ) r13).रझॵऋ) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                ((androidx.fragment.app.घढ़ऄऐ) r13).ॿशऔठ = false;
                r13.दॾउऑ.भधगप(r13, false);
                Collections.reverse(arrayList);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    r0.ऍरछय.getClass();
                    ञठऐॻ.ळउॷठ.अरचॶ((List) obj);
                }
            }
        }
    }
}