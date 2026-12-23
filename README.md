# אתגר שכיבות סמיכה

אפליקציית Android מקומית לאתגר 365 הימים של 2027.

## מצב פיתוח
המאגר נבנה מחדש מאפס. התשתית הראשונית כוללת פרויקט Android/Kotlin, שמירת נתונים מקומית, חישוב יעדי האתגר, מנגנון ספירת תנועה בסיסי ובדיקות יחידה. מסכי המוצר, זיהוי pose דרך המצלמה, יומן, חתימה ועדכונים נמצאים בשלבי פיתוח ואימות.

## Build
GitHub Actions builds a debug APK on pushes to `main`. A persistent release-signing key must be configured before install-over updates can be supported.
