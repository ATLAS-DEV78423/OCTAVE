package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_28_29_Impl : Migration {
  public constructor() : super(28, 29)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("CREATE TABLE IF NOT EXISTS `deleted_lyrics` (`videoId` TEXT NOT NULL, `provider` TEXT NOT NULL, `lyricsId` TEXT NOT NULL, PRIMARY KEY(`videoId`, `provider`, `lyricsId`))")
  }
}
