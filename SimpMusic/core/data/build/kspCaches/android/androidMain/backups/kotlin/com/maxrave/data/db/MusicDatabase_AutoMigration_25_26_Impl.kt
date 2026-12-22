package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_25_26_Impl : Migration {
  public constructor() : super(25, 26)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("ALTER TABLE `GoogleAccountEntity` ADD COLUMN `authUser` INTEGER NOT NULL DEFAULT 0")
  }
}
