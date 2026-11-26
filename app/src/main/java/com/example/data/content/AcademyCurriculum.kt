package com.example.data.content

import com.example.core.AppLanguage
import com.example.core.tr

data class AcademyQuiz(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class AcademyModule(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val durationMinutes: Int,
    val levelLabel: String,
    val overview: String,
    val keyPoints: List<String>,
    val terminalSampleTitle: String,
    val terminalSample: String,
    val ethicsNote: String,
    val quiz: AcademyQuiz
)

object AcademyCurriculum {

    fun getModules(language: AppLanguage): List<AcademyModule> = listOf(
        AcademyModule(
            id = "intro_ethical_hacking",
            number = 1,
            title = tr(language, "Introduction to Ethical Hacking", "Introduction to Ethical Hacking", "एथिकल हैकिंग का परिचय"),
            subtitle = tr(language, "White Hat vs Black Hat, Permission & Legal Rules", "White Hat vs Black Hat, Authorization & Legal Scope", "व्हाइट हैट बनाम ब्लैक हैट और कानूनी नियम"),
            durationMinutes = 8,
            levelLabel = tr(language, "Foundation", "Foundation", "आधारभूत"),
            overview = tr(
                language,
                "Ethical hacking ka matlab hai system owner ki written permission (authorization) ke saath security kamzoriyon ko dhoondhna aur fix karna, taaki criminals unka galat fayda na utha sakein.",
                "Ethical hacking means testing systems with explicit written permission from the owner to discover and fix weaknesses before malicious actors exploit them.",
                "एथिकल हैकिंग का अर्थ है सिस्टम मालिक की लिखित अनुमति से सुरक्षा कमियों को खोजना और उन्हें ठीक करना।"
            ),
            keyPoints = listOf(
                tr(language, "White Hat: Authorized security researchers jo systems ko protect karte hain.", "White Hat: Authorized defenders improving security.", "व्हाइट हैट: अधिकृत सुरक्षा विशेषज्ञ जो सिस्टम की रक्षा करते हैं।"),
                tr(language, "Black Hat: Bina permission access ya chori karne wale attackers (crime).", "Black Hat: Unauthorized attackers causing harm (illegal).", "ब्लैक हैट: बिना अनुमति हमला करने वाले अपराधी।"),
                tr(language, "Grey Hat: Bina permission test karna — legal risk aur ethics ke khilaf.", "Grey Hat: Testing without permission — legally risky and unethical.", "ग्रे हैट: बिना अनुमति जांच करना, जो गैर-कानूनी हो सकता है।"),
                tr(language, "Bug Bounty Programs: Companies (Google, Microsoft, HackerOne) legal testing par reward deti hain.", "Bug Bounty Programs: Legal platforms where companies reward responsible vulnerability reports.", "बग बाउंटी: वैध मंच जहाँ कंपनियाँ सुरक्षा कमी बताने पर इनाम देती हैं।")
            ),
            terminalSampleTitle = "Ethical Scope Checklist",
            terminalSample = """
                [RULE 01] Written Authorization Required: YES
                [RULE 02] In-Scope Targets Only: *.lab.internal
                [RULE 03] Data Privacy: Never download user PII
                [RULE 04] Responsible Disclosure: Report to owner first
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Bina written permission kisi bhi Wi-Fi, website, ya account par test karna IT Act ke tahat kanooni apradh hai.",
                "Never test any network, website, or account without explicit written permission from the owner.",
                "बिना लिखित अनुमति किसी भी नेटवर्क या वेबसाइट का परीक्षण करना कानूनन अपराध है।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Ethical hacking aur illegal hacking mein sabse bada farq kya hai?",
                    "What is the defining difference between ethical hacking and illegal hacking?",
                    "एथिकल हैकिंग और अवैध हैकिंग में सबसे बड़ा अंतर क्या है?"
                ),
                options = listOf(
                    tr(language, "Owner ki written permission (authorization) aur suraksha sudharne ka uddeshya", "Explicit written permission from the owner and defensive intent", "मालिक की लिखित अनुमति और सुरक्षा सुधारने का उद्देश्य"),
                    tr(language, "Alag software tools use karna", "Using different software tools", "अलग सॉफ़्टवेयर टूल्स का उपयोग"),
                    tr(language, "Sirf raat ko test karna", "Testing only at night", "केवल रात में जांच करना")
                ),
                correctIndex = 0,
                explanation = tr(
                    language,
                    "Tools same ho sakte hain, lekin written authorization aur defensive purpose hi hacking ko ethical banata hai.",
                    "Written authorization and defensive intent are what separate ethical security testing from crime.",
                    "लिखित अनुमति और सुरक्षा का उद्देश्य ही इसे एथिकल बनाता है।"
                )
            )
        ),
        AcademyModule(
            id = "networking_fundamentals",
            number = 2,
            title = tr(language, "Networking Fundamentals", "Networking Fundamentals", "नेटवर्किंग के मूल सिद्धांत"),
            subtitle = tr(language, "IP, Ports, DNS, TCP/IP & HTTPS Encryption", "IP Addresses, Ports, DNS, TCP/IP & HTTPS", "IP, पोर्ट्स, DNS, TCP/IP और HTTPS"),
            durationMinutes = 12,
            levelLabel = tr(language, "Core", "Core", "मुख्य"),
            overview = tr(
                language,
                "Internet par har device ek IP address aur ports ke zariye baat karta hai. Jab aap website kholte hain, DNS naam ko IP mein badalta hai aur HTTPS aapke data ko encrypt karta hai.",
                "Devices communicate on networks using IP addresses and numbered ports. DNS translates human domain names into IP addresses, while TLS/HTTPS encrypts data in transit.",
                "इंटरनेट पर डिवाइस IP पते और पोर्ट के माध्यम से संवाद करते हैं। DNS नाम को IP में बदलता है और HTTPS डेटा को सुरक्षित रखता है।"
            ),
            keyPoints = listOf(
                tr(language, "Common Ports: 80 (HTTP), 443 (HTTPS), 22 (SSH), 53 (DNS).", "Common Ports: 80 (HTTP), 443 (HTTPS), 22 (SSH), 53 (DNS).", "प्रमुख पोर्ट्स: 80 (HTTP), 443 (HTTPS), 22 (SSH), 53 (DNS)।"),
                tr(language, "DNS (Domain Name System): Phonebook ki tarah domain ko IP se jodta hai.", "DNS: Maps domain names like example.com to server IP addresses.", "DNS: डोमेन नाम को सर्वर IP पते से जोड़ता है।"),
                tr(language, "TCP 3-Way Handshake: SYN -> SYN-ACK -> ACK se reliable connection banta hai.", "TCP 3-Way Handshake: SYN, SYN-ACK, ACK establishes reliable connections.", "TCP हैंडशेक: SYN, SYN-ACK, ACK से विश्वसनीय कनेक्शन बनता है।"),
                tr(language, "Firewall: Allowed aur blocked network traffic ke rules enforce karta hai.", "Firewall: Filters incoming and outgoing traffic based on security rules.", "फ़ायरवॉल: सुरक्षा नियमों के अनुसार नेटवर्क ट्रैफ़िक को नियंत्रित करता है।")
            ),
            terminalSampleTitle = "DNS & Port Concept",
            terminalSample = """
                $ nslookup cyber.suraksha.local
                Address: 192.168.10.25

                Port   Proto  Service    Security Note
                22     TCP    SSH        Use keys, disable root login
                80     TCP    HTTP       Unencrypted — redirect to 443
                443    TCP    HTTPS      TLS 1.3 encrypted transport
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Sirf apne local lab ya authorized network par diagnostics chalayein.",
                "Only run network diagnostics on your own devices or authorized lab networks.",
                "नेटवर्क जांच केवल अपने डिवाइस या अधिकृत लैब में ही करें।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Kaunsa port encrypted HTTPS web traffic ke liye standard hai?",
                    "Which standard port is used for encrypted HTTPS web traffic?",
                    "एन्क्रिप्टेड HTTPS वेब ट्रैफ़िक के लिए कौन-सा पोर्ट मानक है?"
                ),
                options = listOf("Port 21", "Port 443", "Port 80"),
                correctIndex = 1,
                explanation = tr(
                    language,
                    "Port 443 HTTPS (TLS encrypted) ke liye use hota hai, jabki Port 80 plain HTTP ke liye.",
                    "Port 443 carries TLS-encrypted HTTPS traffic; port 80 is plain unencrypted HTTP.",
                    "पोर्ट 443 HTTPS के लिए और पोर्ट 80 बिना एन्क्रिप्शन वाले HTTP के लिए उपयोग होता है।"
                )
            )
        ),
        AcademyModule(
            id = "linux_basics",
            number = 3,
            title = tr(language, "Linux Basics", "Linux Basics", "लिनक्स की मूल बातें"),
            subtitle = tr(language, "Terminal Navigation, File Permissions & Logs", "CLI Navigation, File Permissions & System Logs", "टर्मिनल कमांड्स, फ़ाइल अनुमतियाँ और लॉग्स"),
            durationMinutes = 10,
            levelLabel = tr(language, "Core", "Core", "मुख्य"),
            overview = tr(
                language,
                "Zyadatar cloud servers aur security tools Linux par chalte hain. File permissions (rwx) aur log reading seekhna har defender ke liye zaroori hai.",
                "Most servers and security operations run on Linux. Mastering navigation, permissions (rwx), and log inspection helps defenders audit systems effectively.",
                "अधिकांश सर्वर लिनक्स पर चलते हैं। कमांड लाइन और फ़ाइल अनुमतियों की समझ हर सुरक्षा विशेषज्ञ के लिए आवश्यक है।"
            ),
            keyPoints = listOf(
                tr(language, "pwd, ls -la, cd: Current folder dekhna aur navigate karna.", "pwd, ls -la, cd: Inspect hidden files and navigate directories.", "pwd, ls -la, cd: फ़ाइलों और फ़ोल्डरों को देखना व बदलना।"),
                tr(language, "chmod & chown: Read (4), Write (2), Execute (1) permissions control karna.", "chmod & chown: Control Read (4), Write (2), Execute (1) permissions.", "chmod व chown: फ़ाइल पढ़ने, लिखने और चलाने की अनुमतियाँ तय करना।"),
                tr(language, "grep & tail: Logs mein suspicious login attempts jaldi dhoondhna.", "grep & tail: Search authentication logs for anomalies.", "grep और tail: लॉग फ़ाइलों में संदिग्ध गतिविधि खोजना।"),
                tr(language, "Least Privilege: Zaroorat se zyada permissions (jaise 777) kabhi mat dein.", "Least Privilege: Avoid unsafe 777 permissions on sensitive files.", "न्यूनतम विशेषाधिकार: कभी भी अनावश्यक 777 अनुमति न दें।")
            ),
            terminalSampleTitle = "Defensive Linux Inspection",
            terminalSample = """
                $ ls -la /var/log/auth.log
                -rw-r----- 1 root adm 4096 Nov 26 09:00 auth.log
                $ grep "Failed password" /var/log/auth.log | tail -n 3
                Nov 26 08:51:12 sshd: Failed password for admin from 203.0.113.45
                $ chmod 600 ~/.ssh/id_ed25519
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Hamesha Least Privilege principle follow karein taaki ek compromise se poora system affect na ho.",
                "Apply least privilege on every file and service account to limit blast radius.",
                "हमेशा न्यूनतम विशेषाधिकार (Least Privilege) सिद्धांत का पालन करें।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Private SSH key file ke liye kaunsi permission sabse safe maani jaati hai?",
                    "Which permission setting keeps a private key readable/writable only by its owner?",
                    "निजी SSH कुंजी को केवल मालिक के लिए सुरक्षित रखने की सही अनुमति कौन-सी है?"
                ),
                options = listOf("chmod 777", "chmod 600", "chmod 666"),
                correctIndex = 1,
                explanation = tr(
                    language,
                    "600 ka matlab sirf owner read (4) + write (2) kar sakta hai; baaki sab ke liye 0 access.",
                    "600 grants read+write only to the owner and zero permissions to group or others.",
                    "600 केवल मालिक को पढ़ने और लिखने की अनुमति देता है और अन्य सभी के लिए पहुंच बंद रखता है।"
                )
            )
        ),
        AcademyModule(
            id = "python_cybersecurity",
            number = 4,
            title = tr(language, "Python for Cybersecurity", "Python for Cybersecurity", "साइबर सुरक्षा के लिए पायथन"),
            subtitle = tr(language, "Defensive Automation, Hashing & Log Parsing", "Safe Automation, File Hashing & Log Analysis", "सुरक्षा ऑटोमेशन, हैशिंग और लॉग विश्लेषण"),
            durationMinutes = 11,
            levelLabel = tr(language, "Intermediate", "Intermediate", "मध्यम"),
            overview = tr(
                language,
                "Python defenders ko repetitive security kaam automate karne mein madad karta hai — jaise file integrity check (SHA-256 hash), URL validation, aur log anomaly detection.",
                "Python empowers defenders to automate file integrity verification (SHA-256), log parsing, and alert triage without manual errors.",
                "पायथन सुरक्षा कार्यों को स्वचालित करने में मदद करता है, जैसे फ़ाइल की अखंडता (SHA-256) जांचना और लॉग विश्लेषण करना।"
            ),
            keyPoints = listOf(
                tr(language, "hashlib: Files ki SHA-256 integrity verify karne ke liye.", "hashlib: Verify downloads and config files with SHA-256 hashes.", "hashlib: फ़ाइलों की SHA-256 अखंडता जांचने के लिए।"),
                tr(language, "secrets module: Cryptographically strong tokens aur passwords banane ke liye (random nahi!).", "secrets module: Generate secure random tokens instead of random.", "secrets मॉड्यूल: सुरक्षित टोकन बनाने के लिए।"),
                tr(language, "Log Parsing: Failed logins ya unusual IPs count karne ke liye scripts.", "Log Parsing: Count repeated failed login IPs automatically.", "लॉग पार्सिंग: संदिग्ध लॉगिन प्रयासों की पहचान।")
            ),
            terminalSampleTitle = "file_integrity_check.py",
            terminalSample = """
                import hashlib, secrets

                def sha256_text(data: str) -> str:
                    return hashlib.sha256(data.encode()).hexdigest()

                session_token = secrets.token_urlsafe(32)
                print("Integrity Hash:", sha256_text("cyber-suraksha"))
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Automation scripts sirf apne defense, testing lab, aur log auditing ke liye likhein.",
                "Use security scripts strictly for defensive monitoring and authorized environments.",
                "ऑटोमेशन स्क्रिप्ट केवल सुरक्षा निगरानी और अधिकृत वातावरण के लिए उपयोग करें।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Python mein security tokens generate karne ke liye kaunsa module use karna chahiye?",
                    "Which Python standard library module should be used for security-sensitive tokens?",
                    "पायथन में सुरक्षित टोकन बनाने के लिए कौन-सा मॉड्यूल उपयोग करना चाहिए?"
                ),
                options = listOf("random", "secrets", "math"),
                correctIndex = 1,
                explanation = tr(
                    language,
                    "'secrets' module cryptographically strong randomness deta hai, jabki 'random' predictable hota hai.",
                    "The 'secrets' module is designed for cryptographic security; 'random' is predictable.",
                    "'secrets' मॉड्यूल क्रिप्टोग्राफ़िक रूप से सुरक्षित है जबकि 'random' का अनुमान लगाया जा सकता है।"
                )
            )
        ),
        AcademyModule(
            id = "web_security",
            number = 5,
            title = tr(language, "Web Security", "Web Security", "वेब सुरक्षा"),
            subtitle = tr(language, "Cookies, Sessions, CORS, CSP & Input Validation", "Sessions, HttpOnly Cookies, CSP & Input Validation", "कुकीज़, सेशन, CSP और इनपुट सत्यापन"),
            durationMinutes = 12,
            levelLabel = tr(language, "Intermediate", "Intermediate", "मध्यम"),
            overview = tr(
                language,
                "Web apps browsers aur servers ke beech requests bhejti hain. Secure cookies, Content Security Policy (CSP), aur strict input validation web attacks rokne ki neev hain.",
                "Modern web security depends on protecting session cookies, validating all user inputs server-side, and enforcing HTTP security headers like CSP and HSTS.",
                "वेब सुरक्षा के लिए सेशन कुकीज़ की रक्षा, सर्वर-साइड इनपुट सत्यापन और CSP व HSTS जैसे सुरक्षा हेडर आवश्यक हैं।"
            ),
            keyPoints = listOf(
                tr(language, "HttpOnly + Secure Cookies: JavaScript (XSS) ko session token churaane se rokti hain.", "HttpOnly + Secure Cookies: Protect session tokens from script access over HTTPS.", "HttpOnly और Secure कुकीज़: स्क्रिप्ट को सेशन टोकन चुराने से रोकती हैं।"),
                tr(language, "Server-side Validation: Client checks bypass ho sakte hain, isliye server validation zaroori hai.", "Server-Side Validation: Never trust client-side checks alone.", "सर्वर-साइड सत्यापन: केवल क्लाइंट जांच पर भरोसा न करें।"),
                tr(language, "Security Headers: CSP, X-Frame-Options, aur HSTS clickjacking aur downgrade attacks rokte hain.", "Security Headers: CSP and HSTS mitigate script injection and downgrade risks.", "सिक्योरिटी हेडर: CSP और HSTS कई वेब खतरों को रोकते हैं।")
            ),
            terminalSampleTitle = "Hardened HTTP Response Headers",
            terminalSample = """
                Strict-Transport-Security: max-age=31536000; includeSubDomains
                Content-Security-Policy: default-src 'self'; object-src 'none'
                Set-Cookie: sid=abc123; Secure; HttpOnly; SameSite=Strict
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Defense-in-depth ka matlab hai har layer par validation aur safe defaults lagana.",
                "Defense-in-depth protects users even if one security layer fails.",
                "डिफेंस-इन-डेप्थ हर स्तर पर सुरक्षा सुनिश्चित करता है।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Session cookie par 'HttpOnly' flag lagane ka kya fayda hai?",
                    "What does the 'HttpOnly' cookie attribute help prevent?",
                    "सेशन कुकी पर 'HttpOnly' फ्लैग लगाने का क्या लाभ है?"
                ),
                options = listOf(
                    "Client-side JavaScript ko cookie read karne se rokta hai",
                    "Website ki speed double karta hai",
                    "Password ko plain text mein save karta hai"
                ),
                correctIndex = 0,
                explanation = tr(
                    language,
                    "HttpOnly browser JavaScript (document.cookie) ko cookie access karne se rokta hai, jisse XSS risk kam hota hai.",
                    "HttpOnly blocks client-side JavaScript from reading the cookie, reducing session theft via XSS.",
                    "HttpOnly क्लाइंट-साइड जावास्क्रिप्ट को कुकी पढ़ने से रोकता है।"
                )
            )
        ),
        AcademyModule(
            id = "owasp_top_10",
            number = 6,
            title = tr(language, "OWASP Top 10", "OWASP Top 10", "OWASP टॉप 10"),
            subtitle = tr(language, "Broken Access Control, Injection, XSS & Crypto Risks", "Critical Web Risks & How Developers Prevent Them", "प्रमुख वेब जोखिम और उनसे बचाव"),
            durationMinutes = 14,
            levelLabel = tr(language, "Intermediate", "Intermediate", "मध्यम"),
            overview = tr(
                language,
                "OWASP Top 10 duniya bhar ki sabse aam aur khatarnak web application kamzoriyon ki standard list hai. Developers isey follow karke secure apps banate hain.",
                "The OWASP Top 10 highlights the most critical web application security risks and gives engineering teams clear guidance on fixing them.",
                "OWASP टॉप 10 वेब ऐप्स की सबसे गंभीर सुरक्षा कमजोरियों की मानक सूची है जो डेवलपर्स को सुरक्षित कोड लिखने में मदद करती है।"
            ),
            keyPoints = listOf(
                tr(language, "A01 Broken Access Control: Har API request par user authorization check karein.", "A01 Broken Access Control: Verify user ownership on every server request.", "ब्रोकन एक्सेस कंट्रोल: हर अनुरोध पर उपयोगकर्ता अधिकार की जांच करें।"),
                tr(language, "A02 Cryptographic Failures: Sensitive data ko strong TLS aur Argon2/bcrypt se protect karein.", "A02 Cryptographic Failures: Use TLS and strong password hashing (Argon2/bcrypt).", "क्रिप्टोग्राफिक विफलताएं: मजबूत एन्क्रिप्शन और हैशिंग का उपयोग करें।"),
                tr(language, "A03 Injection (SQLi / XSS): Parameterized queries aur output encoding use karein.", "A03 Injection: Always use parameterized queries instead of string concatenation.", "इंजेक्शन: हमेशा पैरामीटराइज्ड क्वेरीज़ का उपयोग करें।")
            ),
            terminalSampleTitle = "Parameterized Query vs Vulnerable Concat",
            terminalSample = """
                // UNSAFE: String concatenation allows SQL Injection
                SELECT * FROM users WHERE email = '${'$'}userInput';

                // SAFE: Parameterized query separates code from data
                SELECT * FROM users WHERE email = ?;
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Injection flaws ko samajhne ka uddeshya hamesha secure code likhna aur patch karna hai.",
                "Understanding OWASP flaws empowers developers to write resilient, safe software.",
                "OWASP जोखिमों को समझने का उद्देश्य सुरक्षित सॉफ़्टवेयर बनाना है।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "SQL Injection rokne ka sabse reliable tarika kya hai?",
                    "What is the most reliable defense against SQL Injection?",
                    "SQL इंजेक्शन रोकने का सबसे विश्वसनीय तरीका क्या है?"
                ),
                options = listOf(
                    "Parameterized queries / Prepared statements use karna",
                    "Sirf frontend par placeholder text badalna",
                    "Database table ka naam chhupana"
                ),
                correctIndex = 0,
                explanation = tr(
                    language,
                    "Prepared statements user input ko hamesha data ki tarah treat karti hain, SQL command ki tarah nahi.",
                    "Parameterized queries ensure user input is never interpreted as executable SQL syntax.",
                    "पैरामीटराइज्ड क्वेरी उपयोगकर्ता इनपुट को केवल डेटा मानती है, कमांड नहीं।"
                )
            )
        ),
        AcademyModule(
            id = "password_security",
            number = 7,
            title = tr(language, "Password Security", "Password Security", "पासवर्ड सुरक्षा"),
            subtitle = tr(language, "Entropy, Salted Hashing, Password Managers & MFA", "Entropy, Salted Hashing, Managers & Passkeys/MFA", "एंट्रॉपी, साल्टेड हैशिंग, पासवर्ड मैनेजर और MFA"),
            durationMinutes = 9,
            levelLabel = tr(language, "Foundation", "Foundation", "आधारभूत"),
            overview = tr(
                language,
                "Kamzor ya ek hi password har jagah use karne se ek data breach mein saare accounts risk mein aa jaate hain. Long passphrases, password managers, aur 2FA sabse mazboot suraksha hain.",
                "Reusing weak passwords lets one data breach compromise every account. Long unique passphrases, password managers, and MFA/Passkeys dramatically cut account takeover risk.",
                "एक ही कमजोर पासवर्ड हर जगह इस्तेमाल करने से सभी खाते खतरे में पड़ सकते हैं। लंबा पासवर्ड, पासवर्ड मैनेजर और 2FA सबसे अच्छी सुरक्षा हैं।"
            ),
            keyPoints = listOf(
                tr(language, "Length beats complexity: 14+ characters ka passphrase guess karna behad mushkil hai.", "Length Wins: A 14+ character passphrase offers far higher entropy than short tricks.", "लंबाई मायने रखती है: 14+ अक्षरों का पासफ्रेज़ तोड़ना बेहद कठिन है।"),
                tr(language, "Unique per account: Har bank, email, aur app ka password alag rakhein.", "Unique Per Site: Never reuse passwords across banking, email, and social apps.", "हर खाते के लिए अलग पासवर्ड रखें।"),
                tr(language, "MFA / Authenticator App / Passkeys: Password leak hone par bhi attacker login nahi kar paata.", "Enable MFA: Authenticator apps or hardware passkeys block stolen-password logins.", "MFA / 2FA चालू रखें ताकि पासवर्ड लीक होने पर भी खाता सुरक्षित रहे।")
            ),
            terminalSampleTitle = "Password Hygiene Rules",
            terminalSample = """
                Weak:   Ubaid@123          (Short, predictable pattern)
                Better: Chai!Monsoon#Road47 (High entropy passphrase)
                Best:   Password Manager + Authenticator 2FA / Passkey
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Apna password ya OTP kabhi kisi call, SMS link, ya friend ke saath share na karein.",
                "Never share passwords, recovery codes, or OTPs over calls, messages, or unverified forms.",
                "अपना पासवर्ड या OTP कभी किसी के साथ साझा न करें।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Account security ke liye sabse behtar habit kaunsi hai?",
                    "Which combination provides the strongest everyday account protection?",
                    "खाते की सुरक्षा के लिए सबसे बेहतर आदत कौन-सी है?"
                ),
                options = listOf(
                    "Har site par unique long password + MFA (2FA) on rakhna",
                    "Apna mobile number hi har jagah password rakhna",
                    "Ek hi strong password 10 websites par use karna"
                ),
                correctIndex = 0,
                explanation = tr(
                    language,
                    "Unique password ek breach ko failne se rokta hai, aur MFA extra lock lagata hai.",
                    "Unique passwords stop credential stuffing, and MFA blocks attackers even if a password leaks.",
                    "हर साइट पर अलग लंबा पासवर्ड और MFA सबसे मजबूत सुरक्षा देता है।"
                )
            )
        ),
        AcademyModule(
            id = "wifi_security",
            number = 8,
            title = tr(language, "Wi-Fi Security", "Wi-Fi Security", "वाई-फ़ाई सुरक्षा"),
            subtitle = tr(language, "WPA3 vs WEP, Evil Twin Traps & Public Wi-Fi Safety", "WPA2/WPA3 Encryption, Evil Twin Awareness & VPNs", "WPA2/WPA3, ईविल ट्विन और पब्लिक वाई-फ़ाई सुरक्षा"),
            durationMinutes = 10,
            levelLabel = tr(language, "Foundation", "Foundation", "आधारभूत"),
            overview = tr(
                language,
                "Free public Wi-Fi par fake hotspots ('Evil Twin') aur unencrypted traffic interception ka khatra rehta hai. Ghar ke router par WPA2/WPA3 aur strong admin password zaroori hai.",
                "Open public Wi-Fi can expose unencrypted traffic or host fake 'Evil Twin' hotspots. Secure home routers with WPA2/WPA3 and avoid sensitive banking on untrusted open Wi-Fi.",
                "मुफ्त पब्लिक वाई-फ़ाई पर नकली हॉटस्पॉट ('Evil Twin') का खतरा रहता है। घर के राउटर पर WPA2/WPA3 और मजबूत पासवर्ड रखें।"
            ),
            keyPoints = listOf(
                tr(language, "WPA3 / WPA2-AES use karein; purana WEP aur WPS band rakhein.", "Use WPA3 or WPA2-AES; disable legacy WEP and WPS.", "WPA3 या WPA2-AES उपयोग करें; पुराना WEP बंद रखें।"),
                tr(language, "Evil Twin Awareness: Cafe/station par 'Free_Airport_WiFi' jaise duplicate SSIDs se savdhan rahein.", "Evil Twin Awareness: Attackers mimic trusted hotspot names to trick users.", "ईविल ट्विन: ठग असली जैसा दिखने वाला नकली वाई-फ़ाई नाम बना सकते हैं।"),
                tr(language, "Public Wi-Fi Rule: Open Wi-Fi par NetBanking ya UPI karne se bachein; mobile data ya trusted VPN use karein.", "Public Wi-Fi Rule: Prefer cellular data or a reputable VPN for sensitive transactions.", "पब्लिक वाई-फ़ाई पर बैंकिंग या संवेदनशील लॉगिन से बचें।")
            ),
            terminalSampleTitle = "Home Router Hardening Checklist",
            terminalSample = """
                [1] Encryption Mode : WPA3-Personal (or WPA2-AES)
                [2] WPS Feature     : DISABLED
                [3] Router Admin PW : Changed from default 'admin/admin'
                [4] Firmware        : Auto-update enabled
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Dusron ke Wi-Fi networks ko scan ya access karne ki koshish karna illegal aur unethical hai.",
                "Only audit Wi-Fi routers you personally own or have written authorization to test.",
                "केवल अपने या अधिकृत वाई-फ़ाई नेटवर्क की ही जांच करें।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Ghar ke Wi-Fi router ke liye kaunsi security setting sabse recommended hai?",
                    "Which wireless security protocol is recommended for modern routers?",
                    "आधुनिक वाई-फ़ाई राउटर के लिए कौन-सा सुरक्षा प्रोटोकॉल सबसे बेहतर है?"
                ),
                options = listOf("Open (No password)", "WEP", "WPA3 / WPA2-AES"),
                correctIndex = 2,
                explanation = tr(
                    language,
                    "WEP aur Open networks asani se break/intercept ho sakte hain; WPA3 (ya WPA2-AES) modern standard hai.",
                    "WPA3 and WPA2-AES provide modern encryption; WEP and open networks are insecure.",
                    "WPA3 और WPA2-AES आधुनिक मजबूत एन्क्रिप्शन प्रदान करते हैं।"
                )
            )
        ),
        AcademyModule(
            id = "responsible_pentesting",
            number = 9,
            title = tr(language, "Responsible Penetration Testing", "Responsible Penetration Testing", "ज़िम्मेदार पेनेट्रेशन टेस्टिंग"),
            subtitle = tr(language, "Rules of Engagement, Scope & Coordinated Disclosure", "Rules of Engagement, Documentation & Safe Reporting", "नियम, दायरा और सुरक्षित रिपोर्टिंग"),
            durationMinutes = 11,
            levelLabel = tr(language, "Advanced", "Advanced", "उन्नत"),
            overview = tr(
                language,
                "Professional penetration testing ek disciplined process hai: Scope define karna, safe testing karna taaki service crash na ho, aur clear remediation report owner ko dena.",
                "Professional penetration testing follows strict Rules of Engagement: clear scope boundaries, non-destructive validation, and actionable remediation reports for defenders.",
                "ज़िम्मेदार पेनेट्रेशन टेस्टिंग स्पष्ट दायरे, सुरक्षित जांच और सुधार रिपोर्ट देने की अनुशासित प्रक्रिया है।"
            ),
            keyPoints = listOf(
                tr(language, "Rules of Engagement (RoE): Kaunse domains allowed hain, kab test karna hai, aur emergency contact.", "Rules of Engagement: Written boundaries defining allowed targets, timeframe, and escalation contacts.", "नियम और दायरा: लिखित अनुमति में लक्ष्य, समय और सीमाएं स्पष्ट होती हैं।"),
                tr(language, "Minimal Impact: Proof-of-concept sirf utna hi dikhayein jo risk prove kare — data delete ya leak kabhi na karein.", "Minimal Impact: Never exfiltrate user data or disrupt production availability.", "न्यूनतम प्रभाव: कभी भी डेटा न चुराएं या सेवा बाधित न करें।"),
                tr(language, "Coordinated Vulnerability Disclosure: Owner ko fix karne ka samay dein before publicizing.", "Coordinated Disclosure: Report privately to security.txt or bug bounty team first.", "समन्वित प्रकटीकरण: पहले मालिक को निजी रूप से रिपोर्ट करें।")
            ),
            terminalSampleTitle = "Sample Vulnerability Report Structure",
            terminalSample = """
                Title       : Missing Rate Limit on Password Reset Endpoint
                Severity    : Medium (CVSS 5.3)
                Scope       : https://lab.example.org/reset (Authorized)
                Impact      : Allows automated OTP guessing attempts
                Remediation : Enforce per-IP/account rate limit & lockout
            """.trimIndent(),
            ethicsNote = tr(
                language,
                "Asli cybersecurity hero woh hai jo system ko todta nahi, balki usey zyada surakshit banata hai.",
                "True cybersecurity professionals build trust through integrity, restraint, and clear reporting.",
                "सच्चा साइबर सुरक्षा पेशेवर ईमानदारी और जिम्मेदारी से सिस्टम को सुरक्षित बनाता है।"
            ),
            quiz = AcademyQuiz(
                question = tr(
                    language,
                    "Agar kisi authorized bug bounty target par security bug mile to pehla step kya hona chahiye?",
                    "When you discover a bug within an authorized bug bounty program, what should you do first?",
                    "यदि किसी अधिकृत बग बाउंटी प्रोग्राम में सुरक्षा कमी मिले, तो पहला कदम क्या होना चाहिए?"
                ),
                options = listOf(
                    "Owner / Security team ko privately detailed report bhejna",
                    "Social media par screenshot post karna",
                    "User database download karna"
                ),
                correctIndex = 0,
                explanation = tr(
                    language,
                    "Responsible disclosure ke tahat hamesha pehle official security contact ko private report bheji jaati hai.",
                    "Coordinated disclosure requires privately reporting the issue to the organization's security team first.",
                    "ज़िम्मेदार प्रकटीकरण के तहत पहले संगठन की सुरक्षा टीम को निजी तौर पर रिपोर्ट किया जाता है।"
                )
            )
        )
    )
}
