package com.pairip.licensecheck;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

public class LicenseContentProvider extends ContentProvider {
    public boolean onCreate() {
        LicenseClient.checkLicense(getContext());
        return true;
    }

    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Query is not supported ");
    }

    public String getType(Uri uri) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("GetType is not supported ");
    }

    public Uri insert(Uri uri, ContentValues values) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Insert is not supported ");
    }

    public int delete(Uri uri, String selection, String[] selectionArgs) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Delete is not supported ");
    }

    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Update is not supported ");
    }
}