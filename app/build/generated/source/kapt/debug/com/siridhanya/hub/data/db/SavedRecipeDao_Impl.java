package com.siridhanya.hub.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@SuppressWarnings({"unchecked", "deprecation"})
public final class SavedRecipeDao_Impl implements SavedRecipeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SavedRecipeEntity> __insertionAdapterOfSavedRecipeEntity;

  private final SharedSQLiteStatement __preparedStmtOfUnsave;

  public SavedRecipeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSavedRecipeEntity = new EntityInsertionAdapter<SavedRecipeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `saved_recipes` (`recipeId`,`nameEnglish`,`nameKannada`,`milletType`,`savedAt`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SavedRecipeEntity entity) {
        statement.bindLong(1, entity.getRecipeId());
        if (entity.getNameEnglish() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNameEnglish());
        }
        if (entity.getNameKannada() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNameKannada());
        }
        if (entity.getMilletType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getMilletType());
        }
        statement.bindLong(5, entity.getSavedAt());
      }
    };
    this.__preparedStmtOfUnsave = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM saved_recipes WHERE recipeId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object save(final SavedRecipeEntity recipe, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSavedRecipeEntity.insert(recipe);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object unsave(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUnsave.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUnsave.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<SavedRecipeEntity>> getAllSaved() {
    final String _sql = "SELECT * FROM saved_recipes ORDER BY savedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"saved_recipes"}, false, new Callable<List<SavedRecipeEntity>>() {
      @Override
      @Nullable
      public List<SavedRecipeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRecipeId = CursorUtil.getColumnIndexOrThrow(_cursor, "recipeId");
          final int _cursorIndexOfNameEnglish = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEnglish");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfMilletType = CursorUtil.getColumnIndexOrThrow(_cursor, "milletType");
          final int _cursorIndexOfSavedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "savedAt");
          final List<SavedRecipeEntity> _result = new ArrayList<SavedRecipeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SavedRecipeEntity _item;
            final int _tmpRecipeId;
            _tmpRecipeId = _cursor.getInt(_cursorIndexOfRecipeId);
            final String _tmpNameEnglish;
            if (_cursor.isNull(_cursorIndexOfNameEnglish)) {
              _tmpNameEnglish = null;
            } else {
              _tmpNameEnglish = _cursor.getString(_cursorIndexOfNameEnglish);
            }
            final String _tmpNameKannada;
            if (_cursor.isNull(_cursorIndexOfNameKannada)) {
              _tmpNameKannada = null;
            } else {
              _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            }
            final String _tmpMilletType;
            if (_cursor.isNull(_cursorIndexOfMilletType)) {
              _tmpMilletType = null;
            } else {
              _tmpMilletType = _cursor.getString(_cursorIndexOfMilletType);
            }
            final long _tmpSavedAt;
            _tmpSavedAt = _cursor.getLong(_cursorIndexOfSavedAt);
            _item = new SavedRecipeEntity(_tmpRecipeId,_tmpNameEnglish,_tmpNameKannada,_tmpMilletType,_tmpSavedAt);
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
  public Object getAllSavedIds(final Continuation<? super List<Integer>> $completion) {
    final String _sql = "SELECT recipeId FROM saved_recipes";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Integer>>() {
      @Override
      @NonNull
      public List<Integer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<Integer> _result = new ArrayList<Integer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Integer _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getInt(0);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object isSaved(final int id, final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM saved_recipes WHERE recipeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
