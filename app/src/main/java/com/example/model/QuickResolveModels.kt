package com.example.model

import android.graphics.Bitmap

object StitchAssets {
    const val LOGO_URL =
        "https://lh3.googleusercontent.com/aida/ALJJyrBZStx7F05ULsNvmUHfsDUvDRFdmafQjcn1QFZE-ynncdeVIpY7jFTQofey3ohvopG-6j-mNrxiJcmoEdzdZbMlRSC61l63r5Ya8knfmGKRElpv0YULYvPu3XNSFDQagsLLxovuklmobYpgYOIMwJjWXQJcpT1i5-6IEISPvW5NURnvNhc9strL0V5gqye0aygUE7RKkhTXgRnyVY3PSCV9ip85vVhjjbOtW8lENXgq"
    const val PROFILE_AND_SPECIALIST_URL =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuC_uD-Pd22ivKvZN6kuMMpEq_0YvIEHTJCrIyJKHROUnvhmcrNLcbM2HAvg1VPWMuOD6eNRmawRRYCw_WgGCMMc60RtSgCS7fPp4jbtcH1jT8cW0E1EtzHEr9kUUiZJkf7MX14ylz6AT29mTOvZv4E4STvd3poHGXsg1foIbSkiOSgQ8n2tmQTA5mWDHdAFfABE7XkP2XkjGGTTskfwM94xiMrYNgRi38di523ZdHE"
    const val USER_GREETING_AVATAR_URL =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuD9q9FXNkwowEb_fiH80CGcgXce8CZxYjeug9Ql9HdCKTkRbVaCy7IldCVUMwi-XlUpCa5SfPad1_w64yxwge0EefgF2BSJioI0qnPhk9P8JqaTBmkeR_-BPi0Eg3kERM7Ooplf7-6HSqb9RSotM2BPMl2UvLAjetJifJ8hAEfenR6bOI-GiRcYFnBAdETXUVRp5w-ZrGiaMh3HUp_4elSrNK4r0-JpKQhHD5e0aq8"
}

enum class TicketStatus(val label: String) {
    PROCESSING("Processing"),
    ESCALATED("Escalated • Tier-2"),
    RESOLVED("Resolved")
}

data class ActiveTicket(
    val id: String = "4821",
    val orderNumber: String = "#8921-X",
    val title: String = "Order #8921-X Refund Verification",
    val shortTitle: String = "Order #8921-X Refund",
    val subtitle: String = "Submitted 4m ago • Awaiting carrier telemetry confirmation",
    val itemName: String = "Pulse Pro Wireless Earbuds (Midnight)",
    val amount: String = "$42.50",
    val paymentMethod: String = "Visa ending in 4092",
    val eta: String = "1-2 business hours",
    val receiptNumber: String = "QR-REF-8921-4092",
    val status: TicketStatus = TicketStatus.PROCESSING
)

enum class HistoryIconType {
    LOCATION,
    ROUTER,
    REFUND,
    BILLING
}

data class HistoryItem(
    val id: String,
    val title: String,
    val timestamp: String,
    val solvedDuration: String,
    val iconType: HistoryIconType,
    val summary: String,
    val ticketCode: String
)

enum class QuickFixType {
    TRACK_ORDER,
    INSTANT_REFUND,
    BILLING_PLAN,
    REPORT_ISSUE
}

data class QuickFixShortcut(
    val type: QuickFixType,
    val title: String,
    val subtitle: String,
    val prompt: String
)

enum class FeedbackVote {
    NONE,
    UP,
    DOWN
}

sealed interface ChatMessage {
    val id: String
    val timestamp: String

    data class User(
        override val id: String,
        val text: String,
        override val timestamp: String = "Just now",
        val delivered: Boolean = true,
        val attachedBitmap: Bitmap? = null
    ) : ChatMessage

    data class AiText(
        override val id: String,
        val text: String,
        val highlightedToken: String? = null,
        override val timestamp: String = "Just now",
        val isStreaming: Boolean = false,
        val solvedInSeconds: Int? = null
    ) : ChatMessage

    data class RefundActionCard(
        override val id: String,
        val statusLabel: String,
        val amount: String,
        val cardLastFour: String,
        val etaText: String,
        val solvedInText: String,
        val isResolved: Boolean = false,
        val feedback: FeedbackVote = FeedbackVote.NONE,
        override val timestamp: String = "9:41 AM"
    ) : ChatMessage

    data class SpecialistJoined(
        override val id: String,
        val specialistName: String,
        val specialistRole: String,
        val message: String,
        override val timestamp: String = "Just now"
    ) : ChatMessage
}

enum class EscalationMethod {
    CHAT,
    CALLBACK
}

sealed interface AiStreamState {
    data object Idle : AiStreamState
    data object Loading : AiStreamState
    data class Error(val message: String, val failedPrompt: String) : AiStreamState
}

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val timeAgo: String,
    val unread: Boolean = true
)

data class SolutionGuide(
    val id: String,
    val category: String,
    val title: String,
    val estimatedTime: String,
    val summary: String,
    val steps: List<String>,
    val aiPrompt: String
)

data class QuickResolveUiState(
    val activeTicket: ActiveTicket = ActiveTicket(),
    val historyItems: List<HistoryItem> = defaultHistoryItems(),
    val showAllHistory: Boolean = false,
    val chatMessages: List<ChatMessage> = defaultChatMessages(),
    val isContextBannerExpanded: Boolean = false,
    val aiStreamState: AiStreamState = AiStreamState.Idle,
    val toastMessage: String? = null,
    val escalationBullets: List<String> = defaultEscalationBullets(),
    val isSummarizingForEscalation: Boolean = false,
    val selectedEscalationMethod: EscalationMethod = EscalationMethod.CHAT,
    val callbackPhoneNumber: String = "+1 (555) 019-2834",
    val isSpecialistConnectedInChat: Boolean = false,
    val callbackCountdownSeconds: Int? = null,
    val notifications: List<NotificationItem> = defaultNotifications(),
    val solutionGuides: List<SolutionGuide> = defaultSolutionGuides(),
    val selectedSolutionCategory: String = "All",
    val solutionSearchQuery: String = "",
    val instantAlertsEnabled: Boolean = true,
    val autoContextTransferEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false
) {
    val unreadNotificationCount: Int
        get() = notifications.count { it.unread }
}

fun defaultHistoryItems(): List<HistoryItem> = listOf(
    HistoryItem(
        id = "hist_1",
        title = "Change shipping address",
        timestamp = "Solved Today • 10:14 AM",
        solvedDuration = "Solved in 18s",
        iconType = HistoryIconType.LOCATION,
        summary = "Updated carrier drop-off for Order #8874-M to 742 Evergreen Terrace, Apt 4B before regional dispatch cutoff.",
        ticketCode = "Req #4790"
    ),
    HistoryItem(
        id = "hist_2",
        title = "Reset Wi-Fi hardware sync",
        timestamp = "Yesterday • 4:40 PM",
        solvedDuration = "Solved in 24s",
        iconType = HistoryIconType.ROUTER,
        summary = "Re-provisioned mesh node firmware handshake and cleared DHCP lease conflict automatically.",
        ticketCode = "Req #4712"
    ),
    HistoryItem(
        id = "hist_3",
        title = "Download Q3 Pro plan invoice",
        timestamp = "Nov 26 • 2:15 PM",
        solvedDuration = "Solved in 11s",
        iconType = HistoryIconType.BILLING,
        summary = "Generated VAT-compliant PDF receipt for Pro Membership renewal ($29.00) and emailed to alex.morgan@example.com.",
        ticketCode = "Req #4605"
    )
)

fun defaultChatMessages(): List<ChatMessage> = listOf(
    ChatMessage.User(
        id = "msg_1",
        text = "Check refund status",
        timestamp = "Today, 9:41 AM",
        delivered = true
    ),
    ChatMessage.AiText(
        id = "msg_2",
        text = "I've pulled up your order #8921-X. Here is your refund status:",
        highlightedToken = "#8921-X",
        timestamp = "9:41 AM"
    ),
    ChatMessage.RefundActionCard(
        id = "msg_3",
        statusLabel = "Approved • Processing",
        amount = "$42.50",
        cardLastFour = "4092",
        etaText = "1-2 business hours",
        solvedInText = "Solved in 14s",
        isResolved = false
    )
)

fun defaultEscalationBullets(): List<String> = listOf(
    "Customer requested refund status for Order #8921-X ($42.50).",
    "System verified merchant approval; bank payout batch pending.",
    "Customer requested verification of expedited deposit timeframe."
)

fun defaultNotifications(): List<NotificationItem> = listOf(
    NotificationItem(
        id = "notif_1",
        title = "Refund Approved • Order #8921-X",
        body = "$42.50 credit cleared merchant verification and is queued for Visa ending in 4092.",
        timeAgo = "4m ago",
        unread = true
    ),
    NotificationItem(
        id = "notif_2",
        title = "Address Change Confirmed",
        body = "Ticket #4790 resolved in 18 seconds. Carrier label updated.",
        timeAgo = "2h ago",
        unread = false
    )
)

fun defaultSolutionGuides(): List<SolutionGuide> = listOf(
    SolutionGuide(
        id = "sol_1",
        category = "Refunds",
        title = "Expedite a pending bank refund",
        estimatedTime = "30 sec",
        summary = "Verify merchant settlement status and check when funds hit your Visa or Mastercard.",
        steps = listOf(
            "Confirm the refund shows 'Approved • Processing' in your Active Request.",
            "Instant Visa Direct payouts typically post within 1–2 business hours.",
            "If pending longer than 24h, tap 'Talk to Human' for an ARN trace code."
        ),
        aiPrompt = "How can I expedite my pending refund for Order #8921-X and get the bank ARN trace code?"
    ),
    SolutionGuide(
        id = "sol_2",
        category = "Orders",
        title = "Reroute package after carrier pickup",
        estimatedTime = "20 sec",
        summary = "Redirect an in-transit shipment to a new street address or secure locker.",
        steps = listOf(
            "Open Track Order and confirm the parcel has not entered 'Out for Delivery'.",
            "Submit your updated street address and apartment/suite number.",
            "QuickResolve pushes a live carrier intercept token with zero extra fee."
        ),
        aiPrompt = "I need to reroute my current package delivery to a different address before it arrives."
    ),
    SolutionGuide(
        id = "sol_3",
        category = "Billing",
        title = "Update default card & download invoices",
        estimatedTime = "15 sec",
        summary = "Switch your billing method or export tax-ready PDF statements in one tap.",
        steps = listOf(
            "Verify the last 4 digits of your active payment card (Visa 4092).",
            "Select the billing cycle you need an itemized receipt for.",
            "Choose instant email delivery or in-app receipt view."
        ),
        aiPrompt = "Help me review my Billing & Plan invoices and update my payment method."
    ),
    SolutionGuide(
        id = "sol_4",
        category = "Hardware",
        title = "Reset Wi-Fi hardware sync & pairing",
        estimatedTime = "45 sec",
        summary = "Resolve blinking amber LEDs, dropped telemetry, or router handshake timeouts.",
        steps = listOf(
            "Hold the rear sync pin for 6 seconds until the ring pulses cobalt blue.",
            "Keep your phone within 3 feet while QuickResolve renews the device certificate.",
            "Confirm green solid status in Active Tickets."
        ),
        aiPrompt = "My hardware device lost Wi-Fi sync and is blinking amber. Walk me through a fast reset."
    )
)

val quickFixShortcuts = listOf(
    QuickFixShortcut(
        type = QuickFixType.TRACK_ORDER,
        title = "Track Order",
        subtitle = "Live GPS & ETA",
        prompt = "Track my active order and show live delivery ETA."
    ),
    QuickFixShortcut(
        type = QuickFixType.INSTANT_REFUND,
        title = "Instant Refund",
        subtitle = "Direct to payment",
        prompt = "I'd like to check or start an instant refund directly to my Visa ending in 4092."
    ),
    QuickFixShortcut(
        type = QuickFixType.BILLING_PLAN,
        title = "Billing & Plan",
        subtitle = "Invoices & changes",
        prompt = "Show my current billing plan summary and latest invoice options."
    ),
    QuickFixShortcut(
        type = QuickFixType.REPORT_ISSUE,
        title = "Report Issue",
        subtitle = "Fast diagnosis",
        prompt = "I need to report an issue with my order or device for fast diagnosis."
    )
)
