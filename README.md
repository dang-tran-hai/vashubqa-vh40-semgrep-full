# vashubqa-vh40-semgrep-full

QC test data for SAST scans. The code is vulnerable on purpose. All passwords are fake. Do not run or deploy it.

Expected result with Semgrep 1.185.0: **43 findings** (16 ERROR, 24 WARNING, 3 INFO).

Position = start line:column - end line:column. Recommendation and Potential Impact are empty for every finding.

| No. | File | Position | Rule ID | Original severity | Severity | Codes | Tool confidence |
|---|---|---|---|---|---|---|---|
| 1 | `root_level.py` | 5:12-5:29 | `python_crypto_rule-hash-md5` | WARNING | Medium | CWE-327 |  |
| 2 | `src/csharp/OrderStore.cs` | 8:9-8:48 | `csharp_injection_rule-SQLInjection` | ERROR | High | CWE-89 |  |
| 3 | `src/csharp/UserDirectory.cs` | 5:16-5:70 | `csharp_injection_rule-LdapInjection` | WARNING | Medium | CWE-90 |  |
| 4 | `src/folder with space/search page.js` | 2:10-2:32 | `javascript_dos_rule-non-literal-regexp` | WARNING | Medium | CWE-185 |  |
| 5 | `src/go/main.go` | 12:14-12:36 | `go_unsafe_rule-unsafe` | INFO | Info | CWE-242 |  |
| 6 | `src/go/main.go` | 13:47-13:74 | `go_crypto_rule-insecure-ignore-host-key` | WARNING | Medium | CWE-322 |  |
| 7 | `src/java/ConfidenceDemo.java` | 9:9-9:129 | `java_perm_rule-OverlyPermissiveFilePermissionInline` | WARNING | Medium | CWE-732 | HIGH |
| 8 | `src/java/ConfidenceDemo.java` | 16:9-18:10 | `java_strings_rule-BadHexConversion` | WARNING | Medium | CWE-704 | HIGH |
| 9 | `src/java/ConfidenceDemo.java` | 25:9-25:36 | `java_strings_rule-FormatStringManipulation` | ERROR | High | CWE-134 | HIGH |
| 10 | `src/java/ConfidenceDemo.java` | 29:16-29:71 | `java_crypto_rule-CipherDESInsecure` | WARNING | Medium | CWE-326 |  |
| 11 | `src/java/ConfidenceDemo.java` | 29:49-29:57 | `java_crypto_rule-CipherECBMode` | ERROR | High | CWE-327 |  |
| 12 | `src/java/ConfidenceDemo.java` | 29:49-29:57 | `java_crypto_rule-CipherIntegrity` | ERROR | High | CWE-327 |  |
| 13 | `src/java/PasswordDemo.java` | 6:9-6:85 | `java_password_rule-ConstantDBPassword` | ERROR | High | CWE-259 |  |
| 14 | `src/java/PasswordDemo.java` | 6:16-6:85 | `java_password_rule-HardcodePassword` | ERROR | High | CWE-259 |  |
| 15 | `src/java/PasswordDemo.java` | 10:9-10:68 | `java_password_rule-ConstantDBPassword` | ERROR | High | CWE-259 |  |
| 16 | `src/java/PasswordDemo.java` | 10:9-10:68 | `java_password_rule-EmptyDBPassword` | ERROR | High | CWE-306 |  |
| 17 | `src/java/PasswordDemo.java` | 10:16-10:68 | `java_password_rule-HardcodePassword` | ERROR | High | CWE-259 |  |
| 18 | `src/java/PasswordDemo.java` | 14:9-14:51 | `java_password_rule-HardcodePassword` | ERROR | High | CWE-259 |  |
| 19 | `src/java/SameRuleTwice.java` | 7:9-7:36 | `java_strings_rule-FormatStringManipulation` | ERROR | High | CWE-134 | HIGH |
| 20 | `src/javascript/files.js` | 4:11-4:33 | `javascript_pathtraversal_rule-non-literal-fs-filename` | WARNING | Medium | CWE-22 |  |
| 21 | `src/javascript/files.js` | 4:35-4:58 | `javascript_pathtraversal_rule-non-literal-fs-filename` | WARNING | Medium | CWE-22 |  |
| 22 | `src/javascript/files.js` | 8:10-13:5 | `javascript_pathtraversal_rule-non-literal-fs-filename` | WARNING | Medium | CWE-22 |  |
| 23 | `src/javascript/level1/level2/level3/nested.js` | 2:10-2:32 | `javascript_dos_rule-non-literal-regexp` | WARNING | Medium | CWE-185 |  |
| 24 | `src/javascript/level1/level2/level3/nested.js` | 6:10-6:23 | `javascript_require_rule-non-literal-require` | WARNING | Medium | CWE-95 |  |
| 25 | `src/javascript/level1/level2/level3/nested.js` | 10:10-10:20 | `javascript_eval_rule-eval-with-expression` | WARNING | Medium | CWE-95 |  |
| 26 | `src/python/duplicates.py` | 5:12-5:29 | `python_crypto_rule-hash-md5` | WARNING | Medium | CWE-327 |  |
| 27 | `src/python/duplicates.py` | 9:12-9:29 | `python_crypto_rule-hash-md5` | WARNING | Medium | CWE-327 |  |
| 28 | `src/python/duplicates.py` | 13:12-13:26 | `python_crypto_rule-hash-md5` | WARNING | Medium | CWE-327 |  |
| 29 | `src/python/duplicates.py` | 13:28-13:42 | `python_crypto_rule-hash-md5` | WARNING | Medium | CWE-327 |  |
| 30 | `src/python/multi_line.py` | 5:12-9:6 | `python_escaping_rule-jinja2-autoescape-false` | WARNING | Medium | CWE-116 |  |
| 31 | `src/python/severity.py` | 6:12-6:43 | `python_exec_rule-subprocess-popen-shell-true` | ERROR | High | CWE-78 |  |
| 32 | `src/python/severity.py` | 10:12-10:45 | `python_exec_rule-subprocess-popen-shell-true` | ERROR | High | CWE-78 |  |
| 33 | `src/python/severity.py` | 14:12-14:38 | `python_random_rule-random` | INFO | Info | CWE-330 |  |
| 34 | `src/python/severity.py` | 18:12-18:37 | `python_exec_rule-subprocess-shell-TRUE` | WARNING | Medium | CWE-78 |  |
| 35 | `src/python/sql_query.py` | 2:5-2:70 | `python_sql_rule-hardcoded-sql-expression` | WARNING | Medium | CWE-89 |  |
| 36 | `src/scala/NoOwasp.scala` | 5:5-5:77 | `scala_password_rule-ConstantDBPassword` | ERROR | High | CWE-259 |  |
| 37 | `src/scala/NoOwasp.scala` | 5:5-5:77 | `scala_password_rule-HardcodePassword` | ERROR | High | CWE-259 |  |
| 38 | `src/scala/NoOwasp.scala` | 9:5-9:124 | `scala_perm_rule-OverlyPermissiveFilePermissionInline` | WARNING | Medium | CWE-732 | HIGH |
| 39 | `src/scala/NoOwasp.scala` | 13:5-13:73 | `scala_strings_rule-ImproperUnicode` | ERROR | High | CWE-176 | HIGH |
| 40 | `src/scala/XssFilter.scala` | 4:7-5:30 | `scala_xss_rule-RequestWrapper` | INFO | Info | CWE-79 |  |
| 41 | `src/typescript/Preview.tsx` | 4:10-4:66 | `javascript_react_rule-dangerouslysetinnerhtml` | WARNING | Medium | CWE-79 |  |
| 42 | `src/typescript/pattern.ts` | 2:10-2:32 | `javascript_dos_rule-non-literal-regexp` | WARNING | Medium | CWE-185 |  |
| 43 | `日本語/注文.js` | 4:10-4:31 | `javascript_pathtraversal_rule-non-literal-fs-filename` | WARNING | Medium | CWE-22 |  |
