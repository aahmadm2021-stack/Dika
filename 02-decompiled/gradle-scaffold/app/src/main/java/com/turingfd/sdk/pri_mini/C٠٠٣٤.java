package com.turingfd.sdk.pri_mini;

import java.io.Serializable;
import java.util.HashSet;

public final class C٠٠٣٤ {

    public Object f٧٨;

    public Object f٧٩;

    public int f٨٠;

    public Object f٨١;

    public Object f٨٢;

    public int f٨٣;

    public Serializable f٨٤;

    public C٠٠٣٤(int i, int i2, int i3) {
        this.f٨٤ = null;
        this.f٧٨ = null;
        this.f٧٩ = null;
        this.f٨٢ = null;
        this.f٨٠ = i;
        this.f٨٣ = i2;
    }

    public void m١٤٤(ऴॷग़ॻ.रझॵऋ r3) {
        if (this.f٨٤.contains(r3.ओथऱछ)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f٧٨).add(r3);
    }

    public void m١٤٥(int i) throws IllegalStateException {
        if (!(this.f٨٠ == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        this.f٨٠ = i;
    }

    public ऴॷग़ॻ.ओथऱछ m١٤٦() throws IllegalStateException {
        if (((ऴॷग़ॻ.ञड़ख़ॡ) this.f٧٩) != null) {
            return new ऴॷग़ॻ.ओथऱछ((String) this.f٨١, new HashSet(this.f٨٤), new HashSet((HashSet) this.f٧٨), this.f٨٠, this.f٨٣, (ऴॷग़ॻ.ञड़ख़ॡ) this.f٧٩, (HashSet) this.f٨٢);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public C٠٠٣٤(Class cls, Class[] clsArr) {
        this.f٨١ = null;
        HashSet hashSet = new HashSet();
        this.f٨٤ = hashSet;
        this.f٧٨ = new HashSet();
        this.f٨٠ = 0;
        this.f٨٣ = 0;
        this.f٨٢ = new HashSet();
        hashSet.add(ऴॷग़ॻ.ऍरछय.ओथऱछ(cls));
        for (Class cls2 : clsArr) {
            androidx.work.impl.model.ॺलऎऑ.ॿशऔठ(cls2, "Null interface");
            this.f٨٤.add(ऴॷग़ॻ.ऍरछय.ओथऱछ(cls2));
        }
    }
}