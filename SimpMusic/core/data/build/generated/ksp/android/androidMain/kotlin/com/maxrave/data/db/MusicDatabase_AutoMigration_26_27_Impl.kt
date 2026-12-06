package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_26_27_Impl : Migration {
  public constructor() : super(26, 27)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("CREATE TABLE IF NOT EXISTS `artist_motion` (`channelId` TEXT NOT NULL, `squareVideoUrl` TEXT, `squareThumbUrl` TEXT, `wideVideoUrl` TEXT, `wideThumbUrl` TEXT, `fetchedAt` INTEGER NOT NULL, PRIMARY KEY(`channelId`))")
  }
}
