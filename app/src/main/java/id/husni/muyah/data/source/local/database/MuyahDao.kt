/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.data.source.local.database

import androidx.lifecycle.LiveData
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import id.husni.muyah.data.source.local.entity.Campus
import id.husni.muyah.data.source.local.entity.Hospital
import id.husni.muyah.data.source.local.entity.Market
import id.husni.muyah.data.source.local.entity.Office

data class SearchWordResult(
    val id: Int,
    val word: String,
    val meaning: String,
    val example: String,
    @ColumnInfo(name = "example_meaning")
    val exampleMeaning: String,
    val category: String
)

@Dao
interface MuyahDao {
    //office word query
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOffice(list: List<Office>)

    @Query("SELECT * FROM office_word ORDER BY word ASC")
    fun getAllOffice(): LiveData<List<Office>>

    //campus word query
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCampus(list: List<Campus>)

    @Query("SELECT * FROM campus_word ORDER BY word ASC")
    fun getAllCampus(): LiveData<List<Campus>>

    //market word query
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMarket(list: List<Market>)

    @Query("SELECT * FROM market_word ORDER BY word ASC")
    fun getAllMarket(): LiveData<List<Market>>

    //hospital word query
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHospital(list: List<Hospital>)

    @Query("SELECT * FROM hospital_word ORDER BY word ASC")
    fun getAllHospital(): LiveData<List<Hospital>>

    @Query("SELECT COUNT(*) FROM office_word")
    suspend fun getOfficeCount(): Int

    @Query("SELECT COUNT(*) FROM campus_word")
    suspend fun getCampusCount(): Int

    @Query("SELECT COUNT(*) FROM market_word")
    suspend fun getMarketCount(): Int

    @Query("SELECT COUNT(*) FROM hospital_word")
    suspend fun getHospitalCount(): Int

    @Query(
        """
        SELECT id, word, meaning, example, example_meaning, 'Kantor' AS category FROM office_word WHERE word LIKE '%' || :query || '%'
        UNION ALL
        SELECT id, word, meaning, example, example_meaning, 'Kampus' AS category FROM campus_word WHERE word LIKE '%' || :query || '%'
        UNION ALL
        SELECT id, word, meaning, example, example_meaning, 'Pasar' AS category FROM market_word WHERE word LIKE '%' || :query || '%'
        UNION ALL
        SELECT id, word, meaning, example, example_meaning, 'Rumah Sakit' AS category FROM hospital_word WHERE word LIKE '%' || :query || '%'
        ORDER BY word ASC
        """
    )
    suspend fun searchIndonesianWords(query: String): List<SearchWordResult>
}