package com.example.colorvalue.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.colorvalue.data.model.ColorEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class ColorDao_Impl implements ColorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ColorEntity> __insertionAdapterOfColorEntity;

  private final EntityDeletionOrUpdateAdapter<ColorEntity> __deletionAdapterOfColorEntity;

  public ColorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfColorEntity = new EntityInsertionAdapter<ColorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `colors` (`id`,`red`,`green`,`blue`,`hexCode`,`colorName`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ColorEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getRed());
        statement.bindLong(3, entity.getGreen());
        statement.bindLong(4, entity.getBlue());
        if (entity.getHexCode() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getHexCode());
        }
        if (entity.getColorName() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getColorName());
        }
      }
    };
    this.__deletionAdapterOfColorEntity = new EntityDeletionOrUpdateAdapter<ColorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `colors` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ColorEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public void insert(final ColorEntity color) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfColorEntity.insert(color);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final ColorEntity color) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfColorEntity.handle(color);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<ColorEntity>> getAllColors() {
    final String _sql = "SELECT * FROM colors ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"colors"}, false, new Callable<List<ColorEntity>>() {
      @Override
      @Nullable
      public List<ColorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRed = CursorUtil.getColumnIndexOrThrow(_cursor, "red");
          final int _cursorIndexOfGreen = CursorUtil.getColumnIndexOrThrow(_cursor, "green");
          final int _cursorIndexOfBlue = CursorUtil.getColumnIndexOrThrow(_cursor, "blue");
          final int _cursorIndexOfHexCode = CursorUtil.getColumnIndexOrThrow(_cursor, "hexCode");
          final int _cursorIndexOfColorName = CursorUtil.getColumnIndexOrThrow(_cursor, "colorName");
          final List<ColorEntity> _result = new ArrayList<ColorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ColorEntity _item;
            final int _tmpRed;
            _tmpRed = _cursor.getInt(_cursorIndexOfRed);
            final int _tmpGreen;
            _tmpGreen = _cursor.getInt(_cursorIndexOfGreen);
            final int _tmpBlue;
            _tmpBlue = _cursor.getInt(_cursorIndexOfBlue);
            final String _tmpHexCode;
            if (_cursor.isNull(_cursorIndexOfHexCode)) {
              _tmpHexCode = null;
            } else {
              _tmpHexCode = _cursor.getString(_cursorIndexOfHexCode);
            }
            final String _tmpColorName;
            if (_cursor.isNull(_cursorIndexOfColorName)) {
              _tmpColorName = null;
            } else {
              _tmpColorName = _cursor.getString(_cursorIndexOfColorName);
            }
            _item = new ColorEntity(_tmpRed,_tmpGreen,_tmpBlue,_tmpHexCode,_tmpColorName);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<ColorEntity> getColorById(final int id) {
    final String _sql = "SELECT * FROM colors WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"colors"}, false, new Callable<ColorEntity>() {
      @Override
      @Nullable
      public ColorEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRed = CursorUtil.getColumnIndexOrThrow(_cursor, "red");
          final int _cursorIndexOfGreen = CursorUtil.getColumnIndexOrThrow(_cursor, "green");
          final int _cursorIndexOfBlue = CursorUtil.getColumnIndexOrThrow(_cursor, "blue");
          final int _cursorIndexOfHexCode = CursorUtil.getColumnIndexOrThrow(_cursor, "hexCode");
          final int _cursorIndexOfColorName = CursorUtil.getColumnIndexOrThrow(_cursor, "colorName");
          final ColorEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpRed;
            _tmpRed = _cursor.getInt(_cursorIndexOfRed);
            final int _tmpGreen;
            _tmpGreen = _cursor.getInt(_cursorIndexOfGreen);
            final int _tmpBlue;
            _tmpBlue = _cursor.getInt(_cursorIndexOfBlue);
            final String _tmpHexCode;
            if (_cursor.isNull(_cursorIndexOfHexCode)) {
              _tmpHexCode = null;
            } else {
              _tmpHexCode = _cursor.getString(_cursorIndexOfHexCode);
            }
            final String _tmpColorName;
            if (_cursor.isNull(_cursorIndexOfColorName)) {
              _tmpColorName = null;
            } else {
              _tmpColorName = _cursor.getString(_cursorIndexOfColorName);
            }
            _result = new ColorEntity(_tmpRed,_tmpGreen,_tmpBlue,_tmpHexCode,_tmpColorName);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _result.setId(_tmpId);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
