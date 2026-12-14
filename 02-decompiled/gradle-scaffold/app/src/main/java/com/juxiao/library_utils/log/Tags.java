package com.juxiao.library_utils.log;

public class Tags {
    public final Object[] mTags;

    public Tags(Object... objArr) {
        this.mTags = objArr;
    }

    public String toString() {
        Object[] objArr = this.mTags;
        if (objArr == null || objArr.length == 0) {
            return "EmptyTags";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.mTags) {
            sb.append('[');
            sb.append(obj);
            sb.append(']');
        }
        return sb.toString();
    }
}