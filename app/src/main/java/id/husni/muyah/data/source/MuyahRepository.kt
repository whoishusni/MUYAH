/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.data.source

import androidx.lifecycle.LiveData
import id.husni.muyah.data.source.local.LocalDataSource
import id.husni.muyah.data.source.local.database.SearchWordResult
import id.husni.muyah.data.source.local.entity.Campus
import id.husni.muyah.data.source.local.entity.Hospital
import id.husni.muyah.data.source.local.entity.Market
import id.husni.muyah.data.source.local.entity.Office
import id.husni.muyah.utils.AddDataHelper

class MuyahRepository(private val localDataSource: LocalDataSource) {

    //office
    suspend fun insertOffice(list: List<Office>) = localDataSource.insertOffice(list)
    fun getAllOffice() : LiveData<List<Office>> = localDataSource.getAllOffice()

    //campus
    suspend fun insertCampus(list: List<Campus>) = localDataSource.insertCampus(list)
    fun getAllCampus(): LiveData<List<Campus>> = localDataSource.getAllCampus()

    //market
    suspend fun insertMarket(list: List<Market>) = localDataSource.insertMarket(list)
    fun getAllMarket(): LiveData<List<Market>> = localDataSource.getAllMarket()

    //hospital
    suspend fun insertHospital(list: List<Hospital>) = localDataSource.insertHospital(list)
    fun getAllHospital(): LiveData<List<Hospital>> = localDataSource.getAllHospital()

    suspend fun ensureAllSeeded() {
        if (localDataSource.getOfficeCount() == 0) {
            localDataSource.insertOffice(AddDataHelper.addOffice())
        }
        if (localDataSource.getCampusCount() == 0) {
            localDataSource.insertCampus(AddDataHelper.addCampus())
        }
        if (localDataSource.getMarketCount() == 0) {
            localDataSource.insertMarket(AddDataHelper.addMarket())
        }
        if (localDataSource.getHospitalCount() == 0) {
            localDataSource.insertHospital(AddDataHelper.addHospital())
        }
    }

    suspend fun searchIndonesianWords(query: String): List<SearchWordResult> =
        localDataSource.searchIndonesianWords(query)
}