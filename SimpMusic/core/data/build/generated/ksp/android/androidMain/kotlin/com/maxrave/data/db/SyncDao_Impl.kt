package com.maxrave.`data`.db

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.maxrave.domain.`data`.entities.AlbumEntity
import com.maxrave.domain.`data`.entities.ArtistEntity
import com.maxrave.domain.`data`.entities.LocalPlaylistEntity
import com.maxrave.domain.`data`.entities.PlaylistEntity
import com.maxrave.domain.`data`.entities.PodcastsEntity
import com.maxrave.domain.`data`.entities.SongEntity
import com.maxrave.domain.`data`.entities.analytics.EventArtistEntity
import com.maxrave.domain.`data`.entities.analytics.PlaybackEventEntity
import com.maxrave.domain.`data`.entities.sync.SyncChangeEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Lazy
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.datetime.LocalDateTime

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class SyncDao_Impl(
  __db: RoomDatabase,
) : SyncDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSyncChangeEntity: EntityInsertAdapter<SyncChangeEntity>

  private val __insertAdapterOfSongEntity: EntityInsertAdapter<SongEntity>

  private val __converters: Lazy<Converters> = lazy {
    checkNotNull(__db.getTypeConverter(Converters::class))
  }

  private val __insertAdapterOfAlbumEntity: EntityInsertAdapter<AlbumEntity>

  private val __insertAdapterOfArtistEntity: EntityInsertAdapter<ArtistEntity>

  private val __insertAdapterOfPlaylistEntity: EntityInsertAdapter<PlaylistEntity>

  private val __insertAdapterOfPodcastsEntity: EntityInsertAdapter<PodcastsEntity>

  private val __insertAdapterOfPlaybackEventEntity: EntityInsertAdapter<PlaybackEventEntity>

  private val __insertAdapterOfEventArtistEntity: EntityInsertAdapter<EventArtistEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfSyncChangeEntity = object : EntityInsertAdapter<SyncChangeEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `sync_change` (`changeId`,`entity`,`entityKey`,`op`,`value`,`changedAt`,`deviceId`,`serverSeq`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SyncChangeEntity) {
        statement.bindText(1, entity.changeId)
        statement.bindText(2, entity.entity)
        statement.bindText(3, entity.entityKey)
        statement.bindText(4, entity.op)
        val _tmpValue: String? = entity.value
        if (_tmpValue == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpValue)
        }
        statement.bindLong(6, entity.changedAt)
        statement.bindText(7, entity.deviceId)
        val _tmpServerSeq: Long? = entity.serverSeq
        if (_tmpServerSeq == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpServerSeq)
        }
      }
    }
    this.__insertAdapterOfSongEntity = object : EntityInsertAdapter<SongEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `song` (`videoId`,`albumId`,`albumName`,`artistId`,`artistName`,`duration`,`durationSeconds`,`isAvailable`,`isExplicit`,`likeStatus`,`thumbnails`,`title`,`videoType`,`category`,`resultType`,`liked`,`totalPlayTime`,`downloadState`,`favoriteAt`,`downloadedAt`,`inLibrary`,`canvasUrl`,`canvasThumbUrl`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.videoId)
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpAlbumName)
        }
        val _tmpArtistId: List<String>? = entity.artistId
        val _tmp: String? = __converters().fromArrayList(_tmpArtistId)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmp)
        }
        val _tmpArtistName: List<String>? = entity.artistName
        val _tmp_1: String? = __converters().fromArrayList(_tmpArtistName)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmp_1)
        }
        statement.bindText(6, entity.duration)
        statement.bindLong(7, entity.durationSeconds.toLong())
        val _tmp_2: Int = if (entity.isAvailable) 1 else 0
        statement.bindLong(8, _tmp_2.toLong())
        val _tmp_3: Int = if (entity.isExplicit) 1 else 0
        statement.bindLong(9, _tmp_3.toLong())
        statement.bindText(10, entity.likeStatus)
        val _tmpThumbnails: String? = entity.thumbnails
        if (_tmpThumbnails == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpThumbnails)
        }
        statement.bindText(12, entity.title)
        statement.bindText(13, entity.videoType)
        val _tmpCategory: String? = entity.category
        if (_tmpCategory == null) {
          statement.bindNull(14)
        } else {
          statement.bindText(14, _tmpCategory)
        }
        val _tmpResultType: String? = entity.resultType
        if (_tmpResultType == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpResultType)
        }
        val _tmp_4: Int = if (entity.liked) 1 else 0
        statement.bindLong(16, _tmp_4.toLong())
        statement.bindLong(17, entity.totalPlayTime)
        statement.bindLong(18, entity.downloadState.toLong())
        val _tmpFavoriteAt: LocalDateTime? = entity.favoriteAt
        val _tmp_5: Long? = __converters().dateToTimestamp(_tmpFavoriteAt)
        if (_tmp_5 == null) {
          statement.bindNull(19)
        } else {
          statement.bindLong(19, _tmp_5)
        }
        val _tmpDownloadedAt: LocalDateTime? = entity.downloadedAt
        val _tmp_6: Long? = __converters().dateToTimestamp(_tmpDownloadedAt)
        if (_tmp_6 == null) {
          statement.bindNull(20)
        } else {
          statement.bindLong(20, _tmp_6)
        }
        val _tmp_7: Long? = __converters().dateToTimestamp(entity.inLibrary)
        if (_tmp_7 == null) {
          statement.bindNull(21)
        } else {
          statement.bindLong(21, _tmp_7)
        }
        val _tmpCanvasUrl: String? = entity.canvasUrl
        if (_tmpCanvasUrl == null) {
          statement.bindNull(22)
        } else {
          statement.bindText(22, _tmpCanvasUrl)
        }
        val _tmpCanvasThumbUrl: String? = entity.canvasThumbUrl
        if (_tmpCanvasThumbUrl == null) {
          statement.bindNull(23)
        } else {
          statement.bindText(23, _tmpCanvasThumbUrl)
        }
      }
    }
    this.__insertAdapterOfAlbumEntity = object : EntityInsertAdapter<AlbumEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `album` (`browseId`,`artistId`,`artistName`,`audioPlaylistId`,`description`,`duration`,`durationSeconds`,`thumbnails`,`title`,`trackCount`,`tracks`,`type`,`year`,`liked`,`inLibrary`,`favoriteAt`,`downloadedAt`,`downloadState`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumEntity) {
        statement.bindText(1, entity.browseId)
        val _tmpArtistId: List<String?>? = entity.artistId
        val _tmp: String? = __converters().fromArrayListNull(_tmpArtistId)
        if (_tmp == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmp)
        }
        val _tmpArtistName: List<String>? = entity.artistName
        val _tmp_1: String? = __converters().fromArrayList(_tmpArtistName)
        if (_tmp_1 == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmp_1)
        }
        statement.bindText(4, entity.audioPlaylistId)
        statement.bindText(5, entity.description)
        val _tmpDuration: String? = entity.duration
        if (_tmpDuration == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpDuration)
        }
        statement.bindLong(7, entity.durationSeconds.toLong())
        val _tmpThumbnails: String? = entity.thumbnails
        if (_tmpThumbnails == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpThumbnails)
        }
        statement.bindText(9, entity.title)
        statement.bindLong(10, entity.trackCount.toLong())
        val _tmpTracks: List<String>? = entity.tracks
        val _tmp_2: String? = __converters().fromArrayList(_tmpTracks)
        if (_tmp_2 == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmp_2)
        }
        statement.bindText(12, entity.type)
        val _tmpYear: String? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(13)
        } else {
          statement.bindText(13, _tmpYear)
        }
        val _tmp_3: Int = if (entity.liked) 1 else 0
        statement.bindLong(14, _tmp_3.toLong())
        val _tmp_4: Long? = __converters().dateToTimestamp(entity.inLibrary)
        if (_tmp_4 == null) {
          statement.bindNull(15)
        } else {
          statement.bindLong(15, _tmp_4)
        }
        val _tmpFavoriteAt: LocalDateTime? = entity.favoriteAt
        val _tmp_5: Long? = __converters().dateToTimestamp(_tmpFavoriteAt)
        if (_tmp_5 == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp_5)
        }
        val _tmpDownloadedAt: LocalDateTime? = entity.downloadedAt
        val _tmp_6: Long? = __converters().dateToTimestamp(_tmpDownloadedAt)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindLong(17, _tmp_6)
        }
        statement.bindLong(18, entity.downloadState.toLong())
      }
    }
    this.__insertAdapterOfArtistEntity = object : EntityInsertAdapter<ArtistEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `artist` (`channelId`,`name`,`thumbnails`,`followed`,`followedAt`,`inLibrary`,`nameLogoUrl`,`nameLogoColor`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ArtistEntity) {
        statement.bindText(1, entity.channelId)
        statement.bindText(2, entity.name)
        val _tmpThumbnails: String? = entity.thumbnails
        if (_tmpThumbnails == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpThumbnails)
        }
        val _tmp: Int = if (entity.followed) 1 else 0
        statement.bindLong(4, _tmp.toLong())
        val _tmpFollowedAt: LocalDateTime? = entity.followedAt
        val _tmp_1: Long? = __converters().dateToTimestamp(_tmpFollowedAt)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp_1)
        }
        val _tmp_2: Long? = __converters().dateToTimestamp(entity.inLibrary)
        if (_tmp_2 == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp_2)
        }
        val _tmpNameLogoUrl: String? = entity.nameLogoUrl
        if (_tmpNameLogoUrl == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpNameLogoUrl)
        }
        val _tmpNameLogoColor: String? = entity.nameLogoColor
        if (_tmpNameLogoColor == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpNameLogoColor)
        }
      }
    }
    this.__insertAdapterOfPlaylistEntity = object : EntityInsertAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `playlist` (`id`,`author`,`description`,`duration`,`durationSeconds`,`privacy`,`thumbnails`,`title`,`trackCount`,`tracks`,`year`,`liked`,`inLibrary`,`favoriteAt`,`downloadedAt`,`downloadState`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        val _tmpAuthor: String? = entity.author
        if (_tmpAuthor == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpAuthor)
        }
        statement.bindText(3, entity.description)
        statement.bindText(4, entity.duration)
        statement.bindLong(5, entity.durationSeconds.toLong())
        statement.bindText(6, entity.privacy)
        statement.bindText(7, entity.thumbnails)
        statement.bindText(8, entity.title)
        statement.bindLong(9, entity.trackCount.toLong())
        val _tmpTracks: List<String>? = entity.tracks
        val _tmp: String? = __converters().fromArrayList(_tmpTracks)
        if (_tmp == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmp)
        }
        val _tmpYear: String? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpYear)
        }
        val _tmp_1: Int = if (entity.liked) 1 else 0
        statement.bindLong(12, _tmp_1.toLong())
        val _tmp_2: Long? = __converters().dateToTimestamp(entity.inLibrary)
        if (_tmp_2 == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmp_2)
        }
        val _tmpFavoriteAt: LocalDateTime? = entity.favoriteAt
        val _tmp_3: Long? = __converters().dateToTimestamp(_tmpFavoriteAt)
        if (_tmp_3 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_3)
        }
        val _tmpDownloadedAt: LocalDateTime? = entity.downloadedAt
        val _tmp_4: Long? = __converters().dateToTimestamp(_tmpDownloadedAt)
        if (_tmp_4 == null) {
          statement.bindNull(15)
        } else {
          statement.bindLong(15, _tmp_4)
        }
        statement.bindLong(16, entity.downloadState.toLong())
      }
    }
    this.__insertAdapterOfPodcastsEntity = object : EntityInsertAdapter<PodcastsEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `podcast_table` (`podcastId`,`title`,`authorId`,`authorName`,`authorThumbnail`,`description`,`thumbnail`,`isFavorite`,`inLibrary`,`favoriteTime`,`listEpisodes`) VALUES (?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastsEntity) {
        statement.bindText(1, entity.podcastId)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.authorId)
        statement.bindText(4, entity.authorName)
        val _tmpAuthorThumbnail: String? = entity.authorThumbnail
        if (_tmpAuthorThumbnail == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpAuthorThumbnail)
        }
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpDescription)
        }
        val _tmpThumbnail: String? = entity.thumbnail
        if (_tmpThumbnail == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpThumbnail)
        }
        val _tmp: Int = if (entity.isFavorite) 1 else 0
        statement.bindLong(8, _tmp.toLong())
        val _tmp_1: Long? = __converters().dateToTimestamp(entity.inLibrary)
        if (_tmp_1 == null) {
          statement.bindNull(9)
        } else {
          statement.bindLong(9, _tmp_1)
        }
        val _tmpFavoriteTime: LocalDateTime? = entity.favoriteTime
        val _tmp_2: Long? = __converters().dateToTimestamp(_tmpFavoriteTime)
        if (_tmp_2 == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmp_2)
        }
        val _tmp_3: String? = __converters().fromArrayList(entity.listEpisodes)
        if (_tmp_3 == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmp_3)
        }
      }
    }
    this.__insertAdapterOfPlaybackEventEntity = object : EntityInsertAdapter<PlaybackEventEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `playback_event` (`eventId`,`timestamp`,`videoId`,`albumBrowseId`,`durationSecond`,`listenedSecond`,`syncId`,`deviceId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaybackEventEntity) {
        statement.bindLong(1, entity.eventId)
        val _tmp: Long? = __converters().dateToTimestamp(entity.timestamp)
        if (_tmp == null) {
          statement.bindNull(2)
        } else {
          statement.bindLong(2, _tmp)
        }
        statement.bindText(3, entity.videoId)
        val _tmpAlbumBrowseId: String? = entity.albumBrowseId
        if (_tmpAlbumBrowseId == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpAlbumBrowseId)
        }
        statement.bindLong(5, entity.durationSecond)
        statement.bindLong(6, entity.listenedSecond)
        val _tmpSyncId: String? = entity.syncId
        if (_tmpSyncId == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpSyncId)
        }
        val _tmpDeviceId: String? = entity.deviceId
        if (_tmpDeviceId == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpDeviceId)
        }
      }
    }
    this.__insertAdapterOfEventArtistEntity = object : EntityInsertAdapter<EventArtistEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `event_artist` (`eventId`,`channelId`,`timestamp`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: EventArtistEntity) {
        statement.bindLong(1, entity.eventId)
        statement.bindText(2, entity.channelId)
        val _tmp: Long? = __converters().dateToTimestamp(entity.timestamp)
        if (_tmp == null) {
          statement.bindNull(3)
        } else {
          statement.bindLong(3, _tmp)
        }
      }
    }
  }

  public override suspend fun insertChange(change: SyncChangeEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSyncChangeEntity.insert(_connection, change)
  }

  public override suspend fun insertChanges(changes: List<SyncChangeEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSyncChangeEntity.insert(_connection, changes)
  }

  public override suspend fun insertSongIfMissing(song: SongEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfSongEntity.insertAndReturnId(_connection, song)
    _result
  }

  public override suspend fun insertAlbumIfMissing(album: AlbumEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfAlbumEntity.insertAndReturnId(_connection, album)
    _result
  }

  public override suspend fun insertArtistIfMissing(artist: ArtistEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfArtistEntity.insertAndReturnId(_connection, artist)
    _result
  }

  public override suspend fun insertPlaylistIfMissing(playlist: PlaylistEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfPlaylistEntity.insertAndReturnId(_connection, playlist)
    _result
  }

  public override suspend fun insertPodcastIfMissing(podcast: PodcastsEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfPodcastsEntity.insertAndReturnId(_connection, podcast)
    _result
  }

  public override suspend fun insertEvent(event: PlaybackEventEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfPlaybackEventEntity.insertAndReturnId(_connection, event)
    _result
  }

  public override suspend fun insertEventArtist(eventArtist: EventArtistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfEventArtistEntity.insert(_connection, eventArtist)
  }

  public override suspend fun recordLoggedAll(changes: List<SyncChangeEntity>): Unit = performInTransactionSuspending(__db) {
    super@SyncDao_Impl.recordLoggedAll(changes)
  }

  public override suspend fun recordPending(change: SyncChangeEntity): Unit = performInTransactionSuspending(__db) {
    super@SyncDao_Impl.recordPending(change)
  }

  public override suspend fun recordLogged(change: SyncChangeEntity): Long = performInTransactionSuspending(__db) {
    super@SyncDao_Impl.recordLogged(change)
  }

  public override suspend fun insertEventWithArtists(event: PlaybackEventEntity, channelIds: List<String>): Unit = performInTransactionSuspending(__db) {
    super@SyncDao_Impl.insertEventWithArtists(event, channelIds)
  }

  public override suspend fun getChange(changeId: String): SyncChangeEntity? {
    val _sql: String = "SELECT * FROM sync_change WHERE changeId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, changeId)
        val _columnIndexOfChangeId: Int = getColumnIndexOrThrow(_stmt, "changeId")
        val _columnIndexOfEntity: Int = getColumnIndexOrThrow(_stmt, "entity")
        val _columnIndexOfEntityKey: Int = getColumnIndexOrThrow(_stmt, "entityKey")
        val _columnIndexOfOp: Int = getColumnIndexOrThrow(_stmt, "op")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfChangedAt: Int = getColumnIndexOrThrow(_stmt, "changedAt")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _columnIndexOfServerSeq: Int = getColumnIndexOrThrow(_stmt, "serverSeq")
        val _result: SyncChangeEntity?
        if (_stmt.step()) {
          val _tmpChangeId: String
          _tmpChangeId = _stmt.getText(_columnIndexOfChangeId)
          val _tmpEntity: String
          _tmpEntity = _stmt.getText(_columnIndexOfEntity)
          val _tmpEntityKey: String
          _tmpEntityKey = _stmt.getText(_columnIndexOfEntityKey)
          val _tmpOp: String
          _tmpOp = _stmt.getText(_columnIndexOfOp)
          val _tmpValue: String?
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue)
          }
          val _tmpChangedAt: Long
          _tmpChangedAt = _stmt.getLong(_columnIndexOfChangedAt)
          val _tmpDeviceId: String
          _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          val _tmpServerSeq: Long?
          if (_stmt.isNull(_columnIndexOfServerSeq)) {
            _tmpServerSeq = null
          } else {
            _tmpServerSeq = _stmt.getLong(_columnIndexOfServerSeq)
          }
          _result = SyncChangeEntity(_tmpChangeId,_tmpEntity,_tmpEntityKey,_tmpOp,_tmpValue,_tmpChangedAt,_tmpDeviceId,_tmpServerSeq)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pending(limit: Int): List<SyncChangeEntity> {
    val _sql: String = "SELECT * FROM sync_change WHERE serverSeq IS NULL ORDER BY changedAt LIMIT ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, limit.toLong())
        val _columnIndexOfChangeId: Int = getColumnIndexOrThrow(_stmt, "changeId")
        val _columnIndexOfEntity: Int = getColumnIndexOrThrow(_stmt, "entity")
        val _columnIndexOfEntityKey: Int = getColumnIndexOrThrow(_stmt, "entityKey")
        val _columnIndexOfOp: Int = getColumnIndexOrThrow(_stmt, "op")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfChangedAt: Int = getColumnIndexOrThrow(_stmt, "changedAt")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _columnIndexOfServerSeq: Int = getColumnIndexOrThrow(_stmt, "serverSeq")
        val _result: MutableList<SyncChangeEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SyncChangeEntity
          val _tmpChangeId: String
          _tmpChangeId = _stmt.getText(_columnIndexOfChangeId)
          val _tmpEntity: String
          _tmpEntity = _stmt.getText(_columnIndexOfEntity)
          val _tmpEntityKey: String
          _tmpEntityKey = _stmt.getText(_columnIndexOfEntityKey)
          val _tmpOp: String
          _tmpOp = _stmt.getText(_columnIndexOfOp)
          val _tmpValue: String?
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue)
          }
          val _tmpChangedAt: Long
          _tmpChangedAt = _stmt.getLong(_columnIndexOfChangedAt)
          val _tmpDeviceId: String
          _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          val _tmpServerSeq: Long?
          if (_stmt.isNull(_columnIndexOfServerSeq)) {
            _tmpServerSeq = null
          } else {
            _tmpServerSeq = _stmt.getLong(_columnIndexOfServerSeq)
          }
          _item = SyncChangeEntity(_tmpChangeId,_tmpEntity,_tmpEntityKey,_tmpOp,_tmpValue,_tmpChangedAt,_tmpDeviceId,_tmpServerSeq)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pendingFor(entity: String, entityKey: String): SyncChangeEntity? {
    val _sql: String = "SELECT * FROM sync_change WHERE serverSeq IS NULL AND entity = ? AND entityKey = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, entity)
        _argIndex = 2
        _stmt.bindText(_argIndex, entityKey)
        val _columnIndexOfChangeId: Int = getColumnIndexOrThrow(_stmt, "changeId")
        val _columnIndexOfEntity: Int = getColumnIndexOrThrow(_stmt, "entity")
        val _columnIndexOfEntityKey: Int = getColumnIndexOrThrow(_stmt, "entityKey")
        val _columnIndexOfOp: Int = getColumnIndexOrThrow(_stmt, "op")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfChangedAt: Int = getColumnIndexOrThrow(_stmt, "changedAt")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _columnIndexOfServerSeq: Int = getColumnIndexOrThrow(_stmt, "serverSeq")
        val _result: SyncChangeEntity?
        if (_stmt.step()) {
          val _tmpChangeId: String
          _tmpChangeId = _stmt.getText(_columnIndexOfChangeId)
          val _tmpEntity: String
          _tmpEntity = _stmt.getText(_columnIndexOfEntity)
          val _tmpEntityKey: String
          _tmpEntityKey = _stmt.getText(_columnIndexOfEntityKey)
          val _tmpOp: String
          _tmpOp = _stmt.getText(_columnIndexOfOp)
          val _tmpValue: String?
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue)
          }
          val _tmpChangedAt: Long
          _tmpChangedAt = _stmt.getLong(_columnIndexOfChangedAt)
          val _tmpDeviceId: String
          _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          val _tmpServerSeq: Long?
          if (_stmt.isNull(_columnIndexOfServerSeq)) {
            _tmpServerSeq = null
          } else {
            _tmpServerSeq = _stmt.getLong(_columnIndexOfServerSeq)
          }
          _result = SyncChangeEntity(_tmpChangeId,_tmpEntity,_tmpEntityKey,_tmpOp,_tmpValue,_tmpChangedAt,_tmpDeviceId,_tmpServerSeq)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun maxSeq(): Long {
    val _sql: String = "SELECT COALESCE(MAX(serverSeq), 0) FROM sync_change"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Long
        if (_stmt.step()) {
          val _tmp: Long
          _tmp = _stmt.getLong(0)
          _result = _tmp
        } else {
          _result = 0L
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun latest(entity: String, entityKey: String): SyncChangeEntity? {
    val _sql: String = "SELECT * FROM sync_change WHERE entity = ? AND entityKey = ? ORDER BY changedAt DESC LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, entity)
        _argIndex = 2
        _stmt.bindText(_argIndex, entityKey)
        val _columnIndexOfChangeId: Int = getColumnIndexOrThrow(_stmt, "changeId")
        val _columnIndexOfEntity: Int = getColumnIndexOrThrow(_stmt, "entity")
        val _columnIndexOfEntityKey: Int = getColumnIndexOrThrow(_stmt, "entityKey")
        val _columnIndexOfOp: Int = getColumnIndexOrThrow(_stmt, "op")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfChangedAt: Int = getColumnIndexOrThrow(_stmt, "changedAt")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _columnIndexOfServerSeq: Int = getColumnIndexOrThrow(_stmt, "serverSeq")
        val _result: SyncChangeEntity?
        if (_stmt.step()) {
          val _tmpChangeId: String
          _tmpChangeId = _stmt.getText(_columnIndexOfChangeId)
          val _tmpEntity: String
          _tmpEntity = _stmt.getText(_columnIndexOfEntity)
          val _tmpEntityKey: String
          _tmpEntityKey = _stmt.getText(_columnIndexOfEntityKey)
          val _tmpOp: String
          _tmpOp = _stmt.getText(_columnIndexOfOp)
          val _tmpValue: String?
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue)
          }
          val _tmpChangedAt: Long
          _tmpChangedAt = _stmt.getLong(_columnIndexOfChangedAt)
          val _tmpDeviceId: String
          _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          val _tmpServerSeq: Long?
          if (_stmt.isNull(_columnIndexOfServerSeq)) {
            _tmpServerSeq = null
          } else {
            _tmpServerSeq = _stmt.getLong(_columnIndexOfServerSeq)
          }
          _result = SyncChangeEntity(_tmpChangeId,_tmpEntity,_tmpEntityKey,_tmpOp,_tmpValue,_tmpChangedAt,_tmpDeviceId,_tmpServerSeq)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun since(since: Long, limit: Int): List<SyncChangeEntity> {
    val _sql: String = "SELECT * FROM sync_change WHERE serverSeq > ? ORDER BY serverSeq LIMIT ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, since)
        _argIndex = 2
        _stmt.bindLong(_argIndex, limit.toLong())
        val _columnIndexOfChangeId: Int = getColumnIndexOrThrow(_stmt, "changeId")
        val _columnIndexOfEntity: Int = getColumnIndexOrThrow(_stmt, "entity")
        val _columnIndexOfEntityKey: Int = getColumnIndexOrThrow(_stmt, "entityKey")
        val _columnIndexOfOp: Int = getColumnIndexOrThrow(_stmt, "op")
        val _columnIndexOfValue: Int = getColumnIndexOrThrow(_stmt, "value")
        val _columnIndexOfChangedAt: Int = getColumnIndexOrThrow(_stmt, "changedAt")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _columnIndexOfServerSeq: Int = getColumnIndexOrThrow(_stmt, "serverSeq")
        val _result: MutableList<SyncChangeEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SyncChangeEntity
          val _tmpChangeId: String
          _tmpChangeId = _stmt.getText(_columnIndexOfChangeId)
          val _tmpEntity: String
          _tmpEntity = _stmt.getText(_columnIndexOfEntity)
          val _tmpEntityKey: String
          _tmpEntityKey = _stmt.getText(_columnIndexOfEntityKey)
          val _tmpOp: String
          _tmpOp = _stmt.getText(_columnIndexOfOp)
          val _tmpValue: String?
          if (_stmt.isNull(_columnIndexOfValue)) {
            _tmpValue = null
          } else {
            _tmpValue = _stmt.getText(_columnIndexOfValue)
          }
          val _tmpChangedAt: Long
          _tmpChangedAt = _stmt.getLong(_columnIndexOfChangedAt)
          val _tmpDeviceId: String
          _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          val _tmpServerSeq: Long?
          if (_stmt.isNull(_columnIndexOfServerSeq)) {
            _tmpServerSeq = null
          } else {
            _tmpServerSeq = _stmt.getLong(_columnIndexOfServerSeq)
          }
          _item = SyncChangeEntity(_tmpChangeId,_tmpEntity,_tmpEntityKey,_tmpOp,_tmpValue,_tmpChangedAt,_tmpDeviceId,_tmpServerSeq)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun latestPlaylistEdit(syncId: String, prefix: String): Long? {
    val _sql: String = "SELECT MAX(changedAt) FROM sync_change WHERE (entity = 'lp' AND entityKey = ? AND op != 'DELETE') OR (entity = 'lp_order' AND entityKey = ?) OR (entity = 'lp_track' AND substr(entityKey, 1, length(?)) = ?)"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 3
        _stmt.bindText(_argIndex, prefix)
        _argIndex = 4
        _stmt.bindText(_argIndex, prefix)
        val _result: Long?
        if (_stmt.step()) {
          val _tmp: Long?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0)
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun songs(ids: List<String>): List<SongEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM song WHERE videoId IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfVideoId: Int = getColumnIndexOrThrow(_stmt, "videoId")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfArtistId: Int = getColumnIndexOrThrow(_stmt, "artistId")
        val _columnIndexOfArtistName: Int = getColumnIndexOrThrow(_stmt, "artistName")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfIsAvailable: Int = getColumnIndexOrThrow(_stmt, "isAvailable")
        val _columnIndexOfIsExplicit: Int = getColumnIndexOrThrow(_stmt, "isExplicit")
        val _columnIndexOfLikeStatus: Int = getColumnIndexOrThrow(_stmt, "likeStatus")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfVideoType: Int = getColumnIndexOrThrow(_stmt, "videoType")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfResultType: Int = getColumnIndexOrThrow(_stmt, "resultType")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfCanvasUrl: Int = getColumnIndexOrThrow(_stmt, "canvasUrl")
        val _columnIndexOfCanvasThumbUrl: Int = getColumnIndexOrThrow(_stmt, "canvasThumbUrl")
        val _result: MutableList<SongEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: SongEntity
          val _tmpVideoId: String
          _tmpVideoId = _stmt.getText(_columnIndexOfVideoId)
          val _tmpAlbumId: String?
          if (_stmt.isNull(_columnIndexOfAlbumId)) {
            _tmpAlbumId = null
          } else {
            _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          }
          val _tmpAlbumName: String?
          if (_stmt.isNull(_columnIndexOfAlbumName)) {
            _tmpAlbumName = null
          } else {
            _tmpAlbumName = _stmt.getText(_columnIndexOfAlbumName)
          }
          val _tmpArtistId: List<String>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfArtistId)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfArtistId)
          }
          _tmpArtistId = __converters().fromString(_tmp)
          val _tmpArtistName: List<String>?
          val _tmp_1: String?
          if (_stmt.isNull(_columnIndexOfArtistName)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfArtistName)
          }
          _tmpArtistName = __converters().fromString(_tmp_1)
          val _tmpDuration: String
          _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpIsAvailable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsAvailable).toInt()
          _tmpIsAvailable = _tmp_2 != 0
          val _tmpIsExplicit: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsExplicit).toInt()
          _tmpIsExplicit = _tmp_3 != 0
          val _tmpLikeStatus: String
          _tmpLikeStatus = _stmt.getText(_columnIndexOfLikeStatus)
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpVideoType: String
          _tmpVideoType = _stmt.getText(_columnIndexOfVideoType)
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpResultType: String?
          if (_stmt.isNull(_columnIndexOfResultType)) {
            _tmpResultType = null
          } else {
            _tmpResultType = _stmt.getText(_columnIndexOfResultType)
          }
          val _tmpLiked: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_4 != 0
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_5)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_6)
          val _tmpInLibrary: LocalDateTime
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_8: LocalDateTime? = __converters().fromTimestamp(_tmp_7)
          if (_tmp_8 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_8
          }
          val _tmpCanvasUrl: String?
          if (_stmt.isNull(_columnIndexOfCanvasUrl)) {
            _tmpCanvasUrl = null
          } else {
            _tmpCanvasUrl = _stmt.getText(_columnIndexOfCanvasUrl)
          }
          val _tmpCanvasThumbUrl: String?
          if (_stmt.isNull(_columnIndexOfCanvasThumbUrl)) {
            _tmpCanvasThumbUrl = null
          } else {
            _tmpCanvasThumbUrl = _stmt.getText(_columnIndexOfCanvasThumbUrl)
          }
          _item_1 = SongEntity(_tmpVideoId,_tmpAlbumId,_tmpAlbumName,_tmpArtistId,_tmpArtistName,_tmpDuration,_tmpDurationSeconds,_tmpIsAvailable,_tmpIsExplicit,_tmpLikeStatus,_tmpThumbnails,_tmpTitle,_tmpVideoType,_tmpCategory,_tmpResultType,_tmpLiked,_tmpTotalPlayTime,_tmpDownloadState,_tmpFavoriteAt,_tmpDownloadedAt,_tmpInLibrary,_tmpCanvasUrl,_tmpCanvasThumbUrl)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun albums(ids: List<String>): List<AlbumEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM album WHERE browseId IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfArtistId: Int = getColumnIndexOrThrow(_stmt, "artistId")
        val _columnIndexOfArtistName: Int = getColumnIndexOrThrow(_stmt, "artistName")
        val _columnIndexOfAudioPlaylistId: Int = getColumnIndexOrThrow(_stmt, "audioPlaylistId")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfTrackCount: Int = getColumnIndexOrThrow(_stmt, "trackCount")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _result: MutableList<AlbumEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: AlbumEntity
          val _tmpBrowseId: String
          _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          val _tmpArtistId: List<String?>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfArtistId)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfArtistId)
          }
          _tmpArtistId = __converters().fromStringNull(_tmp)
          val _tmpArtistName: List<String>?
          val _tmp_1: String?
          if (_stmt.isNull(_columnIndexOfArtistName)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfArtistName)
          }
          _tmpArtistName = __converters().fromString(_tmp_1)
          val _tmpAudioPlaylistId: String
          _tmpAudioPlaylistId = _stmt.getText(_columnIndexOfAudioPlaylistId)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpDuration: String?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          }
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpTrackCount: Int
          _tmpTrackCount = _stmt.getLong(_columnIndexOfTrackCount).toInt()
          val _tmpTracks: List<String>?
          val _tmp_2: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_2)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpYear: String?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getText(_columnIndexOfYear)
          }
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_5: LocalDateTime? = __converters().fromTimestamp(_tmp_4)
          if (_tmp_5 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_5
          }
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_6)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_7)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          _item_1 = AlbumEntity(_tmpBrowseId,_tmpArtistId,_tmpArtistName,_tmpAudioPlaylistId,_tmpDescription,_tmpDuration,_tmpDurationSeconds,_tmpThumbnails,_tmpTitle,_tmpTrackCount,_tmpTracks,_tmpType,_tmpYear,_tmpLiked,_tmpInLibrary,_tmpFavoriteAt,_tmpDownloadedAt,_tmpDownloadState)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun artists(ids: List<String>): List<ArtistEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM artist WHERE channelId IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfFollowed: Int = getColumnIndexOrThrow(_stmt, "followed")
        val _columnIndexOfFollowedAt: Int = getColumnIndexOrThrow(_stmt, "followedAt")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfNameLogoUrl: Int = getColumnIndexOrThrow(_stmt, "nameLogoUrl")
        val _columnIndexOfNameLogoColor: Int = getColumnIndexOrThrow(_stmt, "nameLogoColor")
        val _result: MutableList<ArtistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: ArtistEntity
          val _tmpChannelId: String
          _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpFollowed: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfFollowed).toInt()
          _tmpFollowed = _tmp != 0
          val _tmpFollowedAt: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfFollowedAt)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfFollowedAt)
          }
          _tmpFollowedAt = __converters().fromTimestamp(_tmp_1)
          val _tmpInLibrary: LocalDateTime
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_3: LocalDateTime? = __converters().fromTimestamp(_tmp_2)
          if (_tmp_3 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_3
          }
          val _tmpNameLogoUrl: String?
          if (_stmt.isNull(_columnIndexOfNameLogoUrl)) {
            _tmpNameLogoUrl = null
          } else {
            _tmpNameLogoUrl = _stmt.getText(_columnIndexOfNameLogoUrl)
          }
          val _tmpNameLogoColor: String?
          if (_stmt.isNull(_columnIndexOfNameLogoColor)) {
            _tmpNameLogoColor = null
          } else {
            _tmpNameLogoColor = _stmt.getText(_columnIndexOfNameLogoColor)
          }
          _item_1 = ArtistEntity(_tmpChannelId,_tmpName,_tmpThumbnails,_tmpFollowed,_tmpFollowedAt,_tmpInLibrary,_tmpNameLogoUrl,_tmpNameLogoColor)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun playlists(ids: List<String>): List<PlaylistEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM playlist WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfPrivacy: Int = getColumnIndexOrThrow(_stmt, "privacy")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfTrackCount: Int = getColumnIndexOrThrow(_stmt, "trackCount")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _result: MutableList<PlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpAuthor: String?
          if (_stmt.isNull(_columnIndexOfAuthor)) {
            _tmpAuthor = null
          } else {
            _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          }
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpDuration: String
          _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpPrivacy: String
          _tmpPrivacy = _stmt.getText(_columnIndexOfPrivacy)
          val _tmpThumbnails: String
          _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpTrackCount: Int
          _tmpTrackCount = _stmt.getLong(_columnIndexOfTrackCount).toInt()
          val _tmpTracks: List<String>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp)
          val _tmpYear: String?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getText(_columnIndexOfYear)
          }
          val _tmpLiked: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_1 != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_3: LocalDateTime? = __converters().fromTimestamp(_tmp_2)
          if (_tmp_3 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_3
          }
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_4)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_5)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          _item_1 = PlaylistEntity(_tmpId,_tmpAuthor,_tmpDescription,_tmpDuration,_tmpDurationSeconds,_tmpPrivacy,_tmpThumbnails,_tmpTitle,_tmpTrackCount,_tmpTracks,_tmpYear,_tmpLiked,_tmpInLibrary,_tmpFavoriteAt,_tmpDownloadedAt,_tmpDownloadState)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun podcasts(ids: List<String>): List<PodcastsEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM podcast_table WHERE podcastId IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfPodcastId: Int = getColumnIndexOrThrow(_stmt, "podcastId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthorId: Int = getColumnIndexOrThrow(_stmt, "authorId")
        val _columnIndexOfAuthorName: Int = getColumnIndexOrThrow(_stmt, "authorName")
        val _columnIndexOfAuthorThumbnail: Int = getColumnIndexOrThrow(_stmt, "authorThumbnail")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteTime: Int = getColumnIndexOrThrow(_stmt, "favoriteTime")
        val _columnIndexOfListEpisodes: Int = getColumnIndexOrThrow(_stmt, "listEpisodes")
        val _result: MutableList<PodcastsEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: PodcastsEntity
          val _tmpPodcastId: String
          _tmpPodcastId = _stmt.getText(_columnIndexOfPodcastId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthorId: String
          _tmpAuthorId = _stmt.getText(_columnIndexOfAuthorId)
          val _tmpAuthorName: String
          _tmpAuthorName = _stmt.getText(_columnIndexOfAuthorName)
          val _tmpAuthorThumbnail: String?
          if (_stmt.isNull(_columnIndexOfAuthorThumbnail)) {
            _tmpAuthorThumbnail = null
          } else {
            _tmpAuthorThumbnail = _stmt.getText(_columnIndexOfAuthorThumbnail)
          }
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_2: LocalDateTime? = __converters().fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_2
          }
          val _tmpFavoriteTime: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteTime)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfFavoriteTime)
          }
          _tmpFavoriteTime = __converters().fromTimestamp(_tmp_3)
          val _tmpListEpisodes: List<String>
          val _tmp_4: String?
          if (_stmt.isNull(_columnIndexOfListEpisodes)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getText(_columnIndexOfListEpisodes)
          }
          val _tmp_5: List<String>? = __converters().fromString(_tmp_4)
          if (_tmp_5 == null) {
            error("Expected NON-NULL 'kotlin.collections.List<kotlin.String>', but it was NULL.")
          } else {
            _tmpListEpisodes = _tmp_5
          }
          _item_1 = PodcastsEntity(_tmpPodcastId,_tmpTitle,_tmpAuthorId,_tmpAuthorName,_tmpAuthorThumbnail,_tmpDescription,_tmpThumbnail,_tmpIsFavorite,_tmpInLibrary,_tmpFavoriteTime,_tmpListEpisodes)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun likedSongs(): List<SongEntity> {
    val _sql: String = "SELECT * FROM song WHERE liked = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfVideoId: Int = getColumnIndexOrThrow(_stmt, "videoId")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfArtistId: Int = getColumnIndexOrThrow(_stmt, "artistId")
        val _columnIndexOfArtistName: Int = getColumnIndexOrThrow(_stmt, "artistName")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfIsAvailable: Int = getColumnIndexOrThrow(_stmt, "isAvailable")
        val _columnIndexOfIsExplicit: Int = getColumnIndexOrThrow(_stmt, "isExplicit")
        val _columnIndexOfLikeStatus: Int = getColumnIndexOrThrow(_stmt, "likeStatus")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfVideoType: Int = getColumnIndexOrThrow(_stmt, "videoType")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfResultType: Int = getColumnIndexOrThrow(_stmt, "resultType")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfCanvasUrl: Int = getColumnIndexOrThrow(_stmt, "canvasUrl")
        val _columnIndexOfCanvasThumbUrl: Int = getColumnIndexOrThrow(_stmt, "canvasThumbUrl")
        val _result: MutableList<SongEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongEntity
          val _tmpVideoId: String
          _tmpVideoId = _stmt.getText(_columnIndexOfVideoId)
          val _tmpAlbumId: String?
          if (_stmt.isNull(_columnIndexOfAlbumId)) {
            _tmpAlbumId = null
          } else {
            _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          }
          val _tmpAlbumName: String?
          if (_stmt.isNull(_columnIndexOfAlbumName)) {
            _tmpAlbumName = null
          } else {
            _tmpAlbumName = _stmt.getText(_columnIndexOfAlbumName)
          }
          val _tmpArtistId: List<String>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfArtistId)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfArtistId)
          }
          _tmpArtistId = __converters().fromString(_tmp)
          val _tmpArtistName: List<String>?
          val _tmp_1: String?
          if (_stmt.isNull(_columnIndexOfArtistName)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfArtistName)
          }
          _tmpArtistName = __converters().fromString(_tmp_1)
          val _tmpDuration: String
          _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpIsAvailable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsAvailable).toInt()
          _tmpIsAvailable = _tmp_2 != 0
          val _tmpIsExplicit: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsExplicit).toInt()
          _tmpIsExplicit = _tmp_3 != 0
          val _tmpLikeStatus: String
          _tmpLikeStatus = _stmt.getText(_columnIndexOfLikeStatus)
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpVideoType: String
          _tmpVideoType = _stmt.getText(_columnIndexOfVideoType)
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpResultType: String?
          if (_stmt.isNull(_columnIndexOfResultType)) {
            _tmpResultType = null
          } else {
            _tmpResultType = _stmt.getText(_columnIndexOfResultType)
          }
          val _tmpLiked: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_4 != 0
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_5)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_6)
          val _tmpInLibrary: LocalDateTime
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_8: LocalDateTime? = __converters().fromTimestamp(_tmp_7)
          if (_tmp_8 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_8
          }
          val _tmpCanvasUrl: String?
          if (_stmt.isNull(_columnIndexOfCanvasUrl)) {
            _tmpCanvasUrl = null
          } else {
            _tmpCanvasUrl = _stmt.getText(_columnIndexOfCanvasUrl)
          }
          val _tmpCanvasThumbUrl: String?
          if (_stmt.isNull(_columnIndexOfCanvasThumbUrl)) {
            _tmpCanvasThumbUrl = null
          } else {
            _tmpCanvasThumbUrl = _stmt.getText(_columnIndexOfCanvasThumbUrl)
          }
          _item = SongEntity(_tmpVideoId,_tmpAlbumId,_tmpAlbumName,_tmpArtistId,_tmpArtistName,_tmpDuration,_tmpDurationSeconds,_tmpIsAvailable,_tmpIsExplicit,_tmpLikeStatus,_tmpThumbnails,_tmpTitle,_tmpVideoType,_tmpCategory,_tmpResultType,_tmpLiked,_tmpTotalPlayTime,_tmpDownloadState,_tmpFavoriteAt,_tmpDownloadedAt,_tmpInLibrary,_tmpCanvasUrl,_tmpCanvasThumbUrl)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun followedArtists(): List<ArtistEntity> {
    val _sql: String = "SELECT * FROM artist WHERE followed = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfFollowed: Int = getColumnIndexOrThrow(_stmt, "followed")
        val _columnIndexOfFollowedAt: Int = getColumnIndexOrThrow(_stmt, "followedAt")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfNameLogoUrl: Int = getColumnIndexOrThrow(_stmt, "nameLogoUrl")
        val _columnIndexOfNameLogoColor: Int = getColumnIndexOrThrow(_stmt, "nameLogoColor")
        val _result: MutableList<ArtistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ArtistEntity
          val _tmpChannelId: String
          _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpFollowed: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfFollowed).toInt()
          _tmpFollowed = _tmp != 0
          val _tmpFollowedAt: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfFollowedAt)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfFollowedAt)
          }
          _tmpFollowedAt = __converters().fromTimestamp(_tmp_1)
          val _tmpInLibrary: LocalDateTime
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_3: LocalDateTime? = __converters().fromTimestamp(_tmp_2)
          if (_tmp_3 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_3
          }
          val _tmpNameLogoUrl: String?
          if (_stmt.isNull(_columnIndexOfNameLogoUrl)) {
            _tmpNameLogoUrl = null
          } else {
            _tmpNameLogoUrl = _stmt.getText(_columnIndexOfNameLogoUrl)
          }
          val _tmpNameLogoColor: String?
          if (_stmt.isNull(_columnIndexOfNameLogoColor)) {
            _tmpNameLogoColor = null
          } else {
            _tmpNameLogoColor = _stmt.getText(_columnIndexOfNameLogoColor)
          }
          _item = ArtistEntity(_tmpChannelId,_tmpName,_tmpThumbnails,_tmpFollowed,_tmpFollowedAt,_tmpInLibrary,_tmpNameLogoUrl,_tmpNameLogoColor)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun likedAlbums(): List<AlbumEntity> {
    val _sql: String = "SELECT * FROM album WHERE liked = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfArtistId: Int = getColumnIndexOrThrow(_stmt, "artistId")
        val _columnIndexOfArtistName: Int = getColumnIndexOrThrow(_stmt, "artistName")
        val _columnIndexOfAudioPlaylistId: Int = getColumnIndexOrThrow(_stmt, "audioPlaylistId")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfTrackCount: Int = getColumnIndexOrThrow(_stmt, "trackCount")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _result: MutableList<AlbumEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AlbumEntity
          val _tmpBrowseId: String
          _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          val _tmpArtistId: List<String?>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfArtistId)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfArtistId)
          }
          _tmpArtistId = __converters().fromStringNull(_tmp)
          val _tmpArtistName: List<String>?
          val _tmp_1: String?
          if (_stmt.isNull(_columnIndexOfArtistName)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfArtistName)
          }
          _tmpArtistName = __converters().fromString(_tmp_1)
          val _tmpAudioPlaylistId: String
          _tmpAudioPlaylistId = _stmt.getText(_columnIndexOfAudioPlaylistId)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpDuration: String?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          }
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpThumbnails: String?
          if (_stmt.isNull(_columnIndexOfThumbnails)) {
            _tmpThumbnails = null
          } else {
            _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpTrackCount: Int
          _tmpTrackCount = _stmt.getLong(_columnIndexOfTrackCount).toInt()
          val _tmpTracks: List<String>?
          val _tmp_2: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_2)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpYear: String?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getText(_columnIndexOfYear)
          }
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_5: LocalDateTime? = __converters().fromTimestamp(_tmp_4)
          if (_tmp_5 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_5
          }
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_6)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_7)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          _item = AlbumEntity(_tmpBrowseId,_tmpArtistId,_tmpArtistName,_tmpAudioPlaylistId,_tmpDescription,_tmpDuration,_tmpDurationSeconds,_tmpThumbnails,_tmpTitle,_tmpTrackCount,_tmpTracks,_tmpType,_tmpYear,_tmpLiked,_tmpInLibrary,_tmpFavoriteAt,_tmpDownloadedAt,_tmpDownloadState)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun likedPlaylists(): List<PlaylistEntity> {
    val _sql: String = "SELECT * FROM playlist WHERE liked = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfDurationSeconds: Int = getColumnIndexOrThrow(_stmt, "durationSeconds")
        val _columnIndexOfPrivacy: Int = getColumnIndexOrThrow(_stmt, "privacy")
        val _columnIndexOfThumbnails: Int = getColumnIndexOrThrow(_stmt, "thumbnails")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfTrackCount: Int = getColumnIndexOrThrow(_stmt, "trackCount")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteAt: Int = getColumnIndexOrThrow(_stmt, "favoriteAt")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _result: MutableList<PlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpAuthor: String?
          if (_stmt.isNull(_columnIndexOfAuthor)) {
            _tmpAuthor = null
          } else {
            _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          }
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpDuration: String
          _tmpDuration = _stmt.getText(_columnIndexOfDuration)
          val _tmpDurationSeconds: Int
          _tmpDurationSeconds = _stmt.getLong(_columnIndexOfDurationSeconds).toInt()
          val _tmpPrivacy: String
          _tmpPrivacy = _stmt.getText(_columnIndexOfPrivacy)
          val _tmpThumbnails: String
          _tmpThumbnails = _stmt.getText(_columnIndexOfThumbnails)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpTrackCount: Int
          _tmpTrackCount = _stmt.getLong(_columnIndexOfTrackCount).toInt()
          val _tmpTracks: List<String>?
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp)
          val _tmpYear: String?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getText(_columnIndexOfYear)
          }
          val _tmpLiked: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_1 != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_3: LocalDateTime? = __converters().fromTimestamp(_tmp_2)
          if (_tmp_3 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_3
          }
          val _tmpFavoriteAt: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteAt)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfFavoriteAt)
          }
          _tmpFavoriteAt = __converters().fromTimestamp(_tmp_4)
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_5)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          _item = PlaylistEntity(_tmpId,_tmpAuthor,_tmpDescription,_tmpDuration,_tmpDurationSeconds,_tmpPrivacy,_tmpThumbnails,_tmpTitle,_tmpTrackCount,_tmpTracks,_tmpYear,_tmpLiked,_tmpInLibrary,_tmpFavoriteAt,_tmpDownloadedAt,_tmpDownloadState)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun favoritePodcasts(): List<PodcastsEntity> {
    val _sql: String = "SELECT * FROM podcast_table WHERE isFavorite = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfPodcastId: Int = getColumnIndexOrThrow(_stmt, "podcastId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthorId: Int = getColumnIndexOrThrow(_stmt, "authorId")
        val _columnIndexOfAuthorName: Int = getColumnIndexOrThrow(_stmt, "authorName")
        val _columnIndexOfAuthorThumbnail: Int = getColumnIndexOrThrow(_stmt, "authorThumbnail")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfFavoriteTime: Int = getColumnIndexOrThrow(_stmt, "favoriteTime")
        val _columnIndexOfListEpisodes: Int = getColumnIndexOrThrow(_stmt, "listEpisodes")
        val _result: MutableList<PodcastsEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PodcastsEntity
          val _tmpPodcastId: String
          _tmpPodcastId = _stmt.getText(_columnIndexOfPodcastId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthorId: String
          _tmpAuthorId = _stmt.getText(_columnIndexOfAuthorId)
          val _tmpAuthorName: String
          _tmpAuthorName = _stmt.getText(_columnIndexOfAuthorName)
          val _tmpAuthorThumbnail: String?
          if (_stmt.isNull(_columnIndexOfAuthorThumbnail)) {
            _tmpAuthorThumbnail = null
          } else {
            _tmpAuthorThumbnail = _stmt.getText(_columnIndexOfAuthorThumbnail)
          }
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          val _tmpInLibrary: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_2: LocalDateTime? = __converters().fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_2
          }
          val _tmpFavoriteTime: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfFavoriteTime)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfFavoriteTime)
          }
          _tmpFavoriteTime = __converters().fromTimestamp(_tmp_3)
          val _tmpListEpisodes: List<String>
          val _tmp_4: String?
          if (_stmt.isNull(_columnIndexOfListEpisodes)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getText(_columnIndexOfListEpisodes)
          }
          val _tmp_5: List<String>? = __converters().fromString(_tmp_4)
          if (_tmp_5 == null) {
            error("Expected NON-NULL 'kotlin.collections.List<kotlin.String>', but it was NULL.")
          } else {
            _tmpListEpisodes = _tmp_5
          }
          _item = PodcastsEntity(_tmpPodcastId,_tmpTitle,_tmpAuthorId,_tmpAuthorName,_tmpAuthorThumbnail,_tmpDescription,_tmpThumbnail,_tmpIsFavorite,_tmpInLibrary,_tmpFavoriteTime,_tmpListEpisodes)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun localPlaylists(): List<LocalPlaylistEntity> {
    val _sql: String = "SELECT * FROM local_playlist"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfYoutubePlaylistId: Int = getColumnIndexOrThrow(_stmt, "youtubePlaylistId")
        val _columnIndexOfSyncState: Int = getColumnIndexOrThrow(_stmt, "youtube_sync_state")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _result: MutableList<LocalPlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: LocalPlaylistEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpInLibrary: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_1
          }
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_2)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpYoutubePlaylistId: String?
          if (_stmt.isNull(_columnIndexOfYoutubePlaylistId)) {
            _tmpYoutubePlaylistId = null
          } else {
            _tmpYoutubePlaylistId = _stmt.getText(_columnIndexOfYoutubePlaylistId)
          }
          val _tmpSyncState: Int
          _tmpSyncState = _stmt.getLong(_columnIndexOfSyncState).toInt()
          val _tmpTracks: List<String>?
          val _tmp_3: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_3)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          _item = LocalPlaylistEntity(_tmpId,_tmpTitle,_tmpThumbnail,_tmpInLibrary,_tmpDownloadedAt,_tmpDownloadState,_tmpYoutubePlaylistId,_tmpSyncState,_tmpTracks,_tmpSyncId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun localPlaylist(id: Long): LocalPlaylistEntity? {
    val _sql: String = "SELECT * FROM local_playlist WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfYoutubePlaylistId: Int = getColumnIndexOrThrow(_stmt, "youtubePlaylistId")
        val _columnIndexOfSyncState: Int = getColumnIndexOrThrow(_stmt, "youtube_sync_state")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _result: LocalPlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpInLibrary: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_1
          }
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_2)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpYoutubePlaylistId: String?
          if (_stmt.isNull(_columnIndexOfYoutubePlaylistId)) {
            _tmpYoutubePlaylistId = null
          } else {
            _tmpYoutubePlaylistId = _stmt.getText(_columnIndexOfYoutubePlaylistId)
          }
          val _tmpSyncState: Int
          _tmpSyncState = _stmt.getLong(_columnIndexOfSyncState).toInt()
          val _tmpTracks: List<String>?
          val _tmp_3: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_3)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          _result = LocalPlaylistEntity(_tmpId,_tmpTitle,_tmpThumbnail,_tmpInLibrary,_tmpDownloadedAt,_tmpDownloadState,_tmpYoutubePlaylistId,_tmpSyncState,_tmpTracks,_tmpSyncId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun localPlaylistBySyncId(syncId: String): LocalPlaylistEntity? {
    val _sql: String = "SELECT * FROM local_playlist WHERE syncId = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfYoutubePlaylistId: Int = getColumnIndexOrThrow(_stmt, "youtubePlaylistId")
        val _columnIndexOfSyncState: Int = getColumnIndexOrThrow(_stmt, "youtube_sync_state")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _result: LocalPlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpInLibrary: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_1
          }
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_2)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpYoutubePlaylistId: String?
          if (_stmt.isNull(_columnIndexOfYoutubePlaylistId)) {
            _tmpYoutubePlaylistId = null
          } else {
            _tmpYoutubePlaylistId = _stmt.getText(_columnIndexOfYoutubePlaylistId)
          }
          val _tmpSyncState: Int
          _tmpSyncState = _stmt.getLong(_columnIndexOfSyncState).toInt()
          val _tmpTracks: List<String>?
          val _tmp_3: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_3)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          _result = LocalPlaylistEntity(_tmpId,_tmpTitle,_tmpThumbnail,_tmpInLibrary,_tmpDownloadedAt,_tmpDownloadState,_tmpYoutubePlaylistId,_tmpSyncState,_tmpTracks,_tmpSyncId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun localPlaylistByYoutubeIds(youtubeIds: List<String>): LocalPlaylistEntity? {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM local_playlist WHERE youtubePlaylistId IN (")
    val _inputSize: Int = youtubeIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") LIMIT 1")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in youtubeIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfYoutubePlaylistId: Int = getColumnIndexOrThrow(_stmt, "youtubePlaylistId")
        val _columnIndexOfSyncState: Int = getColumnIndexOrThrow(_stmt, "youtube_sync_state")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _result: LocalPlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpInLibrary: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_1
          }
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_2)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpYoutubePlaylistId: String?
          if (_stmt.isNull(_columnIndexOfYoutubePlaylistId)) {
            _tmpYoutubePlaylistId = null
          } else {
            _tmpYoutubePlaylistId = _stmt.getText(_columnIndexOfYoutubePlaylistId)
          }
          val _tmpSyncState: Int
          _tmpSyncState = _stmt.getLong(_columnIndexOfSyncState).toInt()
          val _tmpTracks: List<String>?
          val _tmp_3: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_3)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          _result = LocalPlaylistEntity(_tmpId,_tmpTitle,_tmpThumbnail,_tmpInLibrary,_tmpDownloadedAt,_tmpDownloadState,_tmpYoutubePlaylistId,_tmpSyncState,_tmpTracks,_tmpSyncId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setVideoIdFor(videoId: String, youtubeIds: List<String>): String? {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT setVideoId FROM set_video_id WHERE videoId = ")
    _stringBuilder.append("?")
    _stringBuilder.append(" AND youtubePlaylistId IN (")
    val _inputSize: Int = youtubeIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND setVideoId IS NOT NULL LIMIT 1")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, videoId)
        _argIndex = 2
        for (_item: String in youtubeIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _result: String?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getText(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun localPlaylistsByTitle(title: String): List<LocalPlaylistEntity> {
    val _sql: String = "SELECT * FROM local_playlist WHERE title = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, title)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDownloadedAt: Int = getColumnIndexOrThrow(_stmt, "downloadedAt")
        val _columnIndexOfDownloadState: Int = getColumnIndexOrThrow(_stmt, "downloadState")
        val _columnIndexOfYoutubePlaylistId: Int = getColumnIndexOrThrow(_stmt, "youtubePlaylistId")
        val _columnIndexOfSyncState: Int = getColumnIndexOrThrow(_stmt, "youtube_sync_state")
        val _columnIndexOfTracks: Int = getColumnIndexOrThrow(_stmt, "tracks")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _result: MutableList<LocalPlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: LocalPlaylistEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpThumbnail: String?
          if (_stmt.isNull(_columnIndexOfThumbnail)) {
            _tmpThumbnail = null
          } else {
            _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          }
          val _tmpInLibrary: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfInLibrary)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpInLibrary = _tmp_1
          }
          val _tmpDownloadedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDownloadedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDownloadedAt)
          }
          _tmpDownloadedAt = __converters().fromTimestamp(_tmp_2)
          val _tmpDownloadState: Int
          _tmpDownloadState = _stmt.getLong(_columnIndexOfDownloadState).toInt()
          val _tmpYoutubePlaylistId: String?
          if (_stmt.isNull(_columnIndexOfYoutubePlaylistId)) {
            _tmpYoutubePlaylistId = null
          } else {
            _tmpYoutubePlaylistId = _stmt.getText(_columnIndexOfYoutubePlaylistId)
          }
          val _tmpSyncState: Int
          _tmpSyncState = _stmt.getLong(_columnIndexOfSyncState).toInt()
          val _tmpTracks: List<String>?
          val _tmp_3: String?
          if (_stmt.isNull(_columnIndexOfTracks)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getText(_columnIndexOfTracks)
          }
          _tmpTracks = __converters().fromString(_tmp_3)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          _item = LocalPlaylistEntity(_tmpId,_tmpTitle,_tmpThumbnail,_tmpInLibrary,_tmpDownloadedAt,_tmpDownloadState,_tmpYoutubePlaylistId,_tmpSyncState,_tmpTracks,_tmpSyncId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun sentPlaylistRows(syncId: String, prefix: String): Int {
    val _sql: String = "SELECT COUNT(*) FROM sync_change WHERE serverSeq IS NOT NULL AND (((entity = 'lp' OR entity = 'lp_order') AND entityKey = ?) OR (entity = 'lp_track' AND substr(entityKey, 1, length(?)) = ?))"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindText(_argIndex, prefix)
        _argIndex = 3
        _stmt.bindText(_argIndex, prefix)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pendingPlaylistRows(syncId: String, prefix: String): Int {
    val _sql: String = "SELECT COUNT(*) FROM sync_change WHERE serverSeq IS NULL AND (((entity = 'lp' OR entity = 'lp_order') AND entityKey = ?) OR (entity = 'lp_track' AND substr(entityKey, 1, length(?)) = ?))"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindText(_argIndex, prefix)
        _argIndex = 3
        _stmt.bindText(_argIndex, prefix)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun firstPlaylistSeq(syncId: String, prefix: String): Long? {
    val _sql: String = "SELECT MIN(serverSeq) FROM sync_change WHERE ((entity = 'lp' OR entity = 'lp_order') AND entityKey = ?) OR (entity = 'lp_track' AND substr(entityKey, 1, length(?)) = ?)"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindText(_argIndex, prefix)
        _argIndex = 3
        _stmt.bindText(_argIndex, prefix)
        val _result: Long?
        if (_stmt.step()) {
          val _tmp: Long?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0)
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun playlistOrder(playlistId: Long): List<String> {
    val _sql: String = "SELECT songId FROM pair_song_local_playlist WHERE playlistId = ? ORDER BY position ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, playlistId)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pairCount(playlistId: Long, songId: String): Int {
    val _sql: String = "SELECT COUNT(*) FROM pair_song_local_playlist WHERE playlistId = ? AND songId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, playlistId)
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun lastPosition(playlistId: Long): Int {
    val _sql: String = "SELECT COALESCE(MAX(position), -1) FROM pair_song_local_playlist WHERE playlistId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, playlistId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun eventsWithoutSyncId(from: LocalDateTime): List<PlaybackEventEntity> {
    val _sql: String = "SELECT * FROM playback_event WHERE timestamp >= ? AND syncId IS NULL"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters().dateToTimestamp(from)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        val _columnIndexOfEventId: Int = getColumnIndexOrThrow(_stmt, "eventId")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfVideoId: Int = getColumnIndexOrThrow(_stmt, "videoId")
        val _columnIndexOfAlbumBrowseId: Int = getColumnIndexOrThrow(_stmt, "albumBrowseId")
        val _columnIndexOfDurationSecond: Int = getColumnIndexOrThrow(_stmt, "durationSecond")
        val _columnIndexOfListenedSecond: Int = getColumnIndexOrThrow(_stmt, "listenedSecond")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _result: MutableList<PlaybackEventEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaybackEventEntity
          val _tmpEventId: Long
          _tmpEventId = _stmt.getLong(_columnIndexOfEventId)
          val _tmpTimestamp: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfTimestamp)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfTimestamp)
          }
          val _tmp_2: LocalDateTime? = __converters().fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpTimestamp = _tmp_2
          }
          val _tmpVideoId: String
          _tmpVideoId = _stmt.getText(_columnIndexOfVideoId)
          val _tmpAlbumBrowseId: String?
          if (_stmt.isNull(_columnIndexOfAlbumBrowseId)) {
            _tmpAlbumBrowseId = null
          } else {
            _tmpAlbumBrowseId = _stmt.getText(_columnIndexOfAlbumBrowseId)
          }
          val _tmpDurationSecond: Long
          _tmpDurationSecond = _stmt.getLong(_columnIndexOfDurationSecond)
          val _tmpListenedSecond: Long
          _tmpListenedSecond = _stmt.getLong(_columnIndexOfListenedSecond)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          val _tmpDeviceId: String?
          if (_stmt.isNull(_columnIndexOfDeviceId)) {
            _tmpDeviceId = null
          } else {
            _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          }
          _item = PlaybackEventEntity(_tmpEventId,_tmpTimestamp,_tmpVideoId,_tmpAlbumBrowseId,_tmpDurationSecond,_tmpListenedSecond,_tmpSyncId,_tmpDeviceId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun ownEventSyncIdsSince(from: LocalDateTime): List<String> {
    val _sql: String = "SELECT syncId FROM playback_event WHERE timestamp >= ? AND deviceId IS NULL AND syncId IS NOT NULL"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters().dateToTimestamp(from)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun eventsBySyncId(syncIds: List<String>): List<PlaybackEventEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM playback_event WHERE syncId IN (")
    val _inputSize: Int = syncIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in syncIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfEventId: Int = getColumnIndexOrThrow(_stmt, "eventId")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfVideoId: Int = getColumnIndexOrThrow(_stmt, "videoId")
        val _columnIndexOfAlbumBrowseId: Int = getColumnIndexOrThrow(_stmt, "albumBrowseId")
        val _columnIndexOfDurationSecond: Int = getColumnIndexOrThrow(_stmt, "durationSecond")
        val _columnIndexOfListenedSecond: Int = getColumnIndexOrThrow(_stmt, "listenedSecond")
        val _columnIndexOfSyncId: Int = getColumnIndexOrThrow(_stmt, "syncId")
        val _columnIndexOfDeviceId: Int = getColumnIndexOrThrow(_stmt, "deviceId")
        val _result: MutableList<PlaybackEventEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: PlaybackEventEntity
          val _tmpEventId: Long
          _tmpEventId = _stmt.getLong(_columnIndexOfEventId)
          val _tmpTimestamp: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfTimestamp)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfTimestamp)
          }
          val _tmp_1: LocalDateTime? = __converters().fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpTimestamp = _tmp_1
          }
          val _tmpVideoId: String
          _tmpVideoId = _stmt.getText(_columnIndexOfVideoId)
          val _tmpAlbumBrowseId: String?
          if (_stmt.isNull(_columnIndexOfAlbumBrowseId)) {
            _tmpAlbumBrowseId = null
          } else {
            _tmpAlbumBrowseId = _stmt.getText(_columnIndexOfAlbumBrowseId)
          }
          val _tmpDurationSecond: Long
          _tmpDurationSecond = _stmt.getLong(_columnIndexOfDurationSecond)
          val _tmpListenedSecond: Long
          _tmpListenedSecond = _stmt.getLong(_columnIndexOfListenedSecond)
          val _tmpSyncId: String?
          if (_stmt.isNull(_columnIndexOfSyncId)) {
            _tmpSyncId = null
          } else {
            _tmpSyncId = _stmt.getText(_columnIndexOfSyncId)
          }
          val _tmpDeviceId: String?
          if (_stmt.isNull(_columnIndexOfDeviceId)) {
            _tmpDeviceId = null
          } else {
            _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId)
          }
          _item_1 = PlaybackEventEntity(_tmpEventId,_tmpTimestamp,_tmpVideoId,_tmpAlbumBrowseId,_tmpDurationSecond,_tmpListenedSecond,_tmpSyncId,_tmpDeviceId)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun eventArtists(eventId: Long): List<String> {
    val _sql: String = "SELECT channelId FROM event_artist WHERE eventId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, eventId)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun eventCount(syncId: String): Int {
    val _sql: String = "SELECT COUNT(*) FROM playback_event WHERE syncId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deletePending(entity: String, entityKey: String) {
    val _sql: String = "DELETE FROM sync_change WHERE entity = ? AND entityKey = ? AND serverSeq IS NULL"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, entity)
        _argIndex = 2
        _stmt.bindText(_argIndex, entityKey)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun markSent(changeIds: List<String>, seq: Long) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("UPDATE sync_change SET serverSeq = ")
    _stringBuilder.append("?")
    _stringBuilder.append(" WHERE changeId IN (")
    val _inputSize: Int = changeIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, seq)
        _argIndex = 2
        for (_item: String in changeIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pruneSent(before: Long) {
    val _sql: String = "DELETE FROM sync_change WHERE serverSeq IS NOT NULL AND changedAt < ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, before)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteOthers(
    entity: String,
    entityKey: String,
    keep: String,
  ) {
    val _sql: String = "DELETE FROM sync_change WHERE entity = ? AND entityKey = ? AND changeId != ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, entity)
        _argIndex = 2
        _stmt.bindText(_argIndex, entityKey)
        _argIndex = 3
        _stmt.bindText(_argIndex, keep)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearChanges() {
    val _sql: String = "DELETE FROM sync_change"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setSongLiked(
    videoId: String,
    liked: Boolean,
    at: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE song SET liked = ?, favoriteAt = ? WHERE videoId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (liked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters().dateToTimestamp(at)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, videoId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setArtistFollowed(
    channelId: String,
    followed: Boolean,
    at: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE artist SET followed = ?, followedAt = ? WHERE channelId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (followed) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters().dateToTimestamp(at)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, channelId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setAlbumLiked(
    browseId: String,
    liked: Boolean,
    at: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE album SET liked = ?, favoriteAt = ? WHERE browseId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (liked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters().dateToTimestamp(at)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, browseId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setPlaylistLiked(
    id: String,
    liked: Boolean,
    at: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE playlist SET liked = ?, favoriteAt = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (liked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters().dateToTimestamp(at)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setPodcastFavorite(
    podcastId: String,
    favorite: Boolean,
    at: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE podcast_table SET isFavorite = ?, favoriteTime = ? WHERE podcastId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (favorite) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters().dateToTimestamp(at)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, podcastId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setLocalPlaylistSyncId(id: Long, syncId: String) {
    val _sql: String = "UPDATE local_playlist SET syncId = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setLocalPlaylistLink(
    id: Long,
    youtubePlaylistId: String?,
    syncState: Int,
  ) {
    val _sql: String = "UPDATE local_playlist SET youtubePlaylistId = ?, youtube_sync_state = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (youtubePlaylistId == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, youtubePlaylistId)
        }
        _argIndex = 2
        _stmt.bindLong(_argIndex, syncState.toLong())
        _argIndex = 3
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deletePlaylistChanges(syncId: String, prefix: String) {
    val _sql: String = "DELETE FROM sync_change WHERE ((entity = 'lp' OR entity = 'lp_order') AND entityKey = ?) OR (entity = 'lp_track' AND substr(entityKey, 1, length(?)) = ?)"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindText(_argIndex, prefix)
        _argIndex = 3
        _stmt.bindText(_argIndex, prefix)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setPosition(
    playlistId: Long,
    songId: String,
    position: Int,
  ) {
    val _sql: String = "UPDATE pair_song_local_playlist SET position = ? WHERE playlistId = ? AND songId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, position.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, playlistId)
        _argIndex = 3
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setLocalPlaylistMeta(
    id: Long,
    title: String,
    thumbnail: String?,
  ) {
    val _sql: String = "UPDATE local_playlist SET title = ?, thumbnail = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, title)
        _argIndex = 2
        if (thumbnail == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, thumbnail)
        }
        _argIndex = 3
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun setEventSyncId(eventId: Long, syncId: String) {
    val _sql: String = "UPDATE playback_event SET syncId = ? WHERE eventId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, syncId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, eventId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  private fun __converters(): Converters = __converters.value

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = listOf(Converters::class)
  }
}
