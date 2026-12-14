package com.kwai.koom.base;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.छकवध;
import kotlin.थछबॼ;

@Metadata
public final class Monitor_ReflectKt {
    public static final <T> T callMethod(Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        Object obj2;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodName");
        try {
            छकवध r1 = Result.Companion;
            Method declaredMethodQuietly = getDeclaredMethodQuietly(obj.getClass(), str, clsArr);
            if (declaredMethodQuietly == null) {
                objInvoke = null;
            } else {
                objInvoke = objArr == null ? declaredMethodQuietly.invoke(obj, (Object[]) null) : declaredMethodQuietly.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            }
            obj2 = Result.constructor-impl(objInvoke);
        } catch (Throwable th) {
            छकवध r3 = Result.Companion;
            obj2 = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        if (Result.isFailure-impl(obj2)) {
            return null;
        }
        return (T) obj2;
    }

    public static /* synthetic */ Object callMethod$default(Object obj, String str, Class[] clsArr, Object[] objArr, int i, Object obj2) {
        if ((i & 2) != 0) {
            clsArr = null;
        }
        if ((i & 4) != 0) {
            objArr = null;
        }
        return callMethod(obj, str, clsArr, objArr);
    }

    public static final <T> T callStaticMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr) {
        Object obj;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodName");
        try {
            छकवध r1 = Result.Companion;
            Method declaredMethodQuietly = getDeclaredMethodQuietly(cls, str, clsArr);
            if (declaredMethodQuietly == null) {
                objInvoke = null;
            } else {
                objInvoke = objArr == null ? declaredMethodQuietly.invoke((Object) null, (Object[]) null) : declaredMethodQuietly.invoke((Object) null, Arrays.copyOf(objArr, objArr.length));
            }
            obj = Result.constructor-impl(objInvoke);
        } catch (Throwable th) {
            छकवध r3 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return (T) obj;
    }

    public static /* synthetic */ Object callStaticMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, int i, Object obj) {
        if ((i & 2) != 0) {
            clsArr = null;
        }
        if ((i & 4) != 0) {
            objArr = null;
        }
        return callStaticMethod(cls, str, clsArr, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final Method getDeclaredMethodQuietly(Class<?> cls, String str, Class<?>[] clsArr) {
        Object obj;
        Method method;
        Object obj2;
        Method declaredMethod;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r1 = Result.Companion;
            while (true) {
                if (Intrinsics.ओथऱछ(cls, Object.class)) {
                    method = null;
                    break;
                }
                try {
                    छकवध r2 = Result.Companion;
                    if (clsArr == null) {
                        if (cls != null) {
                            declaredMethod = cls.getDeclaredMethod(str, (Class[]) null);
                        } else {
                            declaredMethod = null;
                        }
                    } else if (cls != null) {
                        declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                    } else {
                        declaredMethod = null;
                    }
                    obj2 = Result.constructor-impl(declaredMethod);
                } catch (Throwable th) {
                    छकवध r3 = Result.Companion;
                    obj2 = Result.constructor-impl(थछबॼ.ओथऱछ(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                method = (Method) obj2;
                if (method != null) {
                    method.setAccessible(true);
                    break;
                }
                cls = cls != null ? cls.getSuperclass() : null;
            }
            obj = Result.constructor-impl(method);
        } catch (Throwable th2) {
            छकवध r4 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th2));
        }
        return (Method) (Result.isFailure-impl(obj) ? null : obj);
    }

    public static /* synthetic */ Method getDeclaredMethodQuietly$default(Class cls, String str, Class[] clsArr, int i, Object obj) {
        if ((i & 2) != 0) {
            clsArr = null;
        }
        return getDeclaredMethodQuietly(cls, str, clsArr);
    }

    public static final Field getFiledQuietly(Class<?> cls, String str) {
        Object obj;
        Field field;
        Object obj2;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r1 = Result.Companion;
            while (true) {
                if (Intrinsics.ओथऱछ(cls, Object.class)) {
                    field = null;
                    break;
                }
                try {
                    छकवध r2 = Result.Companion;
                    obj2 = Result.constructor-impl(cls != null ? cls.getDeclaredField(str) : null);
                } catch (Throwable th) {
                    छकवध r3 = Result.Companion;
                    obj2 = Result.constructor-impl(थछबॼ.ओथऱछ(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                field = (Field) obj2;
                if (field != null) {
                    field.setAccessible(true);
                    break;
                }
                cls = cls != null ? cls.getSuperclass() : null;
            }
            obj = Result.constructor-impl(field);
        } catch (Throwable th2) {
            छकवध r4 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th2));
        }
        return (Field) (Result.isFailure-impl(obj) ? null : obj);
    }

    public static final <T> T getFiledValue(Object obj, String str) {
        Object obj2;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r1 = Result.Companion;
            Field filedQuietly = getFiledQuietly(obj.getClass(), str);
            obj2 = Result.constructor-impl(filedQuietly != null ? filedQuietly.get(obj) : null);
        } catch (Throwable th) {
            छकवध r3 = Result.Companion;
            obj2 = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        if (Result.isFailure-impl(obj2)) {
            return null;
        }
        return (T) obj2;
    }

    public static final <T> T getStaticFiledValue(Class<?> cls, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r1 = Result.Companion;
            Field filedQuietly = getFiledQuietly(cls, str);
            obj = Result.constructor-impl(filedQuietly != null ? filedQuietly.get((Object) null) : null);
        } catch (Throwable th) {
            छकवध r3 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return (T) obj;
    }

    public static final void setFiledValue(Object obj, String str, Object obj2) {
        Unit unit;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r0 = Result.Companion;
            Field filedQuietly = getFiledQuietly(obj.getClass(), str);
            if (filedQuietly != null) {
                filedQuietly.set(obj, obj2);
                unit = Unit.ओथऱछ;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            छकवध r2 = Result.Companion;
            Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
    }

    public static final void setStaticFiledValue(Class<?> cls, String str, Object obj) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(str, "filedName");
        try {
            छकवध r0 = Result.Companion;
            Field filedQuietly = getFiledQuietly(cls, str);
            Unit unit = null;
            if (filedQuietly != null) {
                filedQuietly.set((Object) null, obj);
                unit = Unit.ओथऱछ;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            छकवध r2 = Result.Companion;
            Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
    }

    public static final Class<?> toClass(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            छकवध r0 = Result.Companion;
            obj = Result.constructor-impl(Class.forName(str));
        } catch (Throwable th) {
            छकवध r1 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Class) obj;
    }
}