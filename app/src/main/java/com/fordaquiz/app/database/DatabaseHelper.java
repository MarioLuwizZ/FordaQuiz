package com.fordaquiz.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.fordaquiz.app.models.Question;
import com.fordaquiz.app.models.Quiz;
import com.fordaquiz.app.models.QuizResult;
import com.fordaquiz.app.models.User;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "fordaquiz.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_USERS = "users";
    public static final String TABLE_QUIZZES = "quizzes";
    public static final String TABLE_QUESTIONS = "questions";
    public static final String TABLE_RESULTS = "results";

    // Common columns
    public static final String COL_ID = "id";

    // Users columns
    public static final String COL_FULL_NAME = "full_name";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password";

    // Quizzes columns
    public static final String COL_TITLE = "title";
    public static final String COL_SUBJECT = "subject";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_TIME_LIMIT = "time_limit";

    // Questions columns
    public static final String COL_QUIZ_ID = "quiz_id";
    public static final String COL_QUESTION_TEXT = "question_text";
    public static final String COL_QUESTION_TYPE = "question_type";
    public static final String COL_OPTION_A = "option_a";
    public static final String COL_OPTION_B = "option_b";
    public static final String COL_OPTION_C = "option_c";
    public static final String COL_OPTION_D = "option_d";
    public static final String COL_CORRECT_ANSWER = "correct_answer";

    // Results columns
    public static final String COL_USER_ID = "user_id";
    public static final String COL_SCORE = "score";
    public static final String COL_TOTAL = "total";
    public static final String COL_DATE = "date";
    public static final String COL_DURATION = "duration";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users table
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FULL_NAME + " TEXT NOT NULL, " +
                COL_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_PASSWORD + " TEXT NOT NULL)");

        // Create Quizzes table
        db.execSQL("CREATE TABLE " + TABLE_QUIZZES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT NOT NULL, " +
                COL_SUBJECT + " TEXT NOT NULL, " +
                COL_DESCRIPTION + " TEXT, " +
                COL_TIME_LIMIT + " INTEGER DEFAULT 30)");

        // Create Questions table
        db.execSQL("CREATE TABLE " + TABLE_QUESTIONS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_QUIZ_ID + " INTEGER NOT NULL, " +
                COL_QUESTION_TEXT + " TEXT NOT NULL, " +
                COL_QUESTION_TYPE + " TEXT DEFAULT 'multiple_choice', " +
                COL_OPTION_A + " TEXT, " +
                COL_OPTION_B + " TEXT, " +
                COL_OPTION_C + " TEXT, " +
                COL_OPTION_D + " TEXT, " +
                COL_CORRECT_ANSWER + " TEXT NOT NULL, " +
                "FOREIGN KEY(" + COL_QUIZ_ID + ") REFERENCES " + TABLE_QUIZZES + "(" + COL_ID + "))");

        // Create Results table
        db.execSQL("CREATE TABLE " + TABLE_RESULTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_ID + " INTEGER NOT NULL, " +
                COL_QUIZ_ID + " INTEGER NOT NULL, " +
                COL_SCORE + " INTEGER NOT NULL, " +
                COL_TOTAL + " INTEGER NOT NULL, " +
                COL_DATE + " TEXT NOT NULL, " +
                COL_DURATION + " INTEGER DEFAULT 0, " +
                "FOREIGN KEY(" + COL_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COL_ID + "), " +
                "FOREIGN KEY(" + COL_QUIZ_ID + ") REFERENCES " + TABLE_QUIZZES + "(" + COL_ID + "))");

        // Seed sample data
        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESULTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUIZZES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    private void seedData(SQLiteDatabase db) {
        // ----- MATH QUIZ -----
        ContentValues mathQuiz = new ContentValues();
        mathQuiz.put(COL_TITLE, "Basic Mathematics");
        mathQuiz.put(COL_SUBJECT, "Math");
        mathQuiz.put(COL_DESCRIPTION, "Test your basic math skills");
        mathQuiz.put(COL_TIME_LIMIT, 30);
        long mathId = db.insert(TABLE_QUIZZES, null, mathQuiz);

        String[][] mathQuestions = {
            {"What is 15 + 27?", "A", "40", "42", "44", "38", "B"},
            {"What is 8 × 9?", "A", "63", "72", "81", "64", "B"},
            {"What is √144?", "A", "10", "12", "14", "16", "B"},
            {"What is 25% of 200?", "A", "25", "50", "75", "100", "B"},
            {"What is 3³?", "A", "9", "27", "81", "18", "B"},
            {"Solve: 5x = 35, x = ?", "A", "5", "7", "8", "6", "B"},
            {"What is the area of a circle with r=7? (π≈3.14)", "A", "144.23", "153.86", "162.00", "170.12", "B"},
            {"What is 2/3 + 1/6?", "A", "3/9", "5/6", "4/6", "7/12", "B"},
            {"If a triangle has angles 60° and 80°, what is the third?", "A", "30°", "40°", "50°", "60°", "B"},
            {"What is 120 ÷ 8?", "A", "12", "15", "18", "14", "B"},
        };
        insertQuestions(db, mathId, mathQuestions);

        // ----- HISTORY QUIZ -----
        ContentValues histQuiz = new ContentValues();
        histQuiz.put(COL_TITLE, "Philippine History");
        histQuiz.put(COL_SUBJECT, "History");
        histQuiz.put(COL_DESCRIPTION, "Test your knowledge of Philippine history");
        histQuiz.put(COL_TIME_LIMIT, 30);
        long histId = db.insert(TABLE_QUIZZES, null, histQuiz);

        String[][] histQuestions = {
            {"Who is the national hero of the Philippines?", "A", "Andres Bonifacio", "Jose Rizal", "Emilio Aguinaldo", "Antonio Luna", "B"},
            {"In what year did the Philippines gain independence?", "A", "1944", "1946", "1948", "1950", "B"},
            {"What was the first capital of the Philippines?", "A", "Manila", "Cebu City", "Iloilo", "Cavite", "B"},
            {"Who was the first President of the Philippines?", "A", "Manuel Quezon", "Emilio Aguinaldo", "Sergio Osmena", "Manuel Roxas", "B"},
            {"EDSA People Power Revolution occurred in what year?", "A", "1983", "1984", "1986", "1988", "C"},
            {"The Katipunan was founded by?", "A", "Jose Rizal", "Andres Bonifacio", "Emilio Aguinaldo", "Apolinario Mabini", "B"},
            {"What novel did Jose Rizal write that exposed Spanish abuses?", "A", "El Filibusterismo", "Noli Me Tangere", "Mi Ultimo Adios", "Florante at Laura", "B"},
            {"The Battle of Mactan was fought in what year?", "A", "1519", "1521", "1524", "1530", "B"},
            {"Who led the Philippines during World War II as President in exile?", "A", "Manuel Quezon", "Jose P. Laurel", "Sergio Osmena", "Manuel Roxas", "A"},
            {"What year did Ferdinand Marcos declare Martial Law?", "A", "1970", "1971", "1972", "1973", "C"},
        };
        insertQuestions(db, histId, histQuestions);

        // ----- SCIENCE QUIZ -----
        ContentValues sciQuiz = new ContentValues();
        sciQuiz.put(COL_TITLE, "General Science");
        sciQuiz.put(COL_SUBJECT, "Science");
        sciQuiz.put(COL_DESCRIPTION, "Explore general science concepts");
        sciQuiz.put(COL_TIME_LIMIT, 30);
        long sciId = db.insert(TABLE_QUIZZES, null, sciQuiz);

        String[][] sciQuestions = {
            {"What is the chemical symbol for water?", "A", "WO", "H2O", "HO2", "W2O", "B"},
            {"How many bones are in the adult human body?", "A", "196", "206", "216", "226", "B"},
            {"What is the speed of light (approx)?", "A", "200,000 km/s", "300,000 km/s", "400,000 km/s", "500,000 km/s", "B"},
            {"Which planet is closest to the sun?", "A", "Venus", "Earth", "Mercury", "Mars", "C"},
            {"What gas do plants absorb during photosynthesis?", "A", "Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen", "C"},
            {"What is the powerhouse of the cell?", "A", "Nucleus", "Ribosome", "Mitochondria", "Chloroplast", "C"},
            {"What is the atomic number of carbon?", "A", "4", "6", "8", "12", "B"},
            {"Which blood type is the universal donor?", "A", "A+", "B-", "AB+", "O-", "D"},
            {"What is Newton's first law about?", "A", "Gravity", "Inertia", "Action-Reaction", "Acceleration", "B"},
            {"The ozone layer mainly absorbs what type of radiation?", "A", "Infrared", "Visible", "UV Radiation", "X-Rays", "C"},
        };
        insertQuestions(db, sciId, sciQuestions);

        // ----- ENGLISH QUIZ -----
        ContentValues engQuiz = new ContentValues();
        engQuiz.put(COL_TITLE, "English Grammar");
        engQuiz.put(COL_SUBJECT, "English");
        engQuiz.put(COL_DESCRIPTION, "Test your grammar and vocabulary");
        engQuiz.put(COL_TIME_LIMIT, 25);
        long engId = db.insert(TABLE_QUIZZES, null, engQuiz);

        String[][] engQuestions = {
            {"Which sentence is grammatically correct?", "A", "She don't like it.", "She doesn't likes it.", "She doesn't like it.", "She not like it.", "C"},
            {"What is the plural of 'child'?", "A", "Childs", "Childes", "Children", "Childrens", "C"},
            {"Choose the correct word: The dog wagged ___ tail.", "A", "it's", "its", "it", "its'", "B"},
            {"What is a synonym for 'happy'?", "A", "Sad", "Angry", "Joyful", "Tired", "C"},
            {"What is the past tense of 'run'?", "A", "Runned", "Ran", "Run", "Ranned", "B"},
            {"Which is a proper noun?", "A", "city", "river", "Manila", "school", "C"},
            {"Choose the antonym of 'ancient':", "A", "Old", "Modern", "Historic", "Classic", "B"},
            {"What punctuation ends a question?", "A", "Period", "Comma", "Question mark", "Exclamation mark", "C"},
            {"The word 'quickly' is a:", "A", "Noun", "Verb", "Adjective", "Adverb", "D"},
            {"Complete: Neither John nor his friends ___ ready.", "A", "is", "are", "was", "be", "B"},
        };
        insertQuestions(db, engId, engQuestions);
    }

    private void insertQuestions(SQLiteDatabase db, long quizId, String[][] questions) {
        for (String[] q : questions) {
            ContentValues cv = new ContentValues();
            cv.put(COL_QUIZ_ID, quizId);
            cv.put(COL_QUESTION_TEXT, q[0]);
            cv.put(COL_QUESTION_TYPE, "multiple_choice");
            cv.put(COL_OPTION_A, q[2]);
            cv.put(COL_OPTION_B, q[3]);
            cv.put(COL_OPTION_C, q[4]);
            cv.put(COL_OPTION_D, q[5]);
            cv.put(COL_CORRECT_ANSWER, q[6]);
            db.insert(TABLE_QUESTIONS, null, cv);
        }
    }

    // ===================== USER OPERATIONS =====================

    public long registerUser(String fullName, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FULL_NAME, fullName);
        values.put(COL_EMAIL, email.toLowerCase().trim());
        values.put(COL_PASSWORD, password);
        try {
            return db.insert(TABLE_USERS, null, values);
        } catch (Exception e) {
            return -1;
        }
    }

    public User loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_ID, COL_FULL_NAME, COL_EMAIL},
                COL_EMAIL + "=? AND " + COL_PASSWORD + "=?",
                new String[]{email.toLowerCase().trim(), password},
                null, null, null);

        User user = null;
        if (cursor != null && cursor.moveToFirst()) {
            user = new User(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_FULL_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
            );
            cursor.close();
        }
        return user;
    }

    public boolean isEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_ID},
                COL_EMAIL + "=?", new String[]{email.toLowerCase().trim()},
                null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return exists;
    }

    // ===================== QUIZ OPERATIONS =====================

    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUIZZES, null, null, null, null, null, COL_SUBJECT);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Quiz quiz = new Quiz(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SUBJECT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TIME_LIMIT))
                );
                quizzes.add(quiz);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return quizzes;
    }

    public List<Quiz> getQuizzesBySubject(String subject) {
        List<Quiz> quizzes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUIZZES, null,
                COL_SUBJECT + "=?", new String[]{subject}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Quiz quiz = new Quiz(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SUBJECT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TIME_LIMIT))
                );
                quizzes.add(quiz);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return quizzes;
    }

    // ===================== QUESTION OPERATIONS =====================

    public List<Question> getQuestionsByQuizId(int quizId) {
        List<Question> questions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_QUESTIONS, null,
                COL_QUIZ_ID + "=?", new String[]{String.valueOf(quizId)},
                null, null, "RANDOM()");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Question question = new Question(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_TEXT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OPTION_A)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OPTION_B)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OPTION_C)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OPTION_D)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CORRECT_ANSWER))
                );
                questions.add(question);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return questions;
    }

    public int getQuestionCount(int quizId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_QUESTIONS + " WHERE " + COL_QUIZ_ID + "=?",
                new String[]{String.valueOf(quizId)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }

    // ===================== RESULT OPERATIONS =====================

    public long saveResult(int userId, int quizId, int score, int total, String date, int duration) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_ID, userId);
        values.put(COL_QUIZ_ID, quizId);
        values.put(COL_SCORE, score);
        values.put(COL_TOTAL, total);
        values.put(COL_DATE, date);
        values.put(COL_DURATION, duration);
        return db.insert(TABLE_RESULTS, null, values);
    }

    public List<QuizResult> getResultsByUser(int userId) {
        List<QuizResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT r.*, q." + COL_TITLE + ", q." + COL_SUBJECT +
                " FROM " + TABLE_RESULTS + " r " +
                " JOIN " + TABLE_QUIZZES + " q ON r." + COL_QUIZ_ID + " = q." + COL_ID +
                " WHERE r." + COL_USER_ID + " = ?" +
                " ORDER BY r." + COL_ID + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
        if (cursor != null && cursor.moveToFirst()) {
            do {
                QuizResult result = new QuizResult(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SUBJECT)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TOTAL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_DURATION))
                );
                results.add(result);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return results;
    }
}
