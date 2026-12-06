package com.maxrave.`data`.db

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Suppress

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
internal class MusicDatabase_AutoMigration_26_29_Impl : Migration {
  public constructor() : super(26, 29)

  public override fun migrate(connection: SQLiteConnection) {
    connection.execSQL("CREATE TABLE IF NOT EXISTS `artist_motion` (`channelId` TEXT NOT NULL, `squareVideoUrl` TEXT, `squareThumbUrl` TEXT, `wideVideoUrl` TEXT, `wideThumbUrl` TEXT, `fetchedAt` INTEGER NOT NULL, PRIMARY KEY(`channelId`))")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `sync_change` (`changeId` TEXT NOT NULL, `entity` TEXT NOT NULL, `entityKey` TEXT NOT NULL, `op` TEXT NOT NULL, `value` TEXT, `changedAt` INTEGER NOT NULL, `deviceId` TEXT NOT NULL, `serverSeq` INTEGER, PRIMARY KEY(`changeId`))")
    connection.execSQL("CREATE INDEX IF NOT EXISTS `index_sync_change_serverSeq` ON `sync_change` (`serverSeq`)")
    connection.execSQL("CREATE INDEX IF NOT EXISTS `index_sync_change_entity_entityKey` ON `sync_change` (`entity`, `entityKey`)")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `deleted_lyrics` (`videoId` TEXT NOT NULL, `provider` TEXT NOT NULL, `lyricsId` TEXT NOT NULL, PRIMARY KEY(`videoId`, `provider`, `lyricsId`))")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `_new_local_playlist` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `thumbnail` TEXT, `inLibrary` INTEGER NOT NULL, `downloadedAt` INTEGER, `downloadState` INTEGER NOT NULL, `youtubePlaylistId` TEXT, `youtube_sync_state` INTEGER NOT NULL DEFAULT 0, `tracks` TEXT, `syncId` TEXT)")
    connection.execSQL("INSERT INTO `_new_local_playlist` (`id`,`title`,`thumbnail`,`inLibrary`,`downloadedAt`,`downloadState`,`youtubePlaylistId`,`youtube_sync_state`,`tracks`) SELECT `id`,`title`,`thumbnail`,`inLibrary`,`downloadedAt`,`downloadState`,`youtubePlaylistId`,`youtube_sync_state`,`tracks` FROM `local_playlist`")
    connection.execSQL("DROP TABLE `local_playlist`")
    connection.execSQL("ALTER TABLE `_new_local_playlist` RENAME TO `local_playlist`")
    connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_local_playlist_syncId` ON `local_playlist` (`syncId`)")
    connection.execSQL("CREATE TABLE IF NOT EXISTS `_new_playback_event` (`eventId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `videoId` TEXT NOT NULL, `albumBrowseId` TEXT, `durationSecond` INTEGER NOT NULL, `listenedSecond` INTEGER NOT NULL, `syncId` TEXT, `deviceId` TEXT)")
    connection.execSQL("INSERT INTO `_new_playback_event` (`eventId`,`timestamp`,`videoId`,`albumBrowseId`,`durationSecond`,`listenedSecond`) SELECT `eventId`,`timestamp`,`videoId`,`albumBrowseId`,`durationSecond`,`listenedSecond` FROM `playback_event`")
    connection.execSQL("DROP TABLE `playback_event`")
    connection.execSQL("ALTER TABLE `_new_playback_event` RENAME TO `playback_event`")
    connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_playback_event_syncId` ON `playback_event` (`syncId`)")
  }
}
