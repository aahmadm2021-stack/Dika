package kshark.internal;

import com.tongdaxing.xchat_framework.coremanager.CoreError;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

public final class C٠٨٧٣ {

    public final LruCache$2 f١٤٧٧;

    public int f١٤٧٨;

    public int f١٤٧٩;

    /* JADX WARN: Type inference failed for: r0v0, types: [kshark.internal.LruCache$2] */
    public C٠٨٧٣() {
        final int i = CoreError.FILE_ERROR;
        this.f١٤٧٧ = new LinkedHashMap<Object, Object>(i) { // from class: kshark.internal.LruCache$2
            public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<Object> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super/*java.util.AbstractMap*/.size();
            }

            public /* bridge */ Collection<Object> getValues() {
                return super.values();
            }

            public final /* bridge */ Set<Object> keySet() {
                return getKeys();
            }

            public boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
                int size = size();
                this.this$0.getClass();
                return size > 3000;
            }

            public final /* bridge */ int size() {
                return getSize();
            }

            public final /* bridge */ Collection<Object> values() {
                return getValues();
            }
        };
    }

    public final String toString() throws NullPointerException {
        int i = this.f١٤٧٩;
        int i2 = this.f١٤٧٨ + i;
        String str = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(CoreError.FILE_ERROR), Integer.valueOf(this.f١٤٧٩), Integer.valueOf(this.f١٤٧٨), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0)}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Object m١٨٥١(Long l) {
        Object obj = get(l);
        if (obj != null) {
            this.f١٤٧٩++;
            return obj;
        }
        this.f١٤٧٨++;
        return null;
    }
}