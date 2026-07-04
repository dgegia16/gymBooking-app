package com.example.gymbooking.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

@Database(entities = [GymClass::class, Booking::class], version = 1, exportSchema = false)
abstract class GymDatabase : RoomDatabase() {

    abstract fun gymDao(): GymDao

    companion object {
        private var INSTANCE: GymDatabase? = null

        fun getDatabase(context: Context): GymDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    GymDatabase::class.java,
                    "gym_database"
                )
                    .addCallback(SeedCallback)
                    .build()
            }
            return INSTANCE!!
        }

        private object SeedCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                val dao = INSTANCE?.gymDao() ?: return
                CoroutineScope(Dispatchers.IO).launch {
                    val now = System.currentTimeMillis()
                    fun inHours(h: Long) = now + TimeUnit.HOURS.toMillis(h)

                    dao.insertClasses(
                        listOf(
                            GymClass(name = "CrossFit WOD", trainer = "Giorgi Beridze", level = "Intermediate",
                                description = "High intensity workout of the day.",
                                startTime = inHours(3), durationMin = 60, capacity = 12),
                            GymClass(name = "Brazilian Jiu-Jitsu", trainer = "Levan Kapanadze", level = "Beginner",
                                description = "Gi fundamentals: guard passing, escapes and sparring.",
                                startTime = inHours(5), durationMin = 90, capacity = 16),
                            GymClass(name = "Powerlifting Basics", trainer = "Nino Tsiklauri", level = "Beginner",
                                description = "Squat, bench and deadlift technique.",
                                startTime = inHours(8), durationMin = 75, capacity = 10),
                            GymClass(name = "Boxing Fundamentals", trainer = "Irakli Chikovani", level = "Beginner",
                                description = "Stance, footwork, jab-cross combos and pad work.",
                                startTime = inHours(49), durationMin = 60, capacity = 14)
                        )
                    )
                }
            }
        }
    }
}
