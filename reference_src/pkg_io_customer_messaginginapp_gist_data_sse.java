// Package bundle: io.customer.messaginginapp.gist.data.sse (53 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.ConnectionClosedEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class ConnectionClosedEvent {
    public static final ConnectionClosedEvent INSTANCE;

    static <clinit>() {
        new ConnectionClosedEvent();
        INSTANCE = new ConnectionClosedEvent(..);
        return;
    }

    private ConnectionClosedEvent() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.ConnectionFailedEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class ConnectionFailedEvent {
    private final SseError error;

    public ConnectionFailedEvent(SseError p0) {
        p0.getClass();
        new Object();
        error = p0;
        return;
    }

    public final SseError getError() {
        return error;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.ConnectionOpenEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class ConnectionOpenEvent {
    public static final ConnectionOpenEvent INSTANCE;

    static <clinit>() {
        new ConnectionOpenEvent();
        INSTANCE = new ConnectionOpenEvent(..);
        return;
    }

    private ConnectionOpenEvent() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.HeartbeatTimeoutEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class HeartbeatTimeoutEvent {
    public static final HeartbeatTimeoutEvent INSTANCE;

    static <clinit>() {
        new HeartbeatTimeoutEvent();
        INSTANCE = new HeartbeatTimeoutEvent(..);
        return;
    }

    private HeartbeatTimeoutEvent() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.HeartbeatTimer
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class HeartbeatTimer {
    private final MutableStateFlow _timeoutFlow;
    private Job currentTimerJob;
    private final CoroutineScope scope;
    private final InAppSseLogger sseLogger;
    private final StateFlow timeoutFlow;
    private final Mutex timerMutex;

    public HeartbeatTimer(InAppSseLogger p0, CoroutineScope p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        sseLogger = p0;
        scope = p1;
        StateFlowKt.a(0);
        _timeoutFlow = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        timeoutFlow = FlowKt.b(..);
        new MutexImpl();
        timerMutex = new MutexImpl(..);
        return;
    }

    public static final InAppSseLogger access$getSseLogger$p(HeartbeatTimer p0) {
        return sseLogger;
    }

    public static final Mutex access$getTimerMutex$p(HeartbeatTimer p0) {
        return timerMutex;
    }

    public static final MutableStateFlow access$get_timeoutFlow$p(HeartbeatTimer p0) {
        return _timeoutFlow;
    }

    public final StateFlow getTimeoutFlow() {
        return timeoutFlow;
    }

    public final Object reset(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new HeartbeatTimer$reset$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        L$0 = timerMutex;
        label = 1;
        timerMutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_42;
        return CoroutineSingletons.d;
      L_42:
      L_43:
        sseLogger.logHeartbeatTimerResetting();
        if (if-eqz(currentTimerJob)) goto L_52;
        currentTimerJob.e(0);
      L_52:
        currentTimerJob = 0;
        _timeoutFlow.setValue(0);
        timerMutex.p(0);
        return Unit.a;
      L_5f:
        timerMutex.p(0);
        throw Unit.a;
    }

    public final Object startTimer(long p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new HeartbeatTimer$startTimer$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_34;
        if (if-ne(label, 1)) goto L_2e;
        b.b(result);
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
        L$0 = timerMutex;
        J$0 = J$0;
        label = 1;
        timerMutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_46;
        return CoroutineSingletons.d;
      L_46:
      L_47:
        sseLogger.logHeartbeatTimerStarting(J$0, v7);
        if (if-eqz(currentTimerJob)) goto L_56;
        currentTimerJob.e(0);
      L_56:
        _timeoutFlow.setValue(0);
        new HeartbeatTimer$startTimer$2$timerJob$1(J$0, v7, "call to 'resume' before 'invoke' with coroutine", 0);
        BuildersKt.d(scope, 0, 0, new HeartbeatTimer$startTimer$2$timerJob$1(..), 3);
        currentTimerJob = BuildersKt.d(..);
        timerMutex.p(0);
        return Unit.a;
      L_6f:
        timerMutex.p(0);
        throw Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.InAppSseLogger
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class InAppSseLogger {
    public static final InAppSseLogger$Companion Companion = null;
    public static final String TAG = "SSE";
    private final Logger logger;

    static <clinit>() {
        new InAppSseLogger$Companion(0);
        Companion = new InAppSseLogger$Companion(..);
        return;
    }

    public InAppSseLogger(Logger p0) {
        p0.getClass();
        new Object();
        logger = p0;
        return;
    }

    public final void logAppBackgrounded() {
        logger.debug("App backgrounded, stopping connection", "SSE");
        return;
    }

    public final void logAppForegrounded() {
        logger.debug("App foregrounded with SSE enabled and user identified, starting connection", "SSE");
        return;
    }

    public final void logAppForegroundedSseNotUsed(boolean p0, boolean p1) {
        new StringBuilder("App foregrounded but SSE not used (sseEnabled=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(", isUserIdentified=");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(") - using polling");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logConnectionAlreadyActive(SseConnectionState p0) {
        p0.getClass();
        new StringBuilder("Connection already active (state: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logConnectionAttemptFailed(String p0, String p1) {
        sx2.p("Connection attempt failed - ", p0, ": ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logConnectionCancelled() {
        logger.debug("Connection cancelled", "SSE");
        return;
    }

    public final void logConnectionClosed() {
        logger.debug("Connection closed", "SSE");
        return;
    }

    public final void logConnectionConfirmed() {
        logger.debug("Connection confirmed", "SSE");
        return;
    }

    public final void logConnectionEstablished() {
        logger.debug("Connection established successfully", "SSE");
        return;
    }

    public final void logConnectionFailed(String p0, Integer p1) {
        if (if-nez(p0)) goto L_6;
      L_6:
        new StringBuilder("Connection failed - ");
        new StringBuilder(..).append("unknown error");
        new StringBuilder(..).append(", code: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logConnectionFailure(String p0, boolean p1) {
        new StringBuilder("Connection failed - ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(", retryable: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logConnectionOpened() {
        logger.debug("Connection opened", "SSE");
        return;
    }

    public final void logConnectionStopped() {
        logger.debug("Connection stopped", "SSE");
        return;
    }

    public final void logConnectionStopping() {
        logger.debug("Stopping connection", "SSE");
        return;
    }

    public final void logCreatingRequest(String p0) {
        p0.getClass();
        new StringBuilder("Creating request to: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logDisablingSseForAnonymousUser() {
        logger.debug("User became anonymous, disabling SSE and falling back to polling", "SSE");
        return;
    }

    public final void logDisconnectingService() {
        logger.debug("Disconnecting service", "SSE");
        return;
    }

    public final void logEnablingSseForIdentifiedUser() {
        logger.debug("User became identified, enabling SSE connection", "SSE");
        return;
    }

    public final void logEstablishingConnection(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        sx2.p("Establishing connection for user: ", p0, ", session: ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logFailedToParseMessages(String p0) {
        new StringBuilder("Failed to parse messages: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logFailedToSendConnectionClosedEvent() {
        logger.debug("Failed to send connection closed event", "SSE");
        return;
    }

    public final void logFailedToSendConnectionOpenedEvent(String p0) {
        new StringBuilder("Failed to send connection opened event: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logFailedToSendErrorEvent(String p0) {
        new StringBuilder("Failed to send error event: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logFailedToSendEvent(String p0) {
        new StringBuilder("Failed to send event: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logFallingBackToPolling() {
        logger.debug("Max retries reached - falling back to polling", "SSE");
        return;
    }

    public final void logFilteredInvalidInboxMessages(int p0) {
        new StringBuilder("Filtered out ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" invalid inbox message(s) from SSE");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logFlowCancelled() {
        logger.debug("Flow cancelled, cleaning up", "SSE");
        return;
    }

    public final void logHeartbeatTimeoutNoData() {
        logger.debug("Heartbeat event has no data, using default timeout", "SSE");
        return;
    }

    public final void logHeartbeatTimeoutParsingError(String p0, String p1) {
        p1.getClass();
        sx2.p("Error parsing heartbeat timeout: ", p0, ", data: ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logHeartbeatTimeoutParsingFailed(String p0, String p1) {
        p1.getClass();
        sx2.p("Failed to parse heartbeat timeout - invalid JSON: ", p0, ", data: ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logHeartbeatTimerCancelled() {
        logger.debug("Heartbeat timer cancelled", "SSE");
        return;
    }

    public final void logHeartbeatTimerExpired(long p0) {
        sx2.k(p0, v4, "Heartbeat timer expired after ", "ms");
        logger.debug(sx2.k(..), "SSE");
        return;
    }

    public final void logHeartbeatTimerExpiredTriggeringRetry() {
        logger.debug("Heartbeat timer expired - triggering retry logic", "SSE");
        return;
    }

    public final void logHeartbeatTimerResetting() {
        logger.debug("Heartbeat timer resetting", "SSE");
        return;
    }

    public final void logHeartbeatTimerStarting(long p0) {
        sx2.k(p0, v4, "Heartbeat timer starting with ", "ms timeout");
        logger.debug(sx2.k(..), "SSE");
        return;
    }

    public final void logMaxRetriesExceeded(int p0, int p1) {
        sx2.o("Max retries exceeded (", p0, p1, "/", ") - falling back to polling");
        logger.debug(sx2.o(..), "SSE");
        return;
    }

    public final void logMessageParsingError(String p0, String p1) {
        p1.getClass();
        sx2.p("Error parsing messages: ", p0, ", data: ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logMessageParsingFailedInvalidJson(String p0, String p1) {
        p1.getClass();
        sx2.p("Failed to parse messages - invalid JSON: ", p0, ", data: ", p1);
        logger.debug(sx2.p(..), "SSE");
        return;
    }

    public final void logNoUserTokenAvailable() {
        Logger$DefaultImpls.error$default(logger, "Cannot establish connection: no user token available", "SSE", 0, 4, 0);
        return;
    }

    public final void logNonRetryableError(SseError p0) {
        p0.getClass();
        new StringBuilder("Non-retryable error - falling back to polling (");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logReceivedEmptyMessageData() {
        logger.debug("Received empty or blank message data", "SSE");
        return;
    }

    public final void logReceivedEmptyMessagesEvent() {
        logger.debug("Received empty messages event", "SSE");
        return;
    }

    public final void logReceivedEvent(String p0) {
        new StringBuilder("Received event - type: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logReceivedEventWithNoTypeOrData() {
        logger.debug("Received event with no type or data", "SSE");
        return;
    }

    public final void logReceivedHeartbeat() {
        logger.debug("Received heartbeat", "SSE");
        return;
    }

    public final void logReceivedMessages(int p0, String p1) {
        new StringBuilder("Received ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" messages");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logRestartingAfterReset() {
        logger.debug("App still foregrounded after reset, restarting connection", "SSE");
        return;
    }

    public final void logRetryCollectorError(String p0, String p1, Throwable p2) {
        p2.getClass();
        sx2.p("Retry collector error: ", p0, " - ", p1);
        logger.error(sx2.p(..), "SSE", p2);
        return;
    }

    public final void logRetryEmitFailed() {
        Logger$DefaultImpls.error$default(logger, "Retry emit failed", "SSE", 0, 4, 0);
        return;
    }

    public final void logRetryingConnection(int p0, int p1) {
        sx2.o("Retrying connection (attempt ", p0, p1, "/", ")");
        logger.debug(sx2.o(..), "SSE");
        return;
    }

    public final void logSseDisabledWhileForegrounded() {
        logger.debug("SSE disabled while foregrounded, stopping connection", "SSE");
        return;
    }

    public final void logSseEnabledButUserAnonymous() {
        logger.debug("SSE flag enabled but user is anonymous - using polling instead", "SSE");
        return;
    }

    public final void logSseEnabledWhileForegrounded() {
        logger.debug("SSE enabled while foregrounded and user identified, starting connection", "SSE");
        return;
    }

    public final void logSseFlagChanged(boolean p0) {
        new StringBuilder("SSE flag changed to: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logSseFlagChangedFromTo(boolean p0, boolean p1) {
        new StringBuilder("SSE flag changed from ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" to ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logSseFlagChangedWhileBackgrounded(boolean p0) {
        new StringBuilder("SSE flag changed to ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" while backgrounded - will apply when foregrounded");
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logStartingConnection() {
        logger.debug("Starting connection", "SSE");
        return;
    }

    public final void logTimeoutFlowCollectorError(String p0, String p1, Throwable p2) {
        p2.getClass();
        sx2.p("Timeout flow collector error: ", p0, " - ", p1);
        logger.error(sx2.p(..), "SSE", p2);
        return;
    }

    public final void logTryDisplayNextMessageAfterDismissal() {
        logger.debug("Try display next message after dismissal", "SSE");
        return;
    }

    public final void logTtlExceeded() {
        logger.debug("TTL exceeded - reconnecting", "SSE");
        return;
    }

    public final void logUnknownEventType(String p0) {
        p0.getClass();
        new StringBuilder("Unknown event type: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

    public final void logUserIdentificationChanged(boolean p0) {
        new StringBuilder("User identification changed - isIdentified: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "SSE");
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.RetryDecision
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public abstract class RetryDecision {
    private RetryDecision() {
        new Object();
        return;
    }

    public RetryDecision(DefaultConstructorMarker p0) {
        new RetryDecision();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.ServerEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class ServerEvent {
    public static final String CONNECTED = "connected";
    public static final ServerEvent$Companion Companion = null;
    public static final String HEARTBEAT = "heartbeat";
    public static final String INBOX_MESSAGES = "inbox_messages";
    public static final String MESSAGES = "messages";
    public static final String TTL_EXCEEDED = "ttl_exceeded";
    private final String data;
    private final String eventType;

    static <clinit>() {
        new ServerEvent$Companion(0);
        Companion = new ServerEvent$Companion(..);
        return;
    }

    public ServerEvent(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        eventType = p0;
        data = p1;
        return;
    }

    public static ServerEvent copy$default(ServerEvent p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(eventType, data);
        return ServerEvent.copy(..);
    }

    public final String component1() {
        return eventType;
    }

    public final String component2() {
        return data;
    }

    public final ServerEvent copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new ServerEvent(p0, p1);
        return new ServerEvent(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(eventType, eventType);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getData() {
        return data;
    }

    public final String getEventType() {
        return eventType;
    }

    public int hashCode() {
        eventType.hashCode();
        data.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("ServerEvent(eventType=", eventType, ", data=", data, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseConnectionManager {
    public static final SseConnectionManager$Companion Companion = null;
    private static final int MAX_RETRY_COUNT = 3;
    private Job connectionJob;
    private final Mutex connectionMutex;
    private SseConnectionState connectionState;
    private final HeartbeatTimer heartbeatTimer;
    private final InAppMessagingManager inAppMessagingManager;
    private final SseRetryHelper retryHelper;
    private Job retryJob;
    private final CoroutineScope scope;
    private final SseDataParser sseDataParser;
    private final InAppSseLogger sseLogger;
    private final SseService sseService;
    private Job timeoutJob;

    static <clinit>() {
        new SseConnectionManager$Companion(0);
        Companion = new SseConnectionManager$Companion(..);
        return;
    }

    public SseConnectionManager(InAppSseLogger p0, SseService p1, SseDataParser p2, InAppMessagingManager p3, HeartbeatTimer p4, SseRetryHelper p5, CoroutineScope p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        sseLogger = p0;
        sseService = p1;
        sseDataParser = p2;
        inAppMessagingManager = p3;
        heartbeatTimer = p4;
        retryHelper = p5;
        scope = p6;
        new MutexImpl();
        connectionMutex = new MutexImpl(..);
        connectionState = SseConnectionState.DISCONNECTED;
        return;
    }

    public static final Object access$cleanupForReconnect(SseConnectionManager p0, nv0 p1) {
        p0.cleanupForReconnect(p1);
        return SseConnectionManager.cleanupForReconnect(..);
    }

    public static final Object access$establishConnection(SseConnectionManager p0, nv0 p1) {
        p0.establishConnection(p1);
        return SseConnectionManager.establishConnection(..);
    }

    public static final Object access$executeConnectionAttempt(SseConnectionManager p0, nv0 p1) {
        p0.executeConnectionAttempt(p1);
        return SseConnectionManager.executeConnectionAttempt(..);
    }

    public static final Job access$getConnectionJob$p(SseConnectionManager p0) {
        return connectionJob;
    }

    public static final Mutex access$getConnectionMutex$p(SseConnectionManager p0) {
        return connectionMutex;
    }

    public static final SseConnectionState access$getConnectionState$p(SseConnectionManager p0) {
        return connectionState;
    }

    public static final HeartbeatTimer access$getHeartbeatTimer$p(SseConnectionManager p0) {
        return heartbeatTimer;
    }

    public static final SseRetryHelper access$getRetryHelper$p(SseConnectionManager p0) {
        return retryHelper;
    }

    public static final Job access$getRetryJob$p(SseConnectionManager p0) {
        return retryJob;
    }

    public static final CoroutineScope access$getScope$p(SseConnectionManager p0) {
        return scope;
    }

    public static final InAppSseLogger access$getSseLogger$p(SseConnectionManager p0) {
        return sseLogger;
    }

    public static final SseService access$getSseService$p(SseConnectionManager p0) {
        return sseService;
    }

    public static final Job access$getTimeoutJob$p(SseConnectionManager p0) {
        return timeoutJob;
    }

    public static final Object access$handleCompleteFailure(SseConnectionManager p0, nv0 p1) {
        p0.handleCompleteFailure(p1);
        return SseConnectionManager.handleCompleteFailure(..);
    }

    public static final Object access$handleConnectionFailure(SseConnectionManager p0, SseError p1, nv0 p2) {
        p0.handleConnectionFailure(p1, p2);
        return SseConnectionManager.handleConnectionFailure(..);
    }

    public static final Object access$handleServerEvent(SseConnectionManager p0, ServerEvent p1, nv0 p2) {
        p0.handleServerEvent(p1, p2);
        return SseConnectionManager.handleServerEvent(..);
    }

    public static final Object access$handleSseEvent(SseConnectionManager p0, SseEvent p1, nv0 p2) {
        p0.handleSseEvent(p1, p2);
        return SseConnectionManager.handleSseEvent(..);
    }

    public static final void access$setConnectionJob$p(SseConnectionManager p0, Job p1) {
        connectionJob = p1;
        return;
    }

    public static final void access$setConnectionState$p(SseConnectionManager p0, SseConnectionState p1) {
        connectionState = p1;
        return;
    }

    public static final void access$setRetryJob$p(SseConnectionManager p0, Job p1) {
        retryJob = p1;
        return;
    }

    public static final void access$setTimeoutJob$p(SseConnectionManager p0, Job p1) {
        timeoutJob = p1;
        return;
    }

    public static final Object access$setupSuccessfulConnection(SseConnectionManager p0, nv0 p1) {
        p0.setupSuccessfulConnection(p1);
        return SseConnectionManager.setupSuccessfulConnection(..);
    }

    public static final void access$subscribeToFlows(SseConnectionManager p0) {
        p0.subscribeToFlows();
        return;
    }

    public static final Object access$updateConnectionState(SseConnectionManager p0, SseConnectionState p1, nv0 p2) {
        p0.updateConnectionState(p1, p2);
        return SseConnectionManager.updateConnectionState(..);
    }

    private final Object cleanupForReconnect(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$cleanupForReconnect$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-eq(label, 1)) goto L_38;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_38:
        b.b(result);
      L_3c:
        b.b(result);
        label = 1;
        0.updateConnectionState(SseConnectionState.DISCONNECTED, new SseConnectionManager$cleanupForReconnect$1(..));
        if (if-ne(SseConnectionManager.updateConnectionState(..), CoroutineSingletons.d)) goto L_4a;
      L_4a:
        label = 2;
        heartbeatTimer.reset(new SseConnectionManager$cleanupForReconnect$1(..));
        if (if-ne(HeartbeatTimer.reset(..), CoroutineSingletons.d)) goto L_55;
      L_55:
        label = 3;
        retryHelper.resetRetryState(new SseConnectionManager$cleanupForReconnect$1(..));
        if (if-ne(SseRetryHelper.resetRetryState(..), CoroutineSingletons.d)) goto L_60;
      L_5f:
        return CoroutineSingletons.d;
      L_60:
        return Unit.a;
    }

    private final Object establishConnection(nv0 p0) {
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getUserId();
        if (if-nez(InAppMessagingState.getUserId(..))) goto L_10;
        InAppMessagingState.getAnonymousId();
      L_10:
        if (if-nez(InAppMessagingState.getAnonymousId(..))) goto L_32;
        sseLogger.logNoUserTokenAvailable();
        new IllegalStateException("Cannot establish connection: no user token available");
        new SseError$ServerError(new IllegalStateException(..), 400, 0);
        SseConnectionManager.handleConnectionFailure(new SseError$ServerError(..), p0);
        if (if-ne(SseConnectionManager.handleConnectionFailure(..), CoroutineSingletons.d)) goto L_2f;
        return SseConnectionManager.handleConnectionFailure(..);
      L_2f:
        return Unit.a;
      L_32:
        CoroutineSingletons.d.getContext();
        JobKt.d(nv0.getContext(..));
        new SseError$ServerError(..).getSessionId();
        sseLogger.logEstablishingConnection(new IllegalStateException(..), InAppMessagingState.getSessionId(..));
        new SseError$ServerError(..).getSessionId();
        new SseError$ServerError(..).getSiteId();
        sseService.connectSse(InAppMessagingState.getSessionId(..), new IllegalStateException(..), InAppMessagingState.getSiteId(..));
        CoroutineSingletons.d.getContext();
        JobKt.d(nv0.getContext(..));
        sseLogger.logConnectionEstablished();
        new SseConnectionManager$establishConnection$2(Unit.a);
        SseService.connectSse(..).collect(new SseConnectionManager$establishConnection$2(..), CoroutineSingletons.d);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_6a;
        return Flow.collect(..);
      L_6a:
        return Unit.a;
    }

    private final Object executeConnectionAttempt(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$executeConnectionAttempt$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_39;
        if (if-eq(label, 1)) goto L_31;
        if (if-ne(label, 2)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(result);
      L_39:
        b.b(result);
        label = 1;
        SseConnectionManager.establishConnection(new SseConnectionManager$executeConnectionAttempt$1(..));
        if (if-ne(SseConnectionManager.establishConnection(..), CoroutineSingletons.d)) goto L_69;
      L_45:
        result.getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        result.getMessage();
        sseLogger.logConnectionAttemptFailed(nz2.getSimpleName(..), Throwable.getMessage(..));
        SseErrorKt.classifySseError(result, 0);
        label = 2;
        SseConnectionManager.handleConnectionFailure(SseErrorKt.classifySseError(..), new SseConnectionManager$executeConnectionAttempt$1(..));
        if (if-ne(SseConnectionManager.handleConnectionFailure(..), CoroutineSingletons.d)) goto L_69;
      L_68:
        return CoroutineSingletons.d;
      L_69:
        return Unit.a;
      L_6c:
        sseLogger.logConnectionCancelled();
        throw SseErrorKt.classifySseError(..);
    }

    private final Object handleCompleteFailure(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$handleCompleteFailure$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-eq(label, 1)) goto L_38;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_38:
        b.b(result);
      L_3c:
        b.b(result);
        sseLogger.logFallingBackToPolling();
        label = 1;
        0.updateConnectionState(SseConnectionState.DISCONNECTED, new SseConnectionManager$handleCompleteFailure$1(..));
        if (if-ne(SseConnectionManager.updateConnectionState(..), CoroutineSingletons.d)) goto L_4f;
      L_4f:
        label = 2;
        heartbeatTimer.reset(new SseConnectionManager$handleCompleteFailure$1(..));
        if (if-ne(HeartbeatTimer.reset(..), CoroutineSingletons.d)) goto L_5a;
      L_5a:
        label = 3;
        retryHelper.resetRetryState(new SseConnectionManager$handleCompleteFailure$1(..));
        if (if-ne(SseRetryHelper.resetRetryState(..), CoroutineSingletons.d)) goto L_65;
      L_64:
        return CoroutineSingletons.d;
      L_65:
        new InAppMessagingAction$SetSseEnabled(0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetSseEnabled(..));
        return Unit.a;
    }

    private final Object handleConnectionFailure(SseError p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$handleConnectionFailure$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_44;
        if (if-eq(label, 1)) goto L_3c;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2e;
        b.b(result);
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_3c:
        b.b(result);
      L_44:
        b.b(result);
        L$0.getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        L$0.getShouldRetry();
        sseLogger.logConnectionFailure(nz2.getSimpleName(..), SseError.getShouldRetry(..));
        L$0 = L$0;
        label = 1;
        SseConnectionManager.updateConnectionState(SseConnectionState.DISCONNECTED, new SseConnectionManager$handleConnectionFailure$1(..));
        if (if-ne(SseConnectionManager.updateConnectionState(..), CoroutineSingletons.d)) goto L_6b;
      L_6b:
        L$0 = L$0;
        label = 2;
        heartbeatTimer.reset(new SseConnectionManager$handleConnectionFailure$1(..));
        if (if-ne(HeartbeatTimer.reset(..), CoroutineSingletons.d)) goto L_78;
      L_78:
        L$0 = 0;
        label = 3;
        retryHelper.scheduleRetry(L$0, new SseConnectionManager$handleConnectionFailure$1(..));
        if (if-ne(SseRetryHelper.scheduleRetry(..), CoroutineSingletons.d)) goto L_85;
      L_84:
        return CoroutineSingletons.d;
      L_85:
        return Unit.a;
    }

    private final Object handleServerEvent(ServerEvent p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$handleServerEvent$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3e;
        if (if-eq(label, 1)) goto L_39;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_39:
        b.b(result);
      L_3e:
        b.b(result);
        p0.getEventType();
        ServerEvent.getEventType(..).hashCode();
        ServerEvent.getEventType(..).equals("ttl_exceeded");
        if (if-nez(String.equals(..))) goto L_58;
      L_58:
        sseLogger.logTtlExceeded();
        label = 3;
        0.cleanupForReconnect(new SseConnectionManager$handleServerEvent$1(..));
        if (if-ne(SseConnectionManager.cleanupForReconnect(..), CoroutineSingletons.d)) goto L_67;
      L_67:
        0.startConnection$messaginginapp_release();
        String.equals(..).equals("inbox_messages");
        if (if-nez(String.equals(..))) goto L_76;
      L_76:
        ServerEvent.getData();
        sseDataParser.parseInboxMessages(ServerEvent.getData(..));
        SseDataParser.parseInboxMessages(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_9f;
        SseDataParser.parseInboxMessages(..).size();
        sseLogger.logReceivedMessages(List.size(..), "inbox");
        new InAppMessagingAction$ProcessInboxMessages(SseDataParser.parseInboxMessages(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$ProcessInboxMessages(..));
      L_9f:
        InAppSseLogger.logReceivedEmptyMessagesEvent();
      L_a4:
        SseDataParser.parseInboxMessages(..).getMessage();
        sseLogger.logFailedToParseMessages(Throwable.getMessage(..));
        inAppMessagingManager.equals("heartbeat");
        if (if-nez(String.equals(..))) goto L_b8;
      L_b8:
        sseLogger.logReceivedHeartbeat();
        Throwable.getMessage(..).getData();
        sseDataParser.parseHeartbeatTimeout(ServerEvent.getData(..));
        label = 2;
        heartbeatTimer.startTimer(SseDataParser.parseHeartbeatTimeout(..), sseDataParser, new InAppMessagingAction$ProcessInboxMessages(..));
        if (if-ne(HeartbeatTimer.startTimer(..), "inbox")) goto L_d5;
      L_d5:
        return Unit.a;
        sseDataParser.equals("messages");
        if (if-nez(String.equals(..))) goto L_e1;
      L_e1:
        ServerEvent.getData();
        sseDataParser.parseInAppMessages(ServerEvent.getData(..));
        SseDataParser.parseInAppMessages(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_109;
        SseDataParser.parseInAppMessages(..).size();
        sseLogger.logReceivedMessages(List.size(..), "in-app");
        new InAppMessagingAction$ProcessMessageQueue(SseDataParser.parseInAppMessages(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$ProcessMessageQueue(..));
      L_109:
        InAppSseLogger.logReceivedEmptyMessagesEvent();
      L_10d:
        SseDataParser.parseInAppMessages(..).getMessage();
        sseLogger.logFailedToParseMessages(Throwable.getMessage(..));
        inAppMessagingManager.equals("connected");
        if (if-nez(String.equals(..))) goto L_12b;
      L_11f:
        Throwable.getMessage(..).getEventType();
        sseLogger.logUnknownEventType(ServerEvent.getEventType(..));
      L_128:
        return Unit.a;
      L_12b:
        sseLogger.logConnectionConfirmed();
        label = 1;
        Unit.a.setupSuccessfulConnection(new InAppMessagingAction$ProcessMessageQueue(..));
        if (if-ne(SseConnectionManager.setupSuccessfulConnection(..), "in-app")) goto L_139;
      L_138:
        return "in-app";
      L_139:
        return Unit.a;
    }

    private final Object handleSseEvent(SseEvent p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$handleSseEvent$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_4b;
        if (if-eq(label, 1)) goto L_47;
        if (if-eq(label, 2)) goto L_43;
        if (if-eq(label, 3)) goto L_3f;
        if (if-eq(label, 4)) goto L_3b;
        if (if-ne(label, 5)) goto L_35;
        b.b(result);
      L_35:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3b:
        b.b(result);
      L_3f:
        b.b(result);
      L_43:
        b.b(result);
      L_47:
        b.b(result);
      L_4b:
        b.b(result);
        if (if-eqz(result)) goto L_63;
        sseLogger.logConnectionOpened();
        label = 1;
        SseConnectionManager.setupSuccessfulConnection(new SseConnectionManager$handleSseEvent$1(..));
        if (if-ne(SseConnectionManager.setupSuccessfulConnection(..), CoroutineSingletons.d)) goto L_60;
      L_60:
        return Unit.a;
      L_63:
        if (if-eqz(result)) goto L_75;
        label = 2;
        Unit.a.handleServerEvent(sseLogger, new SseConnectionManager$handleSseEvent$1(..));
        if (if-ne(SseConnectionManager.handleServerEvent(..), CoroutineSingletons.d)) goto L_72;
      L_72:
        return Unit.a;
      L_75:
        if (if-eqz(result)) goto L_8b;
        sseLogger.getError();
        label = 3;
        Unit.a.handleConnectionFailure(ConnectionFailedEvent.getError(..), new SseConnectionManager$handleSseEvent$1(..));
        if (if-ne(SseConnectionManager.handleConnectionFailure(..), CoroutineSingletons.d)) goto L_88;
      L_88:
        return Unit.a;
      L_8b:
        Intrinsics.c(ConnectionFailedEvent.getError(..), ConnectionClosedEvent.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_b1;
        sseLogger.logConnectionClosed();
        label = 4;
        Unit.a.updateConnectionState(SseConnectionState.DISCONNECTED, new SseConnectionManager$handleSseEvent$1(..));
        if (if-ne(SseConnectionManager.updateConnectionState(..), CoroutineSingletons.d)) goto L_a3;
      L_a3:
        label = 5;
        heartbeatTimer.reset(new SseConnectionManager$handleSseEvent$1(..));
        if (if-ne(HeartbeatTimer.reset(..), CoroutineSingletons.d)) goto L_ae;
      L_ad:
        return CoroutineSingletons.d;
      L_ae:
        return Unit.a;
      L_b1:
        ra0.d();
        return 0;
    }

    private final Object setupSuccessfulConnection(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$setupSuccessfulConnection$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-eq(label, 1)) goto L_38;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_38:
        b.b(result);
      L_3c:
        b.b(result);
        label = 1;
        0.updateConnectionState(SseConnectionState.CONNECTED, new SseConnectionManager$setupSuccessfulConnection$1(..));
        if (if-ne(SseConnectionManager.updateConnectionState(..), CoroutineSingletons.d)) goto L_4a;
      L_4a:
        label = 2;
        retryHelper.resetRetryState(new SseConnectionManager$setupSuccessfulConnection$1(..));
        if (if-ne(SseRetryHelper.resetRetryState(..), CoroutineSingletons.d)) goto L_55;
      L_55:
        label = 3;
        heartbeatTimer.startTimer(35000L, 3, new SseConnectionManager$setupSuccessfulConnection$1(..));
        if (if-ne(HeartbeatTimer.startTimer(..), CoroutineSingletons.d)) goto L_63;
      L_62:
        return CoroutineSingletons.d;
      L_63:
        return Unit.a;
    }

    private final void subscribeToFlows() {
        if (if-nez(timeoutJob)) goto L_13;
        new SseConnectionManager$subscribeToFlows$1(this, 0);
        BuildersKt.d(scope, 0, 0, new SseConnectionManager$subscribeToFlows$1(..), 3);
        timeoutJob = BuildersKt.d(..);
      L_13:
        if (if-nez(retryJob)) goto L_24;
        new SseConnectionManager$subscribeToFlows$2(this, 0);
        BuildersKt.d(scope, 0, 0, new SseConnectionManager$subscribeToFlows$2(..), 3);
        retryJob = BuildersKt.d(..);
      L_24:
        return;
    }

    private final Object updateConnectionState(SseConnectionState p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseConnectionManager$updateConnectionState$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_38;
        if (if-ne(label, 1)) goto L_32;
        b.b(result);
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_38:
        b.b(L$1);
        L$0.getContext();
        JobKt.d(nv0.getContext(..));
        L$0 = L$0;
        L$1 = connectionMutex;
        label = 1;
        connectionMutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_51;
        return CoroutineSingletons.d;
      L_51:
        connectionState = L$0;
        connectionMutex.p(0);
        return Unit.a;
        connectionMutex.p(0);
        throw Unit.a;
    }

    public final void startConnection$messaginginapp_release() {
        new SseConnectionManager$startConnection$1(this, 0);
        BuildersKt.d(scope, 0, 0, new SseConnectionManager$startConnection$1(..), 3);
        return;
    }

    public final void stopConnection$messaginginapp_release() {
        new SseConnectionManager$stopConnection$1(this, 0);
        BuildersKt.d(scope, 0, 0, new SseConnectionManager$stopConnection$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionState
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseConnectionState extends Enum {
    private static final qm1 $ENTRIES;
    private static final SseConnectionState[] $VALUES;
    public static final SseConnectionState CONNECTED;
    public static final SseConnectionState CONNECTING;
    public static final SseConnectionState DISCONNECTED;
    public static final SseConnectionState DISCONNECTING;

    private static final SseConnectionState[] $values() {
        return v0;
    }

    static <clinit>() {
        new SseConnectionState("DISCONNECTED", 0);
        DISCONNECTED = new SseConnectionState(..);
        new SseConnectionState("CONNECTING", 1);
        CONNECTING = new SseConnectionState(..);
        new SseConnectionState("CONNECTED", 2);
        CONNECTED = new SseConnectionState(..);
        new SseConnectionState("DISCONNECTING", 3);
        DISCONNECTING = new SseConnectionState(..);
        SseConnectionState.$values();
        $VALUES = SseConnectionState.$values(..);
        a.a(SseConnectionState.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private SseConnectionState(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return SseConnectionState.$ENTRIES;
    }

    public static SseConnectionState valueOf(String p0) {
        Enum.valueOf(SseConnectionState.class, p0);
        return Enum.valueOf(..);
    }

    public static SseConnectionState[] values() {
        SseConnectionState.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseDataParser
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseDataParser {
    private final a gson;
    private final InAppSseLogger sseLogger;

    public SseDataParser(InAppSseLogger p0, a p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        sseLogger = p0;
        gson = p1;
        return;
    }

    private final List parseMessageArray(String p0, Class p1) {
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_e;
        sseLogger.logReceivedEmptyMessageData();
        return EmptyList.d;
      L_e:
        gson.d(p1, p0);
        a.d(..).getClass();
        yp.O(a.d(..));
        return yp.O(..);
      L_22:
        a.d(..).getMessage();
        sseLogger.logMessageParsingError(Throwable.getMessage(..), p0);
      L_2e:
        Throwable.getMessage(..).getMessage();
        sseLogger.logMessageParsingFailedInvalidJson(Throwable.getMessage(..), p0);
      L_39:
        return EmptyList.d;
    }

    public final long parseHeartbeatTimeout(String p0) {
        p0.getClass();
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_11;
        sseLogger.logHeartbeatTimeoutNoData();
        return 30000L;
      L_11:
        gson.d(kw2.class, p0);
        a.d(..).i("heartbeat");
        if (if-eqz(kw2.i(..))) goto L_30;
        kw2.i(..).b();
        Integer.valueOf(uv2.b(..));
      L_30:
      L_31:
        if (if-eqz(0)) goto L_3b;
        0.intValue();
        return Integer.intValue(..);
      L_3b:
        return 30000L;
      L_3c:
        0.getMessage();
        sseLogger.logHeartbeatTimeoutParsingError(Throwable.getMessage(..), p0);
      L_46:
        Throwable.getMessage(..).getMessage();
        sseLogger.logHeartbeatTimeoutParsingFailed(Throwable.getMessage(..), p0);
      L_4f:
        return 30000L;
    }

    public final List parseInAppMessages(String p0) {
        p0.getClass();
        SseDataParser.parseMessageArray(p0, Message[].class);
        return SseDataParser.parseMessageArray(..);
    }

    public final List parseInboxMessages(String p0) {
        p0.getClass();
        SseDataParser.parseMessageArray(p0, InboxMessageResponse[].class);
        new ArrayList();
        SseDataParser.parseMessageArray(..).iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        Iterable.iterator(..).next();
        InboxMessageFactory.INSTANCE.fromResponse$messaginginapp_release(Iterator.next(..));
        if (if-eqz(InboxMessageFactory.fromResponse$messaginginapp_release(..))) goto L_14;
        new ArrayList(..).add(InboxMessageFactory.fromResponse$messaginginapp_release(..));
      L_2a:
        new ArrayList(..).size();
        SseDataParser.parseMessageArray(..).size();
        if (if-ge(List.size(..), List.size(..))) goto L_42;
        SseDataParser.parseMessageArray(..).size();
        new ArrayList(..).size();
        sseLogger.logFilteredInvalidInboxMessages(List.size(..));
      L_42:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseError
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public abstract class SseError {
    private final boolean shouldRetry;

    private SseError(boolean p0) {
        new Object();
        shouldRetry = p0;
        return;
    }

    public SseError(boolean p0, DefaultConstructorMarker p1) {
        new SseError(p0);
        return;
    }

    public boolean getShouldRetry() {
        return shouldRetry;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseErrorKt
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseErrorKt {
    public static final SseError classifySseError(Throwable p0, o55 p1) {
        if (if-eqz(v0)) goto L_a;
        new SseError$NetworkError(p0);
        return new SseError$NetworkError(..);
      L_a:
        if (if-eqz(new SseError$NetworkError(..))) goto L_5c;
        if (if-eq(v, 408)) goto L_4b;
        if (if-eq(v, 429)) goto L_4b;
        if (if-gt(500, v)) goto L_22;
        if (if-ge(v, 600)) goto L_22;
      L_22:
        if (if-gt(400, v)) goto L_3a;
        if (if-ge(v, 500)) goto L_3a;
        if (if-nez(p0)) goto L_35;
        xp5.j(v, "HTTP ");
        new Exception(xp5.j(..));
      L_35:
        new SseError$ServerError(new Exception(..), v, 0);
        return new SseError$ServerError(..);
      L_3a:
        if (if-nez(new Exception(..))) goto L_47;
        xp5.j(v, "HTTP ");
        new Exception(xp5.j(..));
      L_47:
        new SseError$ServerError(new Exception(..), v, 0);
        return new SseError$ServerError(..);
      L_4b:
        if (if-nez(new Exception(..))) goto L_58;
        xp5.j(v, xp5.j(..));
        new Exception(xp5.j(..));
      L_58:
        new SseError$ServerError(new Exception(..), v, 0);
        return new SseError$ServerError(..);
      L_5c:
        if (if-nez(new Exception(..))) goto L_67;
        new Exception("Unknown error");
      L_67:
        new SseError$UnknownError(new Exception(..));
        return new SseError$UnknownError(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseEvent
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public abstract class SseEvent {
}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseRetryHelper
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseRetryHelper {
    public static final SseRetryHelper$Companion Companion = null;
    private static final int MAX_RETRY_COUNT = 3;
    private static final long RETRY_DELAY_MS = 5000L;
    private final MutableStateFlow _retryDecisionFlow;
    private int retryCount;
    private final StateFlow retryDecisionFlow;
    private Job retryJob;
    private final CoroutineScope scope;
    private final InAppSseLogger sseLogger;
    private final Mutex stateMutex;

    static <clinit>() {
        new SseRetryHelper$Companion(0);
        Companion = new SseRetryHelper$Companion(..);
        return;
    }

    public SseRetryHelper(InAppSseLogger p0, CoroutineScope p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        sseLogger = p0;
        scope = p1;
        new MutexImpl();
        stateMutex = new MutexImpl(..);
        StateFlowKt.a(0);
        _retryDecisionFlow = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        retryDecisionFlow = FlowKt.b(..);
        return;
    }

    public static final Object access$attemptRetry(SseRetryHelper p0, nv0 p1) {
        p0.attemptRetry(p1);
        return SseRetryHelper.attemptRetry(..);
    }

    public static final void access$emitRetryDecision(SseRetryHelper p0, RetryDecision p1) {
        p0.emitRetryDecision(p1);
        return;
    }

    private final Object attemptRetry(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseRetryHelper$attemptRetry$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_4a;
        if (if-eq(label, 1)) goto L_3a;
        if (if-ne(label, 2)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
      L_4a:
        b.b(result);
        new Object();
        new Object();
        L$0 = new Object(..);
        L$1 = new Object(..);
        L$2 = stateMutex;
        label = 1;
        stateMutex.g(L$0);
        if (if-ne(Mutex.g(..), L$1)) goto L_68;
      L_68:
        if (if-lt(retryCount, 3)) goto L_74;
        d = 1;
        d = retryCount;
      L_74:
        d = 0;
        retryCount = retryCount;
        d = retryCount;
      L_7c:
        stateMutex.p(0);
        if (if-eqz(d)) goto L_92;
        sseLogger.logMaxRetriesExceeded(d, 3);
        SseRetryHelper.emitRetryDecision(RetryDecision$MaxRetriesReached.INSTANCE);
        return Unit.a;
      L_92:
        if (if-ne(d, 1)) goto L_a1;
        new RetryDecision$RetryNow(d);
        Unit.a.emitRetryDecision(new RetryDecision$RetryNow(..));
        return Unit.a;
      L_a1:
        new SseRetryHelper$attemptRetry$job$1(Unit.a, new Object(..), 0);
        BuildersKt.d(scope, 0, 0, new SseRetryHelper$attemptRetry$job$1(..), 3);
        L$0 = BuildersKt.d(..);
        L$1 = stateMutex;
        L$2 = 0;
        label = 2;
        stateMutex.g(new RetryDecision$RetryNow(..));
        if (if-ne(Mutex.g(..), L$1)) goto L_bd;
      L_bc:
        return L$1;
      L_bd:
      L_bf:
        if (if-eqz(retryJob)) goto L_c9;
        retryJob.e(0);
      L_c9:
        retryJob = BuildersKt.d(..);
        stateMutex.p(0);
        return Unit.a;
      L_d1:
        stateMutex.p(0);
        throw Unit.a;
      L_d5:
        stateMutex.p(0);
        throw Unit.a;
    }

    private final void emitRetryDecision(RetryDecision p0) {
        _retryDecisionFlow.b(p0);
        return;
    }

    public final StateFlow getRetryDecisionFlow() {
        return retryDecisionFlow;
    }

    public final Object resetRetryState(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SseRetryHelper$resetRetryState$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        L$0 = stateMutex;
        label = 1;
        stateMutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_42;
        return CoroutineSingletons.d;
      L_42:
      L_43:
        if (if-eqz(retryJob)) goto L_4d;
        retryJob.e(0);
      L_4d:
        retryJob = 0;
        retryCount = 0;
        stateMutex.p(0);
        _retryDecisionFlow.setValue(0);
        return Unit.a;
      L_5d:
        stateMutex.p(0);
        throw Unit.a;
    }

    public final Object scheduleRetry(SseError p0, nv0 p1) {
        p0.getShouldRetry();
        if (if-eqz(SseError.getShouldRetry(..))) goto L_12;
        SseRetryHelper.attemptRetry(p1);
        if (if-ne(SseRetryHelper.attemptRetry(..), CoroutineSingletons.d)) goto L_f;
        return SseRetryHelper.attemptRetry(..);
      L_f:
        return Unit.a;
      L_12:
        sseLogger.logNonRetryableError(CoroutineSingletons.d);
        new RetryDecision$RetryNotPossible(CoroutineSingletons.d);
        Unit.a.emitRetryDecision(new RetryDecision$RetryNotPossible(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseService
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseService {
    private ko1 eventSource;
    private final OkHttpClient httpClient;
    private final InAppMessagingManager inAppMessagingManager;
    private final InAppSseLogger sseLogger;

    public SseService(InAppSseLogger p0, InAppMessagingManager p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        sseLogger = p0;
        inAppMessagingManager = p1;
        new Object(..).createSseHttpClient();
        httpClient = SseService.createSseHttpClient(..);
        return;
    }

    public static final i45 access$createSseRequest(SseService p0, String p1, String p2, String p3) {
        p0.createSseRequest(p1, p2, p3);
        return SseService.createSseRequest(..);
    }

    public static final ko1 access$getEventSource$p(SseService p0) {
        return eventSource;
    }

    public static final OkHttpClient access$getHttpClient$p(SseService p0) {
        return httpClient;
    }

    public static final InAppMessagingManager access$getInAppMessagingManager$p(SseService p0) {
        return inAppMessagingManager;
    }

    public static final InAppSseLogger access$getSseLogger$p(SseService p0) {
        return sseLogger;
    }

    public static final void access$setEventSource$p(SseService p0, ko1 p1) {
        eventSource = p1;
        return;
    }

    private final OkHttpClient createSseHttpClient() {
        new y54();
        TimeUnit.SECONDS.getClass();
        fy6.b(300L, v3, TimeUnit.SECONDS);
        z = fy6.b(..);
        new SseService$createSseHttpClient$$inlined$-addInterceptor$1(this);
        c.add(new SseService$createSseHttpClient$$inlined$-addInterceptor$1(..));
        new OkHttpClient(new y54(..));
        return new OkHttpClient(..);
    }

    private final i45 createSseRequest(String p0, String p1, String p2) {
        p1.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        Base64.encodeToString(String.getBytes(..), 2);
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getEnvironment();
        GistEnvironmentEndpoints.getSseApiUrl();
        Object.getClass();
        new ti2();
        new ti2(..).d(0, GistEnvironmentEndpoints.getSseApiUrl(..));
        new ti2(..).b();
        ti2.b(..).g();
        ui2.g(..).a("sessionId", p0);
        ui2.g(..).a("siteId", p2);
        ui2.g(..).a("userToken", Base64.encodeToString(..));
        ui2.g(..).b();
        sseLogger.logCreatingRequest(i);
        new h45();
        a = ti2.b(..);
        new h45(..).d("GET", 0);
        new i45(new h45(..));
        return new i45(..);
    }

    public final Flow connectSse(String p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new SseService$connectSse$1(this, p0, p1, p2, 0);
        FlowKt.d(new SseService$connectSse$1(..));
        FlowKt.c(FlowKt.d(..), -2);
        return FlowKt.c(..);
    }

    public final void disconnect() {
        sseLogger.logDisconnectingService();
        if (if-eqz(eventSource)) goto L_17;
        d = 1;
        if (if-eqz(i)) goto L_17;
        i.cancel();
      L_17:
        eventSource = 0;
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.AppClass_595 (orig: a)
// ============================================================
// Original DEX symbol: io.customer.messaginginapp.gist.data.sse.AppClass_595
package io.customer.messaginginapp.gist.data.sse;

public final class AppClass_595 /* orig: a */ {
    public SseService d;
    public y61 e;

    public final Object invoke() {
        SseService$connectSse$1.f(d, e);
        return SseService$connectSse$1.f(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.HeartbeatTimer$reset$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class HeartbeatTimer$reset$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final HeartbeatTimer this$0;

    public HeartbeatTimer$reset$1(HeartbeatTimer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.reset(this);
        return HeartbeatTimer.reset(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.HeartbeatTimer$startTimer$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class HeartbeatTimer$startTimer$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    Object result;
    final HeartbeatTimer this$0;

    public HeartbeatTimer$startTimer$1(HeartbeatTimer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.startTimer(0L, v1, this);
        return HeartbeatTimer.startTimer(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.HeartbeatTimer$startTimer$2$timerJob$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class HeartbeatTimer$startTimer$2$timerJob$1 extends SuspendLambda {
    final long $timeoutMs;
    Object L$0;
    Object L$1;
    int label;
    final HeartbeatTimer this$0;

    public HeartbeatTimer$startTimer$2$timerJob$1(long p0, HeartbeatTimer p1, nv0 p2) {
        $timeoutMs = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new HeartbeatTimer$startTimer$2$timerJob$1($timeoutMs, v1, this$0, p1);
        return new HeartbeatTimer$startTimer$2$timerJob$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        HeartbeatTimer$startTimer$2$timerJob$1.invoke(p0, p1);
        return HeartbeatTimer$startTimer$2$timerJob$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        HeartbeatTimer$startTimer$2$timerJob$1.create(p0, p1);
        HeartbeatTimer$startTimer$2$timerJob$1.invokeSuspend(Unit.a);
        return HeartbeatTimer$startTimer$2$timerJob$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_23;
        if (if-eq(label, 1)) goto L_1f;
        if (if-ne(label, 2)) goto L_19;
        b.b(p0);
      L_19:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1f:
        b.b(p0);
      L_23:
        b.b(p0);
        label = 1;
        DelayKt.b($timeoutMs, v6, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DelayKt.b(..), L$1)) goto L_31;
      L_31:
        HeartbeatTimer.access$getSseLogger$p(this$0);
        InAppSseLogger.logHeartbeatTimerExpired($timeoutMs, v6);
        HeartbeatTimer.access$getTimerMutex$p(this$0);
        L$0 = HeartbeatTimer.access$getTimerMutex$p(..);
        L$1 = this$0;
        label = 2;
        Mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), L$1)) goto L_51;
      L_50:
        return L$1;
      L_51:
      L_52:
        HeartbeatTimer.access$get_timeoutFlow$p(this$0);
        MutableStateFlow.setValue(HeartbeatTimeoutEvent.INSTANCE);
        Mutex.p(0);
        Mutex.p(0);
        throw HeartbeatTimer.access$get_timeoutFlow$p(..);
        HeartbeatTimer.access$getSseLogger$p(this$0);
        InAppSseLogger.logHeartbeatTimerCancelled();
      L_6d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.InAppSseLogger$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class InAppSseLogger$Companion {
    private InAppSseLogger$Companion() {
        new Object();
        return;
    }

    public InAppSseLogger$Companion(DefaultConstructorMarker p0) {
        new InAppSseLogger$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.RetryDecision$MaxRetriesReached
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class RetryDecision$MaxRetriesReached extends RetryDecision {
    public static final RetryDecision$MaxRetriesReached INSTANCE;

    static <clinit>() {
        new RetryDecision$MaxRetriesReached();
        INSTANCE = new RetryDecision$MaxRetriesReached(..);
        return;
    }

    private RetryDecision$MaxRetriesReached() {
        new RetryDecision(0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.RetryDecision$RetryNotPossible
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class RetryDecision$RetryNotPossible extends RetryDecision {
    private final SseError error;

    public RetryDecision$RetryNotPossible(SseError p0) {
        p0.getClass();
        new RetryDecision(0);
        error = p0;
        return;
    }

    public static RetryDecision$RetryNotPossible copy$default(RetryDecision$RetryNotPossible p0, SseError p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(error);
        return RetryDecision$RetryNotPossible.copy(..);
    }

    public final SseError component1() {
        return error;
    }

    public final RetryDecision$RetryNotPossible copy(SseError p0) {
        p0.getClass();
        new RetryDecision$RetryNotPossible(p0);
        return new RetryDecision$RetryNotPossible(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final SseError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RetryNotPossible(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.RetryDecision$RetryNow
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class RetryDecision$RetryNow extends RetryDecision {
    private final int attemptCount;

    public RetryDecision$RetryNow(int p0) {
        new RetryDecision(0);
        attemptCount = p0;
        return;
    }

    public static RetryDecision$RetryNow copy$default(RetryDecision$RetryNow p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(attemptCount);
        return RetryDecision$RetryNow.copy(..);
    }

    public final int component1() {
        return attemptCount;
    }

    public final RetryDecision$RetryNow copy(int p0) {
        new RetryDecision$RetryNow(p0);
        return new RetryDecision$RetryNow(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(attemptCount, attemptCount)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getAttemptCount() {
        return attemptCount;
    }

    public int hashCode() {
        Integer.hashCode(attemptCount);
        return Integer.hashCode(..);
    }

    public String toString() {
        sx2.i(attemptCount, "RetryNow(attemptCount=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.ServerEvent$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class ServerEvent$Companion {
    private ServerEvent$Companion() {
        new Object();
        return;
    }

    public ServerEvent$Companion(DefaultConstructorMarker p0) {
        new ServerEvent$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseConnectionManager$Companion {
    private SseConnectionManager$Companion() {
        new Object();
        return;
    }

    public SseConnectionManager$Companion(DefaultConstructorMarker p0) {
        new SseConnectionManager$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$cleanupForReconnect$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$cleanupForReconnect$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$cleanupForReconnect$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$cleanupForReconnect(this$0, this);
        return SseConnectionManager.access$cleanupForReconnect(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$establishConnection$2
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$establishConnection$2 {
    final SseConnectionManager this$0;

    public SseConnectionManager$establishConnection$2(SseConnectionManager p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(SseEvent p0, nv0 p1) {
        SseConnectionManager.access$handleSseEvent(this$0, p0, p1);
        if (if-ne(SseConnectionManager.access$handleSseEvent(..), CoroutineSingletons.d)) goto L_b;
        return SseConnectionManager.access$handleSseEvent(..);
      L_b:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        SseConnectionManager$establishConnection$2.emit(p0, p1);
        return SseConnectionManager$establishConnection$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$executeConnectionAttempt$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$executeConnectionAttempt$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$executeConnectionAttempt$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$executeConnectionAttempt(this$0, this);
        return SseConnectionManager.access$executeConnectionAttempt(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$handleCompleteFailure$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$handleCompleteFailure$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$handleCompleteFailure$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$handleCompleteFailure(this$0, this);
        return SseConnectionManager.access$handleCompleteFailure(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$handleConnectionFailure$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$handleConnectionFailure$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$handleConnectionFailure$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$handleConnectionFailure(this$0, 0, this);
        return SseConnectionManager.access$handleConnectionFailure(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$handleServerEvent$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$handleServerEvent$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$handleServerEvent$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$handleServerEvent(this$0, 0, this);
        return SseConnectionManager.access$handleServerEvent(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$handleSseEvent$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$handleSseEvent$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$handleSseEvent$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$handleSseEvent(this$0, 0, this);
        return SseConnectionManager.access$handleSseEvent(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$setupSuccessfulConnection$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$setupSuccessfulConnection$1 extends ContinuationImpl {
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$setupSuccessfulConnection$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$setupSuccessfulConnection(this$0, this);
        return SseConnectionManager.access$setupSuccessfulConnection(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$startConnection$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$startConnection$1 extends SuspendLambda {
    Object L$0;
    Object L$1;
    int label;
    final SseConnectionManager this$0;

    public SseConnectionManager$startConnection$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseConnectionManager$startConnection$1(this$0, p1);
        return new SseConnectionManager$startConnection$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseConnectionManager$startConnection$1.invoke(p0, p1);
        return SseConnectionManager$startConnection$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseConnectionManager$startConnection$1.create(p0, p1);
        SseConnectionManager$startConnection$1.invokeSuspend(Unit.a);
        return SseConnectionManager$startConnection$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1c;
        if (if-ne(label, 1)) goto L_16;
        b.b(p0);
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1c:
        b.b(p0);
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logStartingConnection();
        SseConnectionManager.access$getConnectionMutex$p(this$0);
        L$0 = SseConnectionManager.access$getConnectionMutex$p(..);
        L$1 = this$0;
        label = 1;
        Mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), L$1)) goto L_3d;
        return L$1;
      L_3d:
      L_3f:
        SseConnectionManager.access$getConnectionState$p(this$0);
        if (if-eq(SseConnectionManager.access$getConnectionState$p(..), SseConnectionState.CONNECTING)) goto L_75;
        if (if-ne(SseConnectionManager.access$getConnectionState$p(..), SseConnectionState.CONNECTED)) goto L_4c;
      L_4c:
        SseConnectionManager.access$getConnectionJob$p(this$0);
        if (if-eqz(SseConnectionManager.access$getConnectionJob$p(..))) goto L_58;
        Job.e(0);
      L_58:
        SseConnectionManager.access$setConnectionState$p(this$0, SseConnectionState.CONNECTING);
        SseConnectionManager.access$subscribeToFlows(this$0);
        SseConnectionManager.access$getScope$p(this$0);
        new SseConnectionManager$startConnection$1$1$1(this$0, 0);
        BuildersKt.d(SseConnectionManager.access$getScope$p(..), 0, 0, new SseConnectionManager$startConnection$1$1$1(..), 3);
        SseConnectionManager.access$setConnectionJob$p(this$0, BuildersKt.d(..));
        Mutex.p(0);
        return Unit.a;
      L_75:
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logConnectionAlreadyActive(BuildersKt.d(..));
        Unit.a.p(0);
        return Unit.a;
      L_82:
        Unit.a.p(0);
        throw Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$startConnection$1$1$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$startConnection$1$1$1 extends SuspendLambda {
    int label;
    final SseConnectionManager this$0;

    public SseConnectionManager$startConnection$1$1$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseConnectionManager$startConnection$1$1$1(this$0, p1);
        return new SseConnectionManager$startConnection$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseConnectionManager$startConnection$1$1$1.invoke(p0, p1);
        return SseConnectionManager$startConnection$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseConnectionManager$startConnection$1$1$1.create(p0, p1);
        SseConnectionManager$startConnection$1$1$1.invokeSuspend(Unit.a);
        return SseConnectionManager$startConnection$1$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        SseConnectionManager.access$executeConnectionAttempt(this$0, 0);
        if (if-ne(SseConnectionManager.access$executeConnectionAttempt(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$stopConnection$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$stopConnection$1 extends SuspendLambda {
    Object L$0;
    Object L$1;
    int label;
    final SseConnectionManager this$0;

    public SseConnectionManager$stopConnection$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseConnectionManager$stopConnection$1(this$0, p1);
        return new SseConnectionManager$stopConnection$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseConnectionManager$stopConnection$1.invoke(p0, p1);
        return SseConnectionManager$stopConnection$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseConnectionManager$stopConnection$1.create(p0, p1);
        SseConnectionManager$stopConnection$1.invokeSuspend(Unit.a);
        return SseConnectionManager$stopConnection$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_30;
        if (if-eq(label, 1)) goto L_23;
        if (if-ne(label, 2)) goto L_1d;
        b.b(p0);
      L_1d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_23:
        b.b(p0);
      L_30:
        b.b(L$0);
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logConnectionStopping();
        SseConnectionManager.access$getConnectionMutex$p(this$0);
        L$0 = SseConnectionManager.access$getConnectionMutex$p(..);
        L$1 = this$0;
        label = L$0;
        Mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), L$1)) goto L_51;
      L_51:
        SseConnectionManager.access$setConnectionState$p(this$0, SseConnectionState.DISCONNECTING);
        SseConnectionManager.access$getConnectionJob$p(this$0);
        if (if-eqz(SseConnectionManager.access$getConnectionJob$p(..))) goto L_63;
        Job.e(0);
      L_63:
        SseConnectionManager.access$setConnectionJob$p(SseConnectionManager.access$getConnectionMutex$p(..), 0);
        SseConnectionManager.access$getTimeoutJob$p(SseConnectionManager.access$getConnectionMutex$p(..));
        if (if-eqz(SseConnectionManager.access$getTimeoutJob$p(..))) goto L_6f;
        Job.e(0);
      L_6f:
        SseConnectionManager.access$setTimeoutJob$p(SseConnectionManager.access$getConnectionMutex$p(..), 0);
        SseConnectionManager.access$getRetryHelper$p(SseConnectionManager.access$getConnectionMutex$p(..));
        L$0 = SseConnectionManager.access$getConnectionMutex$p(..);
        L$1 = SseConnectionManager.access$getConnectionMutex$p(..);
        label = 2;
        SseRetryHelper.resetRetryState("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(SseRetryHelper.resetRetryState(..), L$1)) goto L_83;
      L_82:
        return L$1;
      L_83:
      L_85:
        SseConnectionManager.access$getRetryJob$p(SseConnectionManager.access$getConnectionMutex$p(..));
        if (if-eqz(SseConnectionManager.access$getRetryJob$p(..))) goto L_8e;
        Job.e(0);
      L_8e:
        SseConnectionManager.access$setRetryJob$p(SseConnectionManager.access$getConnectionMutex$p(..), 0);
        SseConnectionManager.access$getSseService$p(SseConnectionManager.access$getConnectionMutex$p(..));
        SseService.disconnect();
        SseConnectionManager.access$setConnectionState$p(SseConnectionManager.access$getConnectionMutex$p(..), SseConnectionState.DISCONNECTED);
        Mutex.p(0);
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logConnectionStopped();
        return Unit.a;
      L_ac:
        Mutex.p(0);
        throw Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$subscribeToFlows$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$subscribeToFlows$1 extends SuspendLambda {
    int label;
    final SseConnectionManager this$0;

    public SseConnectionManager$subscribeToFlows$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseConnectionManager$subscribeToFlows$1(this$0, p1);
        return new SseConnectionManager$subscribeToFlows$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseConnectionManager$subscribeToFlows$1.invoke(p0, p1);
        return SseConnectionManager$subscribeToFlows$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseConnectionManager$subscribeToFlows$1.create(p0, p1);
        SseConnectionManager$subscribeToFlows$1.invokeSuspend(Unit.a);
        return SseConnectionManager$subscribeToFlows$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_16;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_16:
        b.b(p0);
        SseConnectionManager.access$getHeartbeatTimer$p(this$0);
        HeartbeatTimer.getTimeoutFlow();
        new SseConnectionManager$subscribeToFlows$1$1(this$0);
        label = 1;
        HeartbeatTimer.getTimeoutFlow(..).collect(new SseConnectionManager$subscribeToFlows$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_33;
        return CoroutineSingletons.d;
      L_33:
        new RuntimeException();
        throw new RuntimeException(..);
      L_39:
        SseConnectionManager.access$getSseLogger$p(this$0);
        new RuntimeException(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new RuntimeException(..).getMessage();
        InAppSseLogger.logTimeoutFlowCollectorError(nz2.getSimpleName(..), Throwable.getMessage(..), new RuntimeException(..));
        SseConnectionManager.access$setTimeoutJob$p(this$0, 0);
        return Unit.a;
        throw Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$subscribeToFlows$1$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$subscribeToFlows$1$1 {
    final SseConnectionManager this$0;

    public SseConnectionManager$subscribeToFlows$1$1(SseConnectionManager p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(HeartbeatTimeoutEvent p0, nv0 p1) {
        if (if-eqz(p0)) goto L_1b;
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logHeartbeatTimerExpiredTriggeringRetry();
        SseConnectionManager.access$handleConnectionFailure(this$0, SseError$TimeoutError.INSTANCE, p1);
        if (if-ne(SseConnectionManager.access$handleConnectionFailure(..), CoroutineSingletons.d)) goto L_18;
        return SseConnectionManager.access$handleConnectionFailure(..);
      L_18:
        return Unit.a;
      L_1b:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        SseConnectionManager$subscribeToFlows$1$1.emit(p0, p1);
        return SseConnectionManager$subscribeToFlows$1$1.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$subscribeToFlows$2
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$subscribeToFlows$2 extends SuspendLambda {
    int label;
    final SseConnectionManager this$0;

    public SseConnectionManager$subscribeToFlows$2(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseConnectionManager$subscribeToFlows$2(this$0, p1);
        return new SseConnectionManager$subscribeToFlows$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseConnectionManager$subscribeToFlows$2.invoke(p0, p1);
        return SseConnectionManager$subscribeToFlows$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseConnectionManager$subscribeToFlows$2.create(p0, p1);
        SseConnectionManager$subscribeToFlows$2.invokeSuspend(Unit.a);
        return SseConnectionManager$subscribeToFlows$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_16;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_16:
        b.b(p0);
        SseConnectionManager.access$getRetryHelper$p(this$0);
        SseRetryHelper.getRetryDecisionFlow();
        new SseConnectionManager$subscribeToFlows$2$1(this$0);
        label = 1;
        Flow.collect(new SseConnectionManager$subscribeToFlows$2$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_33;
        return CoroutineSingletons.d;
      L_33:
        new RuntimeException();
        throw new RuntimeException(..);
      L_39:
        SseConnectionManager.access$getSseLogger$p(this$0);
        new RuntimeException(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new RuntimeException(..).getMessage();
        InAppSseLogger.logRetryCollectorError(nz2.getSimpleName(..), Throwable.getMessage(..), new RuntimeException(..));
        SseConnectionManager.access$setRetryJob$p(this$0, 0);
        return Unit.a;
        throw Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$subscribeToFlows$2$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$subscribeToFlows$2$1 {
    final SseConnectionManager this$0;

    public SseConnectionManager$subscribeToFlows$2$1(SseConnectionManager p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(RetryDecision p0, nv0 p1) {
        if (if-nez(p0)) goto L_5;
        return Unit.a;
      L_5:
        if (if-eqz(v0)) goto L_21;
        SseConnectionManager.access$getSseLogger$p(this$0);
        p0.getAttemptCount();
        InAppSseLogger.logRetryingConnection(RetryDecision$RetryNow.getAttemptCount(..), 3);
        this$0.startConnection$messaginginapp_release();
        return Unit.a;
      L_21:
        if (if-eqz(3)) goto L_3c;
        SseConnectionManager.access$getSseLogger$p(this$0);
        InAppSseLogger.logFallingBackToPolling();
        SseConnectionManager.access$handleCompleteFailure(this$0, SseConnectionManager.access$getSseLogger$p(..));
        if (if-ne(SseConnectionManager.access$handleCompleteFailure(..), CoroutineSingletons.d)) goto L_39;
        return SseConnectionManager.access$handleCompleteFailure(..);
      L_39:
        return Unit.a;
      L_3c:
        if (if-eqz(3)) goto L_5d;
        SseConnectionManager.access$getSseLogger$p(this$0);
        CoroutineSingletons.d.getError();
        InAppSseLogger.logNonRetryableError(RetryDecision$RetryNotPossible.getError(..));
        SseConnectionManager.access$handleCompleteFailure(this$0, SseConnectionManager.access$getSseLogger$p(..));
        if (if-ne(SseConnectionManager.access$handleCompleteFailure(..), CoroutineSingletons.d)) goto L_5a;
        return SseConnectionManager.access$handleCompleteFailure(..);
      L_5a:
        return Unit.a;
      L_5d:
        ra0.d();
        return 0;
    }

    public Object emit(Object p0, nv0 p1) {
        SseConnectionManager$subscribeToFlows$2$1.emit(p0, p1);
        return SseConnectionManager$subscribeToFlows$2$1.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseConnectionManager$updateConnectionState$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseConnectionManager$updateConnectionState$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final SseConnectionManager this$0;

    public SseConnectionManager$updateConnectionState$1(SseConnectionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseConnectionManager.access$updateConnectionState(this$0, 0, this);
        return SseConnectionManager.access$updateConnectionState(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseError$NetworkError
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseError$NetworkError extends SseError {
    private final Throwable throwable;

    public SseError$NetworkError(Throwable p0) {
        p0.getClass();
        new SseError(1, 0);
        throwable = p0;
        return;
    }

    public static SseError$NetworkError copy$default(SseError$NetworkError p0, Throwable p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(throwable);
        return SseError$NetworkError.copy(..);
    }

    public final Throwable component1() {
        return throwable;
    }

    public final SseError$NetworkError copy(Throwable p0) {
        p0.getClass();
        new SseError$NetworkError(p0);
        return new SseError$NetworkError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(throwable, throwable);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Throwable getThrowable() {
        return throwable;
    }

    public int hashCode() {
        throwable.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NetworkError(throwable=");
        new StringBuilder(..).append(throwable);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseError$ServerError
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseError$ServerError extends SseError {
    private final int responseCode;
    private final boolean shouldRetry;
    private final Throwable throwable;

    public SseError$ServerError(Throwable p0, int p1, boolean p2) {
        p0.getClass();
        new SseError(p2, 0);
        throwable = p0;
        responseCode = p1;
        shouldRetry = p2;
        return;
    }

    public static SseError$ServerError copy$default(SseError$ServerError p0, Throwable p1, int p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(throwable, responseCode, shouldRetry);
        return SseError$ServerError.copy(..);
    }

    public final Throwable component1() {
        return throwable;
    }

    public final int component2() {
        return responseCode;
    }

    public final boolean component3() {
        return shouldRetry;
    }

    public final SseError$ServerError copy(Throwable p0, int p1, boolean p2) {
        p0.getClass();
        new SseError$ServerError(p0, p1, p2);
        return new SseError$ServerError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(throwable, throwable);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(responseCode, responseCode)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(shouldRetry, shouldRetry)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final int getResponseCode() {
        return responseCode;
    }

    public boolean getShouldRetry() {
        return shouldRetry;
    }

    public final Throwable getThrowable() {
        return throwable;
    }

    public int hashCode() {
        throwable.hashCode();
        sx2.a(responseCode, Object.hashCode(..), 31);
        Boolean.hashCode(shouldRetry);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ServerError(throwable=");
        new StringBuilder(..).append(throwable);
        new StringBuilder(..).append(", responseCode=");
        new StringBuilder(..).append(responseCode);
        new StringBuilder(..).append(", shouldRetry=");
        g.k(new StringBuilder(..), shouldRetry, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseError$TimeoutError
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseError$TimeoutError extends SseError {
    public static final SseError$TimeoutError INSTANCE;

    static <clinit>() {
        new SseError$TimeoutError();
        INSTANCE = new SseError$TimeoutError(..);
        return;
    }

    private SseError$TimeoutError() {
        new SseError(1, 0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseError$UnknownError
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseError$UnknownError extends SseError {
    private final Throwable throwable;

    public SseError$UnknownError(Throwable p0) {
        new SseError(1, 0);
        throwable = p0;
        return;
    }

    public static SseError$UnknownError copy$default(SseError$UnknownError p0, Throwable p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(throwable);
        return SseError$UnknownError.copy(..);
    }

    public final Throwable component1() {
        return throwable;
    }

    public final SseError$UnknownError copy(Throwable p0) {
        new SseError$UnknownError(p0);
        return new SseError$UnknownError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(throwable, throwable);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Throwable getThrowable() {
        return throwable;
    }

    public int hashCode() {
        if (if-nez(throwable)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("UnknownError(throwable=");
        new StringBuilder(..).append(throwable);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseRetryHelper$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseRetryHelper$Companion {
    private SseRetryHelper$Companion() {
        new Object();
        return;
    }

    public SseRetryHelper$Companion(DefaultConstructorMarker p0) {
        new SseRetryHelper$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseRetryHelper$attemptRetry$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseRetryHelper$attemptRetry$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final SseRetryHelper this$0;

    public SseRetryHelper$attemptRetry$1(SseRetryHelper p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SseRetryHelper.access$attemptRetry(this$0, this);
        return SseRetryHelper.access$attemptRetry(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseRetryHelper$attemptRetry$job$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseRetryHelper$attemptRetry$job$1 extends SuspendLambda {
    final Ref$IntRef $newRetryCount;
    int label;
    final SseRetryHelper this$0;

    public SseRetryHelper$attemptRetry$job$1(SseRetryHelper p0, Ref$IntRef p1, nv0 p2) {
        this$0 = p0;
        $newRetryCount = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseRetryHelper$attemptRetry$job$1(this$0, $newRetryCount, p1);
        return new SseRetryHelper$attemptRetry$job$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseRetryHelper$attemptRetry$job$1.invoke(p0, p1);
        return SseRetryHelper$attemptRetry$job$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SseRetryHelper$attemptRetry$job$1.create(p0, p1);
        SseRetryHelper$attemptRetry$job$1.invokeSuspend(Unit.a);
        return SseRetryHelper$attemptRetry$job$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        DelayKt.b(5000L, 1, 0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        new RetryDecision$RetryNow(d);
        SseRetryHelper.access$emitRetryDecision(this$0, new RetryDecision$RetryNow(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseRetryHelper$resetRetryState$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseRetryHelper$resetRetryState$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SseRetryHelper this$0;

    public SseRetryHelper$resetRetryState$1(SseRetryHelper p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.resetRetryState(this);
        return SseRetryHelper.resetRetryState(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseService$connectSse$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

final class SseService$connectSse$1 extends SuspendLambda {
    final String $sessionId;
    final String $siteId;
    final String $userToken;
    private Object L$0;
    int label;
    final SseService this$0;

    public SseService$connectSse$1(SseService p0, String p1, String p2, String p3, nv0 p4) {
        this$0 = p0;
        $sessionId = p1;
        $userToken = p2;
        $siteId = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public static Unit f(SseService p0, y61 p1) {
        SseService$connectSse$1.invokeSuspend$lambda$0(p0, p1);
        return SseService$connectSse$1.invokeSuspend$lambda$0(..);
    }

    private static final Unit invokeSuspend$lambda$0(SseService p0, ko1 p1) {
        SseService.access$getSseLogger$p(p0);
        SseService.access$getSseLogger$p(..).logFlowCancelled();
        d = 1;
        if (if-eqz(i)) goto L_15;
        i.cancel();
      L_15:
        SseService.access$getEventSource$p(p0);
        Intrinsics.c(SseService.access$getEventSource$p(..), p1);
        if (if-eqz(Intrinsics.c(..))) goto L_23;
        SseService.access$setEventSource$p(p0, 0);
      L_23:
        return Unit.a;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SseService$connectSse$1(this$0, $sessionId, $userToken, $siteId, p1);
        L$0 = p0;
        return new SseService$connectSse$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SseService$connectSse$1.invoke(p0, p1);
        return SseService$connectSse$1.invoke(..);
    }

    public final Object invoke(ProducerScope p0, nv0 p1) {
        SseService$connectSse$1.create(p0, p1);
        SseService$connectSse$1.create(..).invokeSuspend(Unit.a);
        return SseService$connectSse$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        SseService.access$createSseRequest(this$0, $sessionId, $userToken, $siteId);
        SseService.access$getHttpClient$p(this$0);
        Object.getClass();
        new SseService$connectSse$1$currentEventSource$1(this$0, L$0);
        Object.getClass();
        c.a("Accept");
        if (if-nez(wb2.a(..))) goto L_53;
        i45.b();
        i45.b(..).a("Accept", "text/event-stream");
        new i45(i45.b(..));
      L_53:
        new Object();
        e = new SseService$connectSse$1$currentEventSource$1(..);
        VarHandle.storeStoreFence();
        new rz4(SseService.access$getHttpClient$p(..), new i45(..));
        new rz4(..).d(new Object(..));
        i = new rz4(..);
        SseService.access$setEventSource$p(this$0, new Object(..));
        new Object();
        d = this$0;
        e = new Object(..);
        VarHandle.storeStoreFence();
        label = 1;
        ProduceKt.a(L$0, new Object(..), 0);
        if (if-ne(ProduceKt.a(..), CoroutineSingletons.d)) goto L_83;
        return CoroutineSingletons.d;
      L_83:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseService$connectSse$1$currentEventSource$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseService$connectSse$1$currentEventSource$1 extends t40 {
    final ProducerScope $$this$callbackFlow;
    final SseService this$0;

    public SseService$connectSse$1$currentEventSource$1(SseService p0, ProducerScope p1) {
        this$0 = p0;
        $$this$callbackFlow = p1;
        new Object();
        return;
    }

    public void onClosed(ko1 p0) {
        p0.getClass();
        SseService.access$getSseLogger$p(this$0);
        SseService.access$getSseLogger$p(..).logConnectionClosed();
        SendChannel.d(ConnectionClosedEvent.INSTANCE);
        if (if-eqz(SendChannel.d(..))) goto L_25;
        SseService.access$getSseLogger$p(this$0);
        SseService.access$getSseLogger$p(..).logFailedToSendConnectionClosedEvent();
      L_25:
        $$this$callbackFlow.k(0);
        return;
    }

    public void onEvent(ko1 p0, String p1, String p2, String p3) {
        p0.getClass();
        p3.getClass();
        SseService.access$getSseLogger$p(this$0);
        SseService.access$getSseLogger$p(..).logReceivedEvent(p2);
        if (if-eqz(p2)) goto L_48;
        StringsKt.N(p2);
        if (if-eqz(StringsKt.N(..))) goto L_18;
      L_18:
        StringsKt.N(p3);
        if (if-eqz(StringsKt.N(..))) goto L_1f;
      L_1f:
        new ServerEvent(p2, p3);
        SendChannel.d(new ServerEvent(..));
        if (if-eqz(new ServerEvent(..))) goto L_47;
        SseService.access$getSseLogger$p(this$0);
        ChannelResult.b(SendChannel.d(..));
        if (if-eqz(ChannelResult.b(..))) goto L_43;
        ChannelResult.b(..).getMessage();
      L_43:
      L_44:
        SseService.access$getSseLogger$p(..).logFailedToSendEvent(0);
      L_47:
        return;
      L_48:
        SseService.access$getSseLogger$p(this$0);
        SseService.access$getSseLogger$p(..).logReceivedEventWithNoTypeOrData();
        return;
    }

    public void onFailure(ko1 p0, Throwable p1, o55 p2) {
        p0.getClass();
        SseService.access$getSseLogger$p(this$0);
        if (if-eqz(p1)) goto L_11;
        p1.getMessage();
      L_11:
      L_12:
        if (if-eqz(p2)) goto L_1b;
        Integer.valueOf(v);
      L_1b:
      L_1c:
        SseService.access$getSseLogger$p(..).logConnectionFailed(0, 0);
        SseErrorKt.classifySseError(p1, p2);
        new ConnectionFailedEvent(SseErrorKt.classifySseError(..));
        SendChannel.d(new ConnectionFailedEvent(..));
        if (if-eqz($$this$callbackFlow)) goto L_4b;
        SseService.access$getSseLogger$p(this$0);
        ChannelResult.b(SendChannel.d(..));
        if (if-eqz(ChannelResult.b(..))) goto L_47;
        ChannelResult.b(..).getMessage();
      L_47:
      L_48:
        SseService.access$getSseLogger$p(..).logFailedToSendErrorEvent(0);
      L_4b:
        $$this$callbackFlow.k(0);
        return;
    }

    public void onOpen(ko1 p0, o55 p1) {
        p0.getClass();
        p1.getClass();
        SseService.access$getSseLogger$p(this$0);
        SseService.access$getSseLogger$p(..).logConnectionOpened();
        SendChannel.d(ConnectionOpenEvent.INSTANCE);
        if (if-eqz(ConnectionOpenEvent.INSTANCE)) goto L_34;
        SseService.access$getSseLogger$p(this$0);
        ChannelResult.b(SendChannel.d(..));
        if (if-eqz(ChannelResult.b(..))) goto L_30;
        ChannelResult.b(..).getMessage();
      L_30:
      L_31:
        SseService.access$getSseLogger$p(..).logFailedToSendConnectionOpenedEvent(0);
      L_34:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.sse.SseService$createSseHttpClient$$inlined$-addInterceptor$1
// ============================================================
package io.customer.messaginginapp.gist.data.sse;

public final class SseService$createSseHttpClient$$inlined$-addInterceptor$1 {
    final SseService this$0;

    public SseService$createSseHttpClient$$inlined$-addInterceptor$1(SseService p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final o55 intercept(mq2 p0) {
        p0.getClass();
        e.b();
        SseService.access$getInAppMessagingManager$p(this$0);
        InAppMessagingManager.getCurrentState();
        NetworkUtilities.Companion.addCommonHeaders$messaginginapp_release(i45.b(..), InAppMessagingManager.getCurrentState(..), 0);
        i45.b(..).a("Accept", "text/event-stream");
        i45.b(..).a("Cache-Control", "no-cache");
        new i45(i45.b(..));
        p0.b(new i45(..));
        return a05.b(..);
    }

}

