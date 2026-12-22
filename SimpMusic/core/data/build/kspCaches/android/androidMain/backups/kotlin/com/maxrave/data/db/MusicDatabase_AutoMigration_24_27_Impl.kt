package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_24_27_Impl : Migration {
  public constructor() : super(24, 27)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("ALTER TABLE `GoogleAccountEntity` ADD COLUMN `authUser` INTEGER NOT NULL DEFAULT 0")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_entry` (`path` TEXT NOT NULL, `name` TEXT NOT NULL, `source` TEXT NOT NULL, `rig` TEXT, PRIMARY KEY(`path`))")
    connection.execSQL("CREATE INDEX IF NOT EXISTS `index_autoeq_entry_name` ON `autoeq_entry` (`name`)")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_index_meta` (`id` INTEGER NOT NULL, `etag` TEXT, `fetchedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_curve` (`path` TEXT NOT NULL, `bandsDb` TEXT NOT NULL, `preampDb` REAL NOT NULL, PRIMARY KEY(`path`))")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `artist_motion` (`channelId` TEXT NOT NULL, `squareVideoUrl` TEXT, `squareThumbUrl` TEXT, `wideVideoUrl` TEXT, `wideThumbUrl` TEXT, `fetchedAt` INTEGER NOT NULL, PRIMARY KEY(`channelId`))")
  }
}
