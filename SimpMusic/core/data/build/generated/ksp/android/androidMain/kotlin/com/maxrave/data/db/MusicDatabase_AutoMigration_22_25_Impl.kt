package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_22_25_Impl : Migration {
  public constructor() : super(22, 25)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("ALTER TABLE `artist` ADD COLUMN `nameLogoUrl` TEXT DEFAULT NULL")
    connection.execSQL("ALTER TABLE `artist` ADD COLUMN `nameLogoColor` TEXT DEFAULT NULL")
    connection.execSQL("ALTER TABLE `notification` ADD COLUMN `type` TEXT NOT NULL DEFAULT 'artist'")
    connection.execSQL("ALTER TABLE `notification` ADD COLUMN `link` TEXT DEFAULT NULL")
    connection.execSQL("ALTER TABLE `notification` ADD COLUMN `description` TEXT DEFAULT NULL")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_entry` (`path` TEXT NOT NULL, `name` TEXT NOT NULL, `source` TEXT NOT NULL, `rig` TEXT, PRIMARY KEY(`path`))")
    connection.execSQL("CREATE INDEX IF NOT EXISTS `index_autoeq_entry_name` ON `autoeq_entry` (`name`)")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_index_meta` (`id` INTEGER NOT NULL, `etag` TEXT, `fetchedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `autoeq_curve` (`path` TEXT NOT NULL, `bandsDb` TEXT NOT NULL, `preampDb` REAL NOT NULL, PRIMARY KEY(`path`))")
  }
}
