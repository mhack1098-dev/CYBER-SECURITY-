package com.example.data.content

import com.example.core.AppLanguage
import com.example.core.tr

data class ScamTopic(
    val id: String,
    val title: String,
    val badge: String,
    val explanation: String,
    val redFlags: List<String>,
    val protectionSteps: List<String>
)

data class SuspiciousMessageExample(
    val id: String,
    val channel: String,
    val senderLabel: String,
    val messageBody: String,
    val redFlags: List<String>,
    val safeAction: String
)

enum class LabDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

data class PracticeChallenge(
    val id: String,
    val title: String,
    val difficulty: LabDifficulty,
    val category: String,
    val xpReward: Int,
    val scenario: String,
    val simulatedArtifact: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val hint: String,
    val explanation: String
)

object ScamAndLabCurriculum {

    fun getScamTopics(language: AppLanguage): List<ScamTopic> = listOf(
        ScamTopic(
            id = "phishing",
            title = tr(language, "How Phishing Works", "How Phishing Works", "फ़िशिंग कैसे काम करती है"),
            badge = "EMAIL / SMS / WHATSAPP",
            explanation = tr(
                language,
                "Phishing mein scammers trusted bank, courier, ya sarkari vibhag bankar urgent message bhejte hain — jaise 'Aapka account aaj band ho jayega' — taaki aap dar kar fake link par click karein.",
                "Phishing tricks victims using urgency, fear, or greed via spoofed emails, SMS (smishing), or calls (vishing) to steal credentials or money.",
                "फ़िशिंग में ठग बैंक या सरकारी विभाग बनकर डराने या लालच देने वाले संदेश भेजते हैं ताकि आप नकली लिंक पर क्लिक करें।"
            ),
            redFlags = listOf(
                tr(language, "Urgent dhamki: '2 ghante mein KYC nahi ki toh account block'", "Artificial urgency: 'Account suspended in 2 hours'", "तत्काल धमकी: '2 घंटे में KYC न करने पर खाता बंद'"),
                tr(language, "Personal number (+91...) ya weird email se bank notice aana", "Bank notice sent from a random personal mobile number", "सामान्य मोबाइल नंबर से बैंक संदेश आना"),
                tr(language, "Spelling errors aur unknown short links (bit.ly / .xyz)", "Misspellings and masked or unfamiliar domain links", "गलत वर्तनी और संदिग्ध शॉर्ट लिंक")
            ),
            protectionSteps = listOf(
                tr(language, "Message ke link par click karne ke bajay official app ya khud type ki hui website kholein.", "Never tap urgent message links; open the official app directly.", "संदेश के लिंक पर क्लिक न करें; आधिकारिक ऐप सीधे खोलें।"),
                tr(language, "Official helpline number bank ke card ya official site se verify karein.", "Verify support numbers only on the official bank card or website.", "बैंक के आधिकारिक नंबर की पुष्टि वेबसाइट या कार्ड से करें।")
            )
        ),
        ScamTopic(
            id = "fake_login",
            title = tr(language, "Fake Login Pages", "Fake Login Pages", "नकली लॉगिन पेज"),
            badge = "CREDENTIAL THEFT",
            explanation = tr(
                language,
                "Scammers asli bank, UPI, ya social media page ki 100% copy (clone) banate hain. Jab aap username, password, ya OTP dalte hain, woh seedha attacker ke server par chala jaata hai.",
                "Attackers clone the exact visual design of banking or social login pages on lookalike domains so any credentials or OTPs typed are sent straight to them.",
                "ठग असली वेबसाइट जैसा दिखने वाला नकली पेज बनाते हैं जहाँ दर्ज किया गया पासवर्ड और OTP सीधे हमलावर के पास जाता है।"
            ),
            redFlags = listOf(
                tr(language, "Domain spelling mein chhota badlav: 'paytm-kyc-update.xyz' ya 'sb1online.com'", "Lookalike domain names with hyphens, extra words, or swapped letters", "डोमेन की स्पेलिंग में छोटा बदलाव या अतिरिक्त शब्द"),
                tr(language, "Login page par ATM PIN, CVV, ya Aadhaar ke saath OTP maangna", "Unexpectedly asking for CVV, ATM PIN, or card details to 'verify' login", "लॉगिन के लिए ATM पिन या CVV मांगना"),
                tr(language, "Browser address bar mein lock hone ka matlab safe hona nahi — domain naam padhein!", "Padlock (HTTPS) only encrypts traffic; always read the domain name carefully.", "ताला (HTTPS) होने का मतलब असली होना नहीं है; डोमेन नाम ध्यान से पढ़ें।")
            ),
            protectionSteps = listOf(
                tr(language, "Address bar mein aakhri 2 domain words dhyan se padhein (jaise bank.co.in).", "Inspect the exact registered domain before entering any password.", "पासवर्ड डालने से पहले पूरा डोमेन नाम जांचें।"),
                tr(language, "Password Manager use karein — woh fake domain par auto-fill nahi karta!", "Use a password manager; it will not auto-fill credentials on lookalike domains.", "पासवर्ड मैनेजर उपयोग करें; यह नकली साइट पर ऑटो-फिल नहीं करता।")
            )
        ),
        ScamTopic(
            id = "payment_scams",
            title = tr(language, "Online Payment & UPI Scams", "Online Payment & UPI Scams", "ऑनलाइन पेमेंट और UPI ठगी"),
            badge = "UPI / QR / KYC FRAUD",
            explanation = tr(
                language,
                "Digital payment scams mein sabse bada jhooth yeh hai: 'Paise receive karne ke liye UPI PIN dalein ya QR code scan karein.' Sach yeh hai ki paise lene ke liye KABHI PIN ya QR scan ki zaroorat nahi hoti!",
                "Payment fraudsters abuse QR codes, 'Collect Request' approvals, fake cashback links, and screen-sharing apps. Remember: you NEVER enter a UPI PIN to receive money.",
                "सबसे बड़ा झूठ: 'पैसे पाने के लिए UPI पिन डालें या QR स्कैन करें।' पैसे प्राप्त करने के लिए कभी पिन या QR स्कैन की जरूरत नहीं होती।"
            ),
            redFlags = listOf(
                tr(language, "'Paise lene ke liye yeh QR scan karke PIN dalein' bolna", "Claiming you must scan a QR or enter your PIN to receive money", "पैसे पाने के लिए QR स्कैन या पिन डालने को कहना"),
                tr(language, "Kisi bhi remote screen-sharing app (AnyDesk/TeamViewer) install karwana", "Asking you to install a remote screen-sharing app for 'refund help'", "रिफंड के नाम पर स्क्रीन-शेयरिंग ऐप इंस्टॉल करवाना"),
                tr(language, "Fake SMS/Screenshot dikhana ki 'Galti se zyada paise bhej diye, wapas karo'", "Sending a fake SMS claiming accidental overpayment and demanding instant return", "नकली पेमेंट SMS दिखाकर पैसे वापस मांगना")
            ),
            protectionSteps = listOf(
                tr(language, "UPI PIN sirf paise BHEJNE (debit) ke liye hota hai, RECEIVE karne ke liye kabhi nahi.", "Your UPI PIN is only ever used to send money, never to receive it.", "UPI पिन केवल पैसे भेजने के लिए होता है, प्राप्त करने के लिए नहीं।"),
                tr(language, "Paisa aaya ya nahi — hamesha apne bank/UPI app ke Transaction History mein khud check karein, SMS screenshot par nahi.", "Always verify received funds inside your official bank/UPI history, not SMS text.", "पैसे आने की पुष्टि हमेशा अपने बैंक/UPI ऐप की हिस्ट्री में करें।"),
                tr(language, "Cyber fraud hone par turant 1930 par call karein aur cybercrime.gov.in par report karein.", "If defrauded, immediately call 1930 (India) or report at cybercrime.gov.in.", "ठगी होने पर तुरंत 1930 पर कॉल करें या cybercrime.gov.in पर शिकायत दर्ज करें।")
            )
        )
    )

    fun getMessageExamples(language: AppLanguage): List<SuspiciousMessageExample> = listOf(
        SuspiciousMessageExample(
            id = "msg_kyc",
            channel = "SMS",
            senderLabel = "+91-98XXX-XX412 (Unknown Personal Number)",
            messageBody = "Dear Customer, Your Bank KYC is expired today. Account will be BLOCKED in 2 hours. Update fast: http://sbi-kyc-verify-now.xyz/login",
            redFlags = listOf(
                tr(language, "Personal mobile number se bank message aaya hai.", "Sent from a personal mobile number instead of an official bank sender ID.", "सामान्य व्यक्तिगत नंबर से बैंक संदेश आया है।"),
                tr(language, "2 hours mein block hone ki dhamki (panic tactic).", "Creates panic with a 2-hour threat.", "2 घंटे में खाता बंद करने का डर दिखाया गया है।"),
                tr(language, "Unencrypted HTTP aur suspicious '.xyz' fake domain.", "Plain http:// and fake '.xyz' domain impersonating a bank.", "असुरक्षित http:// और नकली '.xyz' डोमेन।")
            ),
            safeAction = tr(
                language,
                "Link par click na karein, message delete/report karein, aur official bank app mein KYC status dekhein.",
                "Do not click. Delete/report the SMS and check KYC inside your official bank app.",
                "लिंक पर क्लिक न करें; आधिकारिक बैंक ऐप में जाकर KYC स्थिति जांचें।"
            )
        ),
        SuspiciousMessageExample(
            id = "msg_upi_olx",
            channel = "WhatsApp",
            senderLabel = "Unknown Buyer",
            messageBody = "Bhai maine aapke item ka payment bhej diya hai. Yeh QR code scan karke ₹5,000 receive karne ke liye apna UPI PIN daal do.",
            redFlags = listOf(
                tr(language, "Receive karne ke liye QR scan + UPI PIN maang raha hai — 100% scam!", "Asking to scan a QR and enter UPI PIN to receive money — guaranteed scam!", "पैसे लेने के लिए QR स्कैन और पिन मांगना 100% धोखाधड़ी है।"),
                tr(language, "QR scan karne par aapke account se paise kat jayenge.", "Scanning a payment request QR actually debits your account.", "QR स्कैन करने पर आपके खाते से पैसे कट जाएंगे।")
            ),
            safeAction = tr(
                language,
                "PIN kabhi na dalein aur buyer ko block/report karein.",
                "Never enter your PIN to receive money. Block and report the sender.",
                "पिन कभी दर्ज न करें और भेजने वाले को ब्लॉक करें।"
            )
        ),
        SuspiciousMessageExample(
            id = "msg_parcel",
            channel = "SMS / WhatsApp",
            senderLabel = "Courier Alert",
            messageBody = "Your parcel is on hold due to incomplete address. Pay Rs.12 customs fee within 12 hrs: https://bit.ly/3xFakeParcel",
            redFlags = listOf(
                tr(language, "Shortened URL (bit.ly) asli website chhupa raha hai.", "Shortened bit.ly link hides the real destination website.", "शॉर्ट लिंक असली वेबसाइट छुपा रहा है।"),
                tr(language, "Chhoti amount (Rs.12) maang kar card details/OTP churate hain.", "Small fee lure designed to harvest debit/credit card numbers and OTPs.", "छोटी राशि के बहाने कार्ड विवरण और OTP चुराने की कोशिश।")
            ),
            safeAction = tr(
                language,
                "Official courier app/website par tracking number daal kar check karein.",
                "Track your shipment only on the official courier website using your tracking ID.",
                "आधिकारिक कूरियर वेबसाइट पर ट्रैकिंग नंबर से जांच करें।"
            )
        )
    )

    fun getPracticeChallenges(language: AppLanguage): List<PracticeChallenge> = listOf(
        // BEGINNER (3)
        PracticeChallenge(
            id = "lab_beg_1",
            title = tr(language, "Spot the Phishing Domain", "Spot the Phishing Domain", "फ़िशिंग डोमेन पहचानें"),
            difficulty = LabDifficulty.BEGINNER,
            category = "URL Forensics",
            xpReward = 50,
            scenario = tr(
                language,
                "Aapke dost ko ek SMS aaya jisme likha hai ki bank account verify karne ke liye niche diye gaye link par login karein. Sahi aur nakli link pehchanein.",
                "A friend received three links claiming to be a banking portal. Identify which URL is clearly a suspicious lookalike phishing domain.",
                "एक मित्र को बैंक वेरिफिकेशन के तीन लिंक मिले। पहचानें कि इनमें से कौन-सा संदिग्ध फ़िशिंग डोमेन है।"
            ),
            simulatedArtifact = """
                Candidate A: https://www.onlinesbi.sbi/
                Candidate B: http://sbi-kyc-unlock.verify-user.tk/login
                Candidate C: https://cybercrime.gov.in/
            """.trimIndent(),
            question = tr(
                language,
                "Kaunsa candidate sabse zyada phishing indicators dikha raha hai?",
                "Which candidate URL shows multiple phishing red flags?",
                "कौन-सा URL सबसे अधिक फ़िशिंग संकेत दिखाता है?"
            ),
            options = listOf(
                "Candidate A",
                "Candidate B (HTTP + brand impersonation + .tk TLD)",
                "Candidate C"
            ),
            correctIndex = 1,
            hint = tr(
                language,
                "Scheme (http vs https) aur aakhri domain extension (.tk) par dhyan dein.",
                "Check the protocol (http vs https), urgency words, and the registered '.tk' domain.",
                "प्रोटोकॉल (http) और अंतिम डोमेन एक्सटेंशन (.tk) पर ध्यान दें।"
            ),
            explanation = tr(
                language,
                "Candidate B mein plain HTTP hai, 'sbi-kyc-unlock' impersonation hai, aur high-abuse '.tk' TLD hai.",
                "Candidate B uses unencrypted HTTP, puts 'sbi' inside a subdomain lure, and ends with an untrusted '.tk' domain.",
                "Candidate B में HTTP, नकली ब्रांड नाम और संदिग्ध '.tk' डोमेन है।"
            )
        ),
        PracticeChallenge(
            id = "lab_beg_2",
            title = tr(language, "UPI QR Trap Analysis", "UPI QR Trap Analysis", "UPI QR जाल की पहचान"),
            difficulty = LabDifficulty.BEGINNER,
            category = "Payment Safety",
            xpReward = 50,
            scenario = tr(
                language,
                "Ek online buyer bolta hai: 'Maine aapko ₹2,500 bhej diye hain, bas yeh QR scan karke apna UPI PIN daal do taaki paise aapke bank mein credit ho jayein.'",
                "An online buyer says they sent Rs.2,500 and tells you to scan a QR code and enter your UPI PIN to receive the funds.",
                "एक खरीदार कहता है कि पैसे प्राप्त करने के लिए QR कोड स्कैन करके अपना UPI पिन डालें।"
            ),
            simulatedArtifact = """
                [SIMULATED UPI PROMPT]
                Action   : PAY TO "QUICK-WIN-TRADER"
                Amount   : INR 2,500.00
                Message  : Scan & Enter PIN to Receive Cashback
            """.trimIndent(),
            question = tr(
                language,
                "Is situation mein kya sach hai?",
                "What happens if you enter your UPI PIN on that screen?",
                "इस स्थिति में UPI पिन डालने पर क्या होगा?"
            ),
            options = listOf(
                tr(language, "₹2,500 aapke account mein credit honge", "Rs.2,500 will be credited to you", "आपके खाते में ₹2,500 आएंगे"),
                tr(language, "₹2,500 aapke account se KAT (debit) jayenge — receive ke liye PIN nahi lagta", "Rs.2,500 will be DEBITED from your account — receiving never needs a PIN", "आपके खाते से ₹2,500 कट जाएंगे — पैसे पाने के लिए पिन नहीं लगता"),
                tr(language, "Sirf bank balance dikhega", "It only displays your balance", "केवल बैलेंस दिखेगा")
            ),
            correctIndex = 1,
            hint = tr(
                language,
                "Prompt par 'PAY TO' likha hai, aur UPI PIN sirf debit ke liye hota hai.",
                "Notice the simulated prompt says 'PAY TO' — UPI PIN only authorizes outgoing payments.",
                "ध्यान दें कि स्क्रीन पर 'PAY TO' लिखा है।"
            ),
            explanation = tr(
                language,
                "UPI PIN hamesha paise bhejne ke liye hota hai. Koi bhi QR ya collect request jo PIN maange, woh aapke account se paise katne wali hai.",
                "Entering a UPI PIN always authorizes sending money out. Never scan a QR or enter your PIN to receive funds.",
                "UPI पिन हमेशा पैसे भेजने की अनुमति देता है, प्राप्त करने की नहीं।"
            )
        ),
        PracticeChallenge(
            id = "lab_beg_3",
            title = tr(language, "Password Entropy Audit", "Password Entropy Audit", "पासवर्ड मजबूती जांच"),
            difficulty = LabDifficulty.BEGINNER,
            category = "Account Security",
            xpReward = 60,
            scenario = tr(
                language,
                "Ek user apna naya email password choose kar raha hai. Dictionary aur brute-force attack se bachne ke liye kaunsa option sabse secure hai?",
                "A user is choosing a new email password. Which choice best resists dictionary and brute-force guessing?",
                "एक उपयोगकर्ता नया ईमेल पासवर्ड चुन रहा है। ब्रूट-फोर्स हमले से बचने के लिए कौन-सा विकल्प सबसे सुरक्षित है?"
            ),
            simulatedArtifact = """
                Option 1: P@ssword123
                Option 2: Rahul1998
                Option 3: Monsoon!Chai#Bridge84
            """.trimIndent(),
            question = tr(
                language,
                "Kaunsa password sabse zyada entropy aur suraksha deta hai?",
                "Which password offers the highest entropy and resistance to guessing?",
                "कौन-सा पासवर्ड सबसे अधिक सुरक्षा और एंट्रॉपी देता है?"
            ),
            options = listOf("Option 1 (P@ssword123)", "Option 2 (Rahul1998)", "Option 3 (Monsoon!Chai#Bridge84)"),
            correctIndex = 2,
            hint = tr(
                language,
                "Naam+janm saal aur 'P@ssword123' attackers ki dictionary list mein top par hote hain.",
                "Common substitutions like '@' for 'a' or Name+BirthYear are cracked in seconds.",
                "नाम+साल और 'P@ssword123' आसानी से क्रैक हो जाते हैं।"
            ),
            explanation = tr(
                language,
                "23-character ka random passphrase ('Monsoon!Chai#Bridge84') bina personal info ke brute-force ke khilaf behad mazboot hai.",
                "Long multi-word passphrases with varied symbols have exponentially higher entropy than short predictable strings.",
                "लंबा मल्टी-वर्ड पासफ्रेज़ अनुमान लगाने वाले हमलों के खिलाफ बेहद मजबूत होता है।"
            )
        ),

        // INTERMEDIATE (3)
        PracticeChallenge(
            id = "lab_int_1",
            title = tr(language, "Linux Auth Log Triage", "Linux Auth Log Triage", "लिनक्स लॉग जांच"),
            difficulty = LabDifficulty.INTERMEDIATE,
            category = "Blue Team Logs",
            xpReward = 100,
            scenario = tr(
                language,
                "Aap ek lab Linux server ke defender hain. Auth log mein ek IP se lagatar failed SSH attempts dikh rahe hain, aur phir ek login succeed hota hai. Attack type pehchanein.",
                "As the defender of a simulated Linux server, inspect the authentication log snippet and identify what occurred.",
                "एक सिमुलेटेड लिनक्स सर्वर के लॉग का निरीक्षण करें और हमले का प्रकार पहचानें।"
            ),
            simulatedArtifact = """
                09:12:01 sshd: Failed password for root from 198.51.100.77 port 44120
                09:12:02 sshd: Failed password for root from 198.51.100.77 port 44121
                09:12:03 sshd: Failed password for admin from 198.51.100.77 port 44122
                09:12:04 sshd: Failed password for backup from 198.51.100.77 port 44123
                09:12:05 sshd: Accepted password for backup from 198.51.100.77
            """.trimIndent(),
            question = tr(
                language,
                "Is log pattern ko kya kehte hain aur pehla defensive step kya hoga?",
                "What activity does this log show, and what is the immediate defensive fix?",
                "यह लॉग क्या दर्शाता है और इसका तुरंत सुरक्षा उपाय क्या है?"
            ),
            options = listOf(
                tr(language, "SSH Brute-Force attempt succeeded on 'backup' — disable password login, use SSH keys + Fail2Ban", "SSH brute-force succeeded on 'backup' — enforce SSH keys, disable root/password auth, block IP", "SSH ब्रूट-फोर्स सफल हुआ — पासवर्ड लॉगिन बंद कर SSH कुंजी और Fail2Ban लागू करें"),
                tr(language, "Normal DNS cache refresh", "Normal DNS cache refresh", "सामान्य DNS कैश अपडेट"),
                tr(language, "Hardware RAM failure", "Hardware RAM failure", "हार्डवेयर RAM त्रुटि")
            ),
            correctIndex = 0,
            hint = tr(
                language,
                "Ek hi IP (198.51.100.77) har second alag username try kar raha hai aur phir 'Accepted password' aaya.",
                "Notice rapid repeated 'Failed password' events every second from 198.51.100.77 followed by 'Accepted password'.",
                "हर सेकंड एक ही IP से कई विफल प्रयासों के बाद 'Accepted password' आया है।"
            ),
            explanation = tr(
                language,
                "Yeh automated SSH brute-force attack hai. Defensive fix: backup account ki password reset/lock karein, SSH password auth band karke key-based auth aur Fail2Ban lagayein.",
                "Rapid automated login guesses from one IP indicate brute-force. Lock/rotate the compromised account, disable SSH password auth, and enforce key-based login.",
                "यह ऑटोमेटेड SSH ब्रूट-फोर्स है। खाते को सुरक्षित करें और पासवर्ड लॉगिन बंद करके SSH कुंजी लागू करें।"
            )
        ),
        PracticeChallenge(
            id = "lab_int_2",
            title = tr(language, "Fix Vulnerable SQL Query", "Fix Vulnerable SQL Query", "असुरक्षित SQL कोड सुधारें"),
            difficulty = LabDifficulty.INTERMEDIATE,
            category = "OWASP A03",
            xpReward = 110,
            scenario = tr(
                language,
                "Code review mein aapko ek login query mili jahan user input seedha SQL string mein joda gaya hai. Sahi secure patch chunein.",
                "During a secure code review, you find raw string interpolation in a database lookup. Choose the safe remediation.",
                "कोड समीक्षा में असुरक्षित SQL स्ट्रिंग मिली है। सही सुरक्षा सुधार चुनें।"
            ),
            simulatedArtifact = """
                // VULNERABLE CODE
                val query = "SELECT id, role FROM users WHERE username = '" + inputUser + "'"
                db.rawQuery(query)
            """.trimIndent(),
            question = tr(
                language,
                "Is SQL Injection bug ko fix karne ka sahi developer pattern kaunsa hai?",
                "Which patch properly eliminates the SQL Injection vulnerability?",
                "इस SQL इंजेक्शन बग को ठीक करने का सही तरीका कौन-सा है?"
            ),
            options = listOf(
                tr(language, "Parameterized query / Prepared statement ('WHERE username = ?') with bound arguments", "Parameterized query ('WHERE username = ?') passing inputUser as a bound parameter", "पैरामीटराइज्ड क्वेरी ('WHERE username = ?') का उपयोग करना"),
                tr(language, "Sirf input ko uppercase mein badalna", "Convert inputUser to uppercase", "इनपुट को केवल बड़े अक्षरों में बदलना"),
                tr(language, "Error message ko screen par print karna", "Print full SQL errors to users", "यूज़र को पूरा SQL एरर दिखाना")
            ),
            correctIndex = 0,
            hint = tr(
                language,
                "SQL engine ko code aur user data alag rakhne ke liye placeholder '?' chahiye hota hai.",
                "Separating SQL syntax from bound parameter data prevents input from altering query logic.",
                "कोड और डेटा को अलग रखने के लिए '?' प्लेसहोल्डर का उपयोग करें।"
            ),
            explanation = tr(
                language,
                "Parameterized queries ensure karti hain ki attacker `' OR '1'='1` bhi daale toh woh literal string ki tarah search ho, command na bane.",
                "Prepared statements bind inputs strictly as data values, neutralizing SQL injection payloads completely.",
                "पैरामीटराइज्ड क्वेरी इनपुट को केवल डेटा मानती है, जिससे SQL इंजेक्शन पूरी तरह रुक जाता है।"
            )
        ),
        PracticeChallenge(
            id = "lab_int_3",
            title = tr(language, "Decode Deceptive '@' URL", "Decode Deceptive '@' URL", "भ्रामक '@' URL की पहचान"),
            difficulty = LabDifficulty.INTERMEDIATE,
            category = "Link Forensics",
            xpReward = 100,
            scenario = tr(
                language,
                "Ek email mein link dikhta hai: https://accounts.google.com@login-verify.example.top/auth. Browser actually kis server se connect karega?",
                "Inspect the URL carefully: https://accounts.google.com@login-verify.example.top/auth. Which host does the browser actually connect to?",
                "इस URL को ध्यान से देखें: https://accounts.google.com@login-verify.example.top/auth। ब्राउज़र वास्तव में किस सर्वर से जुड़ेगा?"
            ),
            simulatedArtifact = """
                URL: https://accounts.google.com@login-verify.example.top/auth
                Syntax: https://<userinfo>@<actual-host>/<path>
            """.trimIndent(),
            question = tr(
                language,
                "Browser network connection kis domain par bhejega?",
                "Which server hostname receives this HTTP request?",
                "ब्राउज़र वास्तव में किस डोमेन से कनेक्ट होगा?"
            ),
            options = listOf(
                "accounts.google.com",
                "login-verify.example.top",
                "Dono servers par ek saath"
            ),
            correctIndex = 1,
            hint = tr(
                language,
                "URL authority mein '@' se pehle wala hissa username field hota hai; asli host '@' ke BAAD hota hai!",
                "In URL syntax, text before '@' is treated as userinfo, while the real server host comes AFTER '@'.",
                "'@' से पहले का हिस्सा यूज़रइन्फो होता है और असली होस्ट '@' के बाद आता है।"
            ),
            explanation = tr(
                language,
                "Scammers '@' trick use karke trusted brand ko aage likhte hain, jabki browser 'login-verify.example.top' par connect karta hai.",
                "Attackers abuse the '@' userinfo syntax to spoof a trusted domain at the start while routing traffic to the host after '@'.",
                "'@' का उपयोग उपयोगकर्ता को भ्रमित करने के लिए किया जाता है; असली कनेक्शन '@' के बाद वाले होस्ट से होता है।"
            )
        ),

        // ADVANCED (3)
        PracticeChallenge(
            id = "lab_adv_1",
            title = tr(language, "Broken Access Control (IDOR)", "Broken Access Control (IDOR)", "ब्रोकन एक्सेस कंट्रोल (IDOR)"),
            difficulty = LabDifficulty.ADVANCED,
            category = "OWASP A01",
            xpReward = 150,
            scenario = tr(
                language,
                "Ek simulated invoice API mein User #1042 apna invoice `/api/invoices?id=501` par dekhta hai. Agar woh `id=502` karta hai, server bina check kiye kisi aur customer ka invoice dikha deta hai.",
                "In a simulated billing API, User #1042 views `/api/invoices?id=501`. Changing it to `id=502` returns another customer's private invoice.",
                "एक सिमुलेटेड API में `id=501` को `id=502` करने पर दूसरे ग्राहक का बिल दिख जाता है।"
            ),
            simulatedArtifact = """
                // BACKEND HANDLER (SIMULATED)
                fun getInvoice(req: Request): Invoice {
                    val invoiceId = req.queryParam("id")
                    return invoiceRepo.findById(invoiceId) // No owner check!
                }
            """.trimIndent(),
            question = tr(
                language,
                "Is OWASP Top 10 flaw ko fix karne ke liye server handler mein kya add karna zaroori hai?",
                "What server-side check permanently fixes this IDOR / Broken Access Control flaw?",
                "इस IDOR कमजोरी को ठीक करने के लिए सर्वर पर कौन-सी जांच जोड़नी होगी?"
            ),
            options = listOf(
                tr(language, "Authenticated session user ID ko invoice ke ownerId se server par match karna (AND owner_id == currentUserId)", "Verify on the server that invoice.ownerId equals the authenticated session user's ID", "सर्वर पर जांचना कि बिल का मालिक वर्तमान लॉगिन उपयोगकर्ता ही है"),
                tr(language, "Client app mein button disable karna", "Hide the input box in the Android UI", "केवल ऐप के UI से बटन छुपाना"),
                tr(language, "Invoice ID ko Base64 encode karna", "Base64 encode the invoice ID", "इनवॉइस ID को Base64 में बदलना")
            ),
            correctIndex = 0,
            hint = tr(
                language,
                "Base64 encoding encryption nahi hai — woh asani se decode ho jaata hai. Server authorization zaroori hai!",
                "Encoding or hiding UI elements can be bypassed; authorization must happen on the server.",
                "Base64 या UI छुपाने से सुरक्षा नहीं मिलती; सर्वर पर स्वामित्व की जांच जरूरी है।"
            ),
            explanation = tr(
                language,
                "Har sensitive resource query mein authenticated user ki identity aur ownership verify karna (Object-Level Authorization) zaroori hai.",
                "Enforcing server-side object-level authorization (`WHERE id = ? AND owner_id = ?`) stops IDOR completely.",
                "हर संसाधन पर सर्वर-साइड ऑब्जेक्ट-लेवल ऑथराइज़ेशन लागू करना IDOR को रोकता है।"
            )
        ),
        PracticeChallenge(
            id = "lab_adv_2",
            title = tr(language, "Spot the Evil Twin Wi-Fi", "Spot the Evil Twin Wi-Fi", "ईविल ट्विन वाई-फ़ाई पहचानें"),
            difficulty = LabDifficulty.ADVANCED,
            category = "Wireless Defense",
            xpReward = 150,
            scenario = tr(
                language,
                "Aap ek hotel mein hain jahan official Wi-Fi WPA2-Encrypted hai. Aapke phone par 2 networks dikh rahe hain. Kaunsa suspicious lag raha hai?",
                "At a hotel, the front desk confirms their official guest Wi-Fi uses WPA2 with a room passphrase. Your Wi-Fi list shows two similar SSIDs.",
                "एक होटल में आधिकारिक वाई-फ़ाई पासवर्ड से सुरक्षित (WPA2) है, लेकिन सूची में दो समान नाम दिख रहे हैं।"
            ),
            simulatedArtifact = """
                SSID 1: Hotel_Grand_Guest      | Security: WPA2-PSK | Signal: -58 dBm
                SSID 2: Hotel_Grand_Free_WiFi  | Security: OPEN     | Signal: -35 dBm (Very Strong)
            """.trimIndent(),
            question = tr(
                language,
                "SSID 2 kyun khatarnak ho sakta hai aur best action kya hai?",
                "Why is SSID 2 likely an Evil Twin trap, and what should you do?",
                "SSID 2 क्यों खतरनाक हो सकता है और आपको क्या करना चाहिए?"
            ),
            options = listOf(
                tr(language, "OPEN security + stronger signal fake hotspot ho sakta hai — connect na karein, official WPA2 ya mobile data use karein", "An open network mimicking the venue with high signal may be an Evil Twin — avoid it and use official WPA2 or cellular data", "यह नकली ईविल ट्विन हॉटस्पॉट हो सकता है — आधिकारिक WPA2 या मोबाइल डेटा उपयोग करें"),
                tr(language, "Strong signal ka matlab zyada safe hai", "Stronger signal always means more secure", "तेज़ सिग्नल का मतलब अधिक सुरक्षित है"),
                tr(language, "OPEN Wi-Fi par banking sabse fast chalti hai", "Open Wi-Fi is best for banking", "ओपन वाई-फ़ाई बैंकिंग के लिए सबसे अच्छा है")
            ),
            correctIndex = 0,
            hint = tr(
                language,
                "Attacker paas baith kar high-signal OPEN hotspot banata hai taaki phones automatically ya galti se connect ho jayein.",
                "Attackers place high-power open APs nearby with tempting names like 'Free_WiFi' to intercept unencrypted traffic.",
                "हमलावर पास बैठकर तेज सिग्नल वाला ओपन हॉटस्पॉट बनाते हैं।"
            ),
            explanation = tr(
                language,
                "Official staff ne bataya ki Wi-Fi WPA2 hai. OPEN duplicate SSID ek classic Evil Twin / captive portal credential trap hai.",
                "Never join an unverified open duplicate SSID. Stick to the verified WPA2/WPA3 network or your own cellular hotspot.",
                "बिना सत्यापित ओपन डुप्लीकेट वाई-फ़ाई से कभी न जुड़ें।"
            )
        ),
        PracticeChallenge(
            id = "lab_adv_3",
            title = tr(language, "Incident Response: Compromised Key", "Incident Response: Leaked Secret", "इंसिडेंट रिस्पॉन्स: लीक हुई कुंजी"),
            difficulty = LabDifficulty.ADVANCED,
            category = "DevSecOps",
            xpReward = 160,
            scenario = tr(
                language,
                "Ek junior developer ne galti se ek third-party API key public GitHub repository mein commit kar di, aur 5 minute baad commit delete karke force-push kar diya. Kya key ab safe hai?",
                "A developer accidentally committed an API secret to a public Git repo, then deleted it in the next commit. Is the key safe now?",
                "एक डेवलपर ने गलती से सार्वजनिक Git रिपॉज़िटरी में API कुंजी डाल दी और बाद में उसे हटा दिया। क्या अब कुंजी सुरक्षित है?"
            ),
            simulatedArtifact = """
                git log --oneline
                b92a11f Remove accidental API key
                a41c00e Add payment gateway helper (CONTAINED SECRET!)
            """.trimIndent(),
            question = tr(
                language,
                "Incident response ke hisaab se turant kya karna chahiye?",
                "What is the mandatory incident response action?",
                "सुरक्षा के अनुसार तुरंत क्या कदम उठाना चाहिए?"
            ),
            options = listOf(
                tr(language, "Key ko compromised maankar TURANT revoke & rotate karein, logs audit karein, aur secrets ko environment/Secrets panel mein rakhein", "Assume the secret is compromised: IMMEDIATELY revoke & rotate it, audit usage logs, and store keys outside source code", "कुंजी को लीक मानकर तुरंत रद्द (Revoke/Rotate) करें और उपयोग लॉग जांचें"),
                tr(language, "Kuch nahi karna kyunki latest commit mein file clean hai", "Do nothing because the latest commit removed it", "कुछ न करें क्योंकि नई कमिट में यह हट गई है"),
                tr(language, "Repository ka naam badal dein", "Just rename the repository", "बस रिपॉज़िटरी का नाम बदल दें")
            ),
            correctIndex = 0,
            hint = tr(
                language,
                "Automated bots public commits ko seconds mein scan aur copy kar lete hain, aur Git history mein purane commits rehte hain.",
                "Automated scanners capture public secrets within seconds, and git history may remain cached.",
                "बॉट्स कुछ ही सेकंड में पब्लिक कमिट से कुंजी कॉपी कर लेते हैं।"
            ),
            explanation = tr(
                language,
                "Ek baar secret public repo mein gaya toh usey compromised maanna chahiye. Immediate revoke/rotate hi ekmatra safe action hai.",
                "Once exposed publicly, a credential must be treated as compromised and rotated immediately, with BuildConfig/Secrets storage used instead.",
                "सार्वजनिक होने के बाद कुंजी को तुरंत बदलना (Rotate) ही एकमात्र सुरक्षित उपाय है।"
            )
        )
    )
}
