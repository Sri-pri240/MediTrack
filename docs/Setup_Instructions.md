# Java Environment Setup Instructions

## 1. JDK Installation & Configuration
- **Installed Version:** Java SE Development Kit (JDK) 22
- **IDE Used:** Eclipse IDE for Java Developers
- **Verification Command:**
  ```bash
  java -version
  javac -version
  ```

## 2. Running MediTrack in Eclipse
1. Open Eclipse and import/select the `MediTrack` project (`JavaSE-22`).
2. To run unit verification tests: Right-click `TestRunner.java` -> **Run As -> Java Application**.
3. To run the main CLI application: Right-click `Main.java` -> **Run As -> Java Application**.
4. To load persisted CSV data on startup:
   - Go to **Run -> Run Configurations... -> Arguments** tab.
   - Add `--loadData` under **Program arguments** and click **Run**.

*(Note: Add screenshots of `java -version` terminal output and Eclipse console run here before final submission.)*
## 3. Execution Screenshots
![Java Version](java-version.png)
![Console Output](console-output.png)