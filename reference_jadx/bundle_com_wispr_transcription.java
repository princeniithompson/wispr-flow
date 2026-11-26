
// ===== FILE: com/wispr/transcription/AudioBatcher.java =====
package com.wispr.transcription;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/transcription/AudioBatcher;", "", "windowMillis", "", "bytesPerMillisecond", "", "immediateFirstFlushFrames", "", "<init>", "(JDI)V", "windowBytes", AudioAfterCommit.SPLIT_PENDING, "", "", "pendingBytes", "immediateFlushesRemaining", "bufferedBytes", "getBufferedBytes", "()I", "add", "", "chunk", "flush", "drain", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AudioBatcher {
    private final double bytesPerMillisecond;
    private int immediateFlushesRemaining;
    private final List<byte[]> pending;
    private int pendingBytes;
    private final int windowBytes;
    private final long windowMillis;

    public AudioBatcher(long j, double d, int i) {
        this.windowMillis = j;
        this.bytesPerMillisecond = d;
        int i2 = (int) (j * d);
        this.windowBytes = i2 < 1 ? 1 : i2;
        this.pending = new ArrayList();
        this.immediateFlushesRemaining = i < 0 ? 0 : i;
    }

    private final List<byte[]> drain() {
        List<byte[]> m14783n0 = CollectionsKt.m14783n0(this.pending);
        this.pending.clear();
        this.pendingBytes = 0;
        return m14783n0;
    }

    public final List<byte[]> add(byte[] chunk) {
        chunk.getClass();
        this.pending.add(chunk);
        int length = this.pendingBytes + chunk.length;
        this.pendingBytes = length;
        int i = this.immediateFlushesRemaining;
        if (i > 0) {
            this.immediateFlushesRemaining = i - 1;
            return drain();
        }
        if (length < this.windowBytes) {
            return null;
        }
        return drain();
    }

    public final List<byte[]> flush() {
        if (this.pending.isEmpty()) {
            return null;
        }
        return drain();
    }

    /* renamed from: getBufferedBytes, reason: from getter */
    public final int getPendingBytes() {
        return this.pendingBytes;
    }

    public /* synthetic */ AudioBatcher(long j, double d, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, d, (i2 & 4) != 0 ? 0 : i);
    }
}

// ===== FILE: com/wispr/transcription/AudioEnqueueResult.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/transcription/AudioEnqueueResult;", "", "<init>", "(Ljava/lang/String;I)V", "QUEUED", "DROPPED_AFTER_COMMIT", "DROPPED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AudioEnqueueResult {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ AudioEnqueueResult[] $VALUES;
    public static final AudioEnqueueResult QUEUED = new AudioEnqueueResult("QUEUED", 0);
    public static final AudioEnqueueResult DROPPED_AFTER_COMMIT = new AudioEnqueueResult("DROPPED_AFTER_COMMIT", 1);
    public static final AudioEnqueueResult DROPPED = new AudioEnqueueResult("DROPPED", 2);

    private static final /* synthetic */ AudioEnqueueResult[] $values() {
        return new AudioEnqueueResult[]{QUEUED, DROPPED_AFTER_COMMIT, DROPPED};
    }

    static {
        AudioEnqueueResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private AudioEnqueueResult(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static AudioEnqueueResult valueOf(String str) {
        return (AudioEnqueueResult) Enum.valueOf(AudioEnqueueResult.class, str);
    }

    public static AudioEnqueueResult[] values() {
        return (AudioEnqueueResult[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/transcription/AudioRouteChangeEvent.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/AudioRouteChangeEvent;", "", "<init>", "()V", "InputDeviceChanged", "InputDeviceRemoved", "Lcom/wispr/transcription/AudioRouteChangeEvent$InputDeviceChanged;", "Lcom/wispr/transcription/AudioRouteChangeEvent$InputDeviceRemoved;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class AudioRouteChangeEvent {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/transcription/AudioRouteChangeEvent$InputDeviceChanged;", "Lcom/wispr/transcription/AudioRouteChangeEvent;", "deviceType", "", "deviceName", "", "<init>", "(ILjava/lang/String;)V", "getDeviceType", "()I", "getDeviceName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class InputDeviceChanged extends AudioRouteChangeEvent {
        private final String deviceName;
        private final int deviceType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InputDeviceChanged(int i, String str) {
            super(null);
            str.getClass();
            this.deviceType = i;
            this.deviceName = str;
        }

        public static /* synthetic */ InputDeviceChanged copy$default(InputDeviceChanged inputDeviceChanged, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = inputDeviceChanged.deviceType;
            }
            if ((i2 & 2) != 0) {
                str = inputDeviceChanged.deviceName;
            }
            return inputDeviceChanged.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDeviceType() {
            return this.deviceType;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDeviceName() {
            return this.deviceName;
        }

        public final InputDeviceChanged copy(int deviceType, String deviceName) {
            deviceName.getClass();
            return new InputDeviceChanged(deviceType, deviceName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputDeviceChanged)) {
                return false;
            }
            InputDeviceChanged inputDeviceChanged = (InputDeviceChanged) other;
            return this.deviceType == inputDeviceChanged.deviceType && Intrinsics.m14858c(this.deviceName, inputDeviceChanged.deviceName);
        }

        public final String getDeviceName() {
            return this.deviceName;
        }

        public final int getDeviceType() {
            return this.deviceType;
        }

        public int hashCode() {
            return this.deviceName.hashCode() + (Integer.hashCode(this.deviceType) * 31);
        }

        public String toString() {
            return "InputDeviceChanged(deviceType=" + this.deviceType + ", deviceName=" + this.deviceName + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/AudioRouteChangeEvent$InputDeviceRemoved;", "Lcom/wispr/transcription/AudioRouteChangeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class InputDeviceRemoved extends AudioRouteChangeEvent {
        public static final InputDeviceRemoved INSTANCE = new InputDeviceRemoved();

        private InputDeviceRemoved() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InputDeviceRemoved);
        }

        public int hashCode() {
            return -2054609365;
        }

        public String toString() {
            return "InputDeviceRemoved";
        }
    }

    public /* synthetic */ AudioRouteChangeEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AudioRouteChangeEvent() {
    }
}

// ===== FILE: com/wispr/transcription/AudioStorageManager.java =====
package com.wispr.transcription;

import android.content.Context;
import android.os.Environment;
import com.wispr.transcription.StorageError;
import com.wispr.util.FlowLoggerKt;
import io.sentry.config.AbstractC2843a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.C3916yp;
import p000.db0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/transcription/AudioStorageManager;", "", "historyLimitProvider", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "<init>", "(Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;)V", "maxFiles", "", "getMaxFiles", "()I", "storageLock", "getNextFile", "Lcom/wispr/transcription/AudioStorageManager$FileResult;", "context", "Landroid/content/Context;", "tryGetFileFromDirectory", "directory", "Ljava/io/File;", "validateStorageWritable", "", "file", "getAudioFiles", "", "findNextAvailableIndex", "finalizeTempFile", "tempFile", "finalName", "", "tag", "Companion", "FileResult", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
final class AudioStorageManager {
    private static final String AUDIO_FILE_EXTENSION = ".wav";
    private static final String AUDIO_FILE_PREFIX = "wispr_audio_";
    private static final String TEMP_FILE_SUFFIX = "_temp";
    private final TranscriptionHistoryLimitProvider historyLimitProvider;
    private final Object storageLock;

    public AudioStorageManager(TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider) {
        transcriptionHistoryLimitProvider.getClass();
        this.historyLimitProvider = transcriptionHistoryLimitProvider;
        this.storageLock = new Object();
    }

    private final int findNextAvailableIndex(File directory) {
        List<File> audioFiles = getAudioFiles(directory);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = audioFiles.iterator();
        while (it.hasNext()) {
            String name = ((File) it.next()).getName();
            name.getClass();
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.m15174S(StringsKt.m15174S(StringsKt.m15173R(name, AUDIO_FILE_PREFIX), AUDIO_FILE_EXTENSION), TEMP_FILE_SUFFIX));
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        Integer num = (Integer) CollectionsKt.m14766W(arrayList);
        return (num != null ? num.intValue() : -1) + 1;
    }

    private final List<File> getAudioFiles(File directory) {
        List<File> m21331O;
        File[] listFiles = directory.listFiles(new C1965a());
        return (listFiles == null || (m21331O = C3916yp.m21331O(listFiles)) == null) ? EmptyList.f27311d : m21331O;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAudioFiles$lambda$0(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C3328d.m15213t(name, AUDIO_FILE_PREFIX, false)) {
                String name2 = file.getName();
                name2.getClass();
                if (C3328d.m15206m(name2, AUDIO_FILE_EXTENSION, false)) {
                    return true;
                }
                String name3 = file.getName();
                name3.getClass();
                if (StringsKt.m15161F(name3, TEMP_FILE_SUFFIX, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final int getMaxFiles() {
        return this.historyLimitProvider.getMaxEntries();
    }

    private final String tag() {
        return "AudioStorageManager";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FileResult tryGetFileFromDirectory(File directory) {
        Object next;
        int i = 1;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (!directory.exists() && !directory.mkdirs()) {
            return new FileResult.Error(new StorageError.StorageFull(str, i, objArr7 == true ? 1 : 0));
        }
        List<File> audioFiles = getAudioFiles(directory);
        if (audioFiles.size() >= getMaxFiles()) {
            Iterator<T> it = audioFiles.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long lastModified = ((File) next).lastModified();
                    do {
                        Object next2 = it.next();
                        long lastModified2 = ((File) next2).lastModified();
                        if (lastModified > lastModified2) {
                            next = next2;
                            lastModified = lastModified2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            File file = (File) next;
            if (file != null) {
                if (!file.delete()) {
                    FlowLoggerKt.loge$default(tag(), db0.m9159i("Failed to delete oldest audio file: ", file.getAbsolutePath()), (Throwable) null, 4, (Object) null);
                }
                AbstractC2387g.m11503y("Deleted oldest audio file for rotation: ", file.getName(), tag());
            }
        }
        int findNextAvailableIndex = findNextAvailableIndex(directory);
        String m19177i = sx2.m19177i(findNextAvailableIndex, AUDIO_FILE_PREFIX, TEMP_FILE_SUFFIX);
        String m19177i2 = sx2.m19177i(findNextAvailableIndex, AUDIO_FILE_PREFIX, AUDIO_FILE_EXTENSION);
        File file2 = new File(directory, m19177i);
        try {
            if (!file2.createNewFile() && !file2.exists()) {
                return new FileResult.Error(new StorageError.StorageFull(objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0));
            }
            if (validateStorageWritable(file2)) {
                return new FileResult.Success(file2, m19177i2);
            }
            file2.delete();
            return new FileResult.Error(new StorageError.StorageFull(objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0));
        } catch (IOException e) {
            FlowLoggerKt.loge$default(tag(), db0.m9159i("Failed to create audio file: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return new FileResult.Error(new StorageError.StorageFull(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0));
        }
    }

    private final boolean validateStorageWritable(File file) {
        try {
            FileOutputStream m13408j = AbstractC2843a.m13408j(new FileOutputStream(file), file);
            try {
                m13408j.write(new byte[44]);
                m13408j.flush();
                m13408j.close();
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile.setLength(0L);
                    randomAccessFile.close();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            FlowLoggerKt.loge$default(tag(), db0.m9159i("Storage validation failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return false;
        }
    }

    public final File finalizeTempFile(File tempFile, String finalName) {
        tempFile.getClass();
        finalName.getClass();
        synchronized (this.storageLock) {
            try {
                File file = new File(tempFile.getParent(), finalName);
                if (tempFile.renameTo(file)) {
                    FlowLoggerKt.logd(tag(), "Renamed temp file to: " + file.getName());
                    tempFile = file;
                } else {
                    FlowLoggerKt.loge$default(tag(), "Failed to rename temp file, using temp file as final", (Throwable) null, 4, (Object) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tempFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FileResult getNextFile(Context context) {
        context.getClass();
        synchronized (this.storageLock) {
            File filesDir = context.getFilesDir();
            filesDir.getClass();
            FileResult tryGetFileFromDirectory = tryGetFileFromDirectory(filesDir);
            if (tryGetFileFromDirectory instanceof FileResult.Success) {
                return tryGetFileFromDirectory;
            }
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
            if (externalFilesDir != null) {
                FileResult tryGetFileFromDirectory2 = tryGetFileFromDirectory(externalFilesDir);
                if (tryGetFileFromDirectory2 instanceof FileResult.Success) {
                    FlowLoggerKt.logd(tag(), "Using external storage for audio file");
                    return tryGetFileFromDirectory2;
                }
            }
            return new FileResult.Error(new StorageError.StorageFull(null, 1, 0 == true ? 1 : 0));
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/AudioStorageManager$FileResult;", "", "<init>", "()V", "Success", "Error", "Lcom/wispr/transcription/AudioStorageManager$FileResult$Error;", "Lcom/wispr/transcription/AudioStorageManager$FileResult$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class FileResult {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/transcription/AudioStorageManager$FileResult$Error;", "Lcom/wispr/transcription/AudioStorageManager$FileResult;", "storageError", "Lcom/wispr/transcription/StorageError;", "<init>", "(Lcom/wispr/transcription/StorageError;)V", "getStorageError", "()Lcom/wispr/transcription/StorageError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Error extends FileResult {
            private final StorageError storageError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(StorageError storageError) {
                super(null);
                storageError.getClass();
                this.storageError = storageError;
            }

            public static /* synthetic */ Error copy$default(Error error, StorageError storageError, int i, Object obj) {
                if ((i & 1) != 0) {
                    storageError = error.storageError;
                }
                return error.copy(storageError);
            }

            /* renamed from: component1, reason: from getter */
            public final StorageError getStorageError() {
                return this.storageError;
            }

            public final Error copy(StorageError storageError) {
                storageError.getClass();
                return new Error(storageError);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m14858c(this.storageError, ((Error) other).storageError);
            }

            public final StorageError getStorageError() {
                return this.storageError;
            }

            public int hashCode() {
                return this.storageError.hashCode();
            }

            public String toString() {
                return "Error(storageError=" + this.storageError + ")";
            }
        }

        @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/transcription/AudioStorageManager$FileResult$Success;", "Lcom/wispr/transcription/AudioStorageManager$FileResult;", "file", "Ljava/io/File;", "finalName", "", "<init>", "(Ljava/io/File;Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "getFinalName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Success extends FileResult {
            private final File file;
            private final String finalName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(File file, String str) {
                super(null);
                file.getClass();
                str.getClass();
                this.file = file;
                this.finalName = str;
            }

            public static /* synthetic */ Success copy$default(Success success, File file, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    file = success.file;
                }
                if ((i & 2) != 0) {
                    str = success.finalName;
                }
                return success.copy(file, str);
            }

            /* renamed from: component1, reason: from getter */
            public final File getFile() {
                return this.file;
            }

            /* renamed from: component2, reason: from getter */
            public final String getFinalName() {
                return this.finalName;
            }

            public final Success copy(File file, String finalName) {
                file.getClass();
                finalName.getClass();
                return new Success(file, finalName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.m14858c(this.file, success.file) && Intrinsics.m14858c(this.finalName, success.finalName);
            }

            public final File getFile() {
                return this.file;
            }

            public final String getFinalName() {
                return this.finalName;
            }

            public int hashCode() {
                return this.finalName.hashCode() + (this.file.hashCode() * 31);
            }

            public String toString() {
                return "Success(file=" + this.file + ", finalName=" + this.finalName + ")";
            }
        }

        public /* synthetic */ FileResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private FileResult() {
        }
    }
}

// ===== FILE: com/wispr/transcription/C1961xd35e4261.java =====
package com.wispr.transcription;

import flow_api.p014v1.RequestOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lflow_api/v1/RequestOuterClass$Request;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1$initRequest$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {747}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1$initRequest$1 */
/* loaded from: classes3.dex */
public final class C1961xd35e4261 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super RequestOuterClass.Request>, Object> {
    final /* synthetic */ String $transcriptionId;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1961xd35e4261(TranscribeGrpcInteractor transcribeGrpcInteractor, String str, nv0<? super C1961xd35e4261> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeGrpcInteractor;
        this.$transcriptionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new C1961xd35e4261(this.this$0, this.$transcriptionId, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super RequestOuterClass.Request> nv0Var) {
        return ((C1961xd35e4261) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrpcRequestBuilder grpcRequestBuilder;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        grpcRequestBuilder = this.this$0.requestBuilder;
        String str = this.$transcriptionId;
        this.label = 1;
        Object buildInitRequest$Flow_App_shared = grpcRequestBuilder.buildInitRequest$Flow_App_shared(str, this);
        return buildInitRequest$Flow_App_shared == coroutineSingletons ? coroutineSingletons : buildInitRequest$Flow_App_shared;
    }
}

// ===== FILE: com/wispr/transcription/C1962x51eadde7.java =====
package com.wispr.transcription;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.dt3;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Ldt3;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ldt3;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1$metadata$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {746}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1$metadata$1 */
/* loaded from: classes3.dex */
public final class C1962x51eadde7 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super dt3>, Object> {
    final /* synthetic */ String $modelId;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1962x51eadde7(TranscribeGrpcInteractor transcribeGrpcInteractor, String str, nv0<? super C1962x51eadde7> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeGrpcInteractor;
        this.$modelId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new C1962x51eadde7(this.this$0, this.$modelId, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super dt3> nv0Var) {
        return ((C1962x51eadde7) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrpcRequestBuilder grpcRequestBuilder;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        grpcRequestBuilder = this.this$0.requestBuilder;
        String str = this.$modelId;
        this.label = 1;
        Object buildMetadata$Flow_App_shared = grpcRequestBuilder.buildMetadata$Flow_App_shared(str, this);
        return buildMetadata$Flow_App_shared == coroutineSingletons ? coroutineSingletons : buildMetadata$Flow_App_shared;
    }
}

// ===== FILE: com/wispr/transcription/C1965a.java =====
package com.wispr.transcription;

import java.io.File;
import java.io.FileFilter;

/* renamed from: com.wispr.transcription.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1965a implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        boolean audioFiles$lambda$0;
        audioFiles$lambda$0 = AudioStorageManager.getAudioFiles$lambda$0(file);
        return audioFiles$lambda$0;
    }
}

// ===== FILE: com/wispr/transcription/DictationReliabilityGate.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.experiment.DictationReliabilityConfig;
import com.wispr.data.experiment.DictationReliabilityConfigKt;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0012¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/transcription/DictationReliabilityGate;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "resolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "invalidate", "", "snapshot", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "peek", "build", AuthSignalTelemetry.C1705a.ARM, "Lcom/wispr/analytics/MultivariateArm;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DictationReliabilityGate {
    private final AnalyticsInteractor analyticsInteractor;
    private final MultivariateArmResolver resolver;

    public DictationReliabilityGate(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.resolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidDictationReliability.getKey(), analyticsInteractor, null, null, 12, null);
    }

    private final DictationReliabilitySnapshot build(MultivariateArm arm) {
        return !arm.isTest() ? new DictationReliabilitySnapshot(arm, DictationReliabilityConfig.INSTANCE.getDEFAULT()) : new DictationReliabilitySnapshot(arm, DictationReliabilityConfigKt.parseDictationReliabilityConfig(this.analyticsInteractor.featureFlagPayload(RemoteConfigKeys.AndroidDictationReliability.getKey())));
    }

    public final void invalidate() {
        this.resolver.invalidate();
    }

    public final DictationReliabilitySnapshot peek() {
        return build(this.resolver.peek());
    }

    public final DictationReliabilitySnapshot snapshot() {
        return build(this.resolver.resolve());
    }
}

// ===== FILE: com/wispr/transcription/DictationReliabilityGate_Factory.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DictationReliabilityGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private DictationReliabilityGate_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static DictationReliabilityGate_Factory create(xw4 xw4Var) {
        return new DictationReliabilityGate_Factory(xw4Var);
    }

    public static DictationReliabilityGate newInstance(AnalyticsInteractor analyticsInteractor) {
        return new DictationReliabilityGate(analyticsInteractor);
    }

    @Override // p000.yw4
    public DictationReliabilityGate get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/DictationReliabilitySnapshot.java =====
package com.wispr.transcription;

import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolverKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.experiment.DictationReliabilityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/transcription/DictationReliabilitySnapshot;", "", AuthSignalTelemetry.C1705a.ARM, "Lcom/wispr/analytics/MultivariateArm;", "config", "Lcom/wispr/data/experiment/DictationReliabilityConfig;", "<init>", "(Lcom/wispr/analytics/MultivariateArm;Lcom/wispr/data/experiment/DictationReliabilityConfig;)V", "getArm", "()Lcom/wispr/analytics/MultivariateArm;", "getConfig", "()Lcom/wispr/data/experiment/DictationReliabilityConfig;", "isEnabled", "", "()Z", "armTag", "", "getArmTag", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DictationReliabilitySnapshot {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DictationReliabilitySnapshot UNRESOLVED = new DictationReliabilitySnapshot(MultivariateArm.Unresolved, DictationReliabilityConfig.INSTANCE.getDEFAULT());
    private final MultivariateArm arm;
    private final DictationReliabilityConfig config;

    public DictationReliabilitySnapshot(MultivariateArm multivariateArm, DictationReliabilityConfig dictationReliabilityConfig) {
        multivariateArm.getClass();
        dictationReliabilityConfig.getClass();
        this.arm = multivariateArm;
        this.config = dictationReliabilityConfig;
    }

    public static /* synthetic */ DictationReliabilitySnapshot copy$default(DictationReliabilitySnapshot dictationReliabilitySnapshot, MultivariateArm multivariateArm, DictationReliabilityConfig dictationReliabilityConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            multivariateArm = dictationReliabilitySnapshot.arm;
        }
        if ((i & 2) != 0) {
            dictationReliabilityConfig = dictationReliabilitySnapshot.config;
        }
        return dictationReliabilitySnapshot.copy(multivariateArm, dictationReliabilityConfig);
    }

    /* renamed from: component1, reason: from getter */
    public final MultivariateArm getArm() {
        return this.arm;
    }

    /* renamed from: component2, reason: from getter */
    public final DictationReliabilityConfig getConfig() {
        return this.config;
    }

    public final DictationReliabilitySnapshot copy(MultivariateArm arm, DictationReliabilityConfig config) {
        arm.getClass();
        config.getClass();
        return new DictationReliabilitySnapshot(arm, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DictationReliabilitySnapshot)) {
            return false;
        }
        DictationReliabilitySnapshot dictationReliabilitySnapshot = (DictationReliabilitySnapshot) other;
        return this.arm == dictationReliabilitySnapshot.arm && Intrinsics.m14858c(this.config, dictationReliabilitySnapshot.config);
    }

    public final MultivariateArm getArm() {
        return this.arm;
    }

    public final String getArmTag() {
        return MultivariateArmResolverKt.getArmTag(this.arm);
    }

    public final DictationReliabilityConfig getConfig() {
        return this.config;
    }

    public int hashCode() {
        return this.config.hashCode() + (this.arm.hashCode() * 31);
    }

    public final boolean isEnabled() {
        return this.arm.isTest();
    }

    public String toString() {
        return "DictationReliabilitySnapshot(arm=" + this.arm + ", config=" + this.config + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/DictationReliabilitySnapshot$Companion;", "", "<init>", "()V", "UNRESOLVED", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "getUNRESOLVED", "()Lcom/wispr/transcription/DictationReliabilitySnapshot;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DictationReliabilitySnapshot getUNRESOLVED() {
            return DictationReliabilitySnapshot.UNRESOLVED;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager$forceReset$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.DictationStateManager", m19201f = "DictationStateManager.kt", m19202l = {241}, m19203m = "forceReset", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictationStateManager$forceReset$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictationStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationStateManager$forceReset$1(DictationStateManager dictationStateManager, nv0<? super DictationStateManager$forceReset$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.forceReset(this);
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager$startErrorAutoReset$1.java =====
package com.wispr.transcription;

import com.wispr.transcription.DictationStatus;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.DictationStateManager$startErrorAutoReset$1", m19201f = "DictationStateManager.kt", m19202l = {220, 222}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictationStateManager$startErrorAutoReset$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DictationStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationStateManager$startErrorAutoReset$1(DictationStateManager dictationStateManager, nv0<? super DictationStateManager$startErrorAutoReset$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictationStateManager$startErrorAutoReset$1 dictationStateManager$startErrorAutoReset$1 = new DictationStateManager$startErrorAutoReset$1(this.this$0, nv0Var);
        dictationStateManager$startErrorAutoReset$1.L$0 = obj;
        return dictationStateManager$startErrorAutoReset$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((DictationStateManager$startErrorAutoReset$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r8.updateStatus(r0, r7) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(5000, r7) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "DictationStateManager: auto-resetting Error → Idle");
        DictationStateManager dictationStateManager = this.this$0;
        DictationStatus.Idle idle = DictationStatus.Idle.INSTANCE;
        this.L$0 = null;
        this.label = 2;
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager$startInitializingTimeout$1.java =====
package com.wispr.transcription;

import com.wispr.transcription.DictationStatus;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.DictationStateManager$startInitializingTimeout$1", m19201f = "DictationStateManager.kt", m19202l = {204, 206}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictationStateManager$startInitializingTimeout$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DictationStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationStateManager$startInitializingTimeout$1(DictationStateManager dictationStateManager, nv0<? super DictationStateManager$startInitializingTimeout$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictationStateManager$startInitializingTimeout$1 dictationStateManager$startInitializingTimeout$1 = new DictationStateManager$startInitializingTimeout$1(this.this$0, nv0Var);
        dictationStateManager$startInitializingTimeout$1.L$0 = obj;
        return dictationStateManager$startInitializingTimeout$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((DictationStateManager$startInitializingTimeout$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r9.updateStatus(r0, r8) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(10000, r8) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "DictationStateManager: initializing timeout after 10000ms", (Throwable) null, 4, (Object) null);
        DictationStateManager dictationStateManager = this.this$0;
        DictationStatus.Error error = DictationStatus.Error.INSTANCE;
        this.L$0 = null;
        this.label = 2;
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager$startProcessingTimeout$1.java =====
package com.wispr.transcription;

import com.wispr.transcription.DictationStatus;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.DictationStateManager$startProcessingTimeout$1", m19201f = "DictationStateManager.kt", m19202l = {212, 214}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictationStateManager$startProcessingTimeout$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DictationStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationStateManager$startProcessingTimeout$1(DictationStateManager dictationStateManager, nv0<? super DictationStateManager$startProcessingTimeout$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictationStateManager$startProcessingTimeout$1 dictationStateManager$startProcessingTimeout$1 = new DictationStateManager$startProcessingTimeout$1(this.this$0, nv0Var);
        dictationStateManager$startProcessingTimeout$1.L$0 = obj;
        return dictationStateManager$startProcessingTimeout$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((DictationStateManager$startProcessingTimeout$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r9.updateStatus(r0, r8) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(com.wispr.p010ui.auth.viewmodel.AuthViewModel.COMPLETING_TIMEOUT_MS, r8) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "DictationStateManager: processing timeout after 20000ms", (Throwable) null, 4, (Object) null);
        DictationStateManager dictationStateManager = this.this$0;
        DictationStatus.Error error = DictationStatus.Error.INSTANCE;
        this.L$0 = null;
        this.label = 2;
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager$updateStatus$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.DictationStateManager", m19201f = "DictationStateManager.kt", m19202l = {241}, m19203m = "updateStatus", m19204v = 2)
/* loaded from: classes3.dex */
public final class DictationStateManager$updateStatus$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictationStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationStateManager$updateStatus$1(DictationStateManager dictationStateManager, nv0<? super DictationStateManager$updateStatus$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateStatus(null, this);
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager.java =====
package com.wispr.transcription;

import com.wispr.transcription.DictationStatus;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, m14736d2 = {"Lcom/wispr/transcription/DictationStateManager;", "", "<init>", "()V", "Lcom/wispr/transcription/DictationStatus;", "from", "to", "", "isValidTransition", "(Lcom/wispr/transcription/DictationStatus;Lcom/wispr/transcription/DictationStatus;)Z", "", "startInitializingTimeout", "startProcessingTimeout", "startErrorAutoReset", "cancelTimeoutJobs", "currentStatus", "()Lcom/wispr/transcription/DictationStatus;", "isActive", "()Z", "newStatus", "updateStatus", "(Lcom/wispr/transcription/DictationStatus;Lnv0;)Ljava/lang/Object;", "forceReset", "(Lnv0;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "status", "Lkotlinx/coroutines/flow/StateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/Job;", "initializingTimeoutJob", "Lkotlinx/coroutines/Job;", "processingTimeoutJob", "errorResetJob", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DictationStateManager {
    private static final long ERROR_AUTO_RESET_MS = 5000;
    private static final long INITIALIZING_TIMEOUT_MS = 10000;
    private static final long PROCESSING_TIMEOUT_MS = 20000;
    private final MutableStateFlow<DictationStatus> _status;
    private Job errorResetJob;
    private Job initializingTimeoutJob;
    private Job processingTimeoutJob;
    private final StateFlow<DictationStatus> status;
    private final CoroutineScope scope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
    private final Mutex mutex = new MutexImpl();

    public DictationStateManager() {
        MutableStateFlow<DictationStatus> m15518a = StateFlowKt.m15518a(DictationStatus.Idle.INSTANCE);
        this._status = m15518a;
        this.status = FlowKt.m15459b(m15518a);
    }

    private final void cancelTimeoutJobs() {
        Job job = this.initializingTimeoutJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.initializingTimeoutJob = null;
        Job job2 = this.processingTimeoutJob;
        if (job2 != null) {
            job2.mo15328e(null);
        }
        this.processingTimeoutJob = null;
        Job job3 = this.errorResetJob;
        if (job3 != null) {
            job3.mo15328e(null);
        }
        this.errorResetJob = null;
    }

    private final boolean isValidTransition(DictationStatus from, DictationStatus to) {
        Objects.checkIndex(0, 7);
        if (from != null) {
            if (from instanceof DictationStatus.Idle) {
                return to instanceof DictationStatus.Initializing;
            }
            if (from instanceof DictationStatus.Initializing) {
                return (to instanceof DictationStatus.Listening) || (to instanceof DictationStatus.Error) || (to instanceof DictationStatus.Dismissed);
            }
            if (from instanceof DictationStatus.Listening) {
                return (to instanceof DictationStatus.Processing) || (to instanceof DictationStatus.Error) || (to instanceof DictationStatus.Dismissed);
            }
            if (from instanceof DictationStatus.Processing) {
                return (to instanceof DictationStatus.Idle) || (to instanceof DictationStatus.Error) || (to instanceof DictationStatus.Dismissed);
            }
            if (from instanceof DictationStatus.Error) {
                return to instanceof DictationStatus.Idle;
            }
            if (from instanceof DictationStatus.Dismissed) {
                return to instanceof DictationStatus.Idle;
            }
        }
        ra0.m18540d();
        return false;
    }

    private final void startErrorAutoReset() {
        this.errorResetJob = BuildersKt.m15240d(this.scope, null, null, new DictationStateManager$startErrorAutoReset$1(this, null), 3);
    }

    private final void startInitializingTimeout() {
        this.initializingTimeoutJob = BuildersKt.m15240d(this.scope, null, null, new DictationStateManager$startInitializingTimeout$1(this, null), 3);
    }

    private final void startProcessingTimeout() {
        this.processingTimeoutJob = BuildersKt.m15240d(this.scope, null, null, new DictationStateManager$startProcessingTimeout$1(this, null), 3);
    }

    public final DictationStatus currentStatus() {
        return (DictationStatus) this._status.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object forceReset(nv0<? super Unit> nv0Var) {
        DictationStateManager$forceReset$1 dictationStateManager$forceReset$1;
        int i;
        Mutex mutex;
        try {
            if (nv0Var instanceof DictationStateManager$forceReset$1) {
                dictationStateManager$forceReset$1 = (DictationStateManager$forceReset$1) nv0Var;
                int i2 = dictationStateManager$forceReset$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationStateManager$forceReset$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictationStateManager$forceReset$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationStateManager$forceReset$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        Mutex mutex2 = this.mutex;
                        dictationStateManager$forceReset$1.L$0 = mutex2;
                        dictationStateManager$forceReset$1.label = 1;
                        if (mutex2.mo15604g(dictationStateManager$forceReset$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        mutex = mutex2;
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex = (Mutex) dictationStateManager$forceReset$1.L$0;
                        AbstractC3244b.m14748b(obj);
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "DictationStateManager: force reset to Idle from " + this._status.getValue());
                    cancelTimeoutJobs();
                    this._status.setValue(DictationStatus.Idle.INSTANCE);
                    return Unit.f27308a;
                }
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "DictationStateManager: force reset to Idle from " + this._status.getValue());
            cancelTimeoutJobs();
            this._status.setValue(DictationStatus.Idle.INSTANCE);
            return Unit.f27308a;
        } finally {
            mutex.mo15605p(null);
        }
        dictationStateManager$forceReset$1 = new DictationStateManager$forceReset$1(this, nv0Var);
        Object obj2 = dictationStateManager$forceReset$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationStateManager$forceReset$1.label;
        if (i != 0) {
        }
    }

    public final StateFlow<DictationStatus> getStatus() {
        return this.status;
    }

    public final boolean isActive() {
        return ((DictationStatus) this._status.getValue()).isActive();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060 A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #0 {all -> 0x007c, blocks: (B:11:0x004e, B:14:0x0060, B:15:0x00ed, B:19:0x007f, B:29:0x00dc, B:30:0x00e1, B:31:0x00e2, B:32:0x00e6, B:33:0x00ea, B:34:0x00ab, B:37:0x00b0, B:40:0x00b6, B:43:0x00bc, B:46:0x00c2, B:49:0x00c8), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:11:0x004e, B:14:0x0060, B:15:0x00ed, B:19:0x007f, B:29:0x00dc, B:30:0x00e1, B:31:0x00e2, B:32:0x00e6, B:33:0x00ea, B:34:0x00ab, B:37:0x00b0, B:40:0x00b6, B:43:0x00bc, B:46:0x00c2, B:49:0x00c8), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateStatus(DictationStatus dictationStatus, nv0<? super Boolean> nv0Var) {
        DictationStateManager$updateStatus$1 dictationStateManager$updateStatus$1;
        int i;
        Mutex mutex;
        DictationStatus dictationStatus2;
        try {
            if (nv0Var instanceof DictationStateManager$updateStatus$1) {
                dictationStateManager$updateStatus$1 = (DictationStateManager$updateStatus$1) nv0Var;
                int i2 = dictationStateManager$updateStatus$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationStateManager$updateStatus$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictationStateManager$updateStatus$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationStateManager$updateStatus$1.label;
                    boolean z = true;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        dictationStateManager$updateStatus$1.L$0 = dictationStatus;
                        dictationStateManager$updateStatus$1.L$1 = mutex;
                        dictationStateManager$updateStatus$1.label = 1;
                        if (mutex.mo15604g(dictationStateManager$updateStatus$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Mutex mutex2 = (Mutex) dictationStateManager$updateStatus$1.L$1;
                        DictationStatus dictationStatus3 = (DictationStatus) dictationStateManager$updateStatus$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex2;
                        dictationStatus = dictationStatus3;
                    }
                    dictationStatus2 = (DictationStatus) this._status.getValue();
                    char c = 0;
                    if (isValidTransition(dictationStatus2, dictationStatus)) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "DictationStateManager: rejected transition " + dictationStatus2 + " → " + dictationStatus, (Throwable) null, 4, (Object) null);
                        z = false;
                    } else {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "DictationStateManager: " + dictationStatus2 + " → " + dictationStatus);
                        cancelTimeoutJobs();
                        this._status.setValue(dictationStatus);
                        Objects.checkIndex(0, 7);
                        if (dictationStatus == null) {
                            c = 65535;
                        } else if (!(dictationStatus instanceof DictationStatus.Initializing)) {
                            c = dictationStatus instanceof DictationStatus.Processing ? (char) 1 : dictationStatus instanceof DictationStatus.Error ? (char) 2 : dictationStatus instanceof DictationStatus.Idle ? (char) 3 : dictationStatus instanceof DictationStatus.Listening ? (char) 4 : dictationStatus instanceof DictationStatus.Dismissed ? (char) 5 : (char) 65534;
                        }
                        if (c == 0) {
                            startInitializingTimeout();
                        } else if (c == 1) {
                            startProcessingTimeout();
                        } else if (c == 2) {
                            startErrorAutoReset();
                        } else if (c != 3 && c != 4 && c != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    Boolean valueOf = Boolean.valueOf(z);
                    mutex.mo15605p(null);
                    return valueOf;
                }
            }
            dictationStatus2 = (DictationStatus) this._status.getValue();
            char c2 = 0;
            if (isValidTransition(dictationStatus2, dictationStatus)) {
            }
            Boolean valueOf2 = Boolean.valueOf(z);
            mutex.mo15605p(null);
            return valueOf2;
        } catch (Throwable th) {
            mutex.mo15605p(null);
            throw th;
        }
        dictationStateManager$updateStatus$1 = new DictationStateManager$updateStatus$1(this, nv0Var);
        Object obj2 = dictationStateManager$updateStatus$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationStateManager$updateStatus$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManagerKt.java =====
package com.wispr.transcription;

import com.wispr.transcription.DictationStatus;
import java.util.Objects;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, m14736d2 = {"isHoldToDictate", "", "Lcom/wispr/transcription/DictationStatus;", "(Lcom/wispr/transcription/DictationStatus;)Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DictationStateManagerKt {
    public static final Boolean isHoldToDictate(DictationStatus dictationStatus) {
        dictationStatus.getClass();
        Objects.checkIndex(0, 7);
        if (dictationStatus != null) {
            if (dictationStatus instanceof DictationStatus.Initializing) {
                return Boolean.valueOf(((DictationStatus.Initializing) dictationStatus).isHoldToDictate());
            }
            if (dictationStatus instanceof DictationStatus.Listening) {
                return Boolean.valueOf(((DictationStatus.Listening) dictationStatus).isHoldToDictate());
            }
            if (dictationStatus instanceof DictationStatus.Processing) {
                return Boolean.valueOf(((DictationStatus.Processing) dictationStatus).isHoldToDictate());
            }
            if ((dictationStatus instanceof DictationStatus.Idle) || (dictationStatus instanceof DictationStatus.Error) || (dictationStatus instanceof DictationStatus.Dismissed)) {
                return null;
            }
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/transcription/DictationStateManager_Factory.java =====
package com.wispr.transcription;

import p000.xw4;

/* loaded from: classes3.dex */
public final class DictationStateManager_Factory implements xw4 {

    public static final class InstanceHolder {
        static final DictationStateManager_Factory INSTANCE = new DictationStateManager_Factory();

        private InstanceHolder() {
        }
    }

    public static DictationStateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DictationStateManager newInstance() {
        return new DictationStateManager();
    }

    @Override // p000.yw4
    public DictationStateManager get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/transcription/DictationStatus.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus;", "", "<init>", "()V", "isActive", "", "()Z", "Idle", "Initializing", "Listening", "Processing", "Error", "Dismissed", "Lcom/wispr/transcription/DictationStatus$Dismissed;", "Lcom/wispr/transcription/DictationStatus$Error;", "Lcom/wispr/transcription/DictationStatus$Idle;", "Lcom/wispr/transcription/DictationStatus$Initializing;", "Lcom/wispr/transcription/DictationStatus$Listening;", "Lcom/wispr/transcription/DictationStatus$Processing;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class DictationStatus {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Dismissed;", "Lcom/wispr/transcription/DictationStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Dismissed extends DictationStatus {
        public static final Dismissed INSTANCE = new Dismissed();

        private Dismissed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dismissed);
        }

        public int hashCode() {
            return 1230674744;
        }

        public String toString() {
            return "Dismissed";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Error;", "Lcom/wispr/transcription/DictationStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Error extends DictationStatus {
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return 1916127255;
        }

        public String toString() {
            return "Error";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Idle;", "Lcom/wispr/transcription/DictationStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Idle extends DictationStatus {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -2016293915;
        }

        public String toString() {
            return "Idle";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Initializing;", "Lcom/wispr/transcription/DictationStatus;", "isHoldToDictate", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Initializing extends DictationStatus {
        private final boolean isHoldToDictate;

        public Initializing(boolean z) {
            super(null);
            this.isHoldToDictate = z;
        }

        public static /* synthetic */ Initializing copy$default(Initializing initializing, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = initializing.isHoldToDictate;
            }
            return initializing.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        public final Initializing copy(boolean isHoldToDictate) {
            return new Initializing(isHoldToDictate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initializing) && this.isHoldToDictate == ((Initializing) other).isHoldToDictate;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isHoldToDictate);
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return sx2.m19185q("Initializing(isHoldToDictate=", ")", this.isHoldToDictate);
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Listening;", "Lcom/wispr/transcription/DictationStatus;", "isHoldToDictate", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Listening extends DictationStatus {
        private final boolean isHoldToDictate;

        public Listening(boolean z) {
            super(null);
            this.isHoldToDictate = z;
        }

        public static /* synthetic */ Listening copy$default(Listening listening, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = listening.isHoldToDictate;
            }
            return listening.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        public final Listening copy(boolean isHoldToDictate) {
            return new Listening(isHoldToDictate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Listening) && this.isHoldToDictate == ((Listening) other).isHoldToDictate;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isHoldToDictate);
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return sx2.m19185q("Listening(isHoldToDictate=", ")", this.isHoldToDictate);
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/transcription/DictationStatus$Processing;", "Lcom/wispr/transcription/DictationStatus;", "isHoldToDictate", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Processing extends DictationStatus {
        private final boolean isHoldToDictate;

        public Processing(boolean z) {
            super(null);
            this.isHoldToDictate = z;
        }

        public static /* synthetic */ Processing copy$default(Processing processing, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = processing.isHoldToDictate;
            }
            return processing.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        public final Processing copy(boolean isHoldToDictate) {
            return new Processing(isHoldToDictate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Processing) && this.isHoldToDictate == ((Processing) other).isHoldToDictate;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isHoldToDictate);
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return sx2.m19185q("Processing(isHoldToDictate=", ")", this.isHoldToDictate);
        }
    }

    public /* synthetic */ DictationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean isActive() {
        return (this instanceof Initializing) || (this instanceof Listening) || (this instanceof Processing);
    }

    private DictationStatus() {
    }
}

// ===== FILE: com/wispr/transcription/FileTranscribeTelemetry.java =====
package com.wispr.transcription;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import p000.u55;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0006J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\r\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/transcription/FileTranscribeTelemetry;", "", "<init>", "()V", "sink", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/transcription/FileTranscribeTelemetry$Sink;", "configure", "", "emit", "surface", "", "result", "durationMs", "", "resetForTesting", "resetForTesting$Flow_App_shared", "Surface", "Sink", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FileTranscribeTelemetry {
    public static final FileTranscribeTelemetry INSTANCE = new FileTranscribeTelemetry();
    private static final AtomicReference<Sink> sink = new AtomicReference<>(null);

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/transcription/FileTranscribeTelemetry$Sink;", "", "onOutcome", "", "surface", "", "result", "durationMs", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Sink {
        void onOutcome(String surface, String result, long durationMs);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/FileTranscribeTelemetry$Surface;", "", "<init>", "()V", "ONBOARDING_TIY", "", "ERROR_CARD_RETRY", "HISTORY_RETRY", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Surface {
        public static final String ERROR_CARD_RETRY = "error_card_retry";
        public static final String HISTORY_RETRY = "history_retry";
        public static final Surface INSTANCE = new Surface();
        public static final String ONBOARDING_TIY = "onboarding_tiy";

        private Surface() {
        }
    }

    private FileTranscribeTelemetry() {
    }

    public final void configure(Sink sink2) {
        sink2.getClass();
        sink.set(sink2);
    }

    public final void emit(String surface, String result, long durationMs) {
        surface.getClass();
        result.getClass();
        Sink sink2 = sink.get();
        if (sink2 == null) {
            return;
        }
        try {
            u55 u55Var = Result.f27295e;
            sink2.onOutcome(surface, result, durationMs);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            AbstractC3244b.m14747a(th);
        }
    }

    public final void resetForTesting$Flow_App_shared() {
        sink.set(null);
    }
}

// ===== FILE: com/wispr/transcription/GetGrpcUrlLogic$refresh$1.java =====
package com.wispr.transcription;

import com.wispr.util.FlowLoggerKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import p000.h45;
import p000.i45;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.rz4;
import p000.s55;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.GetGrpcUrlLogic$refresh$1", m19201f = "GetGrpcUrlLogic.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class GetGrpcUrlLogic$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;

    public GetGrpcUrlLogic$refresh$1(nv0<? super GetGrpcUrlLogic$refresh$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new GetGrpcUrlLogic$refresh$1(nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((GetGrpcUrlLogic$refresh$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        OkHttpClient httpClient;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            try {
                h45 h45Var = new h45();
                h45Var.m12014f("https://inference-info.wisprflow.com/dictation_url.txt");
                h45Var.m12012d("GET", null);
                i45 i45Var = new i45(h45Var);
                GetGrpcUrlLogic getGrpcUrlLogic = GetGrpcUrlLogic.INSTANCE;
                httpClient = getGrpcUrlLogic.getHttpClient();
                httpClient.getClass();
                o55 m18852e = new rz4(httpClient, i45Var).m18852e();
                try {
                    if (m18852e.f33011U) {
                        s55 s55Var = m18852e.f33001B;
                        String m18906A = s55Var != null ? s55Var.m18906A() : null;
                        if (m18906A == null) {
                            m18906A = "";
                        }
                        String validate = getGrpcUrlLogic.validate(m18906A);
                        if (validate == null) {
                            FlowLoggerKt.logw$default("GetGrpcUrlLogic", "Dictation URL target outside the allowlist, ignoring " + m18906A.length() + " bytes", (Throwable) null, 4, (Object) null);
                        } else if (!validate.equals(getGrpcUrlLogic.getCachedDictationUrl())) {
                            FlowLoggerKt.logd("GetGrpcUrlLogic", "Dictation URL changed from " + getGrpcUrlLogic.getCachedDictationUrl() + " to " + validate + ", applying on next dictation");
                            GetGrpcUrlLogic.cachedDictationUrl = validate;
                        }
                    } else {
                        FlowLoggerKt.logw$default("GetGrpcUrlLogic", "Dictation URL provider returned non-OK status: " + m18852e.f33015v, (Throwable) null, 4, (Object) null);
                    }
                    m18852e.close();
                } finally {
                }
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                FlowLoggerKt.logw("GetGrpcUrlLogic", "Failed to refresh dictation URL", (Throwable) e);
            }
            return Unit.f27308a;
        } finally {
            atomicBoolean = GetGrpcUrlLogic.refreshInFlight;
            atomicBoolean.set(false);
        }
    }
}

// ===== FILE: com/wispr/transcription/GetGrpcUrlLogic.java =====
package com.wispr.transcription;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.coroutines.AbstractC3253e;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.OkHttpClient;
import p000.fo1;
import p000.fy6;
import p000.r96;
import p000.y54;
import p000.y63;
import p000.zx1;

@Metadata(m14735d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m14736d2 = {"Lcom/wispr/transcription/GetGrpcUrlLogic;", "", "<init>", "()V", "", "raw", "validate", "(Ljava/lang/String;)Ljava/lang/String;", DiagnosticsTracker.HOST_KEY, "serverRegionBucket", "", "refresh", "DEFAULT_DICTATION_URL", "Ljava/lang/String;", "", "hostRegions", "Ljava/util/Map;", "", "allowedDictationUrls", "Ljava/util/Set;", "DICTATION_URL_PROVIDER_URL", "", "HTTP_TIMEOUT_MS", "J", "TAG", "value", "cachedDictationUrl", "getCachedDictationUrl", "()Ljava/lang/String;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lokhttp3/OkHttpClient;", "httpClient$delegate", "Ly63;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshInFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class GetGrpcUrlLogic {
    public static final String DEFAULT_DICTATION_URL = "inference.wisprflow.com";
    private static final String DICTATION_URL_PROVIDER_URL = "https://inference-info.wisprflow.com/dictation_url.txt";
    private static final long HTTP_TIMEOUT_MS = 8000;
    public static final GetGrpcUrlLogic INSTANCE = new GetGrpcUrlLogic();
    private static final String TAG = "GetGrpcUrlLogic";
    private static final Set<String> allowedDictationUrls;
    private static volatile String cachedDictationUrl;
    private static final CoroutineScope coroutineScope;
    private static final Map<String, String> hostRegions;

    /* renamed from: httpClient$delegate, reason: from kotlin metadata */
    private static final y63 httpClient;
    private static final AtomicBoolean refreshInFlight;

    static {
        Map<String, String> m14838f = C3248c.m14838f(new Pair(DEFAULT_DICTATION_URL, r96.C3625b.INFERENCE), new Pair("wispr-ai-prod--prod-grpc-server-flowgrpcserver.us-east.modal.direct", "modal_us_east"));
        hostRegions = m14838f;
        allowedDictationUrls = m14838f.keySet();
        cachedDictationUrl = DEFAULT_DICTATION_URL;
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        coroutineScope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e));
        httpClient = C3243a.m14746b(new zx1(14));
        refreshInFlight = new AtomicBoolean(false);
    }

    private GetGrpcUrlLogic() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getHttpClient() {
        return (OkHttpClient) httpClient.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        y54 y54Var = new y54();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        y54Var.f43067x = fy6.m11459b(HTTP_TIMEOUT_MS, timeUnit);
        fo1 m18530i = r96.f36213a.m18530i();
        m18530i.getClass();
        y54Var.f43048e = m18530i;
        return new OkHttpClient(y54Var);
    }

    public static /* synthetic */ String serverRegionBucket$default(GetGrpcUrlLogic getGrpcUrlLogic, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cachedDictationUrl;
        }
        return getGrpcUrlLogic.serverRegionBucket(str);
    }

    public final String getCachedDictationUrl() {
        return cachedDictationUrl;
    }

    public final void refresh() {
        if (refreshInFlight.compareAndSet(false, true)) {
            BuildersKt.m15240d(coroutineScope, null, null, new GetGrpcUrlLogic$refresh$1(null), 3);
        }
    }

    public final String serverRegionBucket(String host) {
        host.getClass();
        Map<String, String> map = hostRegions;
        String lowerCase = StringsKt.m15189h0(host).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str = map.get(lowerCase);
        return str == null ? "unknown" : str;
    }

    public final String validate(String raw) {
        raw.getClass();
        String lowerCase = StringsKt.m15189h0(raw).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (allowedDictationUrls.contains(lowerCase)) {
            return lowerCase;
        }
        return null;
    }
}

// ===== FILE: com/wispr/transcription/GrpcRequestBuilder$buildInitRequest$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.GrpcRequestBuilder", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {118, 136}, m19203m = "buildInitRequest$Flow_App_shared", m19204v = 2)
/* loaded from: classes3.dex */
public final class GrpcRequestBuilder$buildInitRequest$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrpcRequestBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrpcRequestBuilder$buildInitRequest$1(GrpcRequestBuilder grpcRequestBuilder, nv0<? super GrpcRequestBuilder$buildInitRequest$1> nv0Var) {
        super(nv0Var);
        this.this$0 = grpcRequestBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.buildInitRequest$Flow_App_shared(null, this);
    }
}

// ===== FILE: com/wispr/transcription/GrpcRequestBuilder$buildMetadata$1.java =====
package com.wispr.transcription;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.GrpcRequestBuilder", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE}, m19203m = "buildMetadata$Flow_App_shared", m19204v = 2)
/* loaded from: classes3.dex */
public final class GrpcRequestBuilder$buildMetadata$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrpcRequestBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrpcRequestBuilder$buildMetadata$1(GrpcRequestBuilder grpcRequestBuilder, nv0<? super GrpcRequestBuilder$buildMetadata$1> nv0Var) {
        super(nv0Var);
        this.this$0 = grpcRequestBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.buildMetadata$Flow_App_shared(null, this);
    }
}

// ===== FILE: com/wispr/transcription/GrpcRequestBuilder.java =====
package com.wispr.transcription;

import com.google.protobuf.AbstractC0994l1;
import com.google.protobuf.ByteString;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.app.AppInfo;
import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.dictionary.DictionaryWordEntity;
import com.wispr.data.snippets.SnippetsInteractor;
import com.wispr.data.styles.AppCategorizer;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.data.styles.WritingStyle;
import com.wispr.extension.StringExtensionsKt;
import com.wispr.flow.openapi.models.PersonalizationStyles;
import com.wispr.grpc.GrpcGeoProber;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.ClientOuterClass;
import flow_api.p014v1.ContextOuterClass;
import flow_api.p014v1.MetadataOuterClass;
import flow_api.p014v1.PayloadOuterClass;
import flow_api.p014v1.Personalization;
import flow_api.p014v1.PreferencesOuterClass;
import flow_api.p014v1.RequestOuterClass;
import flow_api.p014v1.StateOuterClass;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.dt3;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.um3;
import p000.zs3;

@Metadata(m14735d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0080@¢\u0006\u0004\b \u0010!J\u0018\u0010%\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001dH\u0080@¢\u0006\u0004\b$\u0010!J\u0017\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0+H\u0000¢\u0006\u0004\b(\u0010,J\r\u0010-\u001a\u00020\u0017¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u0017H\u0000¢\u0006\u0004\b0\u00101J]\u0010:\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u00010\u001d2\b\u00104\u001a\u0004\u0018\u00010\u001d2\b\u00105\u001a\u0004\u0018\u00010\u001d2\b\u00106\u001a\u0004\u0018\u00010\u001d2\b\u00107\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010+¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, m14736d2 = {"Lcom/wispr/transcription/GrpcRequestBuilder;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/data/dictionary/DictionaryInteractor;", "dictionaryInteractor", "Lcom/wispr/data/snippets/SnippetsInteractor;", "snippetsInteractor", "Lcom/wispr/data/styles/StylesInteractor;", "stylesInteractor", "Lcom/wispr/data/styles/AppCategorizer;", "appCategorizer", "Lcom/wispr/grpc/GrpcGeoProber;", "grpcGeoProber", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/data/dictionary/DictionaryInteractor;Lcom/wispr/data/snippets/SnippetsInteractor;Lcom/wispr/data/styles/StylesInteractor;Lcom/wispr/data/styles/AppCategorizer;Lcom/wispr/grpc/GrpcGeoProber;Lcom/wispr/analytics/AnalyticsInteractor;)V", "Lflow_api/v1/Personalization$StyleConfig;", "buildStyleConfig", "()Lflow_api/v1/Personalization$StyleConfig;", "Lflow_api/v1/RequestOuterClass$Request;", "initRequest", "styleConfig", "withStyleConfig", "(Lflow_api/v1/RequestOuterClass$Request;Lflow_api/v1/Personalization$StyleConfig;)Lflow_api/v1/RequestOuterClass$Request;", "unspecifiedStyleConfig", "", "modelId", "Ldt3;", "buildMetadata$Flow_App_shared", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "buildMetadata", "transcriptionId", "buildInitRequest$Flow_App_shared", "buildInitRequest", "", "audioData", "buildAudioRequest$Flow_App_shared", "([B)Lflow_api/v1/RequestOuterClass$Request;", "buildAudioRequest", "", "(Ljava/util/List;)Lflow_api/v1/RequestOuterClass$Request;", "buildCommitRequest", "()Lflow_api/v1/RequestOuterClass$Request;", "prefetchedInit", "applyFreshStyleConfig$Flow_App_shared", "(Lflow_api/v1/RequestOuterClass$Request;)Lflow_api/v1/RequestOuterClass$Request;", "applyFreshStyleConfig", "packageName", "browserUrl", "textBeforeCursor", "textAfterCursor", "selectedText", "nearestTexts", "parsedNames", "buildContextRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lflow_api/v1/RequestOuterClass$Request;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/data/dictionary/DictionaryInteractor;", "Lcom/wispr/data/snippets/SnippetsInteractor;", "Lcom/wispr/data/styles/StylesInteractor;", "Lcom/wispr/data/styles/AppCategorizer;", "Lcom/wispr/grpc/GrpcGeoProber;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/data/app/AppInfo;", "appInfo", "Lcom/wispr/data/app/AppInfo;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class GrpcRequestBuilder {
    private final AnalyticsInteractor analyticsInteractor;
    private final AppCategorizer appCategorizer;
    private final AppInfo appInfo;
    private final AuthenticatorRepository authRepository;
    private final DictionaryInteractor dictionaryInteractor;
    private final GrpcGeoProber grpcGeoProber;
    private final SnippetsInteractor snippetsInteractor;
    private final StylesInteractor stylesInteractor;
    private final TranscribeRepository transcribeRepository;

    public GrpcRequestBuilder(AuthenticatorRepository authenticatorRepository, TranscribeRepository transcribeRepository, DictionaryInteractor dictionaryInteractor, SnippetsInteractor snippetsInteractor, StylesInteractor stylesInteractor, AppCategorizer appCategorizer, GrpcGeoProber grpcGeoProber, AnalyticsInteractor analyticsInteractor) {
        authenticatorRepository.getClass();
        transcribeRepository.getClass();
        dictionaryInteractor.getClass();
        snippetsInteractor.getClass();
        stylesInteractor.getClass();
        appCategorizer.getClass();
        grpcGeoProber.getClass();
        analyticsInteractor.getClass();
        this.authRepository = authenticatorRepository;
        this.transcribeRepository = transcribeRepository;
        this.dictionaryInteractor = dictionaryInteractor;
        this.snippetsInteractor = snippetsInteractor;
        this.stylesInteractor = stylesInteractor;
        this.appCategorizer = appCategorizer;
        this.grpcGeoProber = grpcGeoProber;
        this.analyticsInteractor = analyticsInteractor;
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        this.appInfo = new AppInfo(StringExtensionsKt.majorVersion(sharedBuildConfig.getVersionName()), StringExtensionsKt.minorVersion(sharedBuildConfig.getVersionName()), StringExtensionsKt.patchVersion(sharedBuildConfig.getVersionName()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestOuterClass.Request buildContextRequest$default(GrpcRequestBuilder grpcRequestBuilder, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            list = null;
        }
        return grpcRequestBuilder.buildContextRequest(str, str2, str3, str4, str5, str6, list);
    }

    private final Personalization.StyleConfig buildStyleConfig() {
        Personalization.WritingStyle protoWritingStyle;
        Personalization.WritingStyle protoWritingStyle2;
        Personalization.WritingStyle protoWritingStyle3;
        Personalization.WritingStyle protoWritingStyle4;
        if (!this.stylesInteractor.isPersonalizationCompleted$Flow_App_shared()) {
            return unspecifiedStyleConfig();
        }
        Map<StyleCategory, WritingStyle> stylesSnapshot$Flow_App_shared = this.stylesInteractor.getStylesSnapshot$Flow_App_shared();
        if (stylesSnapshot$Flow_App_shared == null) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Personalization snapshot not yet hydrated; sending UNSPECIFIED style config");
            return unspecifiedStyleConfig();
        }
        Personalization.GeneralWritingStyle.Builder newBuilder = Personalization.GeneralWritingStyle.newBuilder();
        try {
            PersonalizationStyles buildPersonalizationStyles$Flow_App_shared = this.stylesInteractor.buildPersonalizationStyles$Flow_App_shared(stylesSnapshot$Flow_App_shared);
            protoWritingStyle = TranscribeGrpcInteractorKt.toProtoWritingStyle(buildPersonalizationStyles$Flow_App_shared.getPersonal());
            Personalization.GeneralWritingStyle.Builder personal = newBuilder.setPersonal(protoWritingStyle);
            protoWritingStyle2 = TranscribeGrpcInteractorKt.toProtoWritingStyle(buildPersonalizationStyles$Flow_App_shared.getWork());
            Personalization.GeneralWritingStyle.Builder work = personal.setWork(protoWritingStyle2);
            protoWritingStyle3 = TranscribeGrpcInteractorKt.toProtoWritingStyle(buildPersonalizationStyles$Flow_App_shared.getEmail());
            Personalization.GeneralWritingStyle.Builder email = work.setEmail(protoWritingStyle3);
            protoWritingStyle4 = TranscribeGrpcInteractorKt.toProtoWritingStyle(buildPersonalizationStyles$Flow_App_shared.getOther());
            email.setOther(protoWritingStyle4);
            AbstractC0994l1 build = Personalization.StyleConfig.newBuilder().setGeneralStyle((Personalization.GeneralWritingStyle) newBuilder.build()).setOverrideStyle(Personalization.WritingStyle.WRITING_STYLE_UNSPECIFIED).build();
            build.getClass();
            return (Personalization.StyleConfig) build;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "Failed to serialise personalization snapshot — falling back to UNSPECIFIED", (Throwable) e);
            return unspecifiedStyleConfig();
        }
    }

    private final Personalization.StyleConfig unspecifiedStyleConfig() {
        AbstractC0994l1 build = Personalization.StyleConfig.newBuilder().setGeneralStyle((Personalization.GeneralWritingStyle) Personalization.GeneralWritingStyle.newBuilder().build()).setOverrideStyle(Personalization.WritingStyle.WRITING_STYLE_UNSPECIFIED).build();
        build.getClass();
        return (Personalization.StyleConfig) build;
    }

    private final RequestOuterClass.Request withStyleConfig(RequestOuterClass.Request initRequest, Personalization.StyleConfig styleConfig) {
        if (!initRequest.hasInit()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: prefetched request has no Init — dropping style config (this should never happen)", (Throwable) null, 4, (Object) null);
            return initRequest;
        }
        RequestOuterClass.Init init = initRequest.getInit();
        AbstractC0994l1 build = ((RequestOuterClass.Request.Builder) initRequest.toBuilder()).setInit((RequestOuterClass.Init) ((RequestOuterClass.Init.Builder) init.toBuilder()).setPreferences((PreferencesOuterClass.Preferences) ((PreferencesOuterClass.Preferences.Builder) init.getPreferences().toBuilder()).setStyleConfig(styleConfig).build()).build()).build();
        build.getClass();
        return (RequestOuterClass.Request) build;
    }

    public final RequestOuterClass.Request applyFreshStyleConfig$Flow_App_shared(RequestOuterClass.Request prefetchedInit) {
        prefetchedInit.getClass();
        return withStyleConfig(prefetchedInit, buildStyleConfig());
    }

    public final RequestOuterClass.Request buildAudioRequest$Flow_App_shared(List<byte[]> audioData) {
        audioData.getClass();
        PayloadOuterClass.AudioPackets.Builder newBuilder = PayloadOuterClass.AudioPackets.newBuilder();
        for (byte[] bArr : audioData) {
            ByteString byteString = ByteString.f10507e;
            newBuilder.addItems(ByteString.m4420c(bArr, 0, bArr.length));
        }
        AbstractC0994l1 build = RequestOuterClass.Request.newBuilder().setPayload((PayloadOuterClass.Payload) PayloadOuterClass.Payload.newBuilder().setAudioPackets((PayloadOuterClass.AudioPackets) newBuilder.build()).build()).build();
        build.getClass();
        return (RequestOuterClass.Request) build;
    }

    public final RequestOuterClass.Request buildCommitRequest() {
        AbstractC0994l1 build = RequestOuterClass.Request.newBuilder().setCommit(RequestOuterClass.Commit.COMMIT_TRUE).build();
        build.getClass();
        return (RequestOuterClass.Request) build;
    }

    public final RequestOuterClass.Request buildContextRequest(String packageName, String browserUrl, String textBeforeCursor, String textAfterCursor, String selectedText, String nearestTexts, List<String> parsedNames) {
        ContextOuterClass.AppType protoAppType;
        ContextOuterClass.App.Builder newBuilder = ContextOuterClass.App.newBuilder();
        if (packageName != null) {
            newBuilder.setBundleId(packageName);
        }
        String str = null;
        if (browserUrl != null) {
            try {
                String host = new URI(browserUrl).getHost();
                if (host != null) {
                    newBuilder.setUrl(host);
                    str = host;
                }
            } catch (Exception unused) {
            }
        }
        protoAppType = TranscribeGrpcInteractorKt.toProtoAppType(this.appCategorizer.categorize(packageName, str));
        newBuilder.setType(protoAppType);
        ContextOuterClass.Textbox.Builder newBuilder2 = ContextOuterClass.Textbox.newBuilder();
        if (textBeforeCursor != null) {
            newBuilder2.setBeforeText(textBeforeCursor);
        }
        if (textAfterCursor != null) {
            newBuilder2.setAfterText(textAfterCursor);
        }
        if (selectedText != null) {
            newBuilder2.setSelectedText(selectedText);
        }
        ContextOuterClass.Context.Builder textbox = ContextOuterClass.Context.newBuilder().setApp((ContextOuterClass.App) newBuilder.build()).setTextbox((ContextOuterClass.Textbox) newBuilder2.build());
        if (nearestTexts != null) {
            textbox.setContentText(nearestTexts);
        }
        if (parsedNames != null && !parsedNames.isEmpty()) {
            ContextOuterClass.DynamicVocabulary.Builder newBuilder3 = ContextOuterClass.DynamicVocabulary.newBuilder();
            newBuilder3.addAllScreenContentAx(parsedNames);
            textbox.setVocabulary((ContextOuterClass.DynamicVocabulary) newBuilder3.build());
        }
        AbstractC0994l1 build = RequestOuterClass.Request.newBuilder().setContext((ContextOuterClass.Context) textbox.build()).build();
        build.getClass();
        return (RequestOuterClass.Request) build;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:0|1|(2:3|(25:5|6|7|(1:(1:(31:11|12|13|14|(4:17|(3:23|24|25)(3:19|20|21)|22|15)|26|27|(1:29)|30|(3:31|32|(3:34|(2:36|37)(2:39|40)|38)(1:41))|42|(1:44)|45|(4:48|(2:50|51)(1:53)|52|46)|54|55|(1:57)|58|(4:61|(2:63|64)(1:66)|65|59)|67|68|(1:70)(1:90)|71|(4:74|(2:76|77)(1:79)|78|72)|80|81|82|83|(1:85)|86|87)(2:96|97))(2:98|99))(3:164|165|(2:167|158))|100|101|(4:104|(3:110|111|112)(3:106|107|108)|109|102)|113|114|(2:117|115)|118|119|(2:122|120)|123|124|125|126|(6:129|(3:134|(3:136|137|138)(1:140)|139)|141|(0)(0)|139|127)|142|143|(4:146|(3:152|153|154)(3:148|149|150)|151|144)|155|156|(29:159|14|(1:15)|26|27|(0)|30|(4:31|32|(0)(0)|38)|42|(0)|45|(1:46)|54|55|(0)|58|(1:59)|67|68|(0)(0)|71|(1:72)|80|81|82|83|(0)|86|87)|158))|170|6|7|(0)(0)|100|101|(1:102)|113|114|(1:115)|118|119|(1:120)|123|124|125|126|(1:127)|142|143|(1:144)|155|156|(0)|158) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01c2, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01c3, code lost:
    
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0075, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0111, code lost:
    
        com.wispr.util.FlowLoggerKt.logw(com.wispr.util.KotlinExtensionKt.tag(r12), "Failed to fetch dictionary words for vocabulary", (java.lang.Throwable) r14);
        r14 = kotlin.collections.EmptyList.f27311d;
        r13 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160 A[LOOP:6: B:115:0x015a->B:117:0x0160, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0185 A[LOOP:7: B:120:0x017f->B:122:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ac A[Catch: Exception -> 0x01c2, TryCatch #2 {Exception -> 0x01c2, blocks: (B:126:0x019d, B:127:0x01a6, B:129:0x01ac, B:131:0x01b9, B:137:0x01ca, B:143:0x01ce, B:144:0x01dc, B:146:0x01e2, B:153:0x01ef, B:149:0x01f3, B:156:0x01f7), top: B:125:0x019d }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e2 A[Catch: Exception -> 0x01c2, TryCatch #2 {Exception -> 0x01c2, blocks: (B:126:0x019d, B:127:0x01a6, B:129:0x01ac, B:131:0x01b9, B:137:0x01ca, B:143:0x01ce, B:144:0x01dc, B:146:0x01e2, B:153:0x01ef, B:149:0x01f3, B:156:0x01f7), top: B:125:0x019d }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0235 A[Catch: Exception -> 0x0057, TryCatch #0 {Exception -> 0x0057, blocks: (B:13:0x0052, B:14:0x021f, B:15:0x022f, B:17:0x0235, B:24:0x0242, B:20:0x0246, B:27:0x024a, B:30:0x025f, B:31:0x0268, B:34:0x0270, B:38:0x0282, B:42:0x0286, B:45:0x0295, B:46:0x029e, B:48:0x02a4, B:52:0x02b5, B:55:0x02b9, B:58:0x02c8, B:59:0x02d1, B:61:0x02d7, B:65:0x02e8, B:68:0x02ec, B:71:0x02fc, B:72:0x0305, B:74:0x030b, B:78:0x031c, B:81:0x0320), top: B:12:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0270 A[Catch: Exception -> 0x0057, TRY_ENTER, TryCatch #0 {Exception -> 0x0057, blocks: (B:13:0x0052, B:14:0x021f, B:15:0x022f, B:17:0x0235, B:24:0x0242, B:20:0x0246, B:27:0x024a, B:30:0x025f, B:31:0x0268, B:34:0x0270, B:38:0x0282, B:42:0x0286, B:45:0x0295, B:46:0x029e, B:48:0x02a4, B:52:0x02b5, B:55:0x02b9, B:58:0x02c8, B:59:0x02d1, B:61:0x02d7, B:65:0x02e8, B:68:0x02ec, B:71:0x02fc, B:72:0x0305, B:74:0x030b, B:78:0x031c, B:81:0x0320), top: B:12:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0286 A[EDGE_INSN: B:41:0x0286->B:42:0x0286 BREAK  A[LOOP:1: B:31:0x0268->B:38:0x0282], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02a4 A[Catch: Exception -> 0x0057, TryCatch #0 {Exception -> 0x0057, blocks: (B:13:0x0052, B:14:0x021f, B:15:0x022f, B:17:0x0235, B:24:0x0242, B:20:0x0246, B:27:0x024a, B:30:0x025f, B:31:0x0268, B:34:0x0270, B:38:0x0282, B:42:0x0286, B:45:0x0295, B:46:0x029e, B:48:0x02a4, B:52:0x02b5, B:55:0x02b9, B:58:0x02c8, B:59:0x02d1, B:61:0x02d7, B:65:0x02e8, B:68:0x02ec, B:71:0x02fc, B:72:0x0305, B:74:0x030b, B:78:0x031c, B:81:0x0320), top: B:12:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d7 A[Catch: Exception -> 0x0057, TryCatch #0 {Exception -> 0x0057, blocks: (B:13:0x0052, B:14:0x021f, B:15:0x022f, B:17:0x0235, B:24:0x0242, B:20:0x0246, B:27:0x024a, B:30:0x025f, B:31:0x0268, B:34:0x0270, B:38:0x0282, B:42:0x0286, B:45:0x0295, B:46:0x029e, B:48:0x02a4, B:52:0x02b5, B:55:0x02b9, B:58:0x02c8, B:59:0x02d1, B:61:0x02d7, B:65:0x02e8, B:68:0x02ec, B:71:0x02fc, B:72:0x0305, B:74:0x030b, B:78:0x031c, B:81:0x0320), top: B:12:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x030b A[Catch: Exception -> 0x0057, TryCatch #0 {Exception -> 0x0057, blocks: (B:13:0x0052, B:14:0x021f, B:15:0x022f, B:17:0x0235, B:24:0x0242, B:20:0x0246, B:27:0x024a, B:30:0x025f, B:31:0x0268, B:34:0x0270, B:38:0x0282, B:42:0x0286, B:45:0x0295, B:46:0x029e, B:48:0x02a4, B:52:0x02b5, B:55:0x02b9, B:58:0x02c8, B:59:0x02d1, B:61:0x02d7, B:65:0x02e8, B:68:0x02ec, B:71:0x02fc, B:72:0x0305, B:74:0x030b, B:78:0x031c, B:81:0x0320), top: B:12:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r13v26, types: [flow_api.v1.MetadataOuterClass$Metadata, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v29, types: [flow_api.v1.MetadataOuterClass$Metadata] */
    /* JADX WARN: Type inference failed for: r14v13, types: [flow_api.v1.RequestOuterClass$Init$Builder] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16, types: [flow_api.v1.MetadataOuterClass$Metadata] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [flow_api.v1.MetadataOuterClass$Metadata] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildInitRequest$Flow_App_shared(String str, nv0<? super RequestOuterClass.Request> nv0Var) {
        GrpcRequestBuilder$buildInitRequest$1 grpcRequestBuilder$buildInitRequest$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Iterator it;
        Iterator it2;
        PreferencesOuterClass.StaticVocabulary staticVocabulary;
        ?? r3;
        Object snippetsForDictation;
        List list;
        List<DictionaryWordEntity> list2;
        boolean z;
        int m19855a;
        LinkedHashMap linkedHashMap;
        Iterator it3;
        String str2;
        int m19855a2;
        int m19855a3;
        int m19855a4;
        String validUuidOrZero;
        if (nv0Var instanceof GrpcRequestBuilder$buildInitRequest$1) {
            grpcRequestBuilder$buildInitRequest$1 = (GrpcRequestBuilder$buildInitRequest$1) nv0Var;
            int i2 = grpcRequestBuilder$buildInitRequest$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                grpcRequestBuilder$buildInitRequest$1.label = i2 - Integer.MIN_VALUE;
                Object obj = grpcRequestBuilder$buildInitRequest$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = grpcRequestBuilder$buildInitRequest$1.label;
                PreferencesOuterClass.Replacements replacements = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    ClientOuterClass.Client client = (ClientOuterClass.Client) ClientOuterClass.Client.newBuilder().setName("Wispr Flow Android").setPlatform(ClientOuterClass.Platform.PLATFORM_ANDROID).setVersion((ClientOuterClass.Version) ClientOuterClass.Version.newBuilder().setMajor(this.appInfo.getMajorVersion()).setMinor(this.appInfo.getMinorVersion()).setPatch(this.appInfo.getPatchVersion()).build()).build();
                    AbstractC2387g.m11503y("buildInitRequest request_id=", str, KotlinExtensionKt.tag(this));
                    validUuidOrZero = TranscribeGrpcInteractorKt.validUuidOrZero(this.authRepository.m5142q0());
                    ?? r13 = (MetadataOuterClass.Metadata) MetadataOuterClass.Metadata.newBuilder().setUserId(validUuidOrZero).setSessionId(str).setRequestId(str).setAudioEncoding(MetadataOuterClass.AudioEncoding.AUDIO_ENCODING_WAV).setEnvironment(MetadataOuterClass.Environment.ENVIRONMENT_PRODUCTION).setClient(client).setDebug(false).build();
                    DictionaryInteractor dictionaryInteractor = this.dictionaryInteractor;
                    grpcRequestBuilder$buildInitRequest$1.L$0 = null;
                    grpcRequestBuilder$buildInitRequest$1.L$1 = null;
                    grpcRequestBuilder$buildInitRequest$1.L$2 = null;
                    grpcRequestBuilder$buildInitRequest$1.L$3 = r13;
                    grpcRequestBuilder$buildInitRequest$1.label = 1;
                    obj = dictionaryInteractor.getWordsForVocabulary(grpcRequestBuilder$buildInitRequest$1);
                    str = r13;
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = (List) grpcRequestBuilder$buildInitRequest$1.L$9;
                        list2 = (List) grpcRequestBuilder$buildInitRequest$1.L$8;
                        staticVocabulary = (PreferencesOuterClass.StaticVocabulary) grpcRequestBuilder$buildInitRequest$1.L$7;
                        r3 = (MetadataOuterClass.Metadata) grpcRequestBuilder$buildInitRequest$1.L$3;
                        try {
                            AbstractC3244b.m14748b(obj);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : (Iterable) obj) {
                                if (((DictionaryWordEntity) obj2).isTeamWord()) {
                                    arrayList.add(obj2);
                                } else {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList<DictionaryWordEntity> arrayList3 = arrayList;
                            ArrayList<DictionaryWordEntity> arrayList4 = arrayList2;
                            PreferencesOuterClass.Replacements.Builder newBuilder = PreferencesOuterClass.Replacements.newBuilder();
                            m19855a = um3.m19855a(ok0.m17613p(list, 10));
                            int i3 = 16;
                            if (m19855a < 16) {
                                m19855a = 16;
                            }
                            linkedHashMap = new LinkedHashMap(m19855a);
                            it3 = list.iterator();
                            while (true) {
                                str2 = "";
                                if (it3.hasNext()) {
                                    break;
                                }
                                DictionaryWordEntity dictionaryWordEntity = (DictionaryWordEntity) it3.next();
                                String word = dictionaryWordEntity.getWord();
                                String replacement = dictionaryWordEntity.getReplacement();
                                if (replacement != null) {
                                    str2 = replacement;
                                }
                                linkedHashMap.put(word, str2);
                            }
                            PreferencesOuterClass.Replacements.Builder putAllReplacementsPersonal = newBuilder.putAllReplacementsPersonal(linkedHashMap);
                            m19855a2 = um3.m19855a(ok0.m17613p(list2, 10));
                            if (m19855a2 < 16) {
                                m19855a2 = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m19855a2);
                            for (DictionaryWordEntity dictionaryWordEntity2 : list2) {
                                String word2 = dictionaryWordEntity2.getWord();
                                String replacement2 = dictionaryWordEntity2.getReplacement();
                                if (replacement2 == null) {
                                    replacement2 = "";
                                }
                                linkedHashMap2.put(word2, replacement2);
                            }
                            PreferencesOuterClass.Replacements.Builder putAllReplacementsTeam = putAllReplacementsPersonal.putAllReplacementsTeam(linkedHashMap2);
                            m19855a3 = um3.m19855a(ok0.m17613p(arrayList4, 10));
                            if (m19855a3 < 16) {
                                m19855a3 = 16;
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(m19855a3);
                            for (DictionaryWordEntity dictionaryWordEntity3 : arrayList4) {
                                String word3 = dictionaryWordEntity3.getWord();
                                String replacement3 = dictionaryWordEntity3.getReplacement();
                                if (replacement3 == null) {
                                    replacement3 = "";
                                }
                                linkedHashMap3.put(word3, replacement3);
                            }
                            PreferencesOuterClass.Replacements.Builder putAllSnippetsPersonal = putAllReplacementsTeam.putAllSnippetsPersonal(linkedHashMap3);
                            m19855a4 = um3.m19855a(ok0.m17613p(arrayList3, 10));
                            if (m19855a4 < 16) {
                                i3 = m19855a4;
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(i3);
                            for (DictionaryWordEntity dictionaryWordEntity4 : arrayList3) {
                                String word4 = dictionaryWordEntity4.getWord();
                                String replacement4 = dictionaryWordEntity4.getReplacement();
                                if (replacement4 == null) {
                                    replacement4 = "";
                                }
                                linkedHashMap4.put(word4, replacement4);
                            }
                            replacements = (PreferencesOuterClass.Replacements) putAllSnippetsPersonal.putAllSnippetsTeam(linkedHashMap4).build();
                        } catch (Exception e) {
                            Exception e2 = e;
                            if (!(e2 instanceof CancellationException)) {
                                throw e2;
                            }
                            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "Failed to build Replacements for gRPC request", (Throwable) e2);
                            PreferencesOuterClass.Preferences.Builder styleConfig = PreferencesOuterClass.Preferences.newBuilder().addAllLanguage(this.transcribeRepository.getPreferredLanguages()).setVocabulary(staticVocabulary).setStyleConfig(unspecifiedStyleConfig());
                            if (replacements != null) {
                            }
                            AbstractC0994l1 build = RequestOuterClass.Request.newBuilder().setInit((RequestOuterClass.Init) RequestOuterClass.Init.newBuilder().setMetadata(r3).setPreferences((PreferencesOuterClass.Preferences) styleConfig.build()).setState((StateOuterClass.State) StateOuterClass.State.newBuilder().build()).build()).build();
                            build.getClass();
                            return build;
                        }
                        PreferencesOuterClass.Preferences.Builder styleConfig2 = PreferencesOuterClass.Preferences.newBuilder().addAllLanguage(this.transcribeRepository.getPreferredLanguages()).setVocabulary(staticVocabulary).setStyleConfig(unspecifiedStyleConfig());
                        if (replacements != null) {
                            styleConfig2.setReplacements(replacements);
                        }
                        AbstractC0994l1 build2 = RequestOuterClass.Request.newBuilder().setInit((RequestOuterClass.Init) RequestOuterClass.Init.newBuilder().setMetadata(r3).setPreferences((PreferencesOuterClass.Preferences) styleConfig2.build()).setState((StateOuterClass.State) StateOuterClass.State.newBuilder().build()).build()).build();
                        build2.getClass();
                        return build2;
                    }
                    ?? r132 = (MetadataOuterClass.Metadata) grpcRequestBuilder$buildInitRequest$1.L$3;
                    AbstractC3244b.m14748b(obj);
                    str = r132;
                }
                Iterable iterable = (List) obj;
                String str3 = str;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((DictionaryWordEntity) obj3).isTeamWord()) {
                        arrayList5.add(obj3);
                    } else {
                        arrayList6.add(obj3);
                    }
                }
                ArrayList arrayList7 = arrayList5;
                ArrayList arrayList8 = arrayList6;
                PreferencesOuterClass.StaticVocabulary.Builder newBuilder2 = PreferencesOuterClass.StaticVocabulary.newBuilder();
                ArrayList arrayList9 = new ArrayList(ok0.m17613p(arrayList8, 10));
                it = arrayList8.iterator();
                while (it.hasNext()) {
                    arrayList9.add(((DictionaryWordEntity) it.next()).getWord());
                }
                PreferencesOuterClass.StaticVocabulary.Builder addAllDictionaryPersonal = newBuilder2.addAllDictionaryPersonal(arrayList9);
                ArrayList arrayList10 = new ArrayList(ok0.m17613p(arrayList7, 10));
                it2 = arrayList7.iterator();
                while (it2.hasNext()) {
                    arrayList10.add(((DictionaryWordEntity) it2.next()).getWord());
                }
                staticVocabulary = (PreferencesOuterClass.StaticVocabulary) addAllDictionaryPersonal.addAllDictionaryTeam(arrayList10).build();
                ArrayList arrayList11 = new ArrayList();
                for (Object obj4 : iterable) {
                    String replacement5 = ((DictionaryWordEntity) obj4).getReplacement();
                    if (replacement5 != null && !StringsKt.m15169N(replacement5)) {
                        z = false;
                        if (z) {
                            arrayList11.add(obj4);
                        }
                    }
                    z = true;
                    if (z) {
                    }
                }
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                for (Object obj5 : arrayList11) {
                    if (((DictionaryWordEntity) obj5).isTeamWord()) {
                        arrayList12.add(obj5);
                    } else {
                        arrayList13.add(obj5);
                    }
                }
                ArrayList arrayList14 = arrayList12;
                ArrayList arrayList15 = arrayList13;
                SnippetsInteractor snippetsInteractor = this.snippetsInteractor;
                grpcRequestBuilder$buildInitRequest$1.L$0 = null;
                grpcRequestBuilder$buildInitRequest$1.L$1 = null;
                grpcRequestBuilder$buildInitRequest$1.L$2 = null;
                grpcRequestBuilder$buildInitRequest$1.L$3 = str3;
                grpcRequestBuilder$buildInitRequest$1.L$4 = null;
                grpcRequestBuilder$buildInitRequest$1.L$5 = null;
                grpcRequestBuilder$buildInitRequest$1.L$6 = null;
                grpcRequestBuilder$buildInitRequest$1.L$7 = staticVocabulary;
                grpcRequestBuilder$buildInitRequest$1.L$8 = arrayList14;
                grpcRequestBuilder$buildInitRequest$1.L$9 = arrayList15;
                grpcRequestBuilder$buildInitRequest$1.label = 2;
                snippetsForDictation = snippetsInteractor.getSnippetsForDictation(grpcRequestBuilder$buildInitRequest$1);
                if (snippetsForDictation != coroutineSingletons) {
                    r3 = str3;
                    list = arrayList15;
                    list2 = arrayList14;
                    obj = snippetsForDictation;
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList22 = new ArrayList();
                    while (r14.hasNext()) {
                    }
                    ArrayList<DictionaryWordEntity> arrayList32 = arrayList16;
                    ArrayList<DictionaryWordEntity> arrayList42 = arrayList22;
                    PreferencesOuterClass.Replacements.Builder newBuilder3 = PreferencesOuterClass.Replacements.newBuilder();
                    m19855a = um3.m19855a(ok0.m17613p(list, 10));
                    int i32 = 16;
                    if (m19855a < 16) {
                    }
                    linkedHashMap = new LinkedHashMap(m19855a);
                    it3 = list.iterator();
                    while (true) {
                        str2 = "";
                        if (it3.hasNext()) {
                        }
                        linkedHashMap.put(word, str2);
                    }
                    PreferencesOuterClass.Replacements.Builder putAllReplacementsPersonal2 = newBuilder3.putAllReplacementsPersonal(linkedHashMap);
                    m19855a2 = um3.m19855a(ok0.m17613p(list2, 10));
                    if (m19855a2 < 16) {
                    }
                    LinkedHashMap linkedHashMap22 = new LinkedHashMap(m19855a2);
                    while (r14.hasNext()) {
                    }
                    PreferencesOuterClass.Replacements.Builder putAllReplacementsTeam2 = putAllReplacementsPersonal2.putAllReplacementsTeam(linkedHashMap22);
                    m19855a3 = um3.m19855a(ok0.m17613p(arrayList42, 10));
                    if (m19855a3 < 16) {
                    }
                    LinkedHashMap linkedHashMap32 = new LinkedHashMap(m19855a3);
                    while (r14.hasNext()) {
                    }
                    PreferencesOuterClass.Replacements.Builder putAllSnippetsPersonal2 = putAllReplacementsTeam2.putAllSnippetsPersonal(linkedHashMap32);
                    m19855a4 = um3.m19855a(ok0.m17613p(arrayList32, 10));
                    if (m19855a4 < 16) {
                    }
                    LinkedHashMap linkedHashMap42 = new LinkedHashMap(i32);
                    while (r0.hasNext()) {
                    }
                    replacements = (PreferencesOuterClass.Replacements) putAllSnippetsPersonal2.putAllSnippetsTeam(linkedHashMap42).build();
                    PreferencesOuterClass.Preferences.Builder styleConfig22 = PreferencesOuterClass.Preferences.newBuilder().addAllLanguage(this.transcribeRepository.getPreferredLanguages()).setVocabulary(staticVocabulary).setStyleConfig(unspecifiedStyleConfig());
                    if (replacements != null) {
                    }
                    AbstractC0994l1 build22 = RequestOuterClass.Request.newBuilder().setInit((RequestOuterClass.Init) RequestOuterClass.Init.newBuilder().setMetadata(r3).setPreferences((PreferencesOuterClass.Preferences) styleConfig22.build()).setState((StateOuterClass.State) StateOuterClass.State.newBuilder().build()).build()).build();
                    build22.getClass();
                    return build22;
                }
                return coroutineSingletons;
            }
        }
        grpcRequestBuilder$buildInitRequest$1 = new GrpcRequestBuilder$buildInitRequest$1(this, nv0Var);
        Object obj6 = grpcRequestBuilder$buildInitRequest$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = grpcRequestBuilder$buildInitRequest$1.label;
        PreferencesOuterClass.Replacements replacements2 = null;
        if (i != 0) {
        }
        Iterable iterable2 = (List) obj6;
        String str32 = str;
        ArrayList arrayList52 = new ArrayList();
        ArrayList arrayList62 = new ArrayList();
        while (r9.hasNext()) {
        }
        ArrayList arrayList72 = arrayList52;
        ArrayList arrayList82 = arrayList62;
        PreferencesOuterClass.StaticVocabulary.Builder newBuilder22 = PreferencesOuterClass.StaticVocabulary.newBuilder();
        ArrayList arrayList92 = new ArrayList(ok0.m17613p(arrayList82, 10));
        it = arrayList82.iterator();
        while (it.hasNext()) {
        }
        PreferencesOuterClass.StaticVocabulary.Builder addAllDictionaryPersonal2 = newBuilder22.addAllDictionaryPersonal(arrayList92);
        ArrayList arrayList102 = new ArrayList(ok0.m17613p(arrayList72, 10));
        it2 = arrayList72.iterator();
        while (it2.hasNext()) {
        }
        staticVocabulary = (PreferencesOuterClass.StaticVocabulary) addAllDictionaryPersonal2.addAllDictionaryTeam(arrayList102).build();
        ArrayList arrayList112 = new ArrayList();
        while (r14.hasNext()) {
        }
        ArrayList arrayList122 = new ArrayList();
        ArrayList arrayList132 = new ArrayList();
        while (r5.hasNext()) {
        }
        ArrayList arrayList142 = arrayList122;
        ArrayList arrayList152 = arrayList132;
        SnippetsInteractor snippetsInteractor2 = this.snippetsInteractor;
        grpcRequestBuilder$buildInitRequest$1.L$0 = null;
        grpcRequestBuilder$buildInitRequest$1.L$1 = null;
        grpcRequestBuilder$buildInitRequest$1.L$2 = null;
        grpcRequestBuilder$buildInitRequest$1.L$3 = str32;
        grpcRequestBuilder$buildInitRequest$1.L$4 = null;
        grpcRequestBuilder$buildInitRequest$1.L$5 = null;
        grpcRequestBuilder$buildInitRequest$1.L$6 = null;
        grpcRequestBuilder$buildInitRequest$1.L$7 = staticVocabulary;
        grpcRequestBuilder$buildInitRequest$1.L$8 = arrayList142;
        grpcRequestBuilder$buildInitRequest$1.L$9 = arrayList152;
        grpcRequestBuilder$buildInitRequest$1.label = 2;
        snippetsForDictation = snippetsInteractor2.getSnippetsForDictation(grpcRequestBuilder$buildInitRequest$1);
        if (snippetsForDictation != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[LOOP:0: B:11:0x0051->B:13:0x0057, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildMetadata$Flow_App_shared(String str, nv0<? super dt3> nv0Var) {
        GrpcRequestBuilder$buildMetadata$1 grpcRequestBuilder$buildMetadata$1;
        int i;
        if (nv0Var instanceof GrpcRequestBuilder$buildMetadata$1) {
            grpcRequestBuilder$buildMetadata$1 = (GrpcRequestBuilder$buildMetadata$1) nv0Var;
            int i2 = grpcRequestBuilder$buildMetadata$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                grpcRequestBuilder$buildMetadata$1.label = i2 - Integer.MIN_VALUE;
                Object obj = grpcRequestBuilder$buildMetadata$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = grpcRequestBuilder$buildMetadata$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    AuthenticatorRepository authenticatorRepository = this.authRepository;
                    grpcRequestBuilder$buildMetadata$1.L$0 = null;
                    grpcRequestBuilder$buildMetadata$1.label = 1;
                    obj = authenticatorRepository.m5137l0(str, grpcRequestBuilder$buildMetadata$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                dt3 dt3Var = new dt3();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str2 = (String) entry.getKey();
                    dt3Var.m9633e(zs3.m21658a(str2, dt3.f16272d), (String) entry.getValue());
                }
                return dt3Var;
            }
        }
        grpcRequestBuilder$buildMetadata$1 = new GrpcRequestBuilder$buildMetadata$1(this, nv0Var);
        Object obj2 = grpcRequestBuilder$buildMetadata$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = grpcRequestBuilder$buildMetadata$1.label;
        if (i != 0) {
        }
        dt3 dt3Var2 = new dt3();
        while (r6.hasNext()) {
        }
        return dt3Var2;
    }

    public final RequestOuterClass.Request buildAudioRequest$Flow_App_shared(byte[] audioData) {
        audioData.getClass();
        return buildAudioRequest$Flow_App_shared(C3245a.m14794c(audioData));
    }
}

// ===== FILE: com/wispr/transcription/GrpcRequestBuilder_Factory.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.dictionary.DictionaryInteractor;
import com.wispr.data.snippets.SnippetsInteractor;
import com.wispr.data.styles.AppCategorizer;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.grpc.GrpcGeoProber;
import p000.xw4;

/* loaded from: classes3.dex */
public final class GrpcRequestBuilder_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 appCategorizerProvider;
    private final xw4 authRepositoryProvider;
    private final xw4 dictionaryInteractorProvider;
    private final xw4 grpcGeoProberProvider;
    private final xw4 snippetsInteractorProvider;
    private final xw4 stylesInteractorProvider;
    private final xw4 transcribeRepositoryProvider;

    private GrpcRequestBuilder_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8) {
        this.authRepositoryProvider = xw4Var;
        this.transcribeRepositoryProvider = xw4Var2;
        this.dictionaryInteractorProvider = xw4Var3;
        this.snippetsInteractorProvider = xw4Var4;
        this.stylesInteractorProvider = xw4Var5;
        this.appCategorizerProvider = xw4Var6;
        this.grpcGeoProberProvider = xw4Var7;
        this.analyticsInteractorProvider = xw4Var8;
    }

    public static GrpcRequestBuilder_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8) {
        return new GrpcRequestBuilder_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8);
    }

    public static GrpcRequestBuilder newInstance(AuthenticatorRepository authenticatorRepository, TranscribeRepository transcribeRepository, DictionaryInteractor dictionaryInteractor, SnippetsInteractor snippetsInteractor, StylesInteractor stylesInteractor, AppCategorizer appCategorizer, GrpcGeoProber grpcGeoProber, AnalyticsInteractor analyticsInteractor) {
        return new GrpcRequestBuilder(authenticatorRepository, transcribeRepository, dictionaryInteractor, snippetsInteractor, stylesInteractor, appCategorizer, grpcGeoProber, analyticsInteractor);
    }

    @Override // p000.yw4
    public GrpcRequestBuilder get() {
        return newInstance((AuthenticatorRepository) this.authRepositoryProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (DictionaryInteractor) this.dictionaryInteractorProvider.get(), (SnippetsInteractor) this.snippetsInteractorProvider.get(), (StylesInteractor) this.stylesInteractorProvider.get(), (AppCategorizer) this.appCategorizerProvider.get(), (GrpcGeoProber) this.grpcGeoProberProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/HeadSilenceTracker.java =====
package com.wispr.transcription;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0007J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/transcription/HeadSilenceTracker;", "", "sampleRate", "", "<init>", "(I)V", "silenceBytes", "", "resolved", "", "observe", "", "buffer", "", "bytesRead", "silenceMs", "carriesSignal", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HeadSilenceTracker {

    @Deprecated
    public static final int BYTES_PER_SAMPLE = 2;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double MEAN_SQUARE_THRESHOLD = 33856.0d;
    private boolean resolved;
    private final int sampleRate;
    private long silenceBytes;

    public HeadSilenceTracker(int i) {
        this.sampleRate = i;
    }

    private final boolean carriesSignal(byte[] buffer, int bytesRead) {
        int i = bytesRead / 2;
        if (i <= 0) {
            return false;
        }
        ByteBuffer order = ByteBuffer.wrap(buffer, 0, i * 2).order(ByteOrder.LITTLE_ENDIAN);
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            double d2 = order.getShort();
            d += d2 * d2;
        }
        return d / ((double) i) > 33856.0d;
    }

    public final void observe(byte[] buffer, int bytesRead) {
        buffer.getClass();
        if (this.resolved || bytesRead <= 0) {
            return;
        }
        if (carriesSignal(buffer, bytesRead)) {
            this.resolved = true;
        } else {
            this.silenceBytes += bytesRead;
        }
    }

    public final long silenceMs() {
        return (this.silenceBytes * 1000) / (this.sampleRate * 2);
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/HeadSilenceTracker$Companion;", "", "<init>", "()V", "BYTES_PER_SAMPLE", "", "MEAN_SQUARE_THRESHOLD", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/transcription/HeartbeatMonitor$start$1$beat$1.java =====
package com.wispr.transcription;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlinx/coroutines/channels/ChannelResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.HeartbeatMonitor$start$1$beat$1", m19201f = "HeartbeatMonitor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HeartbeatMonitor$start$1$beat$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super ChannelResult<? extends Unit>>, Object> {
    int label;
    final /* synthetic */ HeartbeatMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartbeatMonitor$start$1$beat$1(HeartbeatMonitor heartbeatMonitor, nv0<? super HeartbeatMonitor$start$1$beat$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = heartbeatMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new HeartbeatMonitor$start$1$beat$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super ChannelResult<Unit>> nv0Var) {
        return ((HeartbeatMonitor$start$1$beat$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Object mo15409h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            channel = this.this$0.beats;
            this.label = 1;
            mo15409h = channel.mo15409h(this);
            if (mo15409h == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            mo15409h = ((ChannelResult) obj).f28729a;
        }
        return ChannelResult.m15429a(mo15409h);
    }
}

// ===== FILE: com/wispr/transcription/HeartbeatMonitor$start$1.java =====
package com.wispr.transcription;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.HeartbeatMonitor$start$1", m19201f = "HeartbeatMonitor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HeartbeatMonitor$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ HeartbeatMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartbeatMonitor$start$1(HeartbeatMonitor heartbeatMonitor, nv0<? super HeartbeatMonitor$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = heartbeatMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new HeartbeatMonitor$start$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((HeartbeatMonitor$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f27361d
            int r1 = r11.label
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L17
            if (r1 != r4) goto L11
            int r1 = r11.I$1
            kotlin.AbstractC3244b.m14748b(r12)
            goto L36
        L11:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.ra0.m18551p(r11)
            return r2
        L17:
            kotlin.AbstractC3244b.m14748b(r12)
            r12 = r3
            r1 = r12
        L1c:
            com.wispr.transcription.HeartbeatMonitor r5 = r11.this$0
            long r5 = com.wispr.transcription.HeartbeatMonitor.access$currentTimeoutMs(r5, r12)
            com.wispr.transcription.HeartbeatMonitor$start$1$beat$1 r7 = new com.wispr.transcription.HeartbeatMonitor$start$1$beat$1
            com.wispr.transcription.HeartbeatMonitor r8 = r11.this$0
            r7.<init>(r8, r2)
            r11.I$0 = r12
            r11.I$1 = r1
            r11.label = r4
            java.lang.Object r12 = kotlinx.coroutines.TimeoutKt.m15383c(r5, r7, r11)
            if (r12 != r0) goto L36
            return r0
        L36:
            kotlinx.coroutines.channels.ChannelResult r12 = (kotlinx.coroutines.channels.ChannelResult) r12
            if (r12 == 0) goto L43
            java.lang.Object r5 = r12.f28729a
            boolean r5 = r5 instanceof kotlinx.coroutines.channels.ChannelResult.Closed
            if (r5 != r4) goto L43
            kotlin.Unit r11 = kotlin.Unit.f27308a
            return r11
        L43:
            com.wispr.transcription.HeartbeatMonitor r5 = r11.this$0
            if (r12 != 0) goto L62
            java.util.concurrent.atomic.AtomicBoolean r12 = com.wispr.transcription.HeartbeatMonitor.access$getCommitted$p(r5)
            boolean r12 = r12.get()
            com.wispr.transcription.HeartbeatMonitor r5 = r11.this$0
            if (r12 == 0) goto L5b
            com.wispr.transcription.StreamStallReason r11 = com.wispr.transcription.StreamStallReason.HEARTBEAT_TIMEOUT
            com.wispr.transcription.HeartbeatMonitor.access$report(r5, r11)
            kotlin.Unit r11 = kotlin.Unit.f27308a
            return r11
        L5b:
            com.wispr.transcription.StreamStallReason r12 = com.wispr.transcription.StreamStallReason.HEARTBEAT_TIMEOUT
            com.wispr.transcription.HeartbeatMonitor.access$degrade(r5, r12)
        L60:
            r12 = r4
            goto L1c
        L62:
            java.util.concurrent.atomic.AtomicBoolean r12 = com.wispr.transcription.HeartbeatMonitor.access$getCommitted$p(r5)
            boolean r12 = r12.get()
            if (r12 != 0) goto L60
            com.wispr.transcription.HeartbeatMonitor r12 = r11.this$0
            java.util.concurrent.atomic.AtomicLong r12 = com.wispr.transcription.HeartbeatMonitor.access$getReceivedAudioMillis$p(r12)
            long r5 = r12.get()
            com.wispr.transcription.HeartbeatMonitor r12 = r11.this$0
            java.util.concurrent.atomic.AtomicLong r12 = com.wispr.transcription.HeartbeatMonitor.access$getSentAudioMillis$p(r12)
            long r7 = r12.get()
            long r7 = r7 - r5
            r9 = 0
            int r12 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r12 <= 0) goto La9
            com.wispr.transcription.HeartbeatMonitor r12 = r11.this$0
            com.wispr.data.experiment.DictationReliabilityConfig r12 = com.wispr.transcription.HeartbeatMonitor.access$getConfig$p(r12)
            double r5 = r12.getMaxServerAudioLagSeconds()
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r5 = r5 * r9
            long r5 = (long) r5
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 <= 0) goto La9
            int r1 = r1 + 1
            r12 = 2
            if (r1 < r12) goto L60
            com.wispr.transcription.HeartbeatMonitor r12 = r11.this$0
            com.wispr.transcription.StreamStallReason r5 = com.wispr.transcription.StreamStallReason.SERVER_AUDIO_LAG
            com.wispr.transcription.HeartbeatMonitor.access$degrade(r12, r5)
            goto L60
        La9:
            r1 = r3
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.transcription.HeartbeatMonitor$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

// ===== FILE: com/wispr/transcription/HeartbeatMonitor.java =====
package com.wispr.transcription;

import com.wispr.data.experiment.DictationReliabilityConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import p000.db0;

@Metadata(m14735d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010#\u001a\u00020\u0007J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0006H\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m14736d2 = {"Lcom/wispr/transcription/HeartbeatMonitor;", "", "config", "Lcom/wispr/data/experiment/DictationReliabilityConfig;", "onStall", "Lkotlin/Function1;", "Lcom/wispr/transcription/StreamStallReason;", "", "onDegraded", "<init>", "(Lcom/wispr/data/experiment/DictationReliabilityConfig;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "beats", "Lkotlinx/coroutines/channels/Channel;", "sentAudioMillis", "Ljava/util/concurrent/atomic/AtomicLong;", "receivedAudioMillis", "committed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stallReported", "degradedReported", "job", "Lkotlinx/coroutines/Job;", "start", "scope", "Lkotlinx/coroutines/CoroutineScope;", "currentTimeoutMs", "", "seenFirstBeat", "", "onAudioSent", "durationMillis", "onHeartbeat", "audioReceivedSeconds", "", "onCommitSent", "stop", "report", "reason", "degrade", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HeartbeatMonitor {
    public static final int LAG_STRIKES_TO_DEGRADE = 2;
    private final Channel<Unit> beats;
    private final AtomicBoolean committed;
    private final DictationReliabilityConfig config;
    private final AtomicBoolean degradedReported;
    private Job job;
    private final Function1<StreamStallReason, Unit> onDegraded;
    private final Function1<StreamStallReason, Unit> onStall;
    private final AtomicLong receivedAudioMillis;
    private final AtomicLong sentAudioMillis;
    private final AtomicBoolean stallReported;

    /* JADX WARN: Multi-variable type inference failed */
    public HeartbeatMonitor(DictationReliabilityConfig dictationReliabilityConfig, Function1<? super StreamStallReason, Unit> function1, Function1<? super StreamStallReason, Unit> function12) {
        dictationReliabilityConfig.getClass();
        function1.getClass();
        function12.getClass();
        this.config = dictationReliabilityConfig;
        this.onStall = function1;
        this.onDegraded = function12;
        this.beats = ChannelKt.m15428a(-1, 6, null);
        this.sentAudioMillis = new AtomicLong(0L);
        this.receivedAudioMillis = new AtomicLong(0L);
        this.committed = new AtomicBoolean(false);
        this.stallReported = new AtomicBoolean(false);
        this.degradedReported = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentTimeoutMs(boolean seenFirstBeat) {
        if (this.committed.get()) {
            return this.config.getPostCommitHeartbeatTimeoutMs();
        }
        DictationReliabilityConfig dictationReliabilityConfig = this.config;
        return !seenFirstBeat ? dictationReliabilityConfig.getFirstHeartbeatTimeoutMs() : dictationReliabilityConfig.getHeartbeatTimeoutMs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void degrade(StreamStallReason reason) {
        if (this.degradedReported.compareAndSet(false, true)) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("HeartbeatMonitor: stream degraded before commit (", reason.getKey(), "), keeping it"), (Throwable) null, 4, (Object) null);
            this.onDegraded.invoke(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report(StreamStallReason reason) {
        if (this.stallReported.compareAndSet(false, true)) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("HeartbeatMonitor: stream stalled after commit (", reason.getKey(), "), abandoning for fallback"), (Throwable) null, 4, (Object) null);
            this.onStall.invoke(reason);
        }
    }

    public final void onAudioSent(long durationMillis) {
        this.sentAudioMillis.addAndGet(durationMillis);
    }

    public final void onCommitSent() {
        this.committed.set(true);
        this.beats.mo12711d(Unit.f27308a);
    }

    public final void onHeartbeat(float audioReceivedSeconds) {
        this.receivedAudioMillis.set((long) (audioReceivedSeconds * 1000.0f));
        this.beats.mo12711d(Unit.f27308a);
    }

    public final void start(CoroutineScope scope) {
        scope.getClass();
        this.job = BuildersKt.m15240d(scope, null, null, new HeartbeatMonitor$start$1(this, null), 3);
    }

    public final void stop() {
        this.stallReported.set(true);
        this.degradedReported.set(true);
        Job job = this.job;
        if (job != null) {
            job.mo15328e(null);
        }
        this.job = null;
        this.beats.mo12713k(null);
    }
}

// ===== FILE: com/wispr/transcription/InstantStartGate.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0010¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/transcription/InstantStartGate;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "resolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "invalidate", "", "peek", "Lcom/wispr/analytics/MultivariateArm;", "expose", AuthSignalTelemetry.C1705a.ARM, "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class InstantStartGate {
    private final MultivariateArmResolver resolver;

    public InstantStartGate(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.resolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidDictationInstantStart.getKey(), analyticsInteractor, null, null, 12, null);
    }

    public final void expose(MultivariateArm arm) {
        arm.getClass();
        this.resolver.expose(arm);
    }

    public final void invalidate() {
        this.resolver.invalidate();
    }

    public final MultivariateArm peek() {
        return this.resolver.peek();
    }
}

// ===== FILE: com/wispr/transcription/InstantStartGate_Factory.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class InstantStartGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private InstantStartGate_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static InstantStartGate_Factory create(xw4 xw4Var) {
        return new InstantStartGate_Factory(xw4Var);
    }

    public static InstantStartGate newInstance(AnalyticsInteractor analyticsInteractor) {
        return new InstantStartGate(analyticsInteractor);
    }

    @Override // p000.yw4
    public InstantStartGate get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/LatencyTracker.java =====
package com.wispr.transcription;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\r\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/LatencyTracker;", "", "<init>", "()V", "markedNanoTime", "Ljava/util/concurrent/atomic/AtomicLong;", "mark", "", "elapsedMsAndReset", "", "()Ljava/lang/Double;", "reset", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LatencyTracker {
    private final AtomicLong markedNanoTime = new AtomicLong(0);

    public final Double elapsedMsAndReset() {
        if (this.markedNanoTime.getAndSet(0L) == 0) {
            return null;
        }
        return Double.valueOf(Math.round(((System.nanoTime() - r2) / 1000000.0d) * 10.0d) / 10.0d);
    }

    public final void mark() {
        this.markedNanoTime.set(System.nanoTime());
    }

    public final void reset() {
        this.markedNanoTime.set(0L);
    }
}

// ===== FILE: com/wispr/transcription/MobileWordsSnapshot.java =====
package com.wispr.transcription;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/transcription/MobileWordsSnapshot;", "", "serverTotal", "", AudioAfterCommit.SPLIT_PENDING, "serverAtMillis", "", "generation", "<init>", "(Ljava/lang/Integer;IJI)V", "getServerTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPending", "()I", "getServerAtMillis", "()J", "getGeneration", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;IJI)Lcom/wispr/transcription/MobileWordsSnapshot;", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MobileWordsSnapshot {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MobileWordsSnapshot EMPTY = new MobileWordsSnapshot(null, 0, 0, 0);
    private final int generation;
    private final int pending;
    private final long serverAtMillis;
    private final Integer serverTotal;

    public MobileWordsSnapshot(Integer num, int i, long j, int i2) {
        this.serverTotal = num;
        this.pending = i;
        this.serverAtMillis = j;
        this.generation = i2;
    }

    public static /* synthetic */ MobileWordsSnapshot copy$default(MobileWordsSnapshot mobileWordsSnapshot, Integer num, int i, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = mobileWordsSnapshot.serverTotal;
        }
        if ((i3 & 2) != 0) {
            i = mobileWordsSnapshot.pending;
        }
        if ((i3 & 4) != 0) {
            j = mobileWordsSnapshot.serverAtMillis;
        }
        if ((i3 & 8) != 0) {
            i2 = mobileWordsSnapshot.generation;
        }
        int i4 = i2;
        return mobileWordsSnapshot.copy(num, i, j, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getServerTotal() {
        return this.serverTotal;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPending() {
        return this.pending;
    }

    /* renamed from: component3, reason: from getter */
    public final long getServerAtMillis() {
        return this.serverAtMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final int getGeneration() {
        return this.generation;
    }

    public final MobileWordsSnapshot copy(Integer serverTotal, int pending, long serverAtMillis, int generation) {
        return new MobileWordsSnapshot(serverTotal, pending, serverAtMillis, generation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileWordsSnapshot)) {
            return false;
        }
        MobileWordsSnapshot mobileWordsSnapshot = (MobileWordsSnapshot) other;
        return Intrinsics.m14858c(this.serverTotal, mobileWordsSnapshot.serverTotal) && this.pending == mobileWordsSnapshot.pending && this.serverAtMillis == mobileWordsSnapshot.serverAtMillis && this.generation == mobileWordsSnapshot.generation;
    }

    public final int getGeneration() {
        return this.generation;
    }

    public final int getPending() {
        return this.pending;
    }

    public final long getServerAtMillis() {
        return this.serverAtMillis;
    }

    public final Integer getServerTotal() {
        return this.serverTotal;
    }

    public int hashCode() {
        Integer num = this.serverTotal;
        return Integer.hashCode(this.generation) + sx2.m19170b(sx2.m19169a(this.pending, (num == null ? 0 : num.hashCode()) * 31, 31), 31, this.serverAtMillis);
    }

    public String toString() {
        return "MobileWordsSnapshot(serverTotal=" + this.serverTotal + ", pending=" + this.pending + ", serverAtMillis=" + this.serverAtMillis + ", generation=" + this.generation + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/transcription/MobileWordsSnapshot$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/wispr/transcription/MobileWordsSnapshot;", "getEMPTY", "()Lcom/wispr/transcription/MobileWordsSnapshot;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MobileWordsSnapshot getEMPTY() {
            return MobileWordsSnapshot.EMPTY;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/transcription/RecordingOwnership.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/transcription/RecordingOwnership;", "", "generation", "", "filePath", "", "finalFilePath", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getGeneration", "()J", "getFilePath", "()Ljava/lang/String;", "getFinalFilePath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RecordingOwnership {
    private final String filePath;
    private final String finalFilePath;
    private final long generation;

    public RecordingOwnership(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.generation = j;
        this.filePath = str;
        this.finalFilePath = str2;
    }

    public static /* synthetic */ RecordingOwnership copy$default(RecordingOwnership recordingOwnership, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = recordingOwnership.generation;
        }
        if ((i & 2) != 0) {
            str = recordingOwnership.filePath;
        }
        if ((i & 4) != 0) {
            str2 = recordingOwnership.finalFilePath;
        }
        return recordingOwnership.copy(j, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFinalFilePath() {
        return this.finalFilePath;
    }

    public final RecordingOwnership copy(long generation, String filePath, String finalFilePath) {
        filePath.getClass();
        finalFilePath.getClass();
        return new RecordingOwnership(generation, filePath, finalFilePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingOwnership)) {
            return false;
        }
        RecordingOwnership recordingOwnership = (RecordingOwnership) other;
        return this.generation == recordingOwnership.generation && Intrinsics.m14858c(this.filePath, recordingOwnership.filePath) && Intrinsics.m14858c(this.finalFilePath, recordingOwnership.finalFilePath);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFinalFilePath() {
        return this.finalFilePath;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public int hashCode() {
        return this.finalFilePath.hashCode() + xp5.m20974f(Long.hashCode(this.generation) * 31, this.filePath, 31);
    }

    public String toString() {
        long j = this.generation;
        String str = this.filePath;
        String str2 = this.finalFilePath;
        StringBuilder sb = new StringBuilder("RecordingOwnership(generation=");
        sb.append(j);
        sb.append(", filePath=");
        sb.append(str);
        return AbstractC2387g.m11486h(sb, ", finalFilePath=", str2, ")");
    }
}

// ===== FILE: com/wispr/transcription/RecordingStats.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.y13;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJj\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001c¨\u00060"}, m14736d2 = {"Lcom/wispr/transcription/RecordingStats;", "", "armTag", "", "tailDroppedBytes", "", "recordedBytes", "", "unsentBytes", "postStopQueuedBytes", "headSilenceMs", "micLiveAtMs", "lastAudioAtMs", "stopRequestedAtMs", "<init>", "(Ljava/lang/String;IJJJJJJLjava/lang/Long;)V", "getArmTag", "()Ljava/lang/String;", "getTailDroppedBytes", "()I", "getRecordedBytes", "()J", "getUnsentBytes", "getPostStopQueuedBytes", "getHeadSilenceMs", "getMicLiveAtMs", "getLastAudioAtMs", "getStopRequestedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "captureWallMs", "getCaptureWallMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;IJJJJJJLjava/lang/Long;)Lcom/wispr/transcription/RecordingStats;", "equals", "", "other", "hashCode", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RecordingStats {
    private final String armTag;
    private final long headSilenceMs;
    private final long lastAudioAtMs;
    private final long micLiveAtMs;
    private final long postStopQueuedBytes;
    private final long recordedBytes;
    private final Long stopRequestedAtMs;
    private final int tailDroppedBytes;
    private final long unsentBytes;

    public /* synthetic */ RecordingStats(String str, int i, long j, long j2, long j3, long j4, long j5, long j6, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, j, j2, j3, j4, j5, j6, (i2 & y13.f42929j) != 0 ? null : l);
    }

    /* renamed from: component1, reason: from getter */
    public final String getArmTag() {
        return this.armTag;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTailDroppedBytes() {
        return this.tailDroppedBytes;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRecordedBytes() {
        return this.recordedBytes;
    }

    /* renamed from: component4, reason: from getter */
    public final long getUnsentBytes() {
        return this.unsentBytes;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPostStopQueuedBytes() {
        return this.postStopQueuedBytes;
    }

    /* renamed from: component6, reason: from getter */
    public final long getHeadSilenceMs() {
        return this.headSilenceMs;
    }

    /* renamed from: component7, reason: from getter */
    public final long getMicLiveAtMs() {
        return this.micLiveAtMs;
    }

    /* renamed from: component8, reason: from getter */
    public final long getLastAudioAtMs() {
        return this.lastAudioAtMs;
    }

    /* renamed from: component9, reason: from getter */
    public final Long getStopRequestedAtMs() {
        return this.stopRequestedAtMs;
    }

    public final RecordingStats copy(String armTag, int tailDroppedBytes, long recordedBytes, long unsentBytes, long postStopQueuedBytes, long headSilenceMs, long micLiveAtMs, long lastAudioAtMs, Long stopRequestedAtMs) {
        armTag.getClass();
        return new RecordingStats(armTag, tailDroppedBytes, recordedBytes, unsentBytes, postStopQueuedBytes, headSilenceMs, micLiveAtMs, lastAudioAtMs, stopRequestedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingStats)) {
            return false;
        }
        RecordingStats recordingStats = (RecordingStats) other;
        return Intrinsics.m14858c(this.armTag, recordingStats.armTag) && this.tailDroppedBytes == recordingStats.tailDroppedBytes && this.recordedBytes == recordingStats.recordedBytes && this.unsentBytes == recordingStats.unsentBytes && this.postStopQueuedBytes == recordingStats.postStopQueuedBytes && this.headSilenceMs == recordingStats.headSilenceMs && this.micLiveAtMs == recordingStats.micLiveAtMs && this.lastAudioAtMs == recordingStats.lastAudioAtMs && Intrinsics.m14858c(this.stopRequestedAtMs, recordingStats.stopRequestedAtMs);
    }

    public final String getArmTag() {
        return this.armTag;
    }

    public final Long getCaptureWallMs() {
        Long l = this.stopRequestedAtMs;
        if (l == null) {
            return null;
        }
        long max = Math.max(l.longValue(), this.lastAudioAtMs) - this.micLiveAtMs;
        if (max < 0) {
            max = 0;
        }
        return Long.valueOf(max);
    }

    public final long getHeadSilenceMs() {
        return this.headSilenceMs;
    }

    public final long getLastAudioAtMs() {
        return this.lastAudioAtMs;
    }

    public final long getMicLiveAtMs() {
        return this.micLiveAtMs;
    }

    public final long getPostStopQueuedBytes() {
        return this.postStopQueuedBytes;
    }

    public final long getRecordedBytes() {
        return this.recordedBytes;
    }

    public final Long getStopRequestedAtMs() {
        return this.stopRequestedAtMs;
    }

    public final int getTailDroppedBytes() {
        return this.tailDroppedBytes;
    }

    public final long getUnsentBytes() {
        return this.unsentBytes;
    }

    public int hashCode() {
        int m19170b = sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19169a(this.tailDroppedBytes, this.armTag.hashCode() * 31, 31), 31, this.recordedBytes), 31, this.unsentBytes), 31, this.postStopQueuedBytes), 31, this.headSilenceMs), 31, this.micLiveAtMs), 31, this.lastAudioAtMs);
        Long l = this.stopRequestedAtMs;
        return m19170b + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        String str = this.armTag;
        int i = this.tailDroppedBytes;
        long j = this.recordedBytes;
        long j2 = this.unsentBytes;
        long j3 = this.postStopQueuedBytes;
        long j4 = this.headSilenceMs;
        long j5 = this.micLiveAtMs;
        long j6 = this.lastAudioAtMs;
        Long l = this.stopRequestedAtMs;
        StringBuilder m19190v = sx2.m19190v(i, "RecordingStats(armTag=", str, ", tailDroppedBytes=", ", recordedBytes=");
        m19190v.append(j);
        AbstractC2387g.m11477C(m19190v, ", unsentBytes=", j2, ", postStopQueuedBytes=");
        m19190v.append(j3);
        AbstractC2387g.m11477C(m19190v, ", headSilenceMs=", j4, ", micLiveAtMs=");
        m19190v.append(j5);
        AbstractC2387g.m11477C(m19190v, ", lastAudioAtMs=", j6, ", stopRequestedAtMs=");
        m19190v.append(l);
        m19190v.append(")");
        return m19190v.toString();
    }

    public RecordingStats(String str, int i, long j, long j2, long j3, long j4, long j5, long j6, Long l) {
        str.getClass();
        this.armTag = str;
        this.tailDroppedBytes = i;
        this.recordedBytes = j;
        this.unsentBytes = j2;
        this.postStopQueuedBytes = j3;
        this.headSilenceMs = j4;
        this.micLiveAtMs = j5;
        this.lastAudioAtMs = j6;
        this.stopRequestedAtMs = l;
    }
}

// ===== FILE: com/wispr/transcription/SignInGate.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0010¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/transcription/SignInGate;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "resolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "invalidate", "", "peek", "Lcom/wispr/analytics/MultivariateArm;", "expose", AuthSignalTelemetry.C1705a.ARM, "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SignInGate {
    private final MultivariateArmResolver resolver;

    public SignInGate(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.resolver = new MultivariateArmResolver(RemoteConfigKeys.AndroidDictationSignInGate.getKey(), analyticsInteractor, null, null, 12, null);
    }

    public final void expose(MultivariateArm arm) {
        arm.getClass();
        this.resolver.expose(arm);
    }

    public final void invalidate() {
        this.resolver.invalidate();
    }

    public final MultivariateArm peek() {
        return this.resolver.peek();
    }
}

// ===== FILE: com/wispr/transcription/SignInGate_Factory.java =====
package com.wispr.transcription;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SignInGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private SignInGate_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static SignInGate_Factory create(xw4 xw4Var) {
        return new SignInGate_Factory(xw4Var);
    }

    public static SignInGate newInstance(AnalyticsInteractor analyticsInteractor) {
        return new SignInGate(analyticsInteractor);
    }

    @Override // p000.yw4
    public SignInGate get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/StorageError.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/transcription/StorageError;", "", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "StorageFull", "Lcom/wispr/transcription/StorageError$StorageFull;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class StorageError {
    private final String message;

    private StorageError(String str) {
        this.message = str;
    }

    public String getMessage() {
        return this.message;
    }

    public /* synthetic */ StorageError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/transcription/StorageError$StorageFull;", "Lcom/wispr/transcription/StorageError;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StorageFull extends StorageError {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StorageFull(String str) {
            super(str, null);
            str.getClass();
            this.message = str;
        }

        public static /* synthetic */ StorageFull copy$default(StorageFull storageFull, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storageFull.message;
            }
            return storageFull.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final StorageFull copy(String message) {
            message.getClass();
            return new StorageFull(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StorageFull) && Intrinsics.m14858c(this.message, ((StorageFull) other).message);
        }

        @Override // com.wispr.transcription.StorageError
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("StorageFull(message=", this.message, ")");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StorageFull() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ StorageFull(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "Storage is full. Wispr Flow cannot continue to work." : str);
        }
    }
}

// ===== FILE: com/wispr/transcription/StreamStallReason.java =====
package com.wispr.transcription;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/transcription/StreamStallReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "HEARTBEAT_TIMEOUT", "SERVER_AUDIO_LAG", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StreamStallReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ StreamStallReason[] $VALUES;
    public static final StreamStallReason HEARTBEAT_TIMEOUT = new StreamStallReason("HEARTBEAT_TIMEOUT", 0, "heartbeat_timeout");
    public static final StreamStallReason SERVER_AUDIO_LAG = new StreamStallReason("SERVER_AUDIO_LAG", 1, "server_audio_lag");
    private final String key;

    private static final /* synthetic */ StreamStallReason[] $values() {
        return new StreamStallReason[]{HEARTBEAT_TIMEOUT, SERVER_AUDIO_LAG};
    }

    static {
        StreamStallReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private StreamStallReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static StreamStallReason valueOf(String str) {
        return (StreamStallReason) Enum.valueOf(StreamStallReason.class, str);
    }

    public static StreamStallReason[] values() {
        return (StreamStallReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$connect$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1580}, m19203m = "connect", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$connect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$connect$1(TranscribeGrpcInteractor transcribeGrpcInteractor, nv0<? super TranscribeGrpcInteractor$connect$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeGrpcInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connect(null, null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$connect$2$installed$1$2.java =====
package com.wispr.transcription;

import flow_api.p014v1.RequestOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.Channel;
import p000.dt3;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$2", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {768}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$connect$2$installed$1$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ DictationReliabilitySnapshot $reliabilitySnapshot;
    final /* synthetic */ Deferred<Pair<dt3, RequestOuterClass.Request>> $sessionPrefetch;
    final /* synthetic */ Channel<byte[]> $sessionQueue;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$connect$2$installed$1$2(TranscribeGrpcInteractor transcribeGrpcInteractor, long j, Channel<byte[]> channel, Deferred<Pair<dt3, RequestOuterClass.Request>> deferred, DictationReliabilitySnapshot dictationReliabilitySnapshot, nv0<? super TranscribeGrpcInteractor$connect$2$installed$1$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeGrpcInteractor;
        this.$generation = j;
        this.$sessionQueue = channel;
        this.$sessionPrefetch = deferred;
        this.$reliabilitySnapshot = dictationReliabilitySnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new TranscribeGrpcInteractor$connect$2$installed$1$2(this.this$0, this.$generation, this.$sessionQueue, this.$sessionPrefetch, this.$reliabilitySnapshot, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeGrpcInteractor$connect$2$installed$1$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object runStreamPipeline;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscribeGrpcInteractor transcribeGrpcInteractor = this.this$0;
            long j = this.$generation;
            Channel<byte[]> channel = this.$sessionQueue;
            Deferred<Pair<dt3, RequestOuterClass.Request>> deferred = this.$sessionPrefetch;
            DictationReliabilitySnapshot dictationReliabilitySnapshot = this.$reliabilitySnapshot;
            this.label = 1;
            runStreamPipeline = transcribeGrpcInteractor.runStreamPipeline(j, channel, deferred, dictationReliabilitySnapshot, this);
            if (runStreamPipeline == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1.java =====
package com.wispr.transcription;

import com.wispr.grpc.GrpcGeoProber;
import flow_api.p014v1.RequestOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.dt3;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Pair;", "Ldt3;", "Lflow_api/v1/RequestOuterClass$Request;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {748, 748}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Pair<? extends dt3, ? extends RequestOuterClass.Request>>, Object> {
    final /* synthetic */ String $transcriptionId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1(TranscribeGrpcInteractor transcribeGrpcInteractor, String str, nv0<? super TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeGrpcInteractor;
        this.$transcriptionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1 transcribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1 = new TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1(this.this$0, this.$transcriptionId, nv0Var);
        transcribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1.L$0 = obj;
        return transcribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Pair<dt3, RequestOuterClass.Request>> nv0Var) {
        return ((TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (r10 == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        GrpcGeoProber grpcGeoProber;
        Deferred m15238b;
        Object obj2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            grpcGeoProber = this.this$0.grpcGeoProber;
            Deferred m15238b2 = BuildersKt.m15238b(coroutineScope, null, new C1962x51eadde7(this.this$0, grpcGeoProber.getBestModelId(), null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new C1961xd35e4261(this.this$0, this.$transcriptionId, null), 3);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = m15238b;
            this.label = 1;
            obj = m15238b2.mo15278q0(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.L$4;
                AbstractC3244b.m14748b(obj);
                return new Pair(obj2, obj);
            }
            m15238b = (Deferred) this.L$3;
            AbstractC3244b.m14748b(obj);
        }
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = obj;
        this.label = 2;
        Object mo15278q0 = m15238b.mo15278q0(this);
        if (mo15278q0 != coroutineSingletons) {
            obj2 = obj;
            obj = mo15278q0;
            return new Pair(obj2, obj);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$getPrefetchedData$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1336, 1342, 1342}, m19203m = "getPrefetchedData", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$getPrefetchedData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$getPrefetchedData$1(TranscribeGrpcInteractor transcribeGrpcInteractor, nv0<? super TranscribeGrpcInteractor$getPrefetchedData$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeGrpcInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object prefetchedData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        prefetchedData = this.this$0.getPrefetchedData(null, null, this);
        return prefetchedData;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$runStreamPipeline$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1092, 1275, 1277, 1286, 1297, 1303}, m19203m = "runStreamPipeline", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$runStreamPipeline$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$runStreamPipeline$1(TranscribeGrpcInteractor transcribeGrpcInteractor, nv0<? super TranscribeGrpcInteractor$runStreamPipeline$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeGrpcInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object runStreamPipeline;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runStreamPipeline = this.this$0.runStreamPipeline(0L, null, null, null, this);
        return runStreamPipeline;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$runStreamPipeline$task$1.java =====
package com.wispr.transcription;

import com.wispr.grpc.GrpcGeoProber;
import com.wispr.transcription.TranscribeGrpcInteractor;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.RequestOuterClass;
import flow_api.p014v1.ResponseOuterClass;
import flow_api.p014v1.TranscriptionServiceGrpcKt;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.dt3;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.yk3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$runStreamPipeline$task$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1133}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$runStreamPipeline$task$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ dt3 $metadata;
    final /* synthetic */ HeartbeatMonitor $monitor;
    final /* synthetic */ Channel<RequestOuterClass.Request> $requestFlow;
    final /* synthetic */ TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub $stub;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$runStreamPipeline$task$1(TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub transcriptionServiceCoroutineStub, Channel<RequestOuterClass.Request> channel, dt3 dt3Var, TranscribeGrpcInteractor transcribeGrpcInteractor, long j, HeartbeatMonitor heartbeatMonitor, nv0<? super TranscribeGrpcInteractor$runStreamPipeline$task$1> nv0Var) {
        super(2, nv0Var);
        this.$stub = transcriptionServiceCoroutineStub;
        this.$requestFlow = channel;
        this.$metadata = dt3Var;
        this.this$0 = transcribeGrpcInteractor;
        this.$generation = j;
        this.$monitor = heartbeatMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeGrpcInteractor$runStreamPipeline$task$1 transcribeGrpcInteractor$runStreamPipeline$task$1 = new TranscribeGrpcInteractor$runStreamPipeline$task$1(this.$stub, this.$requestFlow, this.$metadata, this.this$0, this.$generation, this.$monitor, nv0Var);
        transcribeGrpcInteractor$runStreamPipeline$task$1.L$0 = obj;
        return transcribeGrpcInteractor$runStreamPipeline$task$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeGrpcInteractor$runStreamPipeline$task$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrpcGeoProber grpcGeoProber;
        Object obj2;
        TranscribeGrpcInteractor transcribeGrpcInteractor;
        long j;
        AtomicLong atomicLong;
        AtomicLong atomicLong2;
        Job job;
        Object obj3;
        HeartbeatMonitor heartbeatMonitor;
        yk3 yk3Var;
        MutableStateFlow mutableStateFlow;
        Channel channel;
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Flow<ResponseOuterClass.Response> transcribeStream = this.$stub.transcribeStream(FlowKt.m15452D(this.$requestFlow), this.$metadata);
                final HeartbeatMonitor heartbeatMonitor2 = this.$monitor;
                final TranscribeGrpcInteractor transcribeGrpcInteractor2 = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.transcription.TranscribeGrpcInteractor$runStreamPipeline$task$1.1
                    public final Object emit(ResponseOuterClass.Response response, nv0<? super Unit> nv0Var) {
                        TranscribeGrpcStreamResponse convertResponse;
                        Channel channel2;
                        Object mo12712j;
                        if (response.hasHeartbeat() && !response.hasResult()) {
                            HeartbeatMonitor heartbeatMonitor3 = HeartbeatMonitor.this;
                            if (heartbeatMonitor3 != null) {
                                heartbeatMonitor3.onHeartbeat(response.getHeartbeat().getAudioReceivedSeconds());
                            }
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: server heartbeat: commit_ack=" + response.getHeartbeat().getCommitAck() + " audio_received=" + response.getHeartbeat().getAudioReceivedSeconds() + "s");
                            return Unit.f27308a;
                        }
                        convertResponse = transcribeGrpcInteractor2.convertResponse(response);
                        String tag = KotlinExtensionKt.tag(coroutineScope);
                        String plainText = convertResponse.getPlainText();
                        Integer num = plainText != null ? new Integer(plainText.length()) : null;
                        boolean z = convertResponse.getAudioDurationSeconds() != null;
                        FlowLoggerKt.logd(tag, "GrpcStreamingClient: transcription response: text_length=" + num + " final=" + z + " audio_duration=" + convertResponse.getAudioDurationSeconds());
                        channel2 = transcribeGrpcInteractor2._responseChannel;
                        return (channel2 == null || (mo12712j = channel2.mo12712j(nv0Var, convertResponse)) != CoroutineSingletons.f27361d) ? Unit.f27308a : mo12712j;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj4, nv0 nv0Var) {
                        return emit((ResponseOuterClass.Response) obj4, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.L$0 = coroutineScope;
                this.L$1 = null;
                this.label = 1;
                if (transcribeStream.collect(flowCollector, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: stream completed successfully");
            grpcGeoProber = this.this$0.grpcGeoProber;
            grpcGeoProber.maybeProbeAfterRequest();
            obj2 = this.this$0.sessionLock;
            transcribeGrpcInteractor = this.this$0;
            j = this.$generation;
        } catch (Exception e) {
            this.this$0.handleError(e, this.$generation);
        }
        synchronized (obj2) {
            atomicLong = transcribeGrpcInteractor.sessionGeneration;
            if (atomicLong.get() != j) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: stream " + j + " completed after replacement");
                return Unit.f27308a;
            }
            atomicLong2 = transcribeGrpcInteractor.sessionGeneration;
            atomicLong2.incrementAndGet();
            job = transcribeGrpcInteractor.prefetchTask;
            if (job != null) {
                ((JobSupport) job).mo15328e(null);
            }
            transcribeGrpcInteractor.prefetchTask = null;
            obj3 = transcribeGrpcInteractor.contextLock;
            synchronized (obj3) {
                transcribeGrpcInteractor.requestChannel = null;
            }
            transcribeGrpcInteractor.clientTask = null;
            heartbeatMonitor = transcribeGrpcInteractor.heartbeatMonitor;
            if (heartbeatMonitor != null) {
                heartbeatMonitor.stop();
            }
            transcribeGrpcInteractor.heartbeatMonitor = null;
            yk3Var = transcribeGrpcInteractor.managedChannel;
            if (yk3Var != null) {
                try {
                    yk3Var.mo12881l();
                } catch (Exception e2) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: error shutting down channel: " + e2.getMessage(), (Throwable) null, 4, (Object) null);
                }
            }
            transcribeGrpcInteractor.managedChannel = null;
            mutableStateFlow = transcribeGrpcInteractor._state;
            mutableStateFlow.setValue(TranscribeGrpcInteractor.State.Idle.INSTANCE);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: transport state reset to Idle");
            channel = transcribeGrpcInteractor._completionChannel;
            if (channel != null) {
                ChannelResult.m15429a(channel.mo12711d(Unit.f27308a));
            }
            return Unit.f27308a;
        }
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$sendCommit$3$drained$1.java =====
package com.wispr.transcription;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$sendCommit$3$drained$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1063}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$sendCommit$3$drained$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $signal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$sendCommit$3$drained$1(CompletableDeferred<Unit> completableDeferred, nv0<? super TranscribeGrpcInteractor$sendCommit$3$drained$1> nv0Var) {
        super(2, nv0Var);
        this.$signal = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new TranscribeGrpcInteractor$sendCommit$3$drained$1(this.$signal, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeGrpcInteractor$sendCommit$3$drained$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            CompletableDeferred<Unit> completableDeferred = this.$signal;
            this.label = 1;
            if (completableDeferred.mo15278q0(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$sendCommit$3.java =====
package com.wispr.transcription;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$sendCommit$3", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {1063}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$sendCommit$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $graceMs;
    final /* synthetic */ Channel<byte[]> $queueToClose;
    final /* synthetic */ CompletableDeferred<Unit> $signal;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$sendCommit$3(long j, TranscribeGrpcInteractor transcribeGrpcInteractor, Channel<byte[]> channel, CompletableDeferred<Unit> completableDeferred, nv0<? super TranscribeGrpcInteractor$sendCommit$3> nv0Var) {
        super(2, nv0Var);
        this.$graceMs = j;
        this.this$0 = transcribeGrpcInteractor;
        this.$queueToClose = channel;
        this.$signal = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeGrpcInteractor$sendCommit$3 transcribeGrpcInteractor$sendCommit$3 = new TranscribeGrpcInteractor$sendCommit$3(this.$graceMs, this.this$0, this.$queueToClose, this.$signal, nv0Var);
        transcribeGrpcInteractor$sendCommit$3.L$0 = obj;
        return transcribeGrpcInteractor$sendCommit$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeGrpcInteractor$sendCommit$3) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            long j = this.$graceMs;
            TranscribeGrpcInteractor$sendCommit$3$drained$1 transcribeGrpcInteractor$sendCommit$3$drained$1 = new TranscribeGrpcInteractor$sendCommit$3$drained$1(this.$signal, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = TimeoutKt.m15383c(j, transcribeGrpcInteractor$sendCommit$3$drained$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        if (((Unit) obj) == null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: end-of-audio grace expired", (Throwable) null, 4, (Object) null);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "GrpcStreamingClient: closing audio queue to trigger commit");
        this.this$0.closeForCommit(this.$queueToClose);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor$warmConnection$1.java =====
package com.wispr.transcription;

import com.wispr.grpc.GrpcChannelProvider;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeGrpcInteractor$warmConnection$1", m19201f = "TranscribeGrpcInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor$warmConnection$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ DictationReliabilitySnapshot $snapshot;
    int label;
    final /* synthetic */ TranscribeGrpcInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor$warmConnection$1(TranscribeGrpcInteractor transcribeGrpcInteractor, DictationReliabilitySnapshot dictationReliabilitySnapshot, nv0<? super TranscribeGrpcInteractor$warmConnection$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeGrpcInteractor;
        this.$snapshot = dictationReliabilitySnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new TranscribeGrpcInteractor$warmConnection$1(this.this$0, this.$snapshot, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeGrpcInteractor$warmConnection$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrpcChannelProvider grpcChannelProvider;
        String dictationHost;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        grpcChannelProvider = this.this$0.channelProvider;
        dictationHost = this.this$0.dictationHost();
        grpcChannelProvider.warm(dictationHost, this.$snapshot.getConfig());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor.java =====
package com.wispr.transcription;

import com.wispr.data.experiment.DictationReliabilityConfig;
import com.wispr.data.transcription.FallbackReason;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.grpc.GrpcChannelProvider;
import com.wispr.grpc.GrpcGeoProber;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.RequestOuterClass;
import flow_api.p014v1.ResponseOuterClass;
import flow_api.p014v1.TranscriptionServiceGrpcKt;
import io.grpc.okhttp.C2546c;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C2208cp;
import p000.db0;
import p000.dt3;
import p000.fc6;
import p000.mb0;
import p000.nv0;
import p000.qq0;
import p000.r96;
import p000.ra0;
import p000.uj5;
import p000.yk3;

@Metadata(m14735d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0006©\u0001ª\u0001«\u0001B?\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010'J\u0015\u0010&\u001a\u00020\r2\u0006\u0010(\u001a\u00020#¢\u0006\u0004\b&\u0010)J]\u00102\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010\u00172\b\u0010+\u001a\u0004\u0018\u00010\u00172\b\u0010,\u001a\u0004\u0018\u00010\u00172\b\u0010-\u001a\u0004\u0018\u00010\u00172\b\u0010.\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u000100¢\u0006\u0004\b2\u00103J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u000204¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\r¢\u0006\u0004\b9\u0010'J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\r¢\u0006\u0004\b=\u0010'J\u000f\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u0004\u0018\u00010>¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\rH\u0002¢\u0006\u0004\bB\u0010'J\u001f\u0010E\u001a\u00020\r2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u0013\u0010G\u001a\u00020#*\u000204H\u0002¢\u0006\u0004\bG\u0010HJH\u0010P\u001a\u00020\r2\u0006\u0010I\u001a\u00020#2\f\u0010J\u001a\b\u0012\u0004\u0012\u0002040C2\u0018\u0010N\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u001b0K2\u0006\u0010O\u001a\u00020!H\u0082@¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ@\u0010W\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u001b2\u0006\u0010V\u001a\u00020\u00172\u001a\u0010N\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u001b\u0018\u00010KH\u0082@¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0017H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010O\u001a\u00020!H\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020>2\u0006\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020>2\u0006\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\b`\u0010_J\u001f\u0010c\u001a\u00020\r2\u0006\u0010b\u001a\u00020a2\u0006\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\r2\u0006\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\be\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010hR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010iR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010jR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020v0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020v0y8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001d\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R-\u0010\u0087\u0001\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u001b\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R!\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0082\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001R\u0019\u0010\u008d\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R!\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0082\u0001R\u0019\u0010\u0090\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R!\u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0082\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\"\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001f\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0080\u0001R\u001f\u0010\u009d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0080\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0017\u0010£\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010\u009f\u0001R\u001e\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020M0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0015\u0010¨\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0014¨\u0006¬\u0001"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor;", "", "Lcom/wispr/transcription/GrpcRequestBuilder;", "requestBuilder", "Lcom/wispr/transcription/DictationStateManager;", "stateManager", "Lcom/wispr/grpc/GrpcGeoProber;", "grpcGeoProber", "Lcom/wispr/transcription/DictationReliabilityGate;", "reliabilityGate", "Lcom/wispr/grpc/GrpcChannelProvider;", "channelProvider", "Lkotlin/Function0;", "", "refreshDictationUrl", "<init>", "(Lcom/wispr/transcription/GrpcRequestBuilder;Lcom/wispr/transcription/DictationStateManager;Lcom/wispr/grpc/GrpcGeoProber;Lcom/wispr/transcription/DictationReliabilityGate;Lcom/wispr/grpc/GrpcChannelProvider;Lkotlin/jvm/functions/Function0;)V", "(Lcom/wispr/transcription/GrpcRequestBuilder;Lcom/wispr/transcription/DictationStateManager;Lcom/wispr/grpc/GrpcGeoProber;Lcom/wispr/transcription/DictationReliabilityGate;Lcom/wispr/grpc/GrpcChannelProvider;)V", "Lcom/wispr/transcription/TranscribeGrpcInteractor$FallbackInfo;", "consumeFallbackInfo", "()Lcom/wispr/transcription/TranscribeGrpcInteractor$FallbackInfo;", "Lcom/wispr/data/transcription/FallbackReason;", "reason", "", "errorMessage", "setFallbackInfo", "(Lcom/wispr/data/transcription/FallbackReason;Ljava/lang/String;)V", "Lkotlin/Pair;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "createSessionChannels", "()Lkotlin/Pair;", "transcriptionId", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "reliabilitySnapshot", "", "connect", "(Ljava/lang/String;Lcom/wispr/transcription/DictationReliabilitySnapshot;Lnv0;)Ljava/lang/Object;", "disconnect", "()V", "expectedGeneration", "(J)V", "packageName", "browserUrl", "textBeforeCursor", "textAfterCursor", "selectedText", "nearestTexts", "", "parsedNames", "sendContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "audioData", "Lcom/wispr/transcription/AudioEnqueueResult;", "enqueueAudio", "([B)Lcom/wispr/transcription/AudioEnqueueResult;", "signalEndOfAudio", "", "sendCommit", "()Z", "warmConnection", "Lcom/wispr/transcription/StreamStallReason;", "consumeDegradedReason", "()Lcom/wispr/transcription/StreamStallReason;", "consumeStallReason", "closeSessionChannels", "Lkotlinx/coroutines/channels/Channel;", "queue", "closeForCommit", "(Lkotlinx/coroutines/channels/Channel;)V", "durationMillis", "([B)J", "generation", "sessionQueue", "Lkotlinx/coroutines/Deferred;", "Ldt3;", "Lflow_api/v1/RequestOuterClass$Request;", "sessionPrefetch", "snapshot", "runStreamPipeline", "(JLkotlinx/coroutines/channels/Channel;Lkotlinx/coroutines/Deferred;Lcom/wispr/transcription/DictationReliabilitySnapshot;Lnv0;)Ljava/lang/Object;", "Lflow_api/v1/ResponseOuterClass$Response;", "response", "convertResponse", "(Lflow_api/v1/ResponseOuterClass$Response;)Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "modelId", "getPrefetchedData", "(Ljava/lang/String;Lkotlinx/coroutines/Deferred;Lnv0;)Ljava/lang/Object;", "dictationHost", "()Ljava/lang/String;", "Lyk3;", "getManagedChannel", "(Lcom/wispr/transcription/DictationReliabilitySnapshot;)Lyk3;", "onStreamStalled", "(Lcom/wispr/transcription/StreamStallReason;J)V", "onStreamDegraded", "", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "handleError", "(Ljava/lang/Throwable;J)V", "cleanupResourcesAfterError", "Lcom/wispr/transcription/GrpcRequestBuilder;", "Lcom/wispr/transcription/DictationStateManager;", "Lcom/wispr/grpc/GrpcGeoProber;", "Lcom/wispr/transcription/DictationReliabilityGate;", "Lcom/wispr/grpc/GrpcChannelProvider;", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "stateMutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCleaningUp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Ljava/util/concurrent/atomic/AtomicReference;", "_fallbackInfo", "Ljava/util/concurrent/atomic/AtomicReference;", "_responseChannel", "Lkotlinx/coroutines/channels/Channel;", "_completionChannel", "Lkotlinx/coroutines/Job;", "clientTask", "Lkotlinx/coroutines/Job;", "prefetchTask", "Lkotlinx/coroutines/Deferred;", "sessionTranscriptionId", "Ljava/lang/String;", "audioQueue", "streamPipelineJob", "hasEnqueuedAudio", "Z", "commitClosedQueue", "zeroAudioCommitted", "requestChannel", "managedChannel", "Lyk3;", "reliability", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "Lkotlinx/coroutines/CompletableDeferred;", "endOfAudioSignal", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/wispr/transcription/HeartbeatMonitor;", "heartbeatMonitor", "Lcom/wispr/transcription/HeartbeatMonitor;", "stallReason", "degradedReason", "sessionLock", "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicLong;", "sessionGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "contextLock", "Lcp;", "pendingContextRequests", "Lcp;", "getFallbackInfo", "fallbackInfo", "State", "GrpcClientError", "FallbackInfo", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor {
    private volatile Channel<Unit> _completionChannel;
    private final AtomicReference<FallbackInfo> _fallbackInfo;
    private volatile Channel<TranscribeGrpcStreamResponse> _responseChannel;
    private final MutableStateFlow<State> _state;
    private volatile Channel<byte[]> audioQueue;
    private final GrpcChannelProvider channelProvider;
    private Job clientTask;
    private Channel<byte[]> commitClosedQueue;
    private final Object contextLock;
    private final CoroutineScope coroutineScope;
    private final AtomicReference<StreamStallReason> degradedReason;
    private volatile CompletableDeferred<Unit> endOfAudioSignal;
    private final GrpcGeoProber grpcGeoProber;
    private volatile boolean hasEnqueuedAudio;
    private volatile HeartbeatMonitor heartbeatMonitor;
    private final AtomicBoolean isCleaningUp;
    private yk3 managedChannel;
    private final C2208cp pendingContextRequests;
    private Deferred<Pair<dt3, RequestOuterClass.Request>> prefetchTask;
    private final Function0<Unit> refreshDictationUrl;
    private DictationReliabilitySnapshot reliability;
    private final DictationReliabilityGate reliabilityGate;
    private final GrpcRequestBuilder requestBuilder;
    private Channel<RequestOuterClass.Request> requestChannel;
    private final AtomicLong sessionGeneration;
    private final Object sessionLock;
    private String sessionTranscriptionId;
    private final AtomicReference<StreamStallReason> stallReason;
    private final StateFlow<State> state;
    private final DictationStateManager stateManager;
    private final Mutex stateMutex;
    private Job streamPipelineJob;
    private boolean zeroAudioCommitted;

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$FallbackInfo;", "", "reason", "Lcom/wispr/data/transcription/FallbackReason;", "errorMessage", "", "<init>", "(Lcom/wispr/data/transcription/FallbackReason;Ljava/lang/String;)V", "getReason", "()Lcom/wispr/data/transcription/FallbackReason;", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FallbackInfo {
        private final String errorMessage;
        private final FallbackReason reason;

        public FallbackInfo(FallbackReason fallbackReason, String str) {
            fallbackReason.getClass();
            str.getClass();
            this.reason = fallbackReason;
            this.errorMessage = str;
        }

        public static /* synthetic */ FallbackInfo copy$default(FallbackInfo fallbackInfo, FallbackReason fallbackReason, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                fallbackReason = fallbackInfo.reason;
            }
            if ((i & 2) != 0) {
                str = fallbackInfo.errorMessage;
            }
            return fallbackInfo.copy(fallbackReason, str);
        }

        /* renamed from: component1, reason: from getter */
        public final FallbackReason getReason() {
            return this.reason;
        }

        /* renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final FallbackInfo copy(FallbackReason reason, String errorMessage) {
            reason.getClass();
            errorMessage.getClass();
            return new FallbackInfo(reason, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FallbackInfo)) {
                return false;
            }
            FallbackInfo fallbackInfo = (FallbackInfo) other;
            return this.reason == fallbackInfo.reason && Intrinsics.m14858c(this.errorMessage, fallbackInfo.errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final FallbackReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.errorMessage.hashCode() + (this.reason.hashCode() * 31);
        }

        public String toString() {
            return "FallbackInfo(reason=" + this.reason + ", errorMessage=" + this.errorMessage + ")";
        }
    }

    public TranscribeGrpcInteractor(GrpcRequestBuilder grpcRequestBuilder, DictationStateManager dictationStateManager, GrpcGeoProber grpcGeoProber, DictationReliabilityGate dictationReliabilityGate, GrpcChannelProvider grpcChannelProvider, Function0<Unit> function0) {
        grpcRequestBuilder.getClass();
        dictationStateManager.getClass();
        grpcGeoProber.getClass();
        dictationReliabilityGate.getClass();
        grpcChannelProvider.getClass();
        function0.getClass();
        this.requestBuilder = grpcRequestBuilder;
        this.stateManager = dictationStateManager;
        this.grpcGeoProber = grpcGeoProber;
        this.reliabilityGate = dictationReliabilityGate;
        this.channelProvider = grpcChannelProvider;
        this.refreshDictationUrl = function0;
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.coroutineScope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e));
        this.stateMutex = new MutexImpl();
        this.isCleaningUp = new AtomicBoolean(false);
        MutableStateFlow<State> m15518a = StateFlowKt.m15518a(State.Idle.INSTANCE);
        this._state = m15518a;
        this.state = FlowKt.m15459b(m15518a);
        this._fallbackInfo = new AtomicReference<>(null);
        this.reliability = DictationReliabilitySnapshot.INSTANCE.getUNRESOLVED();
        this.stallReason = new AtomicReference<>(null);
        this.degradedReason = new AtomicReference<>(null);
        this.sessionLock = new Object();
        this.sessionGeneration = new AtomicLong(0L);
        this.contextLock = new Object();
        this.pendingContextRequests = new C2208cp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0() {
        GetGrpcUrlLogic.INSTANCE.refresh();
        return Unit.f27308a;
    }

    private final void cleanupResourcesAfterError(long generation) {
        if (!this.isCleaningUp.compareAndSet(false, true)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: cleanup already in progress");
            return;
        }
        try {
            synchronized (this.sessionLock) {
                try {
                    if (this.sessionGeneration.get() != generation) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: session " + generation + " already replaced, skipping cleanup");
                    } else {
                        Job job = this.prefetchTask;
                        if (job != null) {
                            ((JobSupport) job).mo15328e(null);
                        }
                        this.prefetchTask = null;
                        Channel<byte[]> channel = this.audioQueue;
                        if (channel != null) {
                            channel.mo12713k(null);
                        }
                        this.audioQueue = null;
                        synchronized (this.contextLock) {
                            try {
                                this.pendingContextRequests.clear();
                                Channel<RequestOuterClass.Request> channel2 = this.requestChannel;
                                if (channel2 != null) {
                                    channel2.mo12713k(null);
                                }
                                this.requestChannel = null;
                            } finally {
                            }
                        }
                        this.clientTask = null;
                        this.streamPipelineJob = null;
                        HeartbeatMonitor heartbeatMonitor = this.heartbeatMonitor;
                        if (heartbeatMonitor != null) {
                            heartbeatMonitor.stop();
                        }
                        this.heartbeatMonitor = null;
                        CompletableDeferred<Unit> completableDeferred = this.endOfAudioSignal;
                        if (completableDeferred != null) {
                            completableDeferred.m15277O(Unit.f27308a);
                        }
                        this.endOfAudioSignal = null;
                        yk3 yk3Var = this.managedChannel;
                        if (yk3Var != null) {
                            try {
                                yk3Var.mo12881l();
                            } catch (Exception e) {
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: error shutting down channel: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                            }
                        }
                        this.managedChannel = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            this.isCleaningUp.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeForCommit(Channel<byte[]> queue) {
        if (queue == null) {
            return;
        }
        synchronized (this.sessionLock) {
            if (queue.mo12713k(null) && queue == this.audioQueue) {
                this.commitClosedQueue = queue;
            }
        }
    }

    private final void closeSessionChannels() {
        Channel<TranscribeGrpcStreamResponse> channel = this._responseChannel;
        if (channel != null) {
            channel.mo12713k(null);
        }
        this._responseChannel = null;
        Channel<Unit> channel2 = this._completionChannel;
        if (channel2 != null) {
            channel2.mo12713k(null);
        }
        this._completionChannel = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranscribeGrpcStreamResponse convertResponse(ResponseOuterClass.Response response) {
        return TranscriptionContractKt.toStreamResponse(response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String dictationHost() {
        return GetGrpcUrlLogic.INSTANCE.getCachedDictationUrl();
    }

    private final long durationMillis(byte[] bArr) {
        return bArr.length / 32;
    }

    private final yk3 getManagedChannel(DictationReliabilitySnapshot snapshot) {
        String dictationHost = dictationHost();
        if (snapshot.isEnabled()) {
            return this.channelProvider.channelFor(dictationHost, snapshot.getConfig());
        }
        yk3 yk3Var = this.managedChannel;
        if (yk3Var != null) {
            return yk3Var;
        }
        C2546c m12907e = C2546c.m12907e(dictationHost);
        m12907e.m12911h();
        C2546c m18353a = qq0.m18353a(m12907e);
        m18353a.m12909f();
        m18353a.f22211j = 4000000000L;
        m18353a.f22211j = Math.max(4000000000L, 10000000L);
        m18353a.f22213l = true;
        m18353a.mo12889c(r96.f36213a.m18531j());
        yk3 mo12887a = m18353a.mo12887a();
        this.managedChannel = mo12887a;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Created new managed channel to " + dictationHost);
        mo12887a.getClass();
        return mo12887a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPrefetchedData(String str, Deferred<Pair<dt3, RequestOuterClass.Request>> deferred, nv0<? super Pair<dt3, RequestOuterClass.Request>> nv0Var) {
        TranscribeGrpcInteractor$getPrefetchedData$1 transcribeGrpcInteractor$getPrefetchedData$1;
        int i;
        String str2;
        Pair pair;
        Object obj;
        if (nv0Var instanceof TranscribeGrpcInteractor$getPrefetchedData$1) {
            transcribeGrpcInteractor$getPrefetchedData$1 = (TranscribeGrpcInteractor$getPrefetchedData$1) nv0Var;
            int i2 = transcribeGrpcInteractor$getPrefetchedData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeGrpcInteractor$getPrefetchedData$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = transcribeGrpcInteractor$getPrefetchedData$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeGrpcInteractor$getPrefetchedData$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj2);
                    if (deferred != null) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: using prefetched metadata and init request");
                        transcribeGrpcInteractor$getPrefetchedData$1.L$0 = str;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$1 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$2 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.label = 1;
                        obj2 = deferred.mo15278q0(transcribeGrpcInteractor$getPrefetchedData$1);
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: prefetch not available, building on-demand");
                    str2 = this.sessionTranscriptionId;
                    if (str2 == null) {
                        str2 = UUID.randomUUID().toString();
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("GrpcStreamingClient: sessionTranscriptionId was null in fallback path, generated new id=", str2), (Throwable) null, 4, (Object) null);
                        str2.getClass();
                    }
                    GrpcRequestBuilder grpcRequestBuilder = this.requestBuilder;
                    transcribeGrpcInteractor$getPrefetchedData$1.L$0 = null;
                    transcribeGrpcInteractor$getPrefetchedData$1.L$1 = null;
                    transcribeGrpcInteractor$getPrefetchedData$1.L$2 = this;
                    transcribeGrpcInteractor$getPrefetchedData$1.L$3 = str2;
                    transcribeGrpcInteractor$getPrefetchedData$1.label = 2;
                    obj2 = grpcRequestBuilder.buildMetadata$Flow_App_shared(str, transcribeGrpcInteractor$getPrefetchedData$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            obj = transcribeGrpcInteractor$getPrefetchedData$1.L$4;
                            AbstractC3244b.m14748b(obj2);
                            return new Pair(obj, obj2);
                        }
                        String str3 = (String) transcribeGrpcInteractor$getPrefetchedData$1.L$3;
                        TranscribeGrpcInteractor transcribeGrpcInteractor = (TranscribeGrpcInteractor) transcribeGrpcInteractor$getPrefetchedData$1.L$2;
                        AbstractC3244b.m14748b(obj2);
                        str2 = str3;
                        this = transcribeGrpcInteractor;
                        GrpcRequestBuilder grpcRequestBuilder2 = this.requestBuilder;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$0 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$1 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$2 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$3 = null;
                        transcribeGrpcInteractor$getPrefetchedData$1.L$4 = obj2;
                        transcribeGrpcInteractor$getPrefetchedData$1.label = 3;
                        Object buildInitRequest$Flow_App_shared = grpcRequestBuilder2.buildInitRequest$Flow_App_shared(str2, transcribeGrpcInteractor$getPrefetchedData$1);
                        if (buildInitRequest$Flow_App_shared != coroutineSingletons) {
                            Object obj3 = obj2;
                            obj2 = buildInitRequest$Flow_App_shared;
                            obj = obj3;
                            return new Pair(obj, obj2);
                        }
                        return coroutineSingletons;
                    }
                    str = (String) transcribeGrpcInteractor$getPrefetchedData$1.L$0;
                    AbstractC3244b.m14748b(obj2);
                }
                pair = (Pair) obj2;
                if (pair != null) {
                    return pair;
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: prefetch not available, building on-demand");
                str2 = this.sessionTranscriptionId;
                if (str2 == null) {
                }
                GrpcRequestBuilder grpcRequestBuilder3 = this.requestBuilder;
                transcribeGrpcInteractor$getPrefetchedData$1.L$0 = null;
                transcribeGrpcInteractor$getPrefetchedData$1.L$1 = null;
                transcribeGrpcInteractor$getPrefetchedData$1.L$2 = this;
                transcribeGrpcInteractor$getPrefetchedData$1.L$3 = str2;
                transcribeGrpcInteractor$getPrefetchedData$1.label = 2;
                obj2 = grpcRequestBuilder3.buildMetadata$Flow_App_shared(str, transcribeGrpcInteractor$getPrefetchedData$1);
            }
        }
        transcribeGrpcInteractor$getPrefetchedData$1 = new TranscribeGrpcInteractor$getPrefetchedData$1(this, nv0Var);
        Object obj22 = transcribeGrpcInteractor$getPrefetchedData$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeGrpcInteractor$getPrefetchedData$1.label;
        if (i != 0) {
        }
        pair = (Pair) obj22;
        if (pair != null) {
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: prefetch not available, building on-demand");
        str2 = this.sessionTranscriptionId;
        if (str2 == null) {
        }
        GrpcRequestBuilder grpcRequestBuilder32 = this.requestBuilder;
        transcribeGrpcInteractor$getPrefetchedData$1.L$0 = null;
        transcribeGrpcInteractor$getPrefetchedData$1.L$1 = null;
        transcribeGrpcInteractor$getPrefetchedData$1.L$2 = this;
        transcribeGrpcInteractor$getPrefetchedData$1.L$3 = str2;
        transcribeGrpcInteractor$getPrefetchedData$1.label = 2;
        obj22 = grpcRequestBuilder32.buildMetadata$Flow_App_shared(str, transcribeGrpcInteractor$getPrefetchedData$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(Throwable error, long generation) {
        if (error instanceof CancellationException) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: stream cancelled, cleanup handled by disconnect()");
            return;
        }
        this.grpcGeoProber.maybeProbeAfterRequest();
        synchronized (this.sessionLock) {
            if (this.sessionGeneration.get() != generation) {
                FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "GrpcStreamingClient: error from replaced session " + generation + ", ignoring", error);
                return;
            }
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "GrpcStreamingClient: error occurred, triggering fallback to HTTP", error);
            AtomicReference<FallbackInfo> atomicReference = this._fallbackInfo;
            FallbackReason fallbackReason = FallbackReason.GrpcError;
            String localizedMessage = error.getLocalizedMessage();
            if (localizedMessage == null && (localizedMessage = error.getMessage()) == null) {
                localizedMessage = "Unknown gRPC error";
            }
            atomicReference.compareAndSet(null, new FallbackInfo(fallbackReason, localizedMessage));
            this._state.setValue(new State.Error(error));
            Channel<Unit> channel = this._completionChannel;
            if (channel != null) {
                ChannelResult.m15429a(channel.mo12711d(Unit.f27308a));
            }
            cleanupResourcesAfterError(generation);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: error handled, resources cleaned up");
        }
    }

    private final void onStreamDegraded(StreamStallReason reason, long generation) {
        synchronized (this.sessionLock) {
            if (this.sessionGeneration.get() != generation) {
                return;
            }
            this.degradedReason.compareAndSet(null, reason);
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: stream degraded before commit: " + reason.getKey(), (Throwable) null, 4, (Object) null);
        }
    }

    private final void onStreamStalled(StreamStallReason reason, long generation) {
        synchronized (this.sessionLock) {
            if (this.sessionGeneration.get() != generation) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: stall from replaced session " + generation + ", ignoring");
                return;
            }
            this.stallReason.compareAndSet(null, reason);
            setFallbackInfo(FallbackReason.GrpcTimeout, "Stream stalled: " + reason.getKey());
            this._state.setValue(new State.Error(new GrpcClientError.InvalidState("stream stalled: " + reason.getKey())));
            HeartbeatMonitor heartbeatMonitor = this.heartbeatMonitor;
            if (heartbeatMonitor != null) {
                heartbeatMonitor.stop();
            }
            this.heartbeatMonitor = null;
            Channel<Unit> channel = this._completionChannel;
            if (channel != null) {
                ChannelResult.m15429a(channel.mo12711d(Unit.f27308a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|8|9))|160|6|7|8|9|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0170, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x00c1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0071, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0072, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x04c3 A[Catch: Exception -> 0x0071, TRY_ENTER, TryCatch #7 {Exception -> 0x0071, blocks: (B:14:0x006b, B:17:0x04c3, B:18:0x04c6, B:88:0x01d4, B:93:0x0236), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0467 A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:26:0x0467, B:27:0x046d, B:29:0x0473, B:31:0x047c, B:33:0x0483, B:42:0x0407, B:43:0x040d, B:45:0x0413, B:47:0x041c, B:53:0x0365, B:55:0x036d, B:57:0x0375, B:67:0x03c7, B:69:0x03cd, B:75:0x042c, B:77:0x0432, B:82:0x0161, B:85:0x01b5), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0407 A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:26:0x0467, B:27:0x046d, B:29:0x0473, B:31:0x047c, B:33:0x0483, B:42:0x0407, B:43:0x040d, B:45:0x0413, B:47:0x041c, B:53:0x0365, B:55:0x036d, B:57:0x0375, B:67:0x03c7, B:69:0x03cd, B:75:0x042c, B:77:0x0432, B:82:0x0161, B:85:0x01b5), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x036d A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:26:0x0467, B:27:0x046d, B:29:0x0473, B:31:0x047c, B:33:0x0483, B:42:0x0407, B:43:0x040d, B:45:0x0413, B:47:0x041c, B:53:0x0365, B:55:0x036d, B:57:0x0375, B:67:0x03c7, B:69:0x03cd, B:75:0x042c, B:77:0x0432, B:82:0x0161, B:85:0x01b5), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0236 A[Catch: Exception -> 0x0071, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0071, blocks: (B:14:0x006b, B:17:0x04c3, B:18:0x04c6, B:88:0x01d4, B:93:0x0236), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v27, types: [kotlinx.coroutines.channels.Channel] */
    /* JADX WARN: Type inference failed for: r11v8, types: [kotlinx.coroutines.channels.Channel] */
    /* JADX WARN: Type inference failed for: r12v23, types: [kotlinx.coroutines.channels.Channel] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.wispr.transcription.TranscribeGrpcInteractor, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0404 -> B:40:0x0405). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0428 -> B:47:0x0423). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runStreamPipeline(long j, Channel<byte[]> channel, Deferred<Pair<dt3, RequestOuterClass.Request>> deferred, DictationReliabilitySnapshot dictationReliabilitySnapshot, nv0<? super Unit> nv0Var) {
        TranscribeGrpcInteractor$runStreamPipeline$1 transcribeGrpcInteractor$runStreamPipeline$1;
        long j2;
        long j3;
        long j4;
        Channel<byte[]> channel2;
        DictationReliabilitySnapshot dictationReliabilitySnapshot2;
        long j5;
        long j6;
        HeartbeatMonitor heartbeatMonitor;
        BufferedChannel bufferedChannel;
        HeartbeatMonitor heartbeatMonitor2;
        Throwable th;
        int i;
        int i2;
        ChannelIterator it;
        boolean z;
        AudioBatcher audioBatcher;
        ChannelIterator channelIterator;
        AudioBatcher audioBatcher2;
        HeartbeatMonitor heartbeatMonitor3;
        byte[] bArr;
        BufferedChannel bufferedChannel2;
        long j7;
        List<byte[]> flush;
        HeartbeatMonitor heartbeatMonitor4;
        List<byte[]> add;
        ChannelIterator channelIterator2;
        Object mo15425a;
        BufferedChannel bufferedChannel3;
        long j8;
        BufferedChannel bufferedChannel4;
        long j9;
        SendChannel sendChannel;
        SendChannel sendChannel2;
        Object buildCommitRequest;
        HeartbeatMonitor heartbeatMonitor5;
        SendChannel sendChannel3;
        long j10;
        int i3;
        if (nv0Var instanceof TranscribeGrpcInteractor$runStreamPipeline$1) {
            transcribeGrpcInteractor$runStreamPipeline$1 = (TranscribeGrpcInteractor$runStreamPipeline$1) nv0Var;
            i3 = transcribeGrpcInteractor$runStreamPipeline$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                int i4 = i3 - Integer.MIN_VALUE;
                transcribeGrpcInteractor$runStreamPipeline$1.label = i4;
                j2 = i4;
                TranscribeGrpcInteractor$runStreamPipeline$1 transcribeGrpcInteractor$runStreamPipeline$12 = transcribeGrpcInteractor$runStreamPipeline$1;
                Object obj = transcribeGrpcInteractor$runStreamPipeline$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                j3 = transcribeGrpcInteractor$runStreamPipeline$12.label;
                int i5 = 2;
                int i6 = 1;
                mb0 mb0Var = null;
                boolean z2 = false;
                switch (j3) {
                    case 0:
                        j4 = 32;
                        AbstractC3244b.m14748b(obj);
                        try {
                            String bestModelId = this.grpcGeoProber.getBestModelId();
                            transcribeGrpcInteractor$runStreamPipeline$12.L$0 = channel;
                            transcribeGrpcInteractor$runStreamPipeline$12.L$1 = null;
                            transcribeGrpcInteractor$runStreamPipeline$12.L$2 = dictationReliabilitySnapshot;
                            transcribeGrpcInteractor$runStreamPipeline$12.L$3 = null;
                            transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j;
                            transcribeGrpcInteractor$runStreamPipeline$12.label = 1;
                            obj = getPrefetchedData(bestModelId, deferred, transcribeGrpcInteractor$runStreamPipeline$12);
                        } catch (Exception e) {
                            e = e;
                            j2 = j;
                            if (e instanceof CancellationException) {
                                handleError(e, j2);
                                return Unit.f27308a;
                            }
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: pipeline cancelled");
                            throw e;
                        }
                        if (obj != coroutineSingletons) {
                            channel2 = channel;
                            dictationReliabilitySnapshot2 = dictationReliabilitySnapshot;
                            j5 = j;
                            try {
                                Pair pair = (Pair) obj;
                                dt3 dt3Var = (dt3) pair.f27293d;
                                RequestOuterClass.Request applyFreshStyleConfig$Flow_App_shared = this.requestBuilder.applyFreshStyleConfig$Flow_App_shared((RequestOuterClass.Request) pair.f27294e);
                                BufferedChannel m15428a = ChannelKt.m15428a(Integer.MAX_VALUE, 6, null);
                                m15428a.mo12711d(applyFreshStyleConfig$Flow_App_shared);
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: queued Init message as first request");
                                TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub transcriptionServiceCoroutineStub = new TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub(getManagedChannel(dictationReliabilitySnapshot2), mb0Var, i5, z2 ? 1 : 0);
                                if (dictationReliabilitySnapshot2.isEnabled()) {
                                    heartbeatMonitor = null;
                                } else {
                                    DictationReliabilityConfig config = dictationReliabilitySnapshot2.getConfig();
                                    fc6 fc6Var = new fc6(0);
                                    fc6Var.f17965e = this;
                                    fc6Var.f17966i = j5;
                                    VarHandle.storeStoreFence();
                                    fc6 fc6Var2 = new fc6(i6);
                                    fc6Var2.f17965e = this;
                                    fc6Var2.f17966i = j5;
                                    VarHandle.storeStoreFence();
                                    heartbeatMonitor = new HeartbeatMonitor(config, fc6Var, fc6Var2);
                                    heartbeatMonitor.start(this.coroutineScope);
                                }
                                j6 = j5;
                                bufferedChannel = m15428a;
                                heartbeatMonitor2 = heartbeatMonitor;
                            } catch (Exception e2) {
                                e = e2;
                                j6 = j5;
                            }
                            try {
                                boolean z3 = true;
                                th = null;
                                i = 0;
                                Job m15240d = BuildersKt.m15240d(this.coroutineScope, null, null, new TranscribeGrpcInteractor$runStreamPipeline$task$1(transcriptionServiceCoroutineStub, bufferedChannel, dt3Var, this, j6, heartbeatMonitor2, null), 3);
                                synchronized (this.sessionLock) {
                                    try {
                                        if (this.sessionGeneration.get() != j6) {
                                            z3 = false;
                                        } else {
                                            synchronized (this.contextLock) {
                                                this.requestChannel = bufferedChannel;
                                                i2 = 0;
                                                while (!this.pendingContextRequests.isEmpty()) {
                                                    bufferedChannel.mo12711d(this.pendingContextRequests.removeFirst());
                                                    i2++;
                                                }
                                            }
                                            if (i2 > 0) {
                                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: flushed " + i2 + " pending context request(s)");
                                            }
                                            this.heartbeatMonitor = heartbeatMonitor2;
                                            this.clientTask = m15240d;
                                        }
                                    } finally {
                                    }
                                }
                                if (!z3) {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: pipeline " + j6 + " replaced before publish");
                                    if (heartbeatMonitor2 != null) {
                                        heartbeatMonitor2.stop();
                                    }
                                }
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: stream started, draining audio queue");
                                AudioBatcher audioBatcher3 = dictationReliabilitySnapshot2.isEnabled() ? new AudioBatcher(dictationReliabilitySnapshot2.getConfig().getAudioBatchWindowMs(), 32.0d, dictationReliabilitySnapshot2.getConfig().getImmediateFirstFlushFrames()) : null;
                                it = channel2.iterator();
                                z = z3;
                                audioBatcher = audioBatcher3;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                                transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                                transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                                mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                            } catch (Exception e3) {
                                e = e3;
                                j2 = j6;
                                if (e instanceof CancellationException) {
                                }
                            }
                            if (mo15425a != coroutineSingletons) {
                                audioBatcher2 = audioBatcher;
                                channelIterator = it;
                                obj = mo15425a;
                                bufferedChannel2 = bufferedChannel;
                                j7 = j6;
                                j2 = j7;
                                sendChannel = bufferedChannel2;
                                if (((Boolean) obj).booleanValue()) {
                                    if (audioBatcher2 != null) {
                                        flush = audioBatcher2.flush();
                                        j2 = j7;
                                        sendChannel = bufferedChannel2;
                                        if (flush != null) {
                                            RequestOuterClass.Request buildAudioRequest$Flow_App_shared = this.requestBuilder.buildAudioRequest$Flow_App_shared(flush);
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$13 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$14 = flush;
                                            transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j7;
                                            transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                            transcribeGrpcInteractor$runStreamPipeline$12.label = 5;
                                            if (bufferedChannel2.mo12712j(transcribeGrpcInteractor$runStreamPipeline$12, buildAudioRequest$Flow_App_shared) != coroutineSingletons) {
                                                heartbeatMonitor4 = heartbeatMonitor2;
                                                j10 = j7;
                                                sendChannel3 = bufferedChannel2;
                                                if (heartbeatMonitor4 != null) {
                                                    Iterator it2 = flush.iterator();
                                                    int i7 = i;
                                                    while (it2.hasNext()) {
                                                        i7 += ((byte[]) it2.next()).length;
                                                    }
                                                    heartbeatMonitor4.onAudioSent(i7 / j4);
                                                }
                                                heartbeatMonitor2 = heartbeatMonitor4;
                                                j2 = j10;
                                                sendChannel = sendChannel3;
                                            }
                                        }
                                    }
                                    sendChannel2 = sendChannel;
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: audio queue drained, sending commit");
                                    buildCommitRequest = this.requestBuilder.buildCommitRequest();
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$7 = sendChannel2;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$13 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.L$14 = th;
                                    transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j2;
                                    transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                    transcribeGrpcInteractor$runStreamPipeline$12.label = 6;
                                    if (sendChannel2.mo12712j(transcribeGrpcInteractor$runStreamPipeline$12, buildCommitRequest) != coroutineSingletons) {
                                        j3 = j2;
                                        heartbeatMonitor5 = heartbeatMonitor2;
                                        if (heartbeatMonitor5 != null) {
                                            heartbeatMonitor5.onCommitSent();
                                        }
                                        sendChannel2.mo12713k(th);
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: commit sent and request channel closed");
                                        return Unit.f27308a;
                                    }
                                } else {
                                    byte[] bArr2 = (byte[]) channelIterator.next();
                                    if (audioBatcher2 != null) {
                                        add = audioBatcher2.add(bArr2);
                                        if (add != null) {
                                            RequestOuterClass.Request buildAudioRequest$Flow_App_shared2 = this.requestBuilder.buildAudioRequest$Flow_App_shared(add);
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$14 = channelIterator;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$16 = add;
                                            transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j7;
                                            transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                            transcribeGrpcInteractor$runStreamPipeline$12.label = 4;
                                            if (bufferedChannel2.mo12712j(transcribeGrpcInteractor$runStreamPipeline$12, buildAudioRequest$Flow_App_shared2) != coroutineSingletons) {
                                                channelIterator2 = channelIterator;
                                                j9 = j7;
                                                bufferedChannel4 = bufferedChannel2;
                                                if (heartbeatMonitor2 != null) {
                                                    Iterator it3 = add.iterator();
                                                    int i8 = i;
                                                    while (it3.hasNext()) {
                                                        i8 += ((byte[]) it3.next()).length;
                                                    }
                                                    heartbeatMonitor2.onAudioSent(i8 / j4);
                                                }
                                                it = channelIterator2;
                                                j8 = j9;
                                                bufferedChannel3 = bufferedChannel4;
                                                j6 = j8;
                                                bufferedChannel = bufferedChannel3;
                                                audioBatcher = audioBatcher2;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                                                transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                                                transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                                transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                                                mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                                                if (mo15425a != coroutineSingletons) {
                                                }
                                            }
                                        } else {
                                            it = channelIterator;
                                            j8 = j7;
                                            bufferedChannel3 = bufferedChannel2;
                                            j6 = j8;
                                            bufferedChannel = bufferedChannel3;
                                            audioBatcher = audioBatcher2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                                            transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                            transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                                            mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                                            if (mo15425a != coroutineSingletons) {
                                            }
                                        }
                                    } else {
                                        RequestOuterClass.Request buildAudioRequest$Flow_App_shared3 = this.requestBuilder.buildAudioRequest$Flow_App_shared(bArr2);
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel2;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher2;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$14 = channelIterator;
                                        transcribeGrpcInteractor$runStreamPipeline$12.L$15 = bArr2;
                                        transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j7;
                                        transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                        transcribeGrpcInteractor$runStreamPipeline$12.label = 3;
                                        if (bufferedChannel2.mo12712j(transcribeGrpcInteractor$runStreamPipeline$12, buildAudioRequest$Flow_App_shared3) != coroutineSingletons) {
                                            HeartbeatMonitor heartbeatMonitor6 = heartbeatMonitor2;
                                            bArr = bArr2;
                                            it = channelIterator;
                                            j6 = j7;
                                            bufferedChannel = bufferedChannel2;
                                            heartbeatMonitor3 = heartbeatMonitor6;
                                            audioBatcher = audioBatcher2;
                                            if (heartbeatMonitor3 == null) {
                                                TranscribeGrpcInteractor$runStreamPipeline$1 transcribeGrpcInteractor$runStreamPipeline$13 = transcribeGrpcInteractor$runStreamPipeline$12;
                                                heartbeatMonitor3.onAudioSent(durationMillis(bArr));
                                                transcribeGrpcInteractor$runStreamPipeline$12 = transcribeGrpcInteractor$runStreamPipeline$13;
                                                heartbeatMonitor2 = heartbeatMonitor3;
                                            } else {
                                                transcribeGrpcInteractor$runStreamPipeline$12 = transcribeGrpcInteractor$runStreamPipeline$12;
                                                heartbeatMonitor2 = heartbeatMonitor3;
                                            }
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                                            transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                                            transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                                            transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                                            mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                                            if (mo15425a != coroutineSingletons) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        j4 = 32;
                        j5 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        DictationReliabilitySnapshot dictationReliabilitySnapshot3 = (DictationReliabilitySnapshot) transcribeGrpcInteractor$runStreamPipeline$12.L$2;
                        Channel<byte[]> channel3 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$0;
                        AbstractC3244b.m14748b(obj);
                        dictationReliabilitySnapshot2 = dictationReliabilitySnapshot3;
                        channel2 = channel3;
                        Pair pair2 = (Pair) obj;
                        dt3 dt3Var2 = (dt3) pair2.f27293d;
                        RequestOuterClass.Request applyFreshStyleConfig$Flow_App_shared2 = this.requestBuilder.applyFreshStyleConfig$Flow_App_shared((RequestOuterClass.Request) pair2.f27294e);
                        BufferedChannel m15428a2 = ChannelKt.m15428a(Integer.MAX_VALUE, 6, null);
                        m15428a2.mo12711d(applyFreshStyleConfig$Flow_App_shared2);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: queued Init message as first request");
                        TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub transcriptionServiceCoroutineStub2 = new TranscriptionServiceGrpcKt.TranscriptionServiceCoroutineStub(getManagedChannel(dictationReliabilitySnapshot2), mb0Var, i5, z2 ? 1 : 0);
                        if (dictationReliabilitySnapshot2.isEnabled()) {
                        }
                        j6 = j5;
                        bufferedChannel = m15428a2;
                        heartbeatMonitor2 = heartbeatMonitor;
                        boolean z32 = true;
                        th = null;
                        i = 0;
                        Job m15240d2 = BuildersKt.m15240d(this.coroutineScope, null, null, new TranscribeGrpcInteractor$runStreamPipeline$task$1(transcriptionServiceCoroutineStub2, bufferedChannel, dt3Var2, this, j6, heartbeatMonitor2, null), 3);
                        synchronized (this.sessionLock) {
                        }
                        break;
                    case 2:
                        j4 = 32;
                        z = transcribeGrpcInteractor$runStreamPipeline$12.Z$0;
                        long j11 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        channelIterator = (ChannelIterator) transcribeGrpcInteractor$runStreamPipeline$12.L$14;
                        AudioBatcher audioBatcher4 = (AudioBatcher) transcribeGrpcInteractor$runStreamPipeline$12.L$13;
                        HeartbeatMonitor heartbeatMonitor7 = (HeartbeatMonitor) transcribeGrpcInteractor$runStreamPipeline$12.L$10;
                        ?? r11 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$7;
                        AbstractC3244b.m14748b(obj);
                        th = null;
                        audioBatcher2 = audioBatcher4;
                        heartbeatMonitor2 = heartbeatMonitor7;
                        i = 0;
                        j7 = j11;
                        bufferedChannel2 = r11;
                        j2 = j7;
                        sendChannel = bufferedChannel2;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        return coroutineSingletons;
                    case 3:
                        j4 = 32;
                        z = transcribeGrpcInteractor$runStreamPipeline$12.Z$0;
                        long j12 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        byte[] bArr3 = (byte[]) transcribeGrpcInteractor$runStreamPipeline$12.L$15;
                        ChannelIterator channelIterator3 = (ChannelIterator) transcribeGrpcInteractor$runStreamPipeline$12.L$14;
                        AudioBatcher audioBatcher5 = (AudioBatcher) transcribeGrpcInteractor$runStreamPipeline$12.L$13;
                        heartbeatMonitor3 = (HeartbeatMonitor) transcribeGrpcInteractor$runStreamPipeline$12.L$10;
                        ?? r12 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$7;
                        AbstractC3244b.m14748b(obj);
                        th = null;
                        it = channelIterator3;
                        i = 0;
                        bArr = bArr3;
                        j6 = j12;
                        audioBatcher = audioBatcher5;
                        bufferedChannel = r12;
                        if (heartbeatMonitor3 == null) {
                        }
                        transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                        transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                        transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                        mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                        if (mo15425a != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 4:
                        z = transcribeGrpcInteractor$runStreamPipeline$12.Z$0;
                        long j13 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        List<byte[]> list = (List) transcribeGrpcInteractor$runStreamPipeline$12.L$16;
                        channelIterator2 = (ChannelIterator) transcribeGrpcInteractor$runStreamPipeline$12.L$14;
                        j4 = 32;
                        audioBatcher2 = (AudioBatcher) transcribeGrpcInteractor$runStreamPipeline$12.L$13;
                        HeartbeatMonitor heartbeatMonitor8 = (HeartbeatMonitor) transcribeGrpcInteractor$runStreamPipeline$12.L$10;
                        ?? r112 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$7;
                        AbstractC3244b.m14748b(obj);
                        add = list;
                        th = null;
                        j9 = j13;
                        heartbeatMonitor2 = heartbeatMonitor8;
                        i = 0;
                        bufferedChannel4 = r112;
                        if (heartbeatMonitor2 != null) {
                        }
                        it = channelIterator2;
                        j8 = j9;
                        bufferedChannel3 = bufferedChannel4;
                        j6 = j8;
                        bufferedChannel = bufferedChannel3;
                        audioBatcher = audioBatcher2;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$7 = bufferedChannel;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$13 = audioBatcher;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$14 = it;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$15 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$16 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j6;
                        transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                        transcribeGrpcInteractor$runStreamPipeline$12.label = 2;
                        mo15425a = it.mo15425a(transcribeGrpcInteractor$runStreamPipeline$12);
                        if (mo15425a != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 5:
                        z = transcribeGrpcInteractor$runStreamPipeline$12.Z$0;
                        long j14 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        List<byte[]> list2 = (List) transcribeGrpcInteractor$runStreamPipeline$12.L$14;
                        heartbeatMonitor4 = (HeartbeatMonitor) transcribeGrpcInteractor$runStreamPipeline$12.L$10;
                        SendChannel sendChannel4 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$7;
                        AbstractC3244b.m14748b(obj);
                        flush = list2;
                        th = null;
                        j10 = j14;
                        j4 = 32;
                        i = 0;
                        sendChannel3 = sendChannel4;
                        if (heartbeatMonitor4 != null) {
                        }
                        heartbeatMonitor2 = heartbeatMonitor4;
                        j2 = j10;
                        sendChannel = sendChannel3;
                        sendChannel2 = sendChannel;
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: audio queue drained, sending commit");
                        buildCommitRequest = this.requestBuilder.buildCommitRequest();
                        transcribeGrpcInteractor$runStreamPipeline$12.L$0 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$1 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$2 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$3 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$4 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$5 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$6 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$7 = sendChannel2;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$8 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$9 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$10 = heartbeatMonitor2;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$11 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$12 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$13 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.L$14 = th;
                        transcribeGrpcInteractor$runStreamPipeline$12.J$0 = j2;
                        transcribeGrpcInteractor$runStreamPipeline$12.Z$0 = z;
                        transcribeGrpcInteractor$runStreamPipeline$12.label = 6;
                        if (sendChannel2.mo12712j(transcribeGrpcInteractor$runStreamPipeline$12, buildCommitRequest) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 6:
                        j3 = transcribeGrpcInteractor$runStreamPipeline$12.J$0;
                        heartbeatMonitor5 = (HeartbeatMonitor) transcribeGrpcInteractor$runStreamPipeline$12.L$10;
                        sendChannel2 = (Channel) transcribeGrpcInteractor$runStreamPipeline$12.L$7;
                        AbstractC3244b.m14748b(obj);
                        th = null;
                        if (heartbeatMonitor5 != null) {
                        }
                        sendChannel2.mo12713k(th);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: commit sent and request channel closed");
                        return Unit.f27308a;
                    default:
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        transcribeGrpcInteractor$runStreamPipeline$1 = new TranscribeGrpcInteractor$runStreamPipeline$1(this, nv0Var);
        j2 = i3;
        TranscribeGrpcInteractor$runStreamPipeline$1 transcribeGrpcInteractor$runStreamPipeline$122 = transcribeGrpcInteractor$runStreamPipeline$1;
        Object obj2 = transcribeGrpcInteractor$runStreamPipeline$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        j3 = transcribeGrpcInteractor$runStreamPipeline$122.label;
        int i52 = 2;
        int i62 = 1;
        mb0 mb0Var2 = null;
        boolean z22 = false;
        switch (j3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runStreamPipeline$lambda$0(TranscribeGrpcInteractor transcribeGrpcInteractor, long j, StreamStallReason streamStallReason) {
        streamStallReason.getClass();
        transcribeGrpcInteractor.onStreamStalled(streamStallReason, j);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runStreamPipeline$lambda$1(TranscribeGrpcInteractor transcribeGrpcInteractor, long j, StreamStallReason streamStallReason) {
        streamStallReason.getClass();
        transcribeGrpcInteractor.onStreamDegraded(streamStallReason, j);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendContext$default(TranscribeGrpcInteractor transcribeGrpcInteractor, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            list = null;
        }
        transcribeGrpcInteractor.sendContext(str, str2, str3, str4, str5, str6, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object connect(String str, DictationReliabilitySnapshot dictationReliabilitySnapshot, nv0<? super Long> nv0Var) {
        TranscribeGrpcInteractor$connect$1 transcribeGrpcInteractor$connect$1;
        int i;
        CoroutineContext f28564w;
        Mutex mutex;
        String str2;
        DictationReliabilitySnapshot dictationReliabilitySnapshot2;
        State state;
        long incrementAndGet;
        try {
            if (nv0Var instanceof TranscribeGrpcInteractor$connect$1) {
                transcribeGrpcInteractor$connect$1 = (TranscribeGrpcInteractor$connect$1) nv0Var;
                int i2 = transcribeGrpcInteractor$connect$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeGrpcInteractor$connect$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeGrpcInteractor$connect$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeGrpcInteractor$connect$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        f28564w = transcribeGrpcInteractor$connect$1.getF28564w();
                        Mutex mutex2 = this.stateMutex;
                        transcribeGrpcInteractor$connect$1.L$0 = str;
                        transcribeGrpcInteractor$connect$1.L$1 = dictationReliabilitySnapshot;
                        transcribeGrpcInteractor$connect$1.L$2 = f28564w;
                        transcribeGrpcInteractor$connect$1.L$3 = mutex2;
                        transcribeGrpcInteractor$connect$1.label = 1;
                        if (mutex2.mo15604g(transcribeGrpcInteractor$connect$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        mutex = mutex2;
                        str2 = str;
                        dictationReliabilitySnapshot2 = dictationReliabilitySnapshot;
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex = (Mutex) transcribeGrpcInteractor$connect$1.L$3;
                        f28564w = (CoroutineContext) transcribeGrpcInteractor$connect$1.L$2;
                        DictationReliabilitySnapshot dictationReliabilitySnapshot3 = (DictationReliabilitySnapshot) transcribeGrpcInteractor$connect$1.L$1;
                        str2 = (String) transcribeGrpcInteractor$connect$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        dictationReliabilitySnapshot2 = dictationReliabilitySnapshot3;
                    }
                    JobKt.m15338d(f28564w);
                    state = (State) this._state.getValue();
                    if (!Intrinsics.m14858c(state, State.Idle.INSTANCE) && !(state instanceof State.Error)) {
                        throw new GrpcClientError.InvalidState("Cannot connect from state: " + state);
                    }
                    synchronized (this.sessionLock) {
                        try {
                            JobKt.m15338d(f28564w);
                            this._fallbackInfo.set(null);
                            this.stallReason.set(null);
                            this.degradedReason.set(null);
                            incrementAndGet = this.sessionGeneration.incrementAndGet();
                            this.reliability = dictationReliabilitySnapshot2;
                            this.endOfAudioSignal = dictationReliabilitySnapshot2.isEnabled() ? CompletableDeferredKt.m15279a() : null;
                            synchronized (this.contextLock) {
                                this.pendingContextRequests.clear();
                            }
                            Job job = this.prefetchTask;
                            if (job != null) {
                                ((JobSupport) job).mo15328e(null);
                            }
                            this.sessionTranscriptionId = str2;
                            Deferred<Pair<dt3, RequestOuterClass.Request>> m15238b = BuildersKt.m15238b(this.coroutineScope, null, new TranscribeGrpcInteractor$connect$2$installed$1$sessionPrefetch$1(this, str2, null), 3);
                            this.prefetchTask = m15238b;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: started prefetching metadata and init request");
                            BufferedChannel m15428a = ChannelKt.m15428a(Integer.MAX_VALUE, 6, null);
                            this.audioQueue = m15428a;
                            this.hasEnqueuedAudio = false;
                            this.zeroAudioCommitted = false;
                            this.streamPipelineJob = BuildersKt.m15240d(this.coroutineScope, null, null, new TranscribeGrpcInteractor$connect$2$installed$1$2(this, incrementAndGet, m15428a, m15238b, dictationReliabilitySnapshot2, null), 3);
                            this._state.setValue(State.Connected.INSTANCE);
                        } finally {
                        }
                    }
                    this.refreshDictationUrl.invoke();
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: connected, pipeline launched");
                    Long l = new Long(incrementAndGet);
                    mutex.mo15605p(null);
                    return l;
                }
            }
            JobKt.m15338d(f28564w);
            state = (State) this._state.getValue();
            if (!Intrinsics.m14858c(state, State.Idle.INSTANCE)) {
                throw new GrpcClientError.InvalidState("Cannot connect from state: " + state);
            }
            synchronized (this.sessionLock) {
            }
        } catch (Throwable th) {
            mutex.mo15605p(null);
            throw th;
        }
        transcribeGrpcInteractor$connect$1 = new TranscribeGrpcInteractor$connect$1(this, nv0Var);
        Object obj2 = transcribeGrpcInteractor$connect$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeGrpcInteractor$connect$1.label;
        if (i != 0) {
        }
    }

    public final StreamStallReason consumeDegradedReason() {
        return this.degradedReason.getAndSet(null);
    }

    public final FallbackInfo consumeFallbackInfo() {
        return this._fallbackInfo.getAndSet(null);
    }

    public final StreamStallReason consumeStallReason() {
        return this.stallReason.getAndSet(null);
    }

    public final Pair<Flow<TranscribeGrpcStreamResponse>, Flow<Unit>> createSessionChannels() {
        BufferedChannel m15428a = ChannelKt.m15428a(0, 7, null);
        BufferedChannel m15428a2 = ChannelKt.m15428a(-1, 6, null);
        synchronized (this.sessionLock) {
            closeSessionChannels();
            this._responseChannel = m15428a;
            this._completionChannel = m15428a2;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: created fresh session channels");
        return new Pair<>(FlowKt.m15452D(m15428a), FlowKt.m15452D(m15428a2));
    }

    public final void disconnect() {
        synchronized (this.sessionLock) {
            try {
                this.sessionGeneration.incrementAndGet();
                State state = (State) this._state.getValue();
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: disconnecting from state " + state);
                Job job = this.prefetchTask;
                if (job != null) {
                    ((JobSupport) job).mo15328e(null);
                }
                this.prefetchTask = null;
                synchronized (this.contextLock) {
                    try {
                        this.pendingContextRequests.clear();
                        Channel<RequestOuterClass.Request> channel = this.requestChannel;
                        if (channel != null) {
                            channel.mo12713k(null);
                        }
                        this.requestChannel = null;
                    } finally {
                    }
                }
                Channel<byte[]> channel2 = this.audioQueue;
                if (channel2 != null) {
                    channel2.mo12713k(null);
                }
                this.audioQueue = null;
                this.hasEnqueuedAudio = false;
                CompletableDeferred<Unit> completableDeferred = this.endOfAudioSignal;
                if (completableDeferred != null) {
                    completableDeferred.m15277O(Unit.f27308a);
                }
                this.endOfAudioSignal = null;
                HeartbeatMonitor heartbeatMonitor = this.heartbeatMonitor;
                if (heartbeatMonitor != null) {
                    heartbeatMonitor.stop();
                }
                this.heartbeatMonitor = null;
                Job job2 = this.streamPipelineJob;
                if (job2 != null) {
                    job2.mo15328e(null);
                }
                this.streamPipelineJob = null;
                Job job3 = this.clientTask;
                if (job3 != null) {
                    job3.mo15328e(null);
                }
                this.clientTask = null;
                closeSessionChannels();
                yk3 yk3Var = this.managedChannel;
                if (yk3Var != null) {
                    try {
                        yk3Var.mo12881l();
                    } catch (Exception e) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: error shutting down channel: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                    }
                }
                this.managedChannel = null;
                Object value = this._state.getValue();
                State.Idle idle = State.Idle.INSTANCE;
                if (!Intrinsics.m14858c(value, idle)) {
                    this._state.setValue(idle);
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: disconnected and reset to Idle");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AudioEnqueueResult enqueueAudio(byte[] audioData) {
        audioData.getClass();
        boolean z = true;
        this.hasEnqueuedAudio = true;
        Channel<byte[]> channel = this.audioQueue;
        ChannelResult m15429a = channel != null ? ChannelResult.m15429a(channel.mo12711d(audioData)) : null;
        if (m15429a != null && !(m15429a.f28729a instanceof ChannelResult.Failed)) {
            return AudioEnqueueResult.QUEUED;
        }
        if (m15429a != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: audio chunk dropped (queue closed or failed)", (Throwable) null, 4, (Object) null);
        }
        synchronized (this.sessionLock) {
            try {
                if (channel == null) {
                    z = this.zeroAudioCommitted;
                } else if (channel != this.commitClosedQueue) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? AudioEnqueueResult.DROPPED_AFTER_COMMIT : AudioEnqueueResult.DROPPED;
    }

    public final FallbackInfo getFallbackInfo() {
        return this._fallbackInfo.get();
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final boolean sendCommit() {
        CompletableDeferred<Unit> completableDeferred;
        Channel<byte[]> channel;
        Long valueOf;
        if (this.hasEnqueuedAudio) {
            if (((State) this._state.getValue()) instanceof State.Error) {
                return false;
            }
            synchronized (this.sessionLock) {
                completableDeferred = this.endOfAudioSignal;
                channel = this.audioQueue;
                valueOf = Long.valueOf(this.reliability.getConfig().getCommitDrainGraceMs());
            }
            long longValue = valueOf.longValue();
            if (completableDeferred != null) {
                BuildersKt.m15240d(this.coroutineScope, null, null, new TranscribeGrpcInteractor$sendCommit$3(longValue <= 2000 ? longValue : 2000L, this, channel, completableDeferred, null), 3);
                return false;
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: closing audio queue to trigger commit");
            closeForCommit(channel);
            return false;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: zero-audio commit, signaling completion immediately");
        synchronized (this.sessionLock) {
            try {
                this.sessionGeneration.incrementAndGet();
                this.zeroAudioCommitted = this.audioQueue != null;
                this.commitClosedQueue = this.audioQueue;
                Channel<byte[]> channel2 = this.audioQueue;
                if (channel2 != null) {
                    channel2.mo12713k(null);
                }
                this.audioQueue = null;
                Job job = this.streamPipelineJob;
                if (job != null) {
                    job.mo15328e(null);
                }
                this.streamPipelineJob = null;
                HeartbeatMonitor heartbeatMonitor = this.heartbeatMonitor;
                if (heartbeatMonitor != null) {
                    heartbeatMonitor.stop();
                }
                this.heartbeatMonitor = null;
                CompletableDeferred<Unit> completableDeferred2 = this.endOfAudioSignal;
                if (completableDeferred2 != null) {
                    completableDeferred2.m15277O(Unit.f27308a);
                }
                this.endOfAudioSignal = null;
                Channel<Unit> channel3 = this._completionChannel;
                if (channel3 != null) {
                    ChannelResult.m15429a(channel3.mo12711d(Unit.f27308a));
                }
                this._state.setValue(State.Idle.INSTANCE);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public final void sendContext(String packageName, String browserUrl, String textBeforeCursor, String textAfterCursor, String selectedText, String nearestTexts, List<String> parsedNames) {
        RequestOuterClass.Request buildContextRequest = this.requestBuilder.buildContextRequest(packageName, browserUrl, textBeforeCursor, textAfterCursor, selectedText, nearestTexts, parsedNames);
        synchronized (this.contextLock) {
            try {
                Channel<RequestOuterClass.Request> channel = this.requestChannel;
                if (channel != null) {
                    if (channel.mo12711d(buildContextRequest) instanceof ChannelResult.Failed) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: failed to send context message (channel closed or full)", (Throwable) null, 4, (Object) null);
                    } else {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: context message sent");
                    }
                } else if (Intrinsics.m14858c(this._state.getValue(), State.Connected.INSTANCE)) {
                    this.pendingContextRequests.addLast(buildContextRequest);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: context message queued (channel not ready yet)");
                } else {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcStreamingClient: discarding context message (state=" + this._state.getValue() + ")", (Throwable) null, 4, (Object) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setFallbackInfo(FallbackReason reason, String errorMessage) {
        reason.getClass();
        errorMessage.getClass();
        this._fallbackInfo.compareAndSet(null, new FallbackInfo(reason, errorMessage));
    }

    public final void signalEndOfAudio() {
        CompletableDeferred<Unit> completableDeferred;
        synchronized (this.sessionLock) {
            completableDeferred = this.endOfAudioSignal;
        }
        if (completableDeferred != null) {
            completableDeferred.m15277O(Unit.f27308a);
        }
    }

    public final void warmConnection() {
        DictationReliabilitySnapshot peek = this.reliabilityGate.peek();
        if (peek.isEnabled()) {
            BuildersKt.m15240d(this.coroutineScope, null, null, new TranscribeGrpcInteractor$warmConnection$1(this, peek, null), 3);
        }
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "NotConnected", "InvalidState", "Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError$InvalidState;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError$NotConnected;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class GrpcClientError extends Exception {

        @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError$InvalidState;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError;", "message", "", "<init>", "(Ljava/lang/String;)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class InvalidState extends GrpcClientError {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InvalidState(String str) {
                super("Invalid state: " + str, null);
                str.getClass();
            }
        }

        @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError$NotConnected;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$GrpcClientError;", "<init>", "()V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class NotConnected extends GrpcClientError {
            public NotConnected() {
                super("gRPC client is not connected", null);
            }
        }

        public /* synthetic */ GrpcClientError(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private GrpcClientError(String str) {
            super(str);
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "", "<init>", "()V", "Idle", "Connected", "Closed", "Error", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Closed;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Connected;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Error;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Idle;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class State {

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Closed;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Closed extends State {
            public static final Closed INSTANCE = new Closed();

            private Closed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Closed);
            }

            public int hashCode() {
                return 152225335;
            }

            public String toString() {
                return "Closed";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Connected;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Connected extends State {
            public static final Connected INSTANCE = new Connected();

            private Connected() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Connected);
            }

            public int hashCode() {
                return -637610402;
            }

            public String toString() {
                return "Connected";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Error;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Error extends State {
            private final Throwable exception;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(Throwable th) {
                super(null);
                th.getClass();
                this.exception = th;
            }

            public static /* synthetic */ Error copy$default(Error error, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = error.exception;
                }
                return error.copy(th);
            }

            /* renamed from: component1, reason: from getter */
            public final Throwable getException() {
                return this.exception;
            }

            public final Error copy(Throwable exception) {
                exception.getClass();
                return new Error(exception);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m14858c(this.exception, ((Error) other).exception);
            }

            public final Throwable getException() {
                return this.exception;
            }

            public int hashCode() {
                return this.exception.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.exception + ")";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcInteractor$State$Idle;", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Idle extends State {
            public static final Idle INSTANCE = new Idle();

            private Idle() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Idle);
            }

            public int hashCode() {
                return -1054418081;
            }

            public String toString() {
                return "Idle";
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TranscribeGrpcInteractor(GrpcRequestBuilder grpcRequestBuilder, DictationStateManager dictationStateManager, GrpcGeoProber grpcGeoProber, DictationReliabilityGate dictationReliabilityGate, GrpcChannelProvider grpcChannelProvider) {
        this(grpcRequestBuilder, dictationStateManager, grpcGeoProber, dictationReliabilityGate, grpcChannelProvider, new uj5(25));
        grpcRequestBuilder.getClass();
        dictationStateManager.getClass();
        grpcGeoProber.getClass();
        dictationReliabilityGate.getClass();
        grpcChannelProvider.getClass();
    }

    public final void disconnect(long expectedGeneration) {
        synchronized (this.sessionLock) {
            if (this.sessionGeneration.get() != expectedGeneration) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcStreamingClient: session " + expectedGeneration + " already replaced, skipping disconnect");
                return;
            }
            disconnect();
        }
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractorKt.java =====
package com.wispr.transcription;

import com.wispr.data.styles.StyleCategory;
import com.wispr.flow.openapi.models.PersonalizationStyle;
import flow_api.p014v1.ContextOuterClass;
import flow_api.p014v1.Personalization;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000&\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u000e\u0010\u000b\u001a\u00020\f*\u0004\u0018\u00010\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14736d2 = {"BYTES_PER_MILLISECOND", "", "ZERO_UUID", "", "MAX_COMMIT_DRAIN_GRACE_MS", "validUuidOrZero", "raw", "toProtoAppType", "Lflow_api/v1/ContextOuterClass$AppType;", "category", "Lcom/wispr/data/styles/StyleCategory;", "toProtoWritingStyle", "Lflow_api/v1/Personalization$WritingStyle;", "Lcom/wispr/flow/openapi/models/PersonalizationStyle;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractorKt {
    private static final long BYTES_PER_MILLISECOND = 32;
    private static final long MAX_COMMIT_DRAIN_GRACE_MS = 2000;
    private static final String ZERO_UUID = "00000000-0000-0000-0000-000000000000";

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StyleCategory.values().length];
            try {
                iArr[StyleCategory.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleCategory.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleCategory.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StyleCategory.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PersonalizationStyle.values().length];
            try {
                iArr2[PersonalizationStyle.Formal.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PersonalizationStyle.Casual.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PersonalizationStyle.VeryCasual.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PersonalizationStyle.Excited.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PersonalizationStyle.Genz.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PersonalizationStyle.Default.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContextOuterClass.AppType toProtoAppType(StyleCategory styleCategory) {
        int i = WhenMappings.$EnumSwitchMapping$0[styleCategory.ordinal()];
        if (i == 1) {
            return ContextOuterClass.AppType.APP_TYPE_PERSONAL_MESSAGING;
        }
        if (i == 2) {
            return ContextOuterClass.AppType.APP_TYPE_WORK_MESSAGING;
        }
        if (i == 3) {
            return ContextOuterClass.AppType.APP_TYPE_EMAIL;
        }
        if (i == 4) {
            return ContextOuterClass.AppType.APP_TYPE_OTHER;
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Personalization.WritingStyle toProtoWritingStyle(PersonalizationStyle personalizationStyle) {
        switch (personalizationStyle == null ? -1 : WhenMappings.$EnumSwitchMapping$1[personalizationStyle.ordinal()]) {
            case -1:
            case 5:
            case 6:
                return Personalization.WritingStyle.WRITING_STYLE_UNSPECIFIED;
            case 0:
            default:
                ra0.m18540d();
                return null;
            case 1:
                return Personalization.WritingStyle.WRITING_STYLE_FORMAL;
            case 2:
                return Personalization.WritingStyle.WRITING_STYLE_CASUAL;
            case 3:
                return Personalization.WritingStyle.WRITING_STYLE_VERY_CASUAL;
            case 4:
                return Personalization.WritingStyle.WRITING_STYLE_EXCITED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validUuidOrZero(String str) {
        if (str != null && !StringsKt.m15169N(str)) {
            try {
                String uuid = UUID.fromString(str).toString();
                uuid.getClass();
                return uuid;
            } catch (IllegalArgumentException unused) {
            }
        }
        return "00000000-0000-0000-0000-000000000000";
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcInteractor_Factory.java =====
package com.wispr.transcription;

import com.wispr.grpc.GrpcChannelProvider;
import com.wispr.grpc.GrpcGeoProber;
import p000.xw4;

/* loaded from: classes3.dex */
public final class TranscribeGrpcInteractor_Factory implements xw4 {
    private final xw4 channelProvider;
    private final xw4 grpcGeoProberProvider;
    private final xw4 reliabilityGateProvider;
    private final xw4 requestBuilderProvider;
    private final xw4 stateManagerProvider;

    private TranscribeGrpcInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.requestBuilderProvider = xw4Var;
        this.stateManagerProvider = xw4Var2;
        this.grpcGeoProberProvider = xw4Var3;
        this.reliabilityGateProvider = xw4Var4;
        this.channelProvider = xw4Var5;
    }

    public static TranscribeGrpcInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new TranscribeGrpcInteractor_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static TranscribeGrpcInteractor newInstance(GrpcRequestBuilder grpcRequestBuilder, DictationStateManager dictationStateManager, GrpcGeoProber grpcGeoProber, DictationReliabilityGate dictationReliabilityGate, GrpcChannelProvider grpcChannelProvider) {
        return new TranscribeGrpcInteractor(grpcRequestBuilder, dictationStateManager, grpcGeoProber, dictationReliabilityGate, grpcChannelProvider);
    }

    @Override // p000.yw4
    public TranscribeGrpcInteractor get() {
        return newInstance((GrpcRequestBuilder) this.requestBuilderProvider.get(), (DictationStateManager) this.stateManagerProvider.get(), (GrpcGeoProber) this.grpcGeoProberProvider.get(), (DictationReliabilityGate) this.reliabilityGateProvider.get(), (GrpcChannelProvider) this.channelProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/TranscribeGrpcStreamResponse.java =====
package com.wispr.transcription;

import com.wispr.data.transcription.ServerTranscriptionStats;
import com.wispr.shared.analytics.PasteTextStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "", "plainText", "", "rawText", "formattedText", "detectedLanguage", "audioDurationSeconds", "", "serverStatus", "Lcom/wispr/shared/analytics/PasteTextStatus;", "serverStats", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/wispr/shared/analytics/PasteTextStatus;Lcom/wispr/data/transcription/ServerTranscriptionStats;)V", "getPlainText", "()Ljava/lang/String;", "getRawText", "getFormattedText", "getDetectedLanguage", "getAudioDurationSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getServerStatus", "()Lcom/wispr/shared/analytics/PasteTextStatus;", "getServerStats", "()Lcom/wispr/data/transcription/ServerTranscriptionStats;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/wispr/shared/analytics/PasteTextStatus;Lcom/wispr/data/transcription/ServerTranscriptionStats;)Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TranscribeGrpcStreamResponse {
    private final Double audioDurationSeconds;
    private final String detectedLanguage;
    private final String formattedText;
    private final String plainText;
    private final String rawText;
    private final ServerTranscriptionStats serverStats;
    private final PasteTextStatus serverStatus;

    public TranscribeGrpcStreamResponse(String str, String str2, String str3, String str4, Double d, PasteTextStatus pasteTextStatus, ServerTranscriptionStats serverTranscriptionStats) {
        str.getClass();
        this.plainText = str;
        this.rawText = str2;
        this.formattedText = str3;
        this.detectedLanguage = str4;
        this.audioDurationSeconds = d;
        this.serverStatus = pasteTextStatus;
        this.serverStats = serverTranscriptionStats;
    }

    public static /* synthetic */ TranscribeGrpcStreamResponse copy$default(TranscribeGrpcStreamResponse transcribeGrpcStreamResponse, String str, String str2, String str3, String str4, Double d, PasteTextStatus pasteTextStatus, ServerTranscriptionStats serverTranscriptionStats, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transcribeGrpcStreamResponse.plainText;
        }
        if ((i & 2) != 0) {
            str2 = transcribeGrpcStreamResponse.rawText;
        }
        if ((i & 4) != 0) {
            str3 = transcribeGrpcStreamResponse.formattedText;
        }
        if ((i & 8) != 0) {
            str4 = transcribeGrpcStreamResponse.detectedLanguage;
        }
        if ((i & 16) != 0) {
            d = transcribeGrpcStreamResponse.audioDurationSeconds;
        }
        if ((i & 32) != 0) {
            pasteTextStatus = transcribeGrpcStreamResponse.serverStatus;
        }
        if ((i & 64) != 0) {
            serverTranscriptionStats = transcribeGrpcStreamResponse.serverStats;
        }
        PasteTextStatus pasteTextStatus2 = pasteTextStatus;
        ServerTranscriptionStats serverTranscriptionStats2 = serverTranscriptionStats;
        Double d2 = d;
        String str5 = str3;
        return transcribeGrpcStreamResponse.copy(str, str2, str5, str4, d2, pasteTextStatus2, serverTranscriptionStats2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPlainText() {
        return this.plainText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFormattedText() {
        return this.formattedText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getAudioDurationSeconds() {
        return this.audioDurationSeconds;
    }

    /* renamed from: component6, reason: from getter */
    public final PasteTextStatus getServerStatus() {
        return this.serverStatus;
    }

    /* renamed from: component7, reason: from getter */
    public final ServerTranscriptionStats getServerStats() {
        return this.serverStats;
    }

    public final TranscribeGrpcStreamResponse copy(String plainText, String rawText, String formattedText, String detectedLanguage, Double audioDurationSeconds, PasteTextStatus serverStatus, ServerTranscriptionStats serverStats) {
        plainText.getClass();
        return new TranscribeGrpcStreamResponse(plainText, rawText, formattedText, detectedLanguage, audioDurationSeconds, serverStatus, serverStats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscribeGrpcStreamResponse)) {
            return false;
        }
        TranscribeGrpcStreamResponse transcribeGrpcStreamResponse = (TranscribeGrpcStreamResponse) other;
        return Intrinsics.m14858c(this.plainText, transcribeGrpcStreamResponse.plainText) && Intrinsics.m14858c(this.rawText, transcribeGrpcStreamResponse.rawText) && Intrinsics.m14858c(this.formattedText, transcribeGrpcStreamResponse.formattedText) && Intrinsics.m14858c(this.detectedLanguage, transcribeGrpcStreamResponse.detectedLanguage) && Intrinsics.m14858c(this.audioDurationSeconds, transcribeGrpcStreamResponse.audioDurationSeconds) && this.serverStatus == transcribeGrpcStreamResponse.serverStatus && Intrinsics.m14858c(this.serverStats, transcribeGrpcStreamResponse.serverStats);
    }

    public final Double getAudioDurationSeconds() {
        return this.audioDurationSeconds;
    }

    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    public final String getFormattedText() {
        return this.formattedText;
    }

    public final String getPlainText() {
        return this.plainText;
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final ServerTranscriptionStats getServerStats() {
        return this.serverStats;
    }

    public final PasteTextStatus getServerStatus() {
        return this.serverStatus;
    }

    public int hashCode() {
        int hashCode = this.plainText.hashCode() * 31;
        String str = this.rawText;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.formattedText;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.detectedLanguage;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.audioDurationSeconds;
        int hashCode5 = (hashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        PasteTextStatus pasteTextStatus = this.serverStatus;
        int hashCode6 = (hashCode5 + (pasteTextStatus == null ? 0 : pasteTextStatus.hashCode())) * 31;
        ServerTranscriptionStats serverTranscriptionStats = this.serverStats;
        return hashCode6 + (serverTranscriptionStats != null ? serverTranscriptionStats.hashCode() : 0);
    }

    public String toString() {
        String str = this.plainText;
        String str2 = this.rawText;
        String str3 = this.formattedText;
        String str4 = this.detectedLanguage;
        Double d = this.audioDurationSeconds;
        PasteTextStatus pasteTextStatus = this.serverStatus;
        ServerTranscriptionStats serverTranscriptionStats = this.serverStats;
        StringBuilder m11491m = AbstractC2387g.m11491m("TranscribeGrpcStreamResponse(plainText=", str, ", rawText=", str2, ", formattedText=");
        xp5.m20992x(m11491m, str3, ", detectedLanguage=", str4, ", audioDurationSeconds=");
        m11491m.append(d);
        m11491m.append(", serverStatus=");
        m11491m.append(pasteTextStatus);
        m11491m.append(", serverStats=");
        m11491m.append(serverTranscriptionStats);
        m11491m.append(")");
        return m11491m.toString();
    }

    public /* synthetic */ TranscribeGrpcStreamResponse(String str, String str2, String str3, String str4, Double d, PasteTextStatus pasteTextStatus, ServerTranscriptionStats serverTranscriptionStats, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, d, (i & 32) != 0 ? null : pasteTextStatus, (i & 64) != 0 ? null : serverTranscriptionStats);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor$cleanup$2.java =====
package com.wispr.transcription;

import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import p000.fy6;
import p000.nv0;
import p000.o26;
import p000.ra0;
import p000.sz0;
import p000.sz4;
import p000.uj1;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeInteractor$cleanup$2", m19201f = "TranscribeInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeInteractor$cleanup$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<y63> $httpLazyToShutdown;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeInteractor$cleanup$2(Ref$ObjectRef<y63> ref$ObjectRef, nv0<? super TranscribeInteractor$cleanup$2> nv0Var) {
        super(2, nv0Var);
        this.$httpLazyToShutdown = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new TranscribeInteractor$cleanup$2(this.$httpLazyToShutdown, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeInteractor$cleanup$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Socket socket;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        ((ThreadPoolExecutor) ((OkHttpClient) ((y63) this.$httpLazyToShutdown.f27388d).getF27288d()).f33532a.m20048a()).shutdown();
        uj1 uj1Var = (uj1) ((OkHttpClient) ((y63) this.$httpLazyToShutdown.f27388d).getF27288d()).f33531E.f37120e;
        Iterator it = ((ConcurrentLinkedQueue) uj1Var.f39618e).iterator();
        it.getClass();
        while (it.hasNext()) {
            sz4 sz4Var = (sz4) it.next();
            sz4Var.getClass();
            synchronized (sz4Var) {
                if (sz4Var.f38091q.isEmpty()) {
                    it.remove();
                    sz4Var.f38085k = true;
                    socket = sz4Var.f38080f;
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                fy6.m11460c(socket);
            }
        }
        if (((ConcurrentLinkedQueue) uj1Var.f39618e).isEmpty()) {
            ((o26) uj1Var.f39616c).m17362a();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor$transcribeAndFormat$2.java =====
package com.wispr.transcription;

import android.util.Base64;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.dq3;
import p000.ep4;
import p000.f35;
import p000.fy6;
import p000.h45;
import p000.i45;
import p000.l45;
import p000.m45;
import p000.n45;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.ra7;
import p000.rz4;
import p000.s55;
import p000.sx2;
import p000.sz0;
import p000.tu1;
import p000.y54;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeInteractor$transcribeAndFormat$2", m19201f = "TranscribeInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeInteractor$transcribeAndFormat$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super TranscribeInteractor.HttpFallbackOutcome>, Object> {
    final /* synthetic */ List<String> $axContextWords;
    final /* synthetic */ Long $callTimeoutMs;
    final /* synthetic */ File $file;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TranscribeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeInteractor$transcribeAndFormat$2(File file, TranscribeInteractor transcribeInteractor, Long l, List<String> list, nv0<? super TranscribeInteractor$transcribeAndFormat$2> nv0Var) {
        super(2, nv0Var);
        this.$file = file;
        this.this$0 = transcribeInteractor;
        this.$callTimeoutMs = l;
        this.$axContextWords = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeInteractor$transcribeAndFormat$2 transcribeInteractor$transcribeAndFormat$2 = new TranscribeInteractor$transcribeAndFormat$2(this.$file, this.this$0, this.$callTimeoutMs, this.$axContextWords, nv0Var);
        transcribeInteractor$transcribeAndFormat$2.L$0 = obj;
        return transcribeInteractor$transcribeAndFormat$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super TranscribeInteractor.HttpFallbackOutcome> nv0Var) {
        return ((TranscribeInteractor$transcribeAndFormat$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscribeInteractor.HttpFallbackFailure classifyFallbackException;
        TranscribeRepository transcribeRepository;
        String str;
        OkHttpClient httpClient;
        TranscribeInteractor.HttpFallbackOutcome.Failure failure;
        OkHttpClient httpClient2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            String encodeToString = Base64.encodeToString(tu1.m19591a(this.$file), 2);
            JSONObject jSONObject = new JSONObject();
            List<String> list = this.$axContextWords;
            TranscribeInteractor transcribeInteractor = this.this$0;
            jSONObject.put("audio", encodeToString);
            if (list != null && !list.isEmpty()) {
                jSONObject.put("ax_context", new JSONArray((Collection) list));
            }
            transcribeRepository = transcribeInteractor.transcribeRepository;
            List<String> preferredLanguageCodes = transcribeRepository.getPreferredLanguageCodes();
            if (preferredLanguageCodes.isEmpty()) {
                preferredLanguageCodes = null;
            }
            if (preferredLanguageCodes != null) {
                jSONObject.put("language", new JSONArray((Collection) preferredLanguageCodes));
            }
            Regex regex = dq3.f16216e;
            dq3 m18609y = ra7.m18609y("application/json; charset=utf-8");
            l45 l45Var = n45.f31894a;
            String jSONObject2 = jSONObject.toString();
            jSONObject2.getClass();
            m45 m10196x = ep4.m10196x(jSONObject2, m18609y);
            h45 h45Var = new h45();
            str = this.this$0.transcribeUrl;
            h45Var.m12014f(str);
            h45Var.m12012d("POST", m10196x);
            i45 i45Var = new i45(h45Var);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "transcribeAndFormat: sending request to " + i45Var.f21222a);
            Long l = this.$callTimeoutMs;
            TranscribeInteractor transcribeInteractor2 = this.this$0;
            if (l != null) {
                long longValue = l.longValue();
                httpClient2 = transcribeInteractor2.getHttpClient();
                y54 m17616a = httpClient2.m17616a();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                timeUnit.getClass();
                m17616a.f43067x = fy6.m11459b(longValue, timeUnit);
                httpClient = new OkHttpClient(m17616a);
            } else {
                httpClient = transcribeInteractor2.getHttpClient();
            }
            httpClient.getClass();
            o55 m18852e = new rz4(httpClient, i45Var).m18852e();
            try {
                int i = m18852e.f33015v;
                if (m18852e.f33011U) {
                    s55 s55Var = m18852e.f33001B;
                    String m18906A = s55Var != null ? s55Var.m18906A() : null;
                    if (m18906A != null) {
                        JSONObject jSONObject3 = new JSONObject(m18906A);
                        String optString = jSONObject3.optString(AudioSharingTelemetry.Content.TEXT, "");
                        String optString2 = jSONObject3.optString("detected_language", null);
                        Double d = jSONObject3.has("total_time") ? new Double(jSONObject3.optDouble("total_time")) : null;
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "transcribeAndFormat: success, text length=" + optString.length());
                        TranscribeInteractor.HttpFallbackOutcome.Success success = new TranscribeInteractor.HttpFallbackOutcome.Success(new TranscribeInteractor.TranscribeAndFormatResult(optString, optString2, d));
                        m18852e.close();
                        return success;
                    }
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "transcribeAndFormat: empty response body", (Throwable) null, 4, (Object) null);
                    failure = new TranscribeInteractor.HttpFallbackOutcome.Failure(TranscribeInteractor.HttpFallbackFailure.EMPTY_BODY, null, 2, null);
                } else {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "transcribeAndFormat: failed with status " + i, (Throwable) null, 4, (Object) null);
                    failure = new TranscribeInteractor.HttpFallbackOutcome.Failure(TranscribeInteractor.HttpFallbackFailure.HTTP_STATUS, new Integer(i));
                }
                m18852e.close();
                return failure;
            } finally {
            }
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            classifyFallbackException = this.this$0.classifyFallbackException(e);
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), sx2.m19184p("transcribeAndFormat: failed kind=", classifyFallbackException.getKey(), " type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            return new TranscribeInteractor.HttpFallbackOutcome.Failure(classifyFallbackException, null, 2, null);
        }
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor$transcribeFile$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeInteractor", m19201f = "TranscribeInteractor.kt", m19202l = {168}, m19203m = "transcribeFile", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeInteractor$transcribeFile$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeInteractor$transcribeFile$1(TranscribeInteractor transcribeInteractor, nv0<? super TranscribeInteractor$transcribeFile$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transcribeFile(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor$transcribeFileAndEmit$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeInteractor", m19201f = "TranscribeInteractor.kt", m19202l = {132, 136}, m19203m = "transcribeFileAndEmit", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeInteractor$transcribeFileAndEmit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeInteractor$transcribeFileAndEmit$1(TranscribeInteractor transcribeInteractor, nv0<? super TranscribeInteractor$transcribeFileAndEmit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transcribeFileAndEmit(null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor.java =====
package com.wispr.transcription;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.C1720d;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.transcription.FileTranscribeResult;
import com.wispr.data.transcription.TranscribeResult;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.support.submission.SupportAttachmentReaderKt;
import com.wispr.transcription.FileTranscribeTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.invoke.VarHandle;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.OkHttpClient;
import p000.AbstractC2387g;
import p000.C3958zu;
import p000.db0;
import p000.fo1;
import p000.fy6;
import p000.gc6;
import p000.nv0;
import p000.qm1;
import p000.r96;
import p000.ra0;
import p000.sx2;
import p000.xp5;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 :2\u00020\u0001:\u0005;<=>:B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b \u0010!J6\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\b008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\n¨\u0006?"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/transcription/TranscribeRepository;)V", "Lokhttp3/OkHttpClient;", "newHttpClient", "()Lokhttp3/OkHttpClient;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "classifyFallbackException", "(Ljava/lang/Exception;)Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "", "cleanup", "()V", "reinitialize", "Ljava/io/File;", "file", "transcribeFileAndEmit", "(Ljava/io/File;Lnv0;)Ljava/lang/Object;", "", "surface", "", "axContextWords", "", "callTimeoutMs", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "transcribeFile", "(Ljava/io/File;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "transcribeAndFormat", "(Ljava/io/File;Ljava/util/List;Ljava/lang/Long;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/transcription/TranscribeRepository;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/data/transcription/FileTranscribeResult;", "transcriptionFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "getTranscriptionFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/CoroutineScope;", "shutdownScope", "Lkotlinx/coroutines/CoroutineScope;", "Ly63;", "httpClientLazy", "Ly63;", "", "isCleanedUp", "Z", "transcribeUrl", "Ljava/lang/String;", "getHttpClient", "httpClient", "Companion", "FileTranscribeOutcome", "TranscribeAndFormatResult", "HttpFallbackFailure", "HttpFallbackOutcome", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscribeInteractor {
    public static final long ONBOARDING_HTTP_BUDGET_MS = 9000;
    public static final long RETRY_HTTP_BUDGET_MS = 25000;
    private final AuthenticatorRepository authenticatorRepository;
    private volatile y63 httpClientLazy;
    private volatile boolean isCleanedUp;
    private final CoroutineScope shutdownScope;
    private final TranscribeRepository transcribeRepository;
    private final String transcribeUrl;
    private final MutableSharedFlow<FileTranscribeResult> transcriptionFlow;

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "", "metricResult", "", "getMetricResult", "()Ljava/lang/String;", "Success", "Failure", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome$Failure;", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface FileTranscribeOutcome {

        @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome$Failure;", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "kind", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "httpStatus", "", "metricResult", "", "<init>", "(Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;Ljava/lang/Integer;Ljava/lang/String;)V", "getKind", "()Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMetricResult", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;Ljava/lang/Integer;Ljava/lang/String;)Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome$Failure;", "equals", "", "other", "", "hashCode", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Failure implements FileTranscribeOutcome {
            private final Integer httpStatus;
            private final HttpFallbackFailure kind;
            private final String metricResult;

            public Failure(HttpFallbackFailure httpFallbackFailure, Integer num, String str) {
                httpFallbackFailure.getClass();
                str.getClass();
                this.kind = httpFallbackFailure;
                this.httpStatus = num;
                this.metricResult = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, HttpFallbackFailure httpFallbackFailure, Integer num, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    httpFallbackFailure = failure.kind;
                }
                if ((i & 2) != 0) {
                    num = failure.httpStatus;
                }
                if ((i & 4) != 0) {
                    str = failure.metricResult;
                }
                return failure.copy(httpFallbackFailure, num, str);
            }

            /* renamed from: component1, reason: from getter */
            public final HttpFallbackFailure getKind() {
                return this.kind;
            }

            /* renamed from: component2, reason: from getter */
            public final Integer getHttpStatus() {
                return this.httpStatus;
            }

            /* renamed from: component3, reason: from getter */
            public final String getMetricResult() {
                return this.metricResult;
            }

            public final Failure copy(HttpFallbackFailure kind, Integer httpStatus, String metricResult) {
                kind.getClass();
                metricResult.getClass();
                return new Failure(kind, httpStatus, metricResult);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return this.kind == failure.kind && Intrinsics.m14858c(this.httpStatus, failure.httpStatus) && Intrinsics.m14858c(this.metricResult, failure.metricResult);
            }

            public final Integer getHttpStatus() {
                return this.httpStatus;
            }

            public final HttpFallbackFailure getKind() {
                return this.kind;
            }

            @Override // com.wispr.transcription.TranscribeInteractor.FileTranscribeOutcome
            public String getMetricResult() {
                return this.metricResult;
            }

            public int hashCode() {
                int hashCode = this.kind.hashCode() * 31;
                Integer num = this.httpStatus;
                return this.metricResult.hashCode() + ((hashCode + (num == null ? 0 : num.hashCode())) * 31);
            }

            public String toString() {
                HttpFallbackFailure httpFallbackFailure = this.kind;
                Integer num = this.httpStatus;
                String str = this.metricResult;
                StringBuilder sb = new StringBuilder("Failure(kind=");
                sb.append(httpFallbackFailure);
                sb.append(", httpStatus=");
                sb.append(num);
                sb.append(", metricResult=");
                return db0.m9165o(sb, str, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome$Success;", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "result", "Lcom/wispr/data/transcription/TranscribeResult;", "metricResult", "", "<init>", "(Lcom/wispr/data/transcription/TranscribeResult;Ljava/lang/String;)V", "getResult", "()Lcom/wispr/data/transcription/TranscribeResult;", "getMetricResult", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Success implements FileTranscribeOutcome {
            private final String metricResult;
            private final TranscribeResult result;

            public Success(TranscribeResult transcribeResult, String str) {
                transcribeResult.getClass();
                str.getClass();
                this.result = transcribeResult;
                this.metricResult = str;
            }

            public static /* synthetic */ Success copy$default(Success success, TranscribeResult transcribeResult, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    transcribeResult = success.result;
                }
                if ((i & 2) != 0) {
                    str = success.metricResult;
                }
                return success.copy(transcribeResult, str);
            }

            /* renamed from: component1, reason: from getter */
            public final TranscribeResult getResult() {
                return this.result;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMetricResult() {
                return this.metricResult;
            }

            public final Success copy(TranscribeResult result, String metricResult) {
                result.getClass();
                metricResult.getClass();
                return new Success(result, metricResult);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.m14858c(this.result, success.result) && Intrinsics.m14858c(this.metricResult, success.metricResult);
            }

            @Override // com.wispr.transcription.TranscribeInteractor.FileTranscribeOutcome
            public String getMetricResult() {
                return this.metricResult;
            }

            public final TranscribeResult getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.metricResult.hashCode() + (this.result.hashCode() * 31);
            }

            public String toString() {
                return "Success(result=" + this.result + ", metricResult=" + this.metricResult + ")";
            }
        }

        String getMetricResult();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CLEANED_UP", "FILE_MISSING", "FILE_TOO_LARGE", "NO_TOKEN", "HTTP_STATUS", "EMPTY_BODY", "TIMEOUT", "NETWORK", "EXCEPTION", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class HttpFallbackFailure {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ HttpFallbackFailure[] $VALUES;
        private final String key;
        public static final HttpFallbackFailure CLEANED_UP = new HttpFallbackFailure("CLEANED_UP", 0, "cleaned_up");
        public static final HttpFallbackFailure FILE_MISSING = new HttpFallbackFailure("FILE_MISSING", 1, "file_missing");
        public static final HttpFallbackFailure FILE_TOO_LARGE = new HttpFallbackFailure("FILE_TOO_LARGE", 2, "file_too_large");
        public static final HttpFallbackFailure NO_TOKEN = new HttpFallbackFailure("NO_TOKEN", 3, "no_token");
        public static final HttpFallbackFailure HTTP_STATUS = new HttpFallbackFailure("HTTP_STATUS", 4, "http");
        public static final HttpFallbackFailure EMPTY_BODY = new HttpFallbackFailure("EMPTY_BODY", 5, C1720d.f11909e);
        public static final HttpFallbackFailure TIMEOUT = new HttpFallbackFailure("TIMEOUT", 6, "timeout");
        public static final HttpFallbackFailure NETWORK = new HttpFallbackFailure("NETWORK", 7, C3958zu.f44764u);
        public static final HttpFallbackFailure EXCEPTION = new HttpFallbackFailure("EXCEPTION", 8, "exception");

        private static final /* synthetic */ HttpFallbackFailure[] $values() {
            return new HttpFallbackFailure[]{CLEANED_UP, FILE_MISSING, FILE_TOO_LARGE, NO_TOKEN, HTTP_STATUS, EMPTY_BODY, TIMEOUT, NETWORK, EXCEPTION};
        }

        static {
            HttpFallbackFailure[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private HttpFallbackFailure(String str, int i, String str2) {
            this.key = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static HttpFallbackFailure valueOf(String str) {
            return (HttpFallbackFailure) Enum.valueOf(HttpFallbackFailure.class, str);
        }

        public static HttpFallbackFailure[] values() {
            return (HttpFallbackFailure[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;", "", AudioSharingTelemetry.Content.TEXT, "", "detectedLanguage", "totalTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getText", "()Ljava/lang/String;", "getDetectedLanguage", "getTotalTime", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class TranscribeAndFormatResult {
        private final String detectedLanguage;
        private final String text;
        private final Double totalTime;

        public TranscribeAndFormatResult(String str, String str2, Double d) {
            str.getClass();
            this.text = str;
            this.detectedLanguage = str2;
            this.totalTime = d;
        }

        public static /* synthetic */ TranscribeAndFormatResult copy$default(TranscribeAndFormatResult transcribeAndFormatResult, String str, String str2, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = transcribeAndFormatResult.text;
            }
            if ((i & 2) != 0) {
                str2 = transcribeAndFormatResult.detectedLanguage;
            }
            if ((i & 4) != 0) {
                d = transcribeAndFormatResult.totalTime;
            }
            return transcribeAndFormatResult.copy(str, str2, d);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDetectedLanguage() {
            return this.detectedLanguage;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getTotalTime() {
            return this.totalTime;
        }

        public final TranscribeAndFormatResult copy(String text, String detectedLanguage, Double totalTime) {
            text.getClass();
            return new TranscribeAndFormatResult(text, detectedLanguage, totalTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TranscribeAndFormatResult)) {
                return false;
            }
            TranscribeAndFormatResult transcribeAndFormatResult = (TranscribeAndFormatResult) other;
            return Intrinsics.m14858c(this.text, transcribeAndFormatResult.text) && Intrinsics.m14858c(this.detectedLanguage, transcribeAndFormatResult.detectedLanguage) && Intrinsics.m14858c(this.totalTime, transcribeAndFormatResult.totalTime);
        }

        public final String getDetectedLanguage() {
            return this.detectedLanguage;
        }

        public final String getText() {
            return this.text;
        }

        public final Double getTotalTime() {
            return this.totalTime;
        }

        public int hashCode() {
            int hashCode = this.text.hashCode() * 31;
            String str = this.detectedLanguage;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Double d = this.totalTime;
            return hashCode2 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            String str = this.text;
            String str2 = this.detectedLanguage;
            Double d = this.totalTime;
            StringBuilder m11491m = AbstractC2387g.m11491m("TranscribeAndFormatResult(text=", str, ", detectedLanguage=", str2, ", totalTime=");
            m11491m.append(d);
            m11491m.append(")");
            return m11491m.toString();
        }
    }

    public TranscribeInteractor(AuthenticatorRepository authenticatorRepository, TranscribeRepository transcribeRepository) {
        authenticatorRepository.getClass();
        transcribeRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        this.transcribeRepository = transcribeRepository;
        this.transcriptionFlow = SharedFlowKt.m15509b(0, 0, null, 7);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.shutdownScope = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        gc6 gc6Var = new gc6(1);
        gc6Var.f19020e = this;
        VarHandle.storeStoreFence();
        this.httpClientLazy = C3243a.m14746b(gc6Var);
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        this.transcribeUrl = xp5.m20980l(sharedBuildConfig.getBaseUrl(), sharedBuildConfig.getLlmApiEndpoint());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpFallbackFailure classifyFallbackException(Exception e) {
        Objects.checkIndex(0, 4);
        if (e != null) {
            if (!(e instanceof SocketTimeoutException) && !(e instanceof InterruptedIOException)) {
                if (e instanceof IOException) {
                    return HttpFallbackFailure.NETWORK;
                }
            }
            return HttpFallbackFailure.TIMEOUT;
        }
        return HttpFallbackFailure.EXCEPTION;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getHttpClient() {
        return (OkHttpClient) this.httpClientLazy.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient newHttpClient() {
        y54 y54Var = new y54();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        y54Var.f43068y = fy6.m11459b(30L, timeUnit);
        timeUnit.getClass();
        y54Var.f43069z = fy6.m11459b(30L, timeUnit);
        timeUnit.getClass();
        y54Var.f43039A = fy6.m11459b(30L, timeUnit);
        y54Var.m21169a(this.authenticatorRepository.getAuthInterceptor());
        fo1 m18530i = r96.f36213a.m18530i();
        m18530i.getClass();
        y54Var.f43048e = m18530i;
        return new OkHttpClient(y54Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object transcribeAndFormat$default(TranscribeInteractor transcribeInteractor, File file, List list, Long l, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return transcribeInteractor.transcribeAndFormat(file, list, l, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object transcribeFile$default(TranscribeInteractor transcribeInteractor, File file, String str, List list, Long l, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        return transcribeInteractor.transcribeFile(file, str, list, l, nv0Var);
    }

    public final void cleanup() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (this) {
            if (this.isCleanedUp) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "TranscribeInteractor already cleaned up, skipping");
                return;
            }
            this.isCleanedUp = true;
            ref$ObjectRef.f27388d = this.httpClientLazy;
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Cleaning up TranscribeInteractor");
            if (((y63) ref$ObjectRef.f27388d).isInitialized()) {
                BuildersKt.m15240d(this.shutdownScope, null, null, new TranscribeInteractor$cleanup$2(ref$ObjectRef, null), 3);
            }
        }
    }

    public final MutableSharedFlow<FileTranscribeResult> getTranscriptionFlow() {
        return this.transcriptionFlow;
    }

    public final void reinitialize() {
        synchronized (this) {
            if (this.isCleanedUp) {
                gc6 gc6Var = new gc6(0);
                gc6Var.f19020e = this;
                VarHandle.storeStoreFence();
                this.httpClientLazy = C3243a.m14746b(gc6Var);
                this.isCleanedUp = false;
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Reinitialized TranscribeInteractor with a fresh HTTP client");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object transcribeAndFormat(File file, List<String> list, Long l, nv0<? super HttpFallbackOutcome> nv0Var) {
        int i = 2;
        Integer num = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (this.isCleanedUp) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Attempted to use TranscribeInteractor after cleanup", (Throwable) null, 4, (Object) null);
            return new HttpFallbackOutcome.Failure(HttpFallbackFailure.CLEANED_UP, num, i, objArr7 == true ? 1 : 0);
        }
        if (!file.exists()) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "transcribeAndFormat: audio file missing", (Throwable) null, 4, (Object) null);
            return new HttpFallbackOutcome.Failure(HttpFallbackFailure.FILE_MISSING, objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
        }
        if (file.length() > SupportAttachmentReaderKt.MAX_ATTACHMENT_SIZE_BYTES) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), sx2.m19179k(file.length(), "Audio file too large for HTTP transcription: ", " bytes"), (Throwable) null, 4, (Object) null);
            return new HttpFallbackOutcome.Failure(HttpFallbackFailure.FILE_TOO_LARGE, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
        }
        if (this.authenticatorRepository.m5125b0().getValue() == null) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "transcribeAndFormat: no access token, skipping the upload", (Throwable) null, 4, (Object) null);
            return new HttpFallbackOutcome.Failure(HttpFallbackFailure.NO_TOKEN, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
        }
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new TranscribeInteractor$transcribeAndFormat$2(file, this, l, list, null), nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transcribeFile(File file, String str, List<String> list, Long l, nv0<? super FileTranscribeOutcome> nv0Var) {
        TranscribeInteractor$transcribeFile$1 transcribeInteractor$transcribeFile$1;
        int i;
        File file2;
        long j;
        if (nv0Var instanceof TranscribeInteractor$transcribeFile$1) {
            transcribeInteractor$transcribeFile$1 = (TranscribeInteractor$transcribeFile$1) nv0Var;
            int i2 = transcribeInteractor$transcribeFile$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeInteractor$transcribeFile$1.label = i2 - Integer.MIN_VALUE;
                Object obj = transcribeInteractor$transcribeFile$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = transcribeInteractor$transcribeFile$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    long nanoTime = System.nanoTime();
                    transcribeInteractor$transcribeFile$1.L$0 = file;
                    transcribeInteractor$transcribeFile$1.L$1 = str;
                    transcribeInteractor$transcribeFile$1.L$2 = null;
                    transcribeInteractor$transcribeFile$1.L$3 = null;
                    transcribeInteractor$transcribeFile$1.J$0 = nanoTime;
                    transcribeInteractor$transcribeFile$1.label = 1;
                    obj = transcribeAndFormat(file, list, l, transcribeInteractor$transcribeFile$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                    file2 = file;
                    j = nanoTime;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = transcribeInteractor$transcribeFile$1.J$0;
                    str = (String) transcribeInteractor$transcribeFile$1.L$1;
                    file2 = (File) transcribeInteractor$transcribeFile$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                HttpFallbackOutcome httpFallbackOutcome = (HttpFallbackOutcome) obj;
                FileTranscribeTelemetry.INSTANCE.emit(str, httpFallbackOutcome.getMetricResult(), (System.nanoTime() - j) / 1000000);
                return TranscribeInteractorKt.toFileOutcome(httpFallbackOutcome, file2);
            }
        }
        transcribeInteractor$transcribeFile$1 = new TranscribeInteractor$transcribeFile$1(this, nv0Var);
        Object obj3 = transcribeInteractor$transcribeFile$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = transcribeInteractor$transcribeFile$1.label;
        if (i != 0) {
        }
        HttpFallbackOutcome httpFallbackOutcome2 = (HttpFallbackOutcome) obj3;
        FileTranscribeTelemetry.INSTANCE.emit(str, httpFallbackOutcome2.getMetricResult(), (System.nanoTime() - j) / 1000000);
        return TranscribeInteractorKt.toFileOutcome(httpFallbackOutcome2, file2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r13.emit(r1, r6) != r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transcribeFileAndEmit(File file, nv0<? super Unit> nv0Var) {
        TranscribeInteractor$transcribeFileAndEmit$1 transcribeInteractor$transcribeFileAndEmit$1;
        int i;
        TranscribeInteractor transcribeInteractor;
        File file2;
        TranscribeResult result;
        FileTranscribeResult fileTranscribeResult;
        if (nv0Var instanceof TranscribeInteractor$transcribeFileAndEmit$1) {
            transcribeInteractor$transcribeFileAndEmit$1 = (TranscribeInteractor$transcribeFileAndEmit$1) nv0Var;
            int i2 = transcribeInteractor$transcribeFileAndEmit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeInteractor$transcribeFileAndEmit$1.label = i2 - Integer.MIN_VALUE;
                TranscribeInteractor$transcribeFileAndEmit$1 transcribeInteractor$transcribeFileAndEmit$12 = transcribeInteractor$transcribeFileAndEmit$1;
                Object obj = transcribeInteractor$transcribeFileAndEmit$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeInteractor$transcribeFileAndEmit$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Long l = new Long(ONBOARDING_HTTP_BUDGET_MS);
                    transcribeInteractor$transcribeFileAndEmit$12.L$0 = file;
                    transcribeInteractor$transcribeFileAndEmit$12.label = 1;
                    transcribeInteractor = this;
                    obj = transcribeFile$default(transcribeInteractor, file, FileTranscribeTelemetry.Surface.ONBOARDING_TIY, null, l, transcribeInteractor$transcribeFileAndEmit$12, 4, null);
                    if (obj != coroutineSingletons) {
                        file2 = file;
                    }
                    return coroutineSingletons;
                }
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                file2 = (File) transcribeInteractor$transcribeFileAndEmit$12.L$0;
                AbstractC3244b.m14748b(obj);
                transcribeInteractor = this;
                FileTranscribeOutcome fileTranscribeOutcome = (FileTranscribeOutcome) obj;
                FileTranscribeOutcome.Success success = !(fileTranscribeOutcome instanceof FileTranscribeOutcome.Success) ? (FileTranscribeOutcome.Success) fileTranscribeOutcome : null;
                result = success == null ? success.getResult() : null;
                MutableSharedFlow<FileTranscribeResult> mutableSharedFlow = transcribeInteractor.transcriptionFlow;
                if (result == null) {
                    String absolutePath = file2.getAbsolutePath();
                    absolutePath.getClass();
                    fileTranscribeResult = new FileTranscribeResult(absolutePath, result);
                } else {
                    fileTranscribeResult = null;
                }
                transcribeInteractor$transcribeFileAndEmit$12.L$0 = null;
                transcribeInteractor$transcribeFileAndEmit$12.L$1 = null;
                transcribeInteractor$transcribeFileAndEmit$12.L$2 = null;
                transcribeInteractor$transcribeFileAndEmit$12.label = 2;
            }
        }
        transcribeInteractor$transcribeFileAndEmit$1 = new TranscribeInteractor$transcribeFileAndEmit$1(this, nv0Var);
        TranscribeInteractor$transcribeFileAndEmit$1 transcribeInteractor$transcribeFileAndEmit$122 = transcribeInteractor$transcribeFileAndEmit$1;
        Object obj2 = transcribeInteractor$transcribeFileAndEmit$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeInteractor$transcribeFileAndEmit$122.label;
        if (i != 0) {
        }
        FileTranscribeOutcome fileTranscribeOutcome2 = (FileTranscribeOutcome) obj2;
        if (!(fileTranscribeOutcome2 instanceof FileTranscribeOutcome.Success)) {
        }
        if (success == null) {
        }
        MutableSharedFlow<FileTranscribeResult> mutableSharedFlow2 = transcribeInteractor.transcriptionFlow;
        if (result == null) {
        }
        transcribeInteractor$transcribeFileAndEmit$122.L$0 = null;
        transcribeInteractor$transcribeFileAndEmit$122.L$1 = null;
        transcribeInteractor$transcribeFileAndEmit$122.L$2 = null;
        transcribeInteractor$transcribeFileAndEmit$122.label = 2;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "", "metricResult", "", "getMetricResult", "()Ljava/lang/String;", "Success", "Failure", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome$Failure;", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface HttpFallbackOutcome {

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome$Success;", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "result", "Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;", "<init>", "(Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;)V", "getResult", "()Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;", "metricResult", "", "getMetricResult", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Success implements HttpFallbackOutcome {
            private final TranscribeAndFormatResult result;

            public Success(TranscribeAndFormatResult transcribeAndFormatResult) {
                transcribeAndFormatResult.getClass();
                this.result = transcribeAndFormatResult;
            }

            public static /* synthetic */ Success copy$default(Success success, TranscribeAndFormatResult transcribeAndFormatResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    transcribeAndFormatResult = success.result;
                }
                return success.copy(transcribeAndFormatResult);
            }

            /* renamed from: component1, reason: from getter */
            public final TranscribeAndFormatResult getResult() {
                return this.result;
            }

            public final Success copy(TranscribeAndFormatResult result) {
                result.getClass();
                return new Success(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m14858c(this.result, ((Success) other).result);
            }

            @Override // com.wispr.transcription.TranscribeInteractor.HttpFallbackOutcome
            public String getMetricResult() {
                return this.result.getText().length() == 0 ? "empty" : "success";
            }

            public final TranscribeAndFormatResult getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.result + ")";
            }
        }

        String getMetricResult();

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome$Failure;", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "kind", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "httpStatus", "", "<init>", "(Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;Ljava/lang/Integer;)V", "getKind", "()Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "metricResult", "", "getMetricResult", "()Ljava/lang/String;", "component1", "component2", "copy", "(Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackFailure;Ljava/lang/Integer;)Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome$Failure;", "equals", "", "other", "", "hashCode", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Failure implements HttpFallbackOutcome {
            private final Integer httpStatus;
            private final HttpFallbackFailure kind;

            @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[HttpFallbackFailure.values().length];
                    try {
                        iArr[HttpFallbackFailure.HTTP_STATUS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public Failure(HttpFallbackFailure httpFallbackFailure, Integer num) {
                httpFallbackFailure.getClass();
                this.kind = httpFallbackFailure;
                this.httpStatus = num;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, HttpFallbackFailure httpFallbackFailure, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    httpFallbackFailure = failure.kind;
                }
                if ((i & 2) != 0) {
                    num = failure.httpStatus;
                }
                return failure.copy(httpFallbackFailure, num);
            }

            /* renamed from: component1, reason: from getter */
            public final HttpFallbackFailure getKind() {
                return this.kind;
            }

            /* renamed from: component2, reason: from getter */
            public final Integer getHttpStatus() {
                return this.httpStatus;
            }

            public final Failure copy(HttpFallbackFailure kind, Integer httpStatus) {
                kind.getClass();
                return new Failure(kind, httpStatus);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return this.kind == failure.kind && Intrinsics.m14858c(this.httpStatus, failure.httpStatus);
            }

            public final Integer getHttpStatus() {
                return this.httpStatus;
            }

            public final HttpFallbackFailure getKind() {
                return this.kind;
            }

            @Override // com.wispr.transcription.TranscribeInteractor.HttpFallbackOutcome
            public String getMetricResult() {
                if (WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()] != 1) {
                    return this.kind.getKey();
                }
                Integer num = this.httpStatus;
                if (num != null && num.intValue() == 401) {
                    return "http_401";
                }
                if (num != null && num.intValue() == 403) {
                    return "http_403";
                }
                if (num != null && num.intValue() == 429) {
                    return "http_429";
                }
                IntRange intRange = new IntRange(RCHTTPStatusCodes.BAD_REQUEST, 499, 1);
                if (num == null || !intRange.m14870c(num.intValue())) {
                    return (num == null || !new IntRange(500, 599, 1).m14870c(num.intValue())) ? "http_other" : "http_5xx";
                }
                return "http_4xx";
            }

            public int hashCode() {
                int hashCode = this.kind.hashCode() * 31;
                Integer num = this.httpStatus;
                return hashCode + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "Failure(kind=" + this.kind + ", httpStatus=" + this.httpStatus + ")";
            }

            public /* synthetic */ Failure(HttpFallbackFailure httpFallbackFailure, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(httpFallbackFailure, (i & 2) != 0 ? null : num);
            }
        }
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractorKt.java =====
package com.wispr.transcription;

import com.wispr.data.transcription.TranscribeResult;
import com.wispr.data.transcription.Transcription;
import com.wispr.transcription.TranscribeInteractor;
import java.io.File;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\f"}, m14736d2 = {"toFileOutcome", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "Lcom/wispr/transcription/TranscribeInteractor$HttpFallbackOutcome;", "file", "Ljava/io/File;", "toTranscribeResult", "Lcom/wispr/data/transcription/TranscribeResult;", "Lcom/wispr/transcription/TranscribeInteractor$TranscribeAndFormatResult;", "wavDuration", "Lkotlin/Pair;", "", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscribeInteractorKt {
    public static final TranscribeInteractor.FileTranscribeOutcome toFileOutcome(TranscribeInteractor.HttpFallbackOutcome httpFallbackOutcome, File file) {
        httpFallbackOutcome.getClass();
        file.getClass();
        Objects.checkIndex(0, 3);
        if (httpFallbackOutcome != null) {
            if (httpFallbackOutcome instanceof TranscribeInteractor.HttpFallbackOutcome.Success) {
                TranscribeInteractor.HttpFallbackOutcome.Success success = (TranscribeInteractor.HttpFallbackOutcome.Success) httpFallbackOutcome;
                return new TranscribeInteractor.FileTranscribeOutcome.Success(toTranscribeResult(success.getResult(), file), success.getMetricResult());
            }
            if (httpFallbackOutcome instanceof TranscribeInteractor.HttpFallbackOutcome.Failure) {
                TranscribeInteractor.HttpFallbackOutcome.Failure failure = (TranscribeInteractor.HttpFallbackOutcome.Failure) httpFallbackOutcome;
                return new TranscribeInteractor.FileTranscribeOutcome.Failure(failure.getKind(), failure.getHttpStatus(), failure.getMetricResult());
            }
        }
        ra0.m18540d();
        return null;
    }

    private static final TranscribeResult toTranscribeResult(TranscribeInteractor.TranscribeAndFormatResult transcribeAndFormatResult, File file) {
        Pair<Long, Integer> wavDuration = wavDuration(file);
        long longValue = ((Number) wavDuration.f27293d).longValue();
        return new TranscribeResult(new Transcription(transcribeAndFormatResult.getText(), null), transcribeAndFormatResult.getDetectedLanguage(), ((Number) wavDuration.f27294e).intValue(), longValue, 0, transcribeAndFormatResult.getText(), null, 64, null);
    }

    private static final Pair<Long, Integer> wavDuration(File file) {
        long length = file.length() - 44;
        if (length < 0) {
            length = 0;
        }
        long j = (length * 1000000000) / 32000;
        return new Pair<>(Long.valueOf(j / 1000000000), Integer.valueOf((int) (j % 1000000000)));
    }
}

// ===== FILE: com/wispr/transcription/TranscribeInteractor_Factory.java =====
package com.wispr.transcription;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class TranscribeInteractor_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 transcribeRepositoryProvider;

    private TranscribeInteractor_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.authenticatorRepositoryProvider = xw4Var;
        this.transcribeRepositoryProvider = xw4Var2;
    }

    public static TranscribeInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new TranscribeInteractor_Factory(xw4Var, xw4Var2);
    }

    public static TranscribeInteractor newInstance(AuthenticatorRepository authenticatorRepository, TranscribeRepository transcribeRepository) {
        return new TranscribeInteractor(authenticatorRepository, transcribeRepository);
    }

    @Override // p000.yw4
    public TranscribeInteractor get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$1$1$emit$1.java =====
package com.wispr.transcription;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.transcription.TranscribeRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.sz0;
import p000.y13;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository$1$1", m19201f = "TranscribeRepository.kt", m19202l = {ColorExtractionConstants.COLOR_COMPONENT_MASK, y13.f42929j, 263}, m19203m = "emit", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository.C19641.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TranscribeRepository$1$1$emit$1(TranscribeRepository.C19641.AnonymousClass1<? super T> anonymousClass1, nv0<? super TranscribeRepository$1$1$emit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InterfaceC3808vu) null, (nv0<? super Unit>) this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$buildHistoryChunk$2.java =====
package com.wispr.transcription;

import com.wispr.data.privacy.HistoryUploadBudget;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.flow.openapi.models.Record;
import com.wispr.transcription.TranscribeRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/transcription/TranscribeRepository$HistoryChunk;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository$buildHistoryChunk$2", m19201f = "TranscribeRepository.kt", m19202l = {585}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$buildHistoryChunk$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super TranscribeRepository.HistoryChunk>, Object> {
    final /* synthetic */ List<TranscriptionHistoryEntity> $entities;
    final /* synthetic */ boolean $reportDecision;
    int label;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$buildHistoryChunk$2(TranscribeRepository transcribeRepository, boolean z, List<TranscriptionHistoryEntity> list, nv0<? super TranscribeRepository$buildHistoryChunk$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeRepository;
        this.$reportDecision = z;
        this.$entities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new TranscribeRepository$buildHistoryChunk$2(this.this$0, this.$reportDecision, this.$entities, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super TranscribeRepository.HistoryChunk> nv0Var) {
        return ((TranscribeRepository$buildHistoryChunk$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HistoryUploadBudget historyUploadBudget;
        TranscribeRepository.AudioSelection selectAudioFile;
        Record buildSharedRecord;
        Record buildSharedRecord2;
        Record buildSharedRecord3;
        Record buildMetadataRecord;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscribeRepository transcribeRepository = this.this$0;
            boolean z = this.$reportDecision;
            this.label = 1;
            obj = transcribeRepository.resolveShareContent(z, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        TranscribeRepository.ShareDecision shareDecision = (TranscribeRepository.ShareDecision) obj;
        if (!shareDecision.getText()) {
            List<TranscriptionHistoryEntity> list = this.$entities;
            TranscribeRepository transcribeRepository2 = this.this$0;
            ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                buildMetadataRecord = transcribeRepository2.buildMetadataRecord((TranscriptionHistoryEntity) it.next());
                arrayList.add(buildMetadataRecord);
            }
            return new TranscribeRepository.HistoryChunk(arrayList, this.$entities.size());
        }
        if (!shareDecision.getAudio()) {
            List<TranscriptionHistoryEntity> list2 = this.$entities;
            TranscribeRepository transcribeRepository3 = this.this$0;
            ArrayList arrayList2 = new ArrayList(ok0.m17613p(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                buildSharedRecord3 = transcribeRepository3.buildSharedRecord((TranscriptionHistoryEntity) it2.next(), null);
                arrayList2.add(buildSharedRecord3);
            }
            return new TranscribeRepository.HistoryChunk(arrayList2, this.$entities.size());
        }
        historyUploadBudget = this.this$0.historyUploadBudget;
        long maxRequestBytes = historyUploadBudget.getMaxRequestBytes();
        ArrayList arrayList3 = new ArrayList();
        boolean z2 = false;
        for (TranscriptionHistoryEntity transcriptionHistoryEntity : this.$entities) {
            selectAudioFile = this.this$0.selectAudioFile(transcriptionHistoryEntity, maxRequestBytes, !z2);
            Objects.checkIndex(0, 4);
            if (selectAudioFile != null) {
                if (selectAudioFile instanceof TranscribeRepository.AudioSelection.Attached) {
                    TranscribeRepository.AudioSelection.Attached attached = (TranscribeRepository.AudioSelection.Attached) selectAudioFile;
                    maxRequestBytes -= attached.getSizeBytes();
                    buildSharedRecord = this.this$0.buildSharedRecord(transcriptionHistoryEntity, attached.getFile());
                    arrayList3.add(buildSharedRecord);
                    z2 = true;
                } else if (selectAudioFile instanceof TranscribeRepository.AudioSelection.Unavailable) {
                    buildSharedRecord2 = this.this$0.buildSharedRecord(transcriptionHistoryEntity, null);
                    arrayList3.add(buildSharedRecord2);
                } else if (selectAudioFile instanceof TranscribeRepository.AudioSelection.DeferToNextRequest) {
                    return new TranscribeRepository.HistoryChunk(arrayList3, arrayList3.size());
                }
            }
            ra0.m18540d();
            return null;
        }
        return new TranscribeRepository.HistoryChunk(arrayList3, arrayList3.size());
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$deleteAllTranscriptionHistory$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 1006}, m19203m = "deleteAllTranscriptionHistory", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$deleteAllTranscriptionHistory$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$deleteAllTranscriptionHistory$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$deleteAllTranscriptionHistory$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteAllTranscriptionHistory(false, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$deleteAllTranscriptionHistory$2$1.java =====
package com.wispr.transcription;

import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository$deleteAllTranscriptionHistory$2$1", m19201f = "TranscribeRepository.kt", m19202l = {1008, 1011}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$deleteAllTranscriptionHistory$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ boolean $retainRowsIfAudioFails;
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$deleteAllTranscriptionHistory$2$1(TranscribeRepository transcribeRepository, boolean z, nv0<? super TranscribeRepository$deleteAllTranscriptionHistory$2$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeRepository;
        this.$retainRowsIfAudioFails = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeRepository$deleteAllTranscriptionHistory$2$1 transcribeRepository$deleteAllTranscriptionHistory$2$1 = new TranscribeRepository$deleteAllTranscriptionHistory$2$1(this.this$0, this.$retainRowsIfAudioFails, nv0Var);
        transcribeRepository$deleteAllTranscriptionHistory$2$1.L$0 = obj;
        return transcribeRepository$deleteAllTranscriptionHistory$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeRepository$deleteAllTranscriptionHistory$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090 A[Catch: Exception -> 0x0020, TRY_LEAVE, TryCatch #0 {Exception -> 0x0020, blocks: (B:7:0x001c, B:9:0x0073, B:13:0x0090, B:16:0x0029, B:17:0x0041, B:19:0x004b, B:22:0x0050, B:23:0x005a, B:28:0x0030), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0073 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:7:0x001c, B:9:0x0073, B:13:0x0090, B:16:0x0029, B:17:0x0041, B:19:0x004b, B:22:0x0050, B:23:0x005a, B:28:0x0030), top: B:2:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TranscriptionHistoryDao transcriptionHistoryDao;
        boolean deleteAudioFiles;
        TranscriptionHistoryDao transcriptionHistoryDao2;
        List list;
        boolean z;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to delete all transcription history", (Throwable) e);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcriptionHistoryDao = this.this$0.transcriptionHistoryDao;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = transcriptionHistoryDao.getAllAudioFileNames(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.Z$0;
                list = (List) this.L$1;
                AbstractC3244b.m14748b(obj);
                if (z) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "Dropped all transcription rows; " + list.size() + " audio files may be orphaned", (Throwable) null, 4, (Object) null);
                } else {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Deleted all transcription history and " + list.size() + " audio files");
                }
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        List list2 = (List) obj;
        deleteAudioFiles = this.this$0.deleteAudioFiles(list2);
        if (!deleteAudioFiles && this.$retainRowsIfAudioFails) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "Kept transcription rows — audio deletion incomplete; will retry", (Throwable) null, 4, (Object) null);
            return Unit.f27308a;
        }
        transcriptionHistoryDao2 = this.this$0.transcriptionHistoryDao;
        this.L$0 = coroutineScope;
        this.L$1 = list2;
        this.Z$0 = deleteAudioFiles;
        this.label = 2;
        if (transcriptionHistoryDao2.deleteAll(this) != coroutineSingletons) {
            list = list2;
            z = deleteAudioFiles;
            if (z) {
            }
            return Unit.f27308a;
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$deleteTranscription$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {960, 969}, m19203m = "deleteTranscription", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$deleteTranscription$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$deleteTranscription$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$deleteTranscription$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteTranscription(null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$deleteTranscriptionsOlderThan$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 1036}, m19203m = "deleteTranscriptionsOlderThan", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$deleteTranscriptionsOlderThan$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$deleteTranscriptionsOlderThan$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$deleteTranscriptionsOlderThan$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteTranscriptionsOlderThan(0L, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$deleteTranscriptionsOlderThan$2$1.java =====
package com.wispr.transcription;

import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository$deleteTranscriptionsOlderThan$2$1", m19201f = "TranscribeRepository.kt", m19202l = {1038, 1040}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$deleteTranscriptionsOlderThan$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $cutoffMillis;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$deleteTranscriptionsOlderThan$2$1(TranscribeRepository transcribeRepository, long j, nv0<? super TranscribeRepository$deleteTranscriptionsOlderThan$2$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeRepository;
        this.$cutoffMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeRepository$deleteTranscriptionsOlderThan$2$1 transcribeRepository$deleteTranscriptionsOlderThan$2$1 = new TranscribeRepository$deleteTranscriptionsOlderThan$2$1(this.this$0, this.$cutoffMillis, nv0Var);
        transcribeRepository$deleteTranscriptionsOlderThan$2$1.L$0 = obj;
        return transcribeRepository$deleteTranscriptionsOlderThan$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeRepository$deleteTranscriptionsOlderThan$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscriptionHistoryDao transcriptionHistoryDao;
        boolean deleteAudioFiles;
        TranscriptionHistoryDao transcriptionHistoryDao2;
        List list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to delete transcriptions older than cutoff", (Throwable) e);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcriptionHistoryDao = this.this$0.transcriptionHistoryDao;
            long j = this.$cutoffMillis;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = transcriptionHistoryDao.getAudioFileNamesOlderThan(j, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.L$1;
                AbstractC3244b.m14748b(obj);
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Deleted " + list.size() + " transcriptions older than cutoff");
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        List list2 = (List) obj;
        deleteAudioFiles = this.this$0.deleteAudioFiles(list2);
        if (!deleteAudioFiles) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "Kept rows older than cutoff — audio deletion incomplete; will retry", (Throwable) null, 4, (Object) null);
            return Unit.f27308a;
        }
        transcriptionHistoryDao2 = this.this$0.transcriptionHistoryDao;
        long j2 = this.$cutoffMillis;
        this.L$0 = coroutineScope;
        this.L$1 = list2;
        this.label = 2;
        if (transcriptionHistoryDao2.deleteOlderThan(j2, this) != coroutineSingletons) {
            list = list2;
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Deleted " + list.size() + " transcriptions older than cutoff");
            return Unit.f27308a;
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$ensureStatsFetched$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 385}, m19203m = "ensureStatsFetched", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$ensureStatsFetched$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$ensureStatsFetched$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$ensureStatsFetched$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ensureStatsFetched(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$ensureUploadedForReport$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 517, 540, 538, 550}, m19203m = "ensureUploadedForReport", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$ensureUploadedForReport$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$ensureUploadedForReport$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$ensureUploadedForReport$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ensureUploadedForReport(null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$fetchAndCacheStats$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 378}, m19203m = "fetchAndCacheStats", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$fetchAndCacheStats$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$fetchAndCacheStats$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$fetchAndCacheStats$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchAndCacheStats(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$fetchAndCacheStatsLocked$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {391}, m19203m = "fetchAndCacheStatsLocked", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$fetchAndCacheStatsLocked$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$fetchAndCacheStatsLocked$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$fetchAndCacheStatsLocked$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchAndCacheStatsLocked;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchAndCacheStatsLocked = this.this$0.fetchAndCacheStatsLocked(this);
        return fetchAndCacheStatsLocked;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$getAllTranscriptionHistory$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {936}, m19203m = "getAllTranscriptionHistory", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$getAllTranscriptionHistory$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$getAllTranscriptionHistory$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$getAllTranscriptionHistory$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAllTranscriptionHistory(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$getLatestTranscribedText$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {924}, m19203m = "getLatestTranscribedText", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$getLatestTranscribedText$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$getLatestTranscribedText$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$getLatestTranscribedText$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getLatestTranscribedText(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$getTranscriptionById$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {948}, m19203m = "getTranscriptionById", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$getTranscriptionById$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$getTranscriptionById$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$getTranscriptionById$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTranscriptionById(null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$insertTranscriptionHistory$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {873, 1282, 887, 890, 895}, m19203m = "insertTranscriptionHistory", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$insertTranscriptionHistory$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$insertTranscriptionHistory$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$insertTranscriptionHistory$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.insertTranscriptionHistory(null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$insertTranscriptionHistory$2.java =====
package com.wispr.transcription;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository$insertTranscriptionHistory$2", m19201f = "TranscribeRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$insertTranscriptionHistory$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ TranscriptionHistoryEntity $entry;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$insertTranscriptionHistory$2(TranscribeRepository transcribeRepository, TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super TranscribeRepository$insertTranscriptionHistory$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = transcribeRepository;
        this.$entry = transcriptionHistoryEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        TranscribeRepository$insertTranscriptionHistory$2 transcribeRepository$insertTranscriptionHistory$2 = new TranscribeRepository$insertTranscriptionHistory$2(this.this$0, this.$entry, nv0Var);
        transcribeRepository$insertTranscriptionHistory$2.L$0 = obj;
        return transcribeRepository$insertTranscriptionHistory$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((TranscribeRepository$insertTranscriptionHistory$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean deleteAudioFiles;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        deleteAudioFiles = this.this$0.deleteAudioFiles(C3245a.m14794c(this.$entry.getAudioFileName()));
        if (!deleteAudioFiles) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("NeverStore: could not delete .wav for suppressed dictation ", this.$entry.getId()), (Throwable) null, 4, (Object) null);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$purgeOldestEntries$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 983, 985}, m19203m = "purgeOldestEntries", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$purgeOldestEntries$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$purgeOldestEntries$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$purgeOldestEntries$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.purgeOldestEntries(0, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$resolveShareContent$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {640}, m19203m = "resolveShareContent", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$resolveShareContent$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$resolveShareContent$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$resolveShareContent$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object resolveShareContent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        resolveShareContent = this.this$0.resolveShareContent(false, this);
        return resolveShareContent;
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$syncMobileWordsThisWeek$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 818}, m19203m = "syncMobileWordsThisWeek", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$syncMobileWordsThisWeek$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$syncMobileWordsThisWeek$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$syncMobileWordsThisWeek$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.syncMobileWordsThisWeek(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$updateTranscriptionResult$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1068}, m19203m = "updateTranscriptionResult", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$updateTranscriptionResult$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$updateTranscriptionResult$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$updateTranscriptionResult$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateTranscriptionResult(null, null, null, null, null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$uploadIfNeeded$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {429, 437}, m19203m = "uploadIfNeeded", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$uploadIfNeeded$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$uploadIfNeeded$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$uploadIfNeeded$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadIfNeeded(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository$uploadPendingHistory$1.java =====
package com.wispr.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.transcription.TranscribeRepository", m19201f = "TranscribeRepository.kt", m19202l = {1282, 454, 468, 478, 479, 483}, m19203m = "uploadPendingHistory", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscribeRepository$uploadPendingHistory$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscribeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository$uploadPendingHistory$1(TranscribeRepository transcribeRepository, nv0<? super TranscribeRepository$uploadPendingHistory$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcribeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadPendingHistory(this);
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository.java =====
package com.wispr.transcription;

import androidx.paging.AbstractC0558o;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.data.privacy.AudioSharingDecision;
import com.wispr.data.privacy.AudioSharingGate;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.privacy.AudioSharingVariant;
import com.wispr.data.privacy.AudioSharingVariantResolver;
import com.wispr.data.privacy.HipaaBaaRepository;
import com.wispr.data.privacy.HistoryTextUploadGate;
import com.wispr.data.privacy.HistoryUploadBudget;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.data.retention.LocalDataPolicyResolution;
import com.wispr.data.retention.LocalDataRetentionGate;
import com.wispr.data.transcription.ServerTranscriptionStats;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.flow.openapi.models.Record;
import com.wispr.flow.openapi.models.UserStats;
import com.wispr.history.HistoryRepository;
import com.wispr.history.MobileWordsWriteResult;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.analytics.PasteTextStatus;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.io.File;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.l61;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Î\u00012\u00020\u0001:\nÏ\u0001Ð\u0001Ñ\u0001Ò\u0001Î\u0001B\u0091\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%B\u0089\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010&J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b)\u0010*J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'¢\u0006\u0004\b,\u0010*J\u001b\u0010/\u001a\u00020.2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020+0'¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020.¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010'H\u0000¢\u0006\u0004\b3\u0010*J\u001b\u00106\u001a\u00020.2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020+05¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020.¢\u0006\u0004\b8\u00102J\u0019\u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;09¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020.2\u0006\u0010>\u001a\u00020:¢\u0006\u0004\b?\u0010@J\u0010\u0010B\u001a\u00020AH\u0086@¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020AH\u0086@¢\u0006\u0004\bD\u0010CJ\u0010\u0010E\u001a\u00020.H\u0086@¢\u0006\u0004\bE\u0010CJ\u0010\u0010F\u001a\u00020.H\u0086@¢\u0006\u0004\bF\u0010CJ\u001a\u0010H\u001a\u0004\u0018\u00010;2\u0006\u0010G\u001a\u00020+H\u0086@¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020.H\u0086@¢\u0006\u0004\bJ\u0010CJ\u0018\u0010L\u001a\u00020.2\u0006\u0010K\u001a\u00020;H\u0086@¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010+H\u0086@¢\u0006\u0004\bN\u0010CJ\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020;0'H\u0086@¢\u0006\u0004\bO\u0010CJ\u001a\u0010Q\u001a\u0004\u0018\u00010;2\u0006\u0010P\u001a\u00020+H\u0086@¢\u0006\u0004\bQ\u0010IJ\u0018\u0010R\u001a\u00020.2\u0006\u0010P\u001a\u00020+H\u0086@¢\u0006\u0004\bR\u0010IJ\u0018\u0010T\u001a\u00020.2\u0006\u0010S\u001a\u00020:H\u0086@¢\u0006\u0004\bT\u0010UJ\u001a\u0010W\u001a\u00020.2\b\b\u0002\u0010V\u001a\u00020AH\u0086@¢\u0006\u0004\bW\u0010XJ\u0018\u0010[\u001a\u00020.2\u0006\u0010Z\u001a\u00020YH\u0086@¢\u0006\u0004\b[\u0010\\Jh\u0010g\u001a\u00020.2\u0006\u0010P\u001a\u00020+2\b\u0010]\u001a\u0004\u0018\u00010+2\b\u0010^\u001a\u0004\u0018\u00010+2\b\u0010_\u001a\u0004\u0018\u00010+2\b\u0010`\u001a\u0004\u0018\u00010+2\b\u0010a\u001a\u0004\u0018\u00010+2\b\u0010c\u001a\u0004\u0018\u00010b2\b\u0010d\u001a\u0004\u0018\u00010+2\b\u0010f\u001a\u0004\u0018\u00010eH\u0086@¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020.H\u0002¢\u0006\u0004\bi\u00102J\u000f\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bk\u0010lJ\u0010\u0010m\u001a\u00020AH\u0082@¢\u0006\u0004\bm\u0010CJ&\u0010q\u001a\u00020p2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020;0'2\u0006\u0010o\u001a\u00020AH\u0082@¢\u0006\u0004\bq\u0010rJ\u0018\u0010t\u001a\u00020s2\u0006\u0010o\u001a\u00020AH\u0082@¢\u0006\u0004\bt\u0010XJ'\u0010y\u001a\u00020x2\u0006\u0010u\u001a\u00020;2\u0006\u0010v\u001a\u00020Y2\u0006\u0010w\u001a\u00020AH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020{2\u0006\u0010u\u001a\u00020;H\u0002¢\u0006\u0004\b|\u0010}J$\u0010\u0080\u0001\u001a\u00020{2\u0006\u0010u\u001a\u00020;2\b\u0010\u007f\u001a\u0004\u0018\u00010~H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J#\u0010\u0085\u0001\u001a\u00020.2\u0006\u0010>\u001a\u00020:2\u0007\u0010\u0084\u0001\u001a\u00020:H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00020AH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J#\u0010\u008a\u0001\u001a\u00020A2\u000f\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0'H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020jH\u0002¢\u0006\u0005\b\u008c\u0001\u0010lR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u008d\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u008e\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008f\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0090\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0091\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0092\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0093\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0094\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0095\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0096\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0097\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0098\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0099\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u009a\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u009b\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u009c\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010 \u0001R\u001e\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020:0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R#\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020:0¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u001e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020:0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¥\u0001R#\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020:0¦\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010¨\u0001\u001a\u0006\b\u00ad\u0001\u0010ª\u0001R\u001f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010¥\u0001R$\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\b°\u0001\u0010¨\u0001\u001a\u0006\b±\u0001\u0010ª\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0'0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010¥\u0001R)\u0010³\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0'0¦\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010¨\u0001\u001a\u0006\b´\u0001\u0010ª\u0001R\u001e\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020A0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¥\u0001R#\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020A0¦\u00018\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010¨\u0001\u001a\u0006\b·\u0001\u0010ª\u0001R\u0018\u0010¹\u0001\u001a\u00030¸\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0017\u0010»\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0019\u0010½\u0001\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010¿\u0001\u001a\u00030¸\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010º\u0001R\u0018\u0010À\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010 \u0001R\u001f\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¥\u0001R$\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010¨\u0001\u001a\u0006\bÄ\u0001\u0010ª\u0001R\u0017\u0010Å\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010¼\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ç\u0001R\u0018\u0010Ê\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ó\u0001"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository;", "", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "transcriptionHistoryDao", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "historyLimitProvider", "Lcom/wispr/history/HistoryRepository;", "historyRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/privacy/AudioSharingGate;", "audioSharingGate", "Lcom/wispr/data/privacy/AudioSharingVariantResolver;", "audioSharingVariantResolver", "Lcom/wispr/data/privacy/HistoryUploadBudget;", "historyUploadBudget", "Lcom/wispr/data/privacy/HistoryTextUploadGate;", "historyTextUploadGate", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "hipaaBaaRepository", "Lcom/wispr/transcription/DictationReliabilityGate;", "dictationReliabilityGate", "Lcom/wispr/transcription/InstantStartGate;", "instantStartGate", "Lcom/wispr/transcription/SignInGate;", "signInGate", "Lcom/wispr/data/retention/LocalDataRetentionGate;", "localDataRetentionGate", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "enterpriseRepository", "Lkotlinx/coroutines/CoroutineDispatcher;", "io", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/data/transcription/TranscriptionHistoryDao;Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;Lcom/wispr/history/HistoryRepository;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/privacy/AudioSharingGate;Lcom/wispr/data/privacy/AudioSharingVariantResolver;Lcom/wispr/data/privacy/HistoryUploadBudget;Lcom/wispr/data/privacy/HistoryTextUploadGate;Lcom/wispr/data/privacy/HipaaBaaRepository;Lcom/wispr/transcription/DictationReliabilityGate;Lcom/wispr/transcription/InstantStartGate;Lcom/wispr/transcription/SignInGate;Lcom/wispr/data/retention/LocalDataRetentionGate;Lcom/wispr/data/preferences/UserPreferencesRepository;Lcom/wispr/data/enterprise/EnterpriseRepository;Lkotlinx/coroutines/CoroutineDispatcher;)V", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/data/transcription/TranscriptionHistoryDao;Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;Lcom/wispr/history/HistoryRepository;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/privacy/AudioSharingGate;Lcom/wispr/data/privacy/AudioSharingVariantResolver;Lcom/wispr/data/privacy/HistoryUploadBudget;Lcom/wispr/data/privacy/HistoryTextUploadGate;Lcom/wispr/data/privacy/HipaaBaaRepository;Lcom/wispr/transcription/DictationReliabilityGate;Lcom/wispr/transcription/InstantStartGate;Lcom/wispr/transcription/SignInGate;Lcom/wispr/data/retention/LocalDataRetentionGate;Lcom/wispr/data/preferences/UserPreferencesRepository;Lcom/wispr/data/enterprise/EnterpriseRepository;)V", "", "Lflow_api/v1/LanguageOuterClass$Language;", "getPreferredLanguages", "()Ljava/util/List;", "", "getPreferredLanguageCodes", "languageCodes", "", "setSessionLanguageOverride", "(Ljava/util/List;)V", "clearSessionLanguageOverride", "()V", "sessionLanguageOverrideCodes$Flow_App_shared", "sessionLanguageOverrideCodes", "", "updatePreferredLanguages", "(Ljava/util/Set;)V", "clearCache", "Landroidx/paging/o;", "", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "transcriptionPagingSource", "()Landroidx/paging/o;", "words", "incrementLocalWordCount", "(I)V", "", "fetchAndCacheStats", "(Lnv0;)Ljava/lang/Object;", "ensureStatsFetched", "uploadIfNeeded", "uploadPendingHistory", "transcriptId", "ensureUploadedForReport", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "syncMobileWordsThisWeek", "entry", "insertTranscriptionHistory", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;Lnv0;)Ljava/lang/Object;", "getLatestTranscribedText", "getAllTranscriptionHistory", DiagnosticsEntry.ID_KEY, "getTranscriptionById", "deleteTranscription", "count", "purgeOldestEntries", "(ILnv0;)Ljava/lang/Object;", "retainRowsIfAudioFails", "deleteAllTranscriptionHistory", "(ZLnv0;)Ljava/lang/Object;", "", "cutoffMillis", "deleteTranscriptionsOlderThan", "(JLnv0;)Ljava/lang/Object;", AudioSharingTelemetry.Content.TEXT, "asrText", "llmText", "status", "detectedLanguage", "", "audioDuration", "serverFinalizedText", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "serverStats", "updateTranscriptionResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;Lnv0;)Ljava/lang/Object;", "resetWordCounts", "Lcom/wispr/transcription/TranscribeRepository$LanguageSelection;", "effectiveLanguages", "()Lcom/wispr/transcription/TranscribeRepository$LanguageSelection;", "fetchAndCacheStatsLocked", "entities", "reportDecision", "Lcom/wispr/transcription/TranscribeRepository$HistoryChunk;", "buildHistoryChunk", "(Ljava/util/List;ZLnv0;)Ljava/lang/Object;", "Lcom/wispr/transcription/TranscribeRepository$ShareDecision;", "resolveShareContent", "entity", "remainingBytes", "isFirstAttachment", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "selectAudioFile", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;JZ)Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "Lcom/wispr/flow/openapi/models/Record;", "buildMetadataRecord", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;)Lcom/wispr/flow/openapi/models/Record;", "Ljava/io/File;", "audioFile", "buildSharedRecord", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;Ljava/io/File;)Lcom/wispr/flow/openapi/models/Record;", "configuredLanguageCode", "()Ljava/lang/String;", "generation", "restoreDrainedWords", "(II)V", "shouldSuppressLocalWrite", "()Z", "fileNames", "deleteAudioFiles", "(Ljava/util/List;)Z", "loadLanguages", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "Lcom/wispr/history/HistoryRepository;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/data/privacy/AudioSharingGate;", "Lcom/wispr/data/privacy/AudioSharingVariantResolver;", "Lcom/wispr/data/privacy/HistoryUploadBudget;", "Lcom/wispr/data/privacy/HistoryTextUploadGate;", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "Lcom/wispr/transcription/DictationReliabilityGate;", "Lcom/wispr/transcription/InstantStartGate;", "Lcom/wispr/transcription/SignInGate;", "Lcom/wispr/data/retention/LocalDataRetentionGate;", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/sync/Mutex;", "historyMutex", "Lkotlinx/coroutines/sync/Mutex;", "uploadMutex", "statsFetchMutex", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_totalWordCount", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "totalWordCountFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getTotalWordCountFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_weekStreak", "weekStreakFlow", "getWeekStreakFlow", "", "_wordsPerMinute", "wordsPerMinuteFlow", "getWordsPerMinuteFlow", "_totalApps", "totalAppsFlow", "getTotalAppsFlow", "_statsFetched", "statsFetchedStateFlow", "getStatsFetchedStateFlow", "Ljava/util/concurrent/atomic/AtomicInteger;", "statsGeneration", "Ljava/util/concurrent/atomic/AtomicInteger;", "statsWriteLock", "Ljava/lang/Object;", "lastUploadTime", "J", "sessionWordCount", "mobileWordsSyncMutex", "Lcom/wispr/transcription/MobileWordsSnapshot;", "_mobileWords", "mobileWordsFlow", "getMobileWordsFlow", "languageLock", "cachedLanguages", "Lcom/wispr/transcription/TranscribeRepository$LanguageSelection;", "sessionLanguageOverride", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "lastAuthenticatedUserId", "Ljava/lang/String;", "Companion", "LanguageSelection", "HistoryChunk", "ShareDecision", "AudioSelection", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscribeRepository {
    private static final String AUDIO_ENCODING_WAV = "wav";
    public static final String EMPTY_TRANSCRIPTION_STATUS = "transcription_empty";
    public static final String FAILED_TRANSCRIPTION_STATUS = "transcription_failed";
    public static final int MAX_UPLOAD_ATTEMPTS = 5;
    public static final String NO_AUDIO_STATUS = "no_audio";
    private static final String PLATFORM_ANDROID = "android";
    private static final String SHARE_TYPE_YES = "yes";
    public static final int UPLOAD_BATCH_SIZE = 10;
    public static final long UPLOAD_INTERVAL_MS = 3600000;
    private final MutableStateFlow<MobileWordsSnapshot> _mobileWords;
    private final MutableStateFlow<Boolean> _statsFetched;
    private final MutableStateFlow<List<String>> _totalApps;
    private final MutableStateFlow<Integer> _totalWordCount;
    private final MutableStateFlow<Integer> _weekStreak;
    private final MutableStateFlow<Float> _wordsPerMinute;
    private final AudioSharingGate audioSharingGate;
    private final AudioSharingVariantResolver audioSharingVariantResolver;
    private final AuthenticatorRepository authenticatorRepository;
    private volatile LanguageSelection cachedLanguages;
    private final CoroutineScope coroutineScope;
    private final DictationReliabilityGate dictationReliabilityGate;
    private final EnterpriseRepository enterpriseRepository;
    private final HipaaBaaRepository hipaaBaaRepository;
    private final TranscriptionHistoryLimitProvider historyLimitProvider;
    private final Mutex historyMutex;
    private final HistoryRepository historyRepository;
    private final HistoryTextUploadGate historyTextUploadGate;
    private final HistoryUploadBudget historyUploadBudget;
    private final InstantStartGate instantStartGate;
    private final CoroutineDispatcher io;
    private final Object languageLock;
    private String lastAuthenticatedUserId;
    private volatile long lastUploadTime;
    private final LocalDataRetentionGate localDataRetentionGate;
    private final StateFlow<MobileWordsSnapshot> mobileWordsFlow;
    private final Mutex mobileWordsSyncMutex;
    private volatile LanguageSelection sessionLanguageOverride;
    private final AtomicInteger sessionWordCount;
    private final SharedPrefsManager sharedPrefsManager;
    private final SignInGate signInGate;
    private final Mutex statsFetchMutex;
    private final StateFlow<Boolean> statsFetchedStateFlow;
    private final AtomicInteger statsGeneration;
    private final Object statsWriteLock;
    private final StateFlow<List<String>> totalAppsFlow;
    private final StateFlow<Integer> totalWordCountFlow;
    private final TranscriptionHistoryDao transcriptionHistoryDao;
    private final Mutex uploadMutex;
    private final UserPreferencesRepository userPreferencesRepository;
    private final StateFlow<Integer> weekStreakFlow;
    private final StateFlow<Float> wordsPerMinuteFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String SHARE_TYPE_NO = "no";
    private static final Map<String, LanguageOuterClass.Language> CODE_TO_PROTO_LANGUAGE = C3248c.m14838f(new Pair("af", LanguageOuterClass.Language.LANGUAGE_AFRIKAANS), new Pair("am", LanguageOuterClass.Language.LANGUAGE_AMHARIC), new Pair("ar", LanguageOuterClass.Language.LANGUAGE_ARABIC), new Pair("as", LanguageOuterClass.Language.LANGUAGE_ASSAMESE), new Pair("az", LanguageOuterClass.Language.LANGUAGE_AZERBAIJANI), new Pair("ba", LanguageOuterClass.Language.LANGUAGE_BASHKIR), new Pair("be", LanguageOuterClass.Language.LANGUAGE_BELARUSIAN), new Pair("bg", LanguageOuterClass.Language.LANGUAGE_BULGARIAN), new Pair("bn", LanguageOuterClass.Language.LANGUAGE_BENGALI), new Pair("bo", LanguageOuterClass.Language.LANGUAGE_TIBETAN), new Pair("br", LanguageOuterClass.Language.LANGUAGE_BRETON), new Pair("bs", LanguageOuterClass.Language.LANGUAGE_BOSNIAN), new Pair("ca", LanguageOuterClass.Language.LANGUAGE_CATALAN), new Pair("cs", LanguageOuterClass.Language.LANGUAGE_CZECH), new Pair("cy", LanguageOuterClass.Language.LANGUAGE_WELSH), new Pair("da", LanguageOuterClass.Language.LANGUAGE_DANISH), new Pair("de", LanguageOuterClass.Language.LANGUAGE_GERMAN), new Pair("dech", LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS), new Pair("el", LanguageOuterClass.Language.LANGUAGE_GREEK), new Pair("en", LanguageOuterClass.Language.LANGUAGE_ENGLISH_US), new Pair("engb", LanguageOuterClass.Language.LANGUAGE_ENGLISH_UK), new Pair("es", LanguageOuterClass.Language.LANGUAGE_SPANISH), new Pair("et", LanguageOuterClass.Language.LANGUAGE_ESTONIAN), new Pair("eu", LanguageOuterClass.Language.LANGUAGE_BASQUE), new Pair("fa", LanguageOuterClass.Language.LANGUAGE_PERSIAN), new Pair("fi", LanguageOuterClass.Language.LANGUAGE_FINNISH), new Pair("fo", LanguageOuterClass.Language.LANGUAGE_FAROESE), new Pair("fr", LanguageOuterClass.Language.LANGUAGE_FRENCH), new Pair("gl", LanguageOuterClass.Language.LANGUAGE_GALICIAN), new Pair("gu", LanguageOuterClass.Language.LANGUAGE_GUJARATI), new Pair("ha", LanguageOuterClass.Language.LANGUAGE_HAUSA), new Pair("haw", LanguageOuterClass.Language.LANGUAGE_HAWAIIAN), new Pair("he", LanguageOuterClass.Language.LANGUAGE_HEBREW), new Pair("hi", LanguageOuterClass.Language.LANGUAGE_HINDI), new Pair("hien", LanguageOuterClass.Language.LANGUAGE_HINGLISH), new Pair("hr", LanguageOuterClass.Language.LANGUAGE_CROATIAN), new Pair("ht", LanguageOuterClass.Language.LANGUAGE_HAITIAN_CREOLE), new Pair("hu", LanguageOuterClass.Language.LANGUAGE_HUNGARIAN), new Pair("hy", LanguageOuterClass.Language.LANGUAGE_ARMENIAN), new Pair(DiagnosticsEntry.ID_KEY, LanguageOuterClass.Language.LANGUAGE_INDONESIAN), new Pair("is", LanguageOuterClass.Language.LANGUAGE_ICELANDIC), new Pair("it", LanguageOuterClass.Language.LANGUAGE_ITALIAN), new Pair("ja", LanguageOuterClass.Language.LANGUAGE_JAPANESE), new Pair("jv", LanguageOuterClass.Language.LANGUAGE_JAVANESE), new Pair("ka", LanguageOuterClass.Language.LANGUAGE_GEORGIAN), new Pair("kk", LanguageOuterClass.Language.LANGUAGE_KAZAKH), new Pair("km", LanguageOuterClass.Language.LANGUAGE_KHMER), new Pair("kn", LanguageOuterClass.Language.LANGUAGE_KANNADA), new Pair("ko", LanguageOuterClass.Language.LANGUAGE_KOREAN), new Pair("la", LanguageOuterClass.Language.LANGUAGE_LATIN), new Pair("lb", LanguageOuterClass.Language.LANGUAGE_LUXEMBOURGISH), new Pair("ln", LanguageOuterClass.Language.LANGUAGE_LINGALA), new Pair("lo", LanguageOuterClass.Language.LANGUAGE_LAO), new Pair("lt", LanguageOuterClass.Language.LANGUAGE_LITHUANIAN), new Pair("lv", LanguageOuterClass.Language.LANGUAGE_LATVIAN), new Pair("mg", LanguageOuterClass.Language.LANGUAGE_MALAGASY), new Pair("mi", LanguageOuterClass.Language.LANGUAGE_MAORI), new Pair("mk", LanguageOuterClass.Language.LANGUAGE_MACEDONIAN), new Pair("ml", LanguageOuterClass.Language.LANGUAGE_MALAYALAM), new Pair("mn", LanguageOuterClass.Language.LANGUAGE_MONGOLIAN), new Pair("mr", LanguageOuterClass.Language.LANGUAGE_MARATHI), new Pair("ms", LanguageOuterClass.Language.LANGUAGE_MALAY), new Pair("mt", LanguageOuterClass.Language.LANGUAGE_MALTESE), new Pair("my", LanguageOuterClass.Language.LANGUAGE_MYANMAR), new Pair("ne", LanguageOuterClass.Language.LANGUAGE_NEPALI), new Pair("nl", LanguageOuterClass.Language.LANGUAGE_DUTCH), new Pair("nn", LanguageOuterClass.Language.LANGUAGE_NYNORSK), new Pair(SHARE_TYPE_NO, LanguageOuterClass.Language.LANGUAGE_NORWEGIAN), new Pair("oc", LanguageOuterClass.Language.LANGUAGE_OCCITAN), new Pair("pa", LanguageOuterClass.Language.LANGUAGE_PUNJABI), new Pair("pl", LanguageOuterClass.Language.LANGUAGE_POLISH), new Pair("ps", LanguageOuterClass.Language.LANGUAGE_PASHTO), new Pair("pt", LanguageOuterClass.Language.LANGUAGE_PORTUGUESE), new Pair("ro", LanguageOuterClass.Language.LANGUAGE_ROMANIAN), new Pair("ru", LanguageOuterClass.Language.LANGUAGE_RUSSIAN), new Pair("sa", LanguageOuterClass.Language.LANGUAGE_SANSKRIT), new Pair("sd", LanguageOuterClass.Language.LANGUAGE_SINDHI), new Pair("si", LanguageOuterClass.Language.LANGUAGE_SINHALA), new Pair("sk", LanguageOuterClass.Language.LANGUAGE_SLOVAK), new Pair("sl", LanguageOuterClass.Language.LANGUAGE_SLOVENIAN), new Pair("sn", LanguageOuterClass.Language.LANGUAGE_SHONA), new Pair("so", LanguageOuterClass.Language.LANGUAGE_SOMALI), new Pair("sq", LanguageOuterClass.Language.LANGUAGE_ALBANIAN), new Pair("sr", LanguageOuterClass.Language.LANGUAGE_SERBIAN), new Pair("su", LanguageOuterClass.Language.LANGUAGE_SUNDANESE), new Pair("sv", LanguageOuterClass.Language.LANGUAGE_SWEDISH), new Pair("sw", LanguageOuterClass.Language.LANGUAGE_SWAHILI), new Pair("ta", LanguageOuterClass.Language.LANGUAGE_TAMIL), new Pair("te", LanguageOuterClass.Language.LANGUAGE_TELUGU), new Pair("tg", LanguageOuterClass.Language.LANGUAGE_TAJIK), new Pair("th", LanguageOuterClass.Language.LANGUAGE_THAI), new Pair("tk", LanguageOuterClass.Language.LANGUAGE_TURKMEN), new Pair("tl", LanguageOuterClass.Language.LANGUAGE_TAGALOG), new Pair("tr", LanguageOuterClass.Language.LANGUAGE_TURKISH), new Pair("tt", LanguageOuterClass.Language.LANGUAGE_TATAR), new Pair("uk", LanguageOuterClass.Language.LANGUAGE_UKRAINIAN), new Pair("ur", LanguageOuterClass.Language.LANGUAGE_URDU), new Pair("uz", LanguageOuterClass.Language.LANGUAGE_UZBEK), new Pair("vi", LanguageOuterClass.Language.LANGUAGE_VIETNAMESE), new Pair("yi", LanguageOuterClass.Language.LANGUAGE_YIDDISH), new Pair("yo", LanguageOuterClass.Language.LANGUAGE_YORUBA), new Pair("yue", LanguageOuterClass.Language.LANGUAGE_CANTONESE), new Pair("zh", LanguageOuterClass.Language.LANGUAGE_CHINESE_TRADITIONAL), new Pair("zhcn", LanguageOuterClass.Language.LANGUAGE_CHINESE_SIMPLIFIED));

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "", "Attached", "Unavailable", "DeferToNextRequest", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection$Attached;", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection$DeferToNextRequest;", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection$Unavailable;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface AudioSelection {

        @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$AudioSelection$Attached;", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "file", "Ljava/io/File;", "sizeBytes", "", "<init>", "(Ljava/io/File;J)V", "getFile", "()Ljava/io/File;", "getSizeBytes", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Attached implements AudioSelection {
            private final File file;
            private final long sizeBytes;

            public Attached(File file, long j) {
                file.getClass();
                this.file = file;
                this.sizeBytes = j;
            }

            public static /* synthetic */ Attached copy$default(Attached attached, File file, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    file = attached.file;
                }
                if ((i & 2) != 0) {
                    j = attached.sizeBytes;
                }
                return attached.copy(file, j);
            }

            /* renamed from: component1, reason: from getter */
            public final File getFile() {
                return this.file;
            }

            /* renamed from: component2, reason: from getter */
            public final long getSizeBytes() {
                return this.sizeBytes;
            }

            public final Attached copy(File file, long sizeBytes) {
                file.getClass();
                return new Attached(file, sizeBytes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Attached)) {
                    return false;
                }
                Attached attached = (Attached) other;
                return Intrinsics.m14858c(this.file, attached.file) && this.sizeBytes == attached.sizeBytes;
            }

            public final File getFile() {
                return this.file;
            }

            public final long getSizeBytes() {
                return this.sizeBytes;
            }

            public int hashCode() {
                return Long.hashCode(this.sizeBytes) + (this.file.hashCode() * 31);
            }

            public String toString() {
                return "Attached(file=" + this.file + ", sizeBytes=" + this.sizeBytes + ")";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$AudioSelection$DeferToNextRequest;", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class DeferToNextRequest implements AudioSelection {
            public static final DeferToNextRequest INSTANCE = new DeferToNextRequest();

            private DeferToNextRequest() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof DeferToNextRequest);
            }

            public int hashCode() {
                return -1065945908;
            }

            public String toString() {
                return "DeferToNextRequest";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$AudioSelection$Unavailable;", "Lcom/wispr/transcription/TranscribeRepository$AudioSelection;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Unavailable implements AudioSelection {
            public static final Unavailable INSTANCE = new Unavailable();

            private Unavailable() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unavailable);
            }

            public int hashCode() {
                return -1426742669;
            }

            public String toString() {
                return "Unavailable";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$HistoryChunk;", "", "records", "", "Lcom/wispr/flow/openapi/models/Record;", "consumed", "", "<init>", "(Ljava/util/List;I)V", "getRecords", "()Ljava/util/List;", "getConsumed", "()I", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class HistoryChunk {
        private final int consumed;
        private final List<Record> records;

        public HistoryChunk(List<Record> list, int i) {
            list.getClass();
            this.records = list;
            this.consumed = i;
        }

        public final int getConsumed() {
            return this.consumed;
        }

        public final List<Record> getRecords() {
            return this.records;
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$ShareDecision;", "", AudioSharingTelemetry.Content.TEXT, "", "audio", "<init>", "(ZZ)V", "getText", "()Z", "getAudio", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ShareDecision {
        private final boolean audio;
        private final boolean text;

        public ShareDecision(boolean z, boolean z2) {
            this.text = z;
            this.audio = z2;
        }

        public static /* synthetic */ ShareDecision copy$default(ShareDecision shareDecision, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = shareDecision.text;
            }
            if ((i & 2) != 0) {
                z2 = shareDecision.audio;
            }
            return shareDecision.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getAudio() {
            return this.audio;
        }

        public final ShareDecision copy(boolean text, boolean audio) {
            return new ShareDecision(text, audio);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareDecision)) {
                return false;
            }
            ShareDecision shareDecision = (ShareDecision) other;
            return this.text == shareDecision.text && this.audio == shareDecision.audio;
        }

        public final boolean getAudio() {
            return this.audio;
        }

        public final boolean getText() {
            return this.text;
        }

        public int hashCode() {
            return Boolean.hashCode(this.audio) + (Boolean.hashCode(this.text) * 31);
        }

        public String toString() {
            return "ShareDecision(text=" + this.text + ", audio=" + this.audio + ")";
        }
    }

    public TranscribeRepository(SharedPrefsManager sharedPrefsManager, TranscriptionHistoryDao transcriptionHistoryDao, TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider, HistoryRepository historyRepository, AuthenticatorRepository authenticatorRepository, AudioSharingGate audioSharingGate, AudioSharingVariantResolver audioSharingVariantResolver, HistoryUploadBudget historyUploadBudget, HistoryTextUploadGate historyTextUploadGate, HipaaBaaRepository hipaaBaaRepository, DictationReliabilityGate dictationReliabilityGate, InstantStartGate instantStartGate, SignInGate signInGate, LocalDataRetentionGate localDataRetentionGate, UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository, CoroutineDispatcher coroutineDispatcher) {
        sharedPrefsManager.getClass();
        transcriptionHistoryDao.getClass();
        transcriptionHistoryLimitProvider.getClass();
        historyRepository.getClass();
        authenticatorRepository.getClass();
        audioSharingGate.getClass();
        audioSharingVariantResolver.getClass();
        historyUploadBudget.getClass();
        historyTextUploadGate.getClass();
        hipaaBaaRepository.getClass();
        dictationReliabilityGate.getClass();
        instantStartGate.getClass();
        signInGate.getClass();
        localDataRetentionGate.getClass();
        userPreferencesRepository.getClass();
        enterpriseRepository.getClass();
        coroutineDispatcher.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.transcriptionHistoryDao = transcriptionHistoryDao;
        this.historyLimitProvider = transcriptionHistoryLimitProvider;
        this.historyRepository = historyRepository;
        this.authenticatorRepository = authenticatorRepository;
        this.audioSharingGate = audioSharingGate;
        this.audioSharingVariantResolver = audioSharingVariantResolver;
        this.historyUploadBudget = historyUploadBudget;
        this.historyTextUploadGate = historyTextUploadGate;
        this.hipaaBaaRepository = hipaaBaaRepository;
        this.dictationReliabilityGate = dictationReliabilityGate;
        this.instantStartGate = instantStartGate;
        this.signInGate = signInGate;
        this.localDataRetentionGate = localDataRetentionGate;
        this.userPreferencesRepository = userPreferencesRepository;
        this.enterpriseRepository = enterpriseRepository;
        this.io = coroutineDispatcher;
        this.historyMutex = new MutexImpl();
        this.uploadMutex = new MutexImpl();
        this.statsFetchMutex = new MutexImpl();
        MutableStateFlow<Integer> m15518a = StateFlowKt.m15518a(Integer.valueOf(sharedPrefsManager.getInt(PreferenceKeys.KEY_TOTAL_WORD_COUNT, 0)));
        this._totalWordCount = m15518a;
        this.totalWordCountFlow = FlowKt.m15459b(m15518a);
        MutableStateFlow<Integer> m15518a2 = StateFlowKt.m15518a(0);
        this._weekStreak = m15518a2;
        this.weekStreakFlow = FlowKt.m15459b(m15518a2);
        MutableStateFlow<Float> m15518a3 = StateFlowKt.m15518a(Float.valueOf(0.0f));
        this._wordsPerMinute = m15518a3;
        this.wordsPerMinuteFlow = FlowKt.m15459b(m15518a3);
        MutableStateFlow<List<String>> m15518a4 = StateFlowKt.m15518a(EmptyList.f27311d);
        this._totalApps = m15518a4;
        this.totalAppsFlow = FlowKt.m15459b(m15518a4);
        MutableStateFlow<Boolean> m15518a5 = StateFlowKt.m15518a(Boolean.FALSE);
        this._statsFetched = m15518a5;
        this.statsFetchedStateFlow = FlowKt.m15459b(m15518a5);
        this.statsGeneration = new AtomicInteger(0);
        this.statsWriteLock = new Object();
        this.sessionWordCount = new AtomicInteger(0);
        this.mobileWordsSyncMutex = new MutexImpl();
        MutableStateFlow<MobileWordsSnapshot> m15518a6 = StateFlowKt.m15518a(MobileWordsSnapshot.INSTANCE.getEMPTY());
        this._mobileWords = m15518a6;
        this.mobileWordsFlow = FlowKt.m15459b(m15518a6);
        this.languageLock = new Object();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()));
        this.coroutineScope = m15287a;
        BuildersKt.m15240d(m15287a, null, null, new C19641(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildHistoryChunk(List<TranscriptionHistoryEntity> list, boolean z, nv0<? super HistoryChunk> nv0Var) {
        return BuildersKt.m15243g(this.io, new TranscribeRepository$buildHistoryChunk$2(this, z, list, null), nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Record buildMetadataRecord(TranscriptionHistoryEntity entity) {
        String id = entity.getId();
        String versionName = SharedBuildConfig.INSTANCE.getVersionName();
        String uploadStatus = INSTANCE.toUploadStatus(entity.getStatus());
        String appBundleId = entity.getAppBundleId();
        Double audioDurationSeconds = entity.getAudioDurationSeconds();
        BigDecimal valueOf = audioDurationSeconds != null ? BigDecimal.valueOf(audioDurationSeconds.doubleValue()) : null;
        String transcriptionText = entity.getTranscriptionText();
        Integer valueOf2 = transcriptionText != null ? Integer.valueOf(KotlinExtensionKt.wordCount(transcriptionText, entity.getDetectedLanguage())) : null;
        OffsetDateTime ofInstant = OffsetDateTime.ofInstant(Instant.ofEpochMilli(entity.getCreatedAt()), ZoneOffset.UTC);
        String detectedLanguage = entity.getDetectedLanguage();
        String transcriptOrigin = entity.getTranscriptOrigin();
        return new Record(id, SHARE_TYPE_NO, Boolean.FALSE, versionName, null, null, null, null, null, null, null, null, ofInstant, null, null, null, null, null, uploadStatus, appBundleId, null, null, valueOf, null, valueOf2, null, null, null, null, null, null, null, null, null, null, null, null, detectedLanguage, null, null, null, null, null, null, entity.getCalledExternalAsr(), transcriptOrigin, "android", null, null, entity.getNumWordsCorrected(), entity.getNumDictionaryReplacements(), null, null, null, null, null, -21762064, 16355295, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Record buildSharedRecord(TranscriptionHistoryEntity entity, File audioFile) {
        Record copy;
        copy = r1.copy((r81 & 1) != 0 ? r1.transcriptEntityId : null, (r81 & 2) != 0 ? r1.shareType : SHARE_TYPE_YES, (r81 & 4) != 0 ? r1.needsUploading : null, (r81 & 8) != 0 ? r1.appVersion : null, (r81 & 16) != 0 ? r1.asrText : entity.getAsrText(), (r81 & 32) != 0 ? r1.formattedText : entity.getLlmText(), (r81 & 64) != 0 ? r1.serverFinalizedText : entity.getServerFinalizedText(), (r81 & 128) != 0 ? r1.pastedText : entity.getTranscriptionText(), (r81 & y13.f42929j) != 0 ? r1.formattingDivergenceScore : null, (r81 & 512) != 0 ? r1.textboxContents : null, (r81 & 1024) != 0 ? r1.editedText : null, (r81 & 2048) != 0 ? r1.editedTextUnbounded : null, (r81 & 4096) != 0 ? r1.timestamp : null, (r81 & 8192) != 0 ? r1.audio : audioFile, (r81 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? r1.opusChunks : null, (r81 & 32768) != 0 ? r1.builtInAudio : null, (r81 & ETagPayloadStore.CHUNK_CHARS) != 0 ? r1.screenshot : null, (r81 & 131072) != 0 ? r1.additionalContext : null, (r81 & ETagPayloadStore.WRITE_BUFFER_BYTES) != 0 ? r1.status : null, (r81 & 524288) != 0 ? r1.app : null, (r81 & 1048576) != 0 ? r1.url : null, (r81 & 2097152) != 0 ? r1.e2eLatency : null, (r81 & 4194304) != 0 ? r1.duration : null, (r81 & 8388608) != 0 ? r1.speechDuration : null, (r81 & 16777216) != 0 ? r1.numWords : null, (r81 & 33554432) != 0 ? r1.toneMatchedText : null, (r81 & 67108864) != 0 ? r1.toneMatchPairs : null, (r81 & 134217728) != 0 ? r1.isArchived : null, (r81 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK) != 0 ? r1.feedback : null, (r81 & 536870912) != 0 ? r1.language : configuredLanguageCode(), (r81 & 1073741824) != 0 ? r1.micDevice : null, (r81 & Integer.MIN_VALUE) != 0 ? r1.defaultAsrText : null, (r82 & 1) != 0 ? r1.fallbackAsrText : null, (r82 & 2) != 0 ? r1.defaultFormattedText : null, (r82 & 4) != 0 ? r1.fallbackFormattedText : null, (r82 & 8) != 0 ? r1.fallbackAsrDivergenceScore : null, (r82 & 16) != 0 ? r1.fallbackFormattingDivergenceScore : null, (r82 & 32) != 0 ? r1.detectedLanguage : null, (r82 & 64) != 0 ? r1.averageLogProb : null, (r82 & 128) != 0 ? r1.axText : null, (r82 & y13.f42929j) != 0 ? r1.axHTML : null, (r82 & 512) != 0 ? r1.desiredAsr : null, (r82 & 1024) != 0 ? r1.desiredFormatted : null, (r82 & 2048) != 0 ? r1.userEditMetaData : null, (r82 & 4096) != 0 ? r1.calledExternalAsr : null, (r82 & 8192) != 0 ? r1.transcriptOrigin : null, (r82 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? r1.platform : null, (r82 & 32768) != 0 ? r1.transcriptCommand : null, (r82 & ETagPayloadStore.CHUNK_CHARS) != 0 ? r1.personalizationStyleSettings : null, (r82 & 131072) != 0 ? r1.numWordsCorrected : null, (r82 & ETagPayloadStore.WRITE_BUFFER_BYTES) != 0 ? r1.numDictionaryReplacements : null, (r82 & 524288) != 0 ? r1.timezoneOffsetMinutes : null, (r82 & 1048576) != 0 ? r1.contentObservationEndReason : null, (r82 & 2097152) != 0 ? r1.contentObservationEndLastKeystroke : null, (r82 & 4194304) != 0 ? r1.editDistanceToDictated : null, (r82 & 8388608) != 0 ? buildMetadataRecord(entity).audioEncoding : audioFile != null ? AUDIO_ENCODING_WAV : null);
        return copy;
    }

    private final String configuredLanguageCode() {
        return (String) CollectionsKt.m14775f0(SharedPrefsManager.getStringSet$default(this.sharedPrefsManager, PreferenceKeys.KEY_PREFERRED_LANGUAGES, null, 2, null));
    }

    public static /* synthetic */ Object deleteAllTranscriptionHistory$default(TranscribeRepository transcribeRepository, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return transcribeRepository.deleteAllTranscriptionHistory(z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean deleteAudioFiles(List<String> fileNames) {
        File file;
        boolean z = true;
        for (String str : fileNames) {
            if (str != null) {
                try {
                    file = new File(str);
                } catch (Exception e) {
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to delete audio file: ".concat(str), (Throwable) e);
                }
                if (file.exists()) {
                    if (file.delete()) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Deleted audio file: " + str);
                    } else {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to delete audio file (delete returned false): " + str, (Throwable) null, 4, (Object) null);
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    private final LanguageSelection effectiveLanguages() {
        LanguageSelection languageSelection;
        LanguageSelection languageSelection2 = this.sessionLanguageOverride;
        if (languageSelection2 != null) {
            return languageSelection2;
        }
        LanguageSelection languageSelection3 = this.cachedLanguages;
        if (languageSelection3 != null) {
            return languageSelection3;
        }
        synchronized (this.languageLock) {
            languageSelection = this.cachedLanguages;
            if (languageSelection == null) {
                languageSelection = loadLanguages();
                this.cachedLanguages = languageSelection;
            }
        }
        return languageSelection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(2:10|11)(2:50|51))(3:52|53|(1:55)(1:56))|12|(2:14|15)(2:17|5f)))|61|6|7|(0)(0)|12|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0125, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x002a, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0115, code lost:
    
        com.wispr.util.FlowLoggerKt.loge(com.wispr.util.KotlinExtensionKt.tag(r8), "Failed to fetch history stats", (java.lang.Throwable) r9);
        r3 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: Exception -> 0x002a, CancellationException -> 0x0124, TryCatch #3 {CancellationException -> 0x0124, Exception -> 0x002a, blocks: (B:11:0x0026, B:12:0x004c, B:14:0x0051, B:17:0x005d, B:18:0x005f, B:23:0x0073, B:43:0x0111, B:48:0x0113, B:49:0x0114, B:53:0x003c, B:20:0x0060, B:22:0x0068, B:25:0x0078, B:27:0x007e, B:28:0x0084, B:31:0x009e, B:33:0x00d7, B:35:0x00dd, B:36:0x00eb, B:38:0x00f1, B:39:0x00ff, B:41:0x0105, B:42:0x010a), top: B:7:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[Catch: Exception -> 0x002a, CancellationException -> 0x0124, TryCatch #3 {CancellationException -> 0x0124, Exception -> 0x002a, blocks: (B:11:0x0026, B:12:0x004c, B:14:0x0051, B:17:0x005d, B:18:0x005f, B:23:0x0073, B:43:0x0111, B:48:0x0113, B:49:0x0114, B:53:0x003c, B:20:0x0060, B:22:0x0068, B:25:0x0078, B:27:0x007e, B:28:0x0084, B:31:0x009e, B:33:0x00d7, B:35:0x00dd, B:36:0x00eb, B:38:0x00f1, B:39:0x00ff, B:41:0x0105, B:42:0x010a), top: B:7:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchAndCacheStatsLocked(nv0<? super Boolean> nv0Var) {
        TranscribeRepository$fetchAndCacheStatsLocked$1 transcribeRepository$fetchAndCacheStatsLocked$1;
        int i;
        int i2;
        UserStats userStats;
        Object value;
        if (nv0Var instanceof TranscribeRepository$fetchAndCacheStatsLocked$1) {
            transcribeRepository$fetchAndCacheStatsLocked$1 = (TranscribeRepository$fetchAndCacheStatsLocked$1) nv0Var;
            int i3 = transcribeRepository$fetchAndCacheStatsLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$fetchAndCacheStatsLocked$1.label = i3 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$fetchAndCacheStatsLocked$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeRepository$fetchAndCacheStatsLocked$1.label;
                boolean z = true;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    int i4 = this.statsGeneration.get();
                    HistoryRepository historyRepository = this.historyRepository;
                    transcribeRepository$fetchAndCacheStatsLocked$1.I$0 = i4;
                    transcribeRepository$fetchAndCacheStatsLocked$1.label = 1;
                    Object historyStats = historyRepository.getHistoryStats(transcribeRepository$fetchAndCacheStatsLocked$1);
                    if (historyStats == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = i4;
                    obj = historyStats;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = transcribeRepository$fetchAndCacheStatsLocked$1.I$0;
                    AbstractC3244b.m14748b(obj);
                }
                userStats = (UserStats) obj;
                if (userStats != null) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "History stats response was null", (Throwable) null, 4, (Object) null);
                    return Boolean.FALSE;
                }
                synchronized (this.statsWriteLock) {
                    if (i2 != this.statsGeneration.get()) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Dropping history stats that crossed an account boundary", (Throwable) null, 4, (Object) null);
                        return Boolean.FALSE;
                    }
                    Integer totalWords = userStats.getTotalWords();
                    if (totalWords != null) {
                        int intValue = totalWords.intValue();
                        MutableStateFlow<Integer> mutableStateFlow = this._totalWordCount;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.mo15491d(value, new Integer(Math.max(((Number) value).intValue(), intValue))));
                        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_TOTAL_WORD_COUNT, ((Number) this._totalWordCount.getValue()).intValue());
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Fetched total word count from API: " + intValue + ", resolved to " + this._totalWordCount.getValue());
                    }
                    Integer weekStreak = userStats.getWeekStreak();
                    if (weekStreak != null) {
                        this._weekStreak.setValue(new Integer(weekStreak.intValue()));
                    }
                    BigDecimal wordsPerMinute = userStats.getWordsPerMinute();
                    if (wordsPerMinute != null) {
                        this._wordsPerMinute.setValue(new Float(wordsPerMinute.floatValue()));
                    }
                    List<String> totalApps = userStats.getTotalApps();
                    if (totalApps != null) {
                        this._totalApps.setValue(totalApps);
                    }
                    this._statsFetched.setValue(Boolean.TRUE);
                    return Boolean.valueOf(z);
                }
            }
        }
        transcribeRepository$fetchAndCacheStatsLocked$1 = new TranscribeRepository$fetchAndCacheStatsLocked$1(this, nv0Var);
        Object obj2 = transcribeRepository$fetchAndCacheStatsLocked$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$fetchAndCacheStatsLocked$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        userStats = (UserStats) obj2;
        if (userStats != null) {
        }
    }

    private final LanguageSelection loadLanguages() {
        return LanguageSelection.INSTANCE.m6784of(SharedPrefsManager.getStringSet$default(this.sharedPrefsManager, PreferenceKeys.KEY_PREFERRED_LANGUAGES, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetWordCounts() {
        synchronized (this.statsWriteLock) {
            this.statsGeneration.incrementAndGet();
            this._statsFetched.setValue(Boolean.FALSE);
            this._totalWordCount.setValue(0);
            this._weekStreak.setValue(0);
            this._wordsPerMinute.setValue(Float.valueOf(0.0f));
            this._totalApps.setValue(EmptyList.f27311d);
            this.sessionWordCount.set(0);
            this._mobileWords.setValue(MobileWordsSnapshot.copy$default(MobileWordsSnapshot.INSTANCE.getEMPTY(), null, 0, 0L, this.statsGeneration.get(), 7, null));
            this.sharedPrefsManager.putInt(PreferenceKeys.KEY_TOTAL_WORD_COUNT, 0);
        }
        this.lastUploadTime = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolveShareContent(boolean z, nv0<? super ShareDecision> nv0Var) {
        TranscribeRepository$resolveShareContent$1 transcribeRepository$resolveShareContent$1;
        int i;
        AudioSharingDecision audioSharingDecision;
        if (nv0Var instanceof TranscribeRepository$resolveShareContent$1) {
            transcribeRepository$resolveShareContent$1 = (TranscribeRepository$resolveShareContent$1) nv0Var;
            int i2 = transcribeRepository$resolveShareContent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$resolveShareContent$1.label = i2 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$resolveShareContent$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeRepository$resolveShareContent$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    AudioSharingGate audioSharingGate = this.audioSharingGate;
                    transcribeRepository$resolveShareContent$1.Z$0 = z;
                    transcribeRepository$resolveShareContent$1.label = 1;
                    obj = audioSharingGate.resolve(transcribeRepository$resolveShareContent$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = transcribeRepository$resolveShareContent$1.Z$0;
                    AbstractC3244b.m14748b(obj);
                }
                audioSharingDecision = (AudioSharingDecision) obj;
                Objects.checkIndex(0, 3);
                if (audioSharingDecision != null) {
                    if (audioSharingDecision instanceof AudioSharingDecision.Denied) {
                        AudioSharingDecision.Denied denied = (AudioSharingDecision.Denied) audioSharingDecision;
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Audio sharing denied: " + denied.getReason());
                        resolveShareContent$report(z, AudioSharingTelemetry.Outcome.DENIED, AudioSharingTelemetry.INSTANCE.reasonOf(denied.getReason()), AudioSharingTelemetry.Arm.NOT_READ, "none");
                        return new ShareDecision(false, false);
                    }
                    if (audioSharingDecision instanceof AudioSharingDecision.Allowed) {
                        boolean isEnabled = this.historyTextUploadGate.isEnabled();
                        AudioSharingVariant resolve = this.audioSharingVariantResolver.resolve();
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Audio sharing allowed; text = " + isEnabled + ", rollout arm = " + resolve);
                        boolean z2 = isEnabled && resolve == AudioSharingVariant.Test;
                        resolveShareContent$report(z, AudioSharingTelemetry.Outcome.ALLOWED, "none", AudioSharingTelemetry.INSTANCE.armOf(resolve), z2 ? AudioSharingTelemetry.Content.TEXT_AUDIO : isEnabled ? AudioSharingTelemetry.Content.TEXT : "none");
                        return new ShareDecision(isEnabled, z2);
                    }
                }
                ra0.m18540d();
                return null;
            }
        }
        transcribeRepository$resolveShareContent$1 = new TranscribeRepository$resolveShareContent$1(this, nv0Var);
        Object obj2 = transcribeRepository$resolveShareContent$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$resolveShareContent$1.label;
        if (i != 0) {
        }
        audioSharingDecision = (AudioSharingDecision) obj2;
        Objects.checkIndex(0, 3);
        if (audioSharingDecision != null) {
        }
        ra0.m18540d();
        return null;
    }

    private static final void resolveShareContent$report(boolean z, String str, String str2, String str3, String str4) {
        if (z) {
            AudioSharingTelemetry.INSTANCE.emit(str, str2, str3, str4);
        }
    }

    private final void restoreDrainedWords(int words, int generation) {
        synchronized (this.statsWriteLock) {
            try {
                if (generation != this.statsGeneration.get()) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Dropping mobile-words retry that crossed an account boundary", (Throwable) null, 4, (Object) null);
                } else {
                    this.sessionWordCount.addAndGet(words);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioSelection selectAudioFile(TranscriptionHistoryEntity entity, long remainingBytes, boolean isFirstAttachment) {
        String asrText = entity.getAsrText();
        if (asrText == null || StringsKt.m15169N(asrText)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping audio for " + entity.getId() + ": no transcript to pair it with");
            return AudioSelection.Unavailable.INSTANCE;
        }
        String audioFileName = entity.getAudioFileName();
        if (audioFileName != null) {
            File file = new File(audioFileName);
            if (!file.exists()) {
                file = null;
            }
            if (file != null) {
                long length = file.length();
                if (length <= 0) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping audio for " + entity.getId() + ": empty or unreadable file");
                    return AudioSelection.Unavailable.INSTANCE;
                }
                if (length > this.historyUploadBudget.getPerRecordCeilingBytes()) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping audio for " + entity.getId() + ": " + length + " bytes exceeds the per-record ceiling");
                    return AudioSelection.Unavailable.INSTANCE;
                }
                if (this.historyUploadBudget.isAudioWithinServerLimits(length, entity.getAudioDurationSeconds())) {
                    return (length <= remainingBytes || isFirstAttachment) ? new AudioSelection.Attached(file, length) : AudioSelection.DeferToNextRequest.INSTANCE;
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping audio for " + entity.getId() + ": outside the server's size/duration caps");
                return AudioSelection.Unavailable.INSTANCE;
            }
        }
        return AudioSelection.Unavailable.INSTANCE;
    }

    private final boolean shouldSuppressLocalWrite() {
        return this.localDataRetentionGate.isEnabled() && LocalDataPolicyResolution.INSTANCE.stricterOf((LocalDataPolicy) this.userPreferencesRepository.getLocalDataPolicy().getValue(), this.enterpriseRepository.getLastKnownLocalDataFloor()) == LocalDataPolicy.NeverStore;
    }

    public final void clearCache() {
        synchronized (this.languageLock) {
            this.cachedLanguages = null;
        }
    }

    public final void clearSessionLanguageOverride() {
        this.sessionLanguageOverride = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0051, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteAllTranscriptionHistory(boolean z, nv0<? super Unit> nv0Var) {
        TranscribeRepository$deleteAllTranscriptionHistory$1 transcribeRepository$deleteAllTranscriptionHistory$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Mutex mutex;
        Mutex mutex2;
        CoroutineDispatcher coroutineDispatcher;
        TranscribeRepository$deleteAllTranscriptionHistory$2$1 transcribeRepository$deleteAllTranscriptionHistory$2$1;
        try {
            if (nv0Var instanceof TranscribeRepository$deleteAllTranscriptionHistory$1) {
                transcribeRepository$deleteAllTranscriptionHistory$1 = (TranscribeRepository$deleteAllTranscriptionHistory$1) nv0Var;
                int i2 = transcribeRepository$deleteAllTranscriptionHistory$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$deleteAllTranscriptionHistory$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$deleteAllTranscriptionHistory$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$deleteAllTranscriptionHistory$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.historyMutex;
                        transcribeRepository$deleteAllTranscriptionHistory$1.L$0 = mutex;
                        transcribeRepository$deleteAllTranscriptionHistory$1.Z$0 = z;
                        transcribeRepository$deleteAllTranscriptionHistory$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) transcribeRepository$deleteAllTranscriptionHistory$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                mutex2.mo15605p(null);
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        z = transcribeRepository$deleteAllTranscriptionHistory$1.Z$0;
                        Mutex mutex3 = (Mutex) transcribeRepository$deleteAllTranscriptionHistory$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    coroutineDispatcher = this.io;
                    transcribeRepository$deleteAllTranscriptionHistory$2$1 = new TranscribeRepository$deleteAllTranscriptionHistory$2$1(this, z, null);
                    transcribeRepository$deleteAllTranscriptionHistory$1.L$0 = mutex;
                    transcribeRepository$deleteAllTranscriptionHistory$1.Z$0 = z;
                    transcribeRepository$deleteAllTranscriptionHistory$1.label = 2;
                    if (BuildersKt.m15243g(coroutineDispatcher, transcribeRepository$deleteAllTranscriptionHistory$2$1, transcribeRepository$deleteAllTranscriptionHistory$1) != coroutineSingletons) {
                        mutex2 = mutex;
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    }
                    return coroutineSingletons;
                }
            }
            coroutineDispatcher = this.io;
            transcribeRepository$deleteAllTranscriptionHistory$2$1 = new TranscribeRepository$deleteAllTranscriptionHistory$2$1(this, z, null);
            transcribeRepository$deleteAllTranscriptionHistory$1.L$0 = mutex;
            transcribeRepository$deleteAllTranscriptionHistory$1.Z$0 = z;
            transcribeRepository$deleteAllTranscriptionHistory$1.label = 2;
            if (BuildersKt.m15243g(coroutineDispatcher, transcribeRepository$deleteAllTranscriptionHistory$2$1, transcribeRepository$deleteAllTranscriptionHistory$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        transcribeRepository$deleteAllTranscriptionHistory$1 = new TranscribeRepository$deleteAllTranscriptionHistory$1(this, nv0Var);
        Object obj2 = transcribeRepository$deleteAllTranscriptionHistory$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = transcribeRepository$deleteAllTranscriptionHistory$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:(5:11|12|13|14|15)(2:18|19))(2:20|21))(3:36|37|(2:39|35))|22|(3:26|27|(1:29))|33))|42|6|7|(0)(0)|22|(4:24|26|27|(0))|33) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        if (r10.deleteById(r9, r2) != r3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0037, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a7, code lost:
    
        p000.db0.m9174x("Failed to delete transcription: ", r9, com.wispr.util.KotlinExtensionKt.tag(r8), r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:27:0x0061, B:29:0x006c), top: B:26:0x0061, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteTranscription(String str, nv0<? super Unit> nv0Var) {
        TranscribeRepository$deleteTranscription$1 transcribeRepository$deleteTranscription$1;
        int i;
        TranscriptionHistoryEntity transcriptionHistoryEntity;
        String audioFileName;
        File file;
        if (nv0Var instanceof TranscribeRepository$deleteTranscription$1) {
            transcribeRepository$deleteTranscription$1 = (TranscribeRepository$deleteTranscription$1) nv0Var;
            int i2 = transcribeRepository$deleteTranscription$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$deleteTranscription$1.label = i2 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$deleteTranscription$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeRepository$deleteTranscription$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                    transcribeRepository$deleteTranscription$1.L$0 = str;
                    transcribeRepository$deleteTranscription$1.label = 1;
                    obj = transcriptionHistoryDao.getById(str, transcribeRepository$deleteTranscription$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = (String) transcribeRepository$deleteTranscription$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Deleted transcription history entry: " + str);
                        return Unit.f27308a;
                    }
                    str = (String) transcribeRepository$deleteTranscription$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj;
                if (transcriptionHistoryEntity != null && (audioFileName = transcriptionHistoryEntity.getAudioFileName()) != null) {
                    try {
                        file = new File(audioFileName);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Exception e) {
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to delete audio file for: " + str, (Throwable) e);
                    }
                }
                TranscriptionHistoryDao transcriptionHistoryDao2 = this.transcriptionHistoryDao;
                transcribeRepository$deleteTranscription$1.L$0 = str;
                transcribeRepository$deleteTranscription$1.L$1 = null;
                transcribeRepository$deleteTranscription$1.label = 2;
            }
        }
        transcribeRepository$deleteTranscription$1 = new TranscribeRepository$deleteTranscription$1(this, nv0Var);
        Object obj2 = transcribeRepository$deleteTranscription$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$deleteTranscription$1.label;
        if (i != 0) {
        }
        transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj2;
        if (transcriptionHistoryEntity != null) {
            file = new File(audioFileName);
            if (file.exists()) {
            }
        }
        TranscriptionHistoryDao transcriptionHistoryDao22 = this.transcriptionHistoryDao;
        transcribeRepository$deleteTranscription$1.L$0 = str;
        transcribeRepository$deleteTranscription$1.L$1 = null;
        transcribeRepository$deleteTranscription$1.label = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0051, code lost:
    
        if (r9.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteTranscriptionsOlderThan(long j, nv0<? super Unit> nv0Var) {
        TranscribeRepository$deleteTranscriptionsOlderThan$1 transcribeRepository$deleteTranscriptionsOlderThan$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Mutex mutex;
        Mutex mutex2;
        CoroutineDispatcher coroutineDispatcher;
        TranscribeRepository$deleteTranscriptionsOlderThan$2$1 transcribeRepository$deleteTranscriptionsOlderThan$2$1;
        try {
            if (nv0Var instanceof TranscribeRepository$deleteTranscriptionsOlderThan$1) {
                transcribeRepository$deleteTranscriptionsOlderThan$1 = (TranscribeRepository$deleteTranscriptionsOlderThan$1) nv0Var;
                int i2 = transcribeRepository$deleteTranscriptionsOlderThan$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$deleteTranscriptionsOlderThan$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$deleteTranscriptionsOlderThan$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$deleteTranscriptionsOlderThan$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.historyMutex;
                        transcribeRepository$deleteTranscriptionsOlderThan$1.L$0 = mutex;
                        transcribeRepository$deleteTranscriptionsOlderThan$1.J$0 = j;
                        transcribeRepository$deleteTranscriptionsOlderThan$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) transcribeRepository$deleteTranscriptionsOlderThan$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                mutex2.mo15605p(null);
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        j = transcribeRepository$deleteTranscriptionsOlderThan$1.J$0;
                        Mutex mutex3 = (Mutex) transcribeRepository$deleteTranscriptionsOlderThan$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    coroutineDispatcher = this.io;
                    transcribeRepository$deleteTranscriptionsOlderThan$2$1 = new TranscribeRepository$deleteTranscriptionsOlderThan$2$1(this, j, null);
                    transcribeRepository$deleteTranscriptionsOlderThan$1.L$0 = mutex;
                    transcribeRepository$deleteTranscriptionsOlderThan$1.J$0 = j;
                    transcribeRepository$deleteTranscriptionsOlderThan$1.label = 2;
                    if (BuildersKt.m15243g(coroutineDispatcher, transcribeRepository$deleteTranscriptionsOlderThan$2$1, transcribeRepository$deleteTranscriptionsOlderThan$1) != coroutineSingletons) {
                        mutex2 = mutex;
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    }
                    return coroutineSingletons;
                }
            }
            coroutineDispatcher = this.io;
            transcribeRepository$deleteTranscriptionsOlderThan$2$1 = new TranscribeRepository$deleteTranscriptionsOlderThan$2$1(this, j, null);
            transcribeRepository$deleteTranscriptionsOlderThan$1.L$0 = mutex;
            transcribeRepository$deleteTranscriptionsOlderThan$1.J$0 = j;
            transcribeRepository$deleteTranscriptionsOlderThan$1.label = 2;
            if (BuildersKt.m15243g(coroutineDispatcher, transcribeRepository$deleteTranscriptionsOlderThan$2$1, transcribeRepository$deleteTranscriptionsOlderThan$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        transcribeRepository$deleteTranscriptionsOlderThan$1 = new TranscribeRepository$deleteTranscriptionsOlderThan$1(this, nv0Var);
        Object obj2 = transcribeRepository$deleteTranscriptionsOlderThan$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = transcribeRepository$deleteTranscriptionsOlderThan$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {all -> 0x0078, blocks: (B:30:0x0050, B:32:0x005e), top: B:29:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureStatsFetched(nv0<? super Boolean> nv0Var) {
        TranscribeRepository$ensureStatsFetched$1 transcribeRepository$ensureStatsFetched$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        try {
            if (nv0Var instanceof TranscribeRepository$ensureStatsFetched$1) {
                transcribeRepository$ensureStatsFetched$1 = (TranscribeRepository$ensureStatsFetched$1) nv0Var;
                int i2 = transcribeRepository$ensureStatsFetched$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$ensureStatsFetched$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$ensureStatsFetched$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = transcribeRepository$ensureStatsFetched$1.label;
                    boolean z = true;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.statsFetchMutex;
                        transcribeRepository$ensureStatsFetched$1.L$0 = mutex;
                        transcribeRepository$ensureStatsFetched$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) transcribeRepository$ensureStatsFetched$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                if (((Boolean) obj).booleanValue()) {
                                    z = false;
                                    Boolean valueOf = Boolean.valueOf(z);
                                    mutex2.mo15605p(null);
                                    return valueOf;
                                }
                                mutex = mutex2;
                                mutex2 = mutex;
                                Boolean valueOf2 = Boolean.valueOf(z);
                                mutex2.mo15605p(null);
                                return valueOf2;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) transcribeRepository$ensureStatsFetched$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    if (!((Boolean) this._statsFetched.getValue()).booleanValue()) {
                        transcribeRepository$ensureStatsFetched$1.L$0 = mutex;
                        transcribeRepository$ensureStatsFetched$1.label = 2;
                        Object fetchAndCacheStatsLocked = fetchAndCacheStatsLocked(transcribeRepository$ensureStatsFetched$1);
                        if (fetchAndCacheStatsLocked != obj2) {
                            Mutex mutex4 = mutex;
                            obj = fetchAndCacheStatsLocked;
                            mutex2 = mutex4;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                        return obj2;
                    }
                    mutex2 = mutex;
                    Boolean valueOf22 = Boolean.valueOf(z);
                    mutex2.mo15605p(null);
                    return valueOf22;
                }
            }
            if (!((Boolean) this._statsFetched.getValue()).booleanValue()) {
            }
            mutex2 = mutex;
            Boolean valueOf222 = Boolean.valueOf(z);
            mutex2.mo15605p(null);
            return valueOf222;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        transcribeRepository$ensureStatsFetched$1 = new TranscribeRepository$ensureStatsFetched$1(this, nv0Var);
        Object obj3 = transcribeRepository$ensureStatsFetched$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = transcribeRepository$ensureStatsFetched$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(1:(1:(1:(1:(6:14|15|16|17|18|19)(2:21|22))(6:23|24|25|26|27|(1:29)(4:32|17|18|19)))(6:45|46|47|48|(4:50|26|27|(0)(0))|31))(8:57|58|59|60|(2:63|(2:66|(1:68)(4:69|70|(3:72|48|(0))|31))(3:65|18|19))|62|18|19))(1:89))(3:102|(1:104)|31)|90|91|(6:93|60|(0)|62|18|19)|31))|109|6|7|(0)(0)|90|91|(0)|31|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b8, code lost:
    
        r15 = r0;
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01a8, code lost:
    
        if (r0.markUploaded(r3, r4) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01bf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bc, code lost:
    
        r11 = r6;
        r2 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018a A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #7 {all -> 0x004e, blocks: (B:15:0x0049, B:16:0x01ab, B:29:0x018a, B:36:0x01b6, B:87:0x01c3, B:84:0x01dd), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0100 A[Catch: all -> 0x00b3, TRY_ENTER, TryCatch #10 {all -> 0x00b3, blocks: (B:59:0x00af, B:60:0x00f8, B:63:0x0100, B:66:0x0108, B:68:0x0110, B:70:0x0124), top: B:58:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.wispr.transcription.TranscribeRepository, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureUploadedForReport(String str, nv0<? super TranscriptionHistoryEntity> nv0Var) {
        TranscribeRepository$ensureUploadedForReport$1 transcribeRepository$ensureUploadedForReport$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        Throwable th;
        ?? r2;
        String str2;
        Mutex mutex;
        String str3;
        Mutex mutex2;
        TranscriptionHistoryEntity transcriptionHistoryEntity;
        Mutex mutex3;
        String str4;
        TranscriptionHistoryEntity transcriptionHistoryEntity2;
        HistoryRepository historyRepository;
        String str5;
        TranscriptionHistoryEntity transcriptionHistoryEntity3;
        Mutex mutex4;
        Mutex mutex5;
        String str6 = "ensureUploadedForReport: upload threw for ";
        try {
            try {
                if (nv0Var instanceof TranscribeRepository$ensureUploadedForReport$1) {
                    transcribeRepository$ensureUploadedForReport$1 = (TranscribeRepository$ensureUploadedForReport$1) nv0Var;
                    int i2 = transcribeRepository$ensureUploadedForReport$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        transcribeRepository$ensureUploadedForReport$1.label = i2 - Integer.MIN_VALUE;
                        obj = transcribeRepository$ensureUploadedForReport$1.result;
                        coroutineSingletons = CoroutineSingletons.f27361d;
                        i = transcribeRepository$ensureUploadedForReport$1.label;
                        int i3 = 0;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            Mutex mutex6 = this.uploadMutex;
                            str2 = str;
                            transcribeRepository$ensureUploadedForReport$1.L$0 = str2;
                            transcribeRepository$ensureUploadedForReport$1.L$1 = mutex6;
                            transcribeRepository$ensureUploadedForReport$1.label = 1;
                            if (mutex6.mo15604g(transcribeRepository$ensureUploadedForReport$1) != coroutineSingletons) {
                                mutex = mutex6;
                            }
                            return coroutineSingletons;
                        }
                        if (i == 1) {
                            Mutex mutex7 = (Mutex) transcribeRepository$ensureUploadedForReport$1.L$1;
                            String str7 = (String) transcribeRepository$ensureUploadedForReport$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            mutex = mutex7;
                            str2 = str7;
                        } else {
                            if (i == 2) {
                                mutex2 = (Mutex) transcribeRepository$ensureUploadedForReport$1.L$1;
                                str3 = (String) transcribeRepository$ensureUploadedForReport$1.L$0;
                                try {
                                    try {
                                        AbstractC3244b.m14748b(obj);
                                        transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r2 = mutex2;
                                        r2.mo15605p(null);
                                        throw th;
                                    }
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Exception e2) {
                                    e = e2;
                                    Mutex mutex8 = mutex2;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "ensureUploadedForReport: failed to load " + str3, (Throwable) e);
                                    mutex2 = mutex8;
                                    transcriptionHistoryEntity = null;
                                    mutex2.mo15605p(null);
                                    return transcriptionHistoryEntity;
                                }
                                if (transcriptionHistoryEntity != null) {
                                    if (!transcriptionHistoryEntity.getNeedsUploading()) {
                                        mutex2.mo15605p(null);
                                        return transcriptionHistoryEntity;
                                    }
                                    String m5142q0 = this.authenticatorRepository.m5142q0();
                                    if (m5142q0 != null) {
                                        try {
                                            historyRepository = this.historyRepository;
                                            List m14794c = C3245a.m14794c(transcriptionHistoryEntity);
                                            transcribeRepository$ensureUploadedForReport$1.L$0 = str3;
                                            transcribeRepository$ensureUploadedForReport$1.L$1 = mutex2;
                                            transcribeRepository$ensureUploadedForReport$1.L$2 = null;
                                            transcribeRepository$ensureUploadedForReport$1.L$3 = transcriptionHistoryEntity;
                                            transcribeRepository$ensureUploadedForReport$1.L$4 = m5142q0;
                                            transcribeRepository$ensureUploadedForReport$1.L$5 = historyRepository;
                                            transcribeRepository$ensureUploadedForReport$1.label = 3;
                                            Object buildHistoryChunk = buildHistoryChunk(m14794c, false, transcribeRepository$ensureUploadedForReport$1);
                                            if (buildHistoryChunk != coroutineSingletons) {
                                                str5 = m5142q0;
                                                obj = buildHistoryChunk;
                                                mutex3 = mutex2;
                                                transcriptionHistoryEntity3 = transcriptionHistoryEntity;
                                                List<Record> records = ((HistoryChunk) obj).getRecords();
                                                transcribeRepository$ensureUploadedForReport$1.L$0 = str3;
                                                transcribeRepository$ensureUploadedForReport$1.L$1 = mutex3;
                                                transcribeRepository$ensureUploadedForReport$1.L$2 = null;
                                                transcribeRepository$ensureUploadedForReport$1.L$3 = transcriptionHistoryEntity3;
                                                transcribeRepository$ensureUploadedForReport$1.L$4 = null;
                                                transcribeRepository$ensureUploadedForReport$1.L$5 = null;
                                                transcribeRepository$ensureUploadedForReport$1.label = 4;
                                                obj = historyRepository.uploadHistory(str5, records, transcribeRepository$ensureUploadedForReport$1);
                                                if (obj != coroutineSingletons) {
                                                }
                                            }
                                        } catch (CancellationException e3) {
                                            throw e3;
                                        } catch (Exception e4) {
                                            e = e4;
                                            mutex3 = mutex2;
                                            str4 = str3;
                                            transcriptionHistoryEntity2 = transcriptionHistoryEntity;
                                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "ensureUploadedForReport: upload threw for " + str4, (Throwable) e);
                                            mutex5 = mutex3;
                                            if (i3 == 0) {
                                            }
                                        }
                                        return coroutineSingletons;
                                    }
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "ensureUploadedForReport: no user session, cannot upload " + str3);
                                }
                                transcriptionHistoryEntity = null;
                                mutex2.mo15605p(null);
                                return transcriptionHistoryEntity;
                            }
                            if (i == 3) {
                                historyRepository = (HistoryRepository) transcribeRepository$ensureUploadedForReport$1.L$5;
                                str5 = (String) transcribeRepository$ensureUploadedForReport$1.L$4;
                                transcriptionHistoryEntity3 = (TranscriptionHistoryEntity) transcribeRepository$ensureUploadedForReport$1.L$3;
                                mutex3 = (Mutex) transcribeRepository$ensureUploadedForReport$1.L$1;
                                str3 = (String) transcribeRepository$ensureUploadedForReport$1.L$0;
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    List<Record> records2 = ((HistoryChunk) obj).getRecords();
                                    transcribeRepository$ensureUploadedForReport$1.L$0 = str3;
                                    transcribeRepository$ensureUploadedForReport$1.L$1 = mutex3;
                                    transcribeRepository$ensureUploadedForReport$1.L$2 = null;
                                    transcribeRepository$ensureUploadedForReport$1.L$3 = transcriptionHistoryEntity3;
                                    transcribeRepository$ensureUploadedForReport$1.L$4 = null;
                                    transcribeRepository$ensureUploadedForReport$1.L$5 = null;
                                    transcribeRepository$ensureUploadedForReport$1.label = 4;
                                    obj = historyRepository.uploadHistory(str5, records2, transcribeRepository$ensureUploadedForReport$1);
                                } catch (CancellationException e5) {
                                    throw e5;
                                } catch (Exception e6) {
                                    e = e6;
                                    transcriptionHistoryEntity2 = transcriptionHistoryEntity3;
                                    str4 = str3;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "ensureUploadedForReport: upload threw for " + str4, (Throwable) e);
                                    mutex5 = mutex3;
                                    if (i3 == 0) {
                                    }
                                }
                                if (obj != coroutineSingletons) {
                                    transcriptionHistoryEntity2 = transcriptionHistoryEntity3;
                                    mutex4 = mutex3;
                                    str4 = str3;
                                    mutex5 = mutex4;
                                    i3 = ((Boolean) obj).booleanValue();
                                    if (i3 == 0) {
                                    }
                                }
                                return coroutineSingletons;
                            }
                            if (i != 4) {
                                if (i != 5) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                transcriptionHistoryEntity2 = (TranscriptionHistoryEntity) transcribeRepository$ensureUploadedForReport$1.L$3;
                                mutex5 = (Mutex) transcribeRepository$ensureUploadedForReport$1.L$1;
                                AbstractC3244b.m14748b(obj);
                                this.lastUploadTime = System.currentTimeMillis();
                                transcriptionHistoryEntity = transcriptionHistoryEntity2;
                                mutex2 = mutex5;
                                mutex2.mo15605p(null);
                                return transcriptionHistoryEntity;
                            }
                            transcriptionHistoryEntity2 = (TranscriptionHistoryEntity) transcribeRepository$ensureUploadedForReport$1.L$3;
                            mutex4 = (Mutex) transcribeRepository$ensureUploadedForReport$1.L$1;
                            str4 = (String) transcribeRepository$ensureUploadedForReport$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                mutex5 = mutex4;
                                i3 = ((Boolean) obj).booleanValue();
                            } catch (CancellationException e7) {
                                throw e7;
                            } catch (Exception e8) {
                                e = e8;
                                mutex3 = mutex4;
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "ensureUploadedForReport: upload threw for " + str4, (Throwable) e);
                                mutex5 = mutex3;
                                if (i3 == 0) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r2 = mutex4;
                                r2.mo15605p(null);
                                throw th;
                            }
                            if (i3 == 0) {
                                transcriptionHistoryEntity = null;
                                mutex2 = mutex5;
                                mutex2.mo15605p(null);
                                return transcriptionHistoryEntity;
                            }
                            TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                            List<String> m14794c2 = C3245a.m14794c(transcriptionHistoryEntity2.getId());
                            transcribeRepository$ensureUploadedForReport$1.L$0 = null;
                            transcribeRepository$ensureUploadedForReport$1.L$1 = mutex5;
                            transcribeRepository$ensureUploadedForReport$1.L$2 = null;
                            transcribeRepository$ensureUploadedForReport$1.L$3 = transcriptionHistoryEntity2;
                            transcribeRepository$ensureUploadedForReport$1.L$4 = null;
                            transcribeRepository$ensureUploadedForReport$1.L$5 = null;
                            transcribeRepository$ensureUploadedForReport$1.I$0 = i3;
                            transcribeRepository$ensureUploadedForReport$1.label = 5;
                        }
                        TranscriptionHistoryDao transcriptionHistoryDao2 = this.transcriptionHistoryDao;
                        transcribeRepository$ensureUploadedForReport$1.L$0 = str2;
                        transcribeRepository$ensureUploadedForReport$1.L$1 = mutex;
                        transcribeRepository$ensureUploadedForReport$1.label = 2;
                        obj = transcriptionHistoryDao2.getById(str2, transcribeRepository$ensureUploadedForReport$1);
                        if (obj != coroutineSingletons) {
                            str3 = str2;
                            mutex2 = mutex;
                            transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj;
                            if (transcriptionHistoryEntity != null) {
                            }
                            transcriptionHistoryEntity = null;
                            mutex2.mo15605p(null);
                            return transcriptionHistoryEntity;
                        }
                        return coroutineSingletons;
                    }
                }
                if (i != 0) {
                }
                TranscriptionHistoryDao transcriptionHistoryDao22 = this.transcriptionHistoryDao;
                transcribeRepository$ensureUploadedForReport$1.L$0 = str2;
                transcribeRepository$ensureUploadedForReport$1.L$1 = mutex;
                transcribeRepository$ensureUploadedForReport$1.label = 2;
                obj = transcriptionHistoryDao22.getById(str2, transcribeRepository$ensureUploadedForReport$1);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                th = th4;
                r2 = str6;
            }
        } catch (Throwable th5) {
            th = th5;
            r2 = 3;
        }
        transcribeRepository$ensureUploadedForReport$1 = new TranscribeRepository$ensureUploadedForReport$1(this, nv0Var);
        obj = transcribeRepository$ensureUploadedForReport$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = transcribeRepository$ensureUploadedForReport$1.label;
        int i32 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchAndCacheStats(nv0<? super Boolean> nv0Var) {
        TranscribeRepository$fetchAndCacheStats$1 transcribeRepository$fetchAndCacheStats$1;
        Object obj;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object fetchAndCacheStatsLocked;
        try {
            if (nv0Var instanceof TranscribeRepository$fetchAndCacheStats$1) {
                transcribeRepository$fetchAndCacheStats$1 = (TranscribeRepository$fetchAndCacheStats$1) nv0Var;
                int i2 = transcribeRepository$fetchAndCacheStats$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$fetchAndCacheStats$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = transcribeRepository$fetchAndCacheStats$1.result;
                    obj = CoroutineSingletons.f27361d;
                    i = transcribeRepository$fetchAndCacheStats$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        mutex = this.statsFetchMutex;
                        transcribeRepository$fetchAndCacheStats$1.L$0 = mutex;
                        transcribeRepository$fetchAndCacheStats$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) transcribeRepository$fetchAndCacheStats$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj2);
                                Boolean bool = (Boolean) obj2;
                                bool.getClass();
                                mutex2.mo15605p(null);
                                return bool;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) transcribeRepository$fetchAndCacheStats$1.L$0;
                        AbstractC3244b.m14748b(obj2);
                        mutex = mutex3;
                    }
                    transcribeRepository$fetchAndCacheStats$1.L$0 = mutex;
                    transcribeRepository$fetchAndCacheStats$1.label = 2;
                    fetchAndCacheStatsLocked = fetchAndCacheStatsLocked(transcribeRepository$fetchAndCacheStats$1);
                    if (fetchAndCacheStatsLocked != obj) {
                        Mutex mutex4 = mutex;
                        obj2 = fetchAndCacheStatsLocked;
                        mutex2 = mutex4;
                        Boolean bool2 = (Boolean) obj2;
                        bool2.getClass();
                        mutex2.mo15605p(null);
                        return bool2;
                    }
                    return obj;
                }
            }
            transcribeRepository$fetchAndCacheStats$1.L$0 = mutex;
            transcribeRepository$fetchAndCacheStats$1.label = 2;
            fetchAndCacheStatsLocked = fetchAndCacheStatsLocked(transcribeRepository$fetchAndCacheStats$1);
            if (fetchAndCacheStatsLocked != obj) {
            }
            return obj;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        transcribeRepository$fetchAndCacheStats$1 = new TranscribeRepository$fetchAndCacheStats$1(this, nv0Var);
        Object obj22 = transcribeRepository$fetchAndCacheStats$1.result;
        obj = CoroutineSingletons.f27361d;
        i = transcribeRepository$fetchAndCacheStats$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAllTranscriptionHistory(nv0<? super List<TranscriptionHistoryEntity>> nv0Var) {
        TranscribeRepository$getAllTranscriptionHistory$1 transcribeRepository$getAllTranscriptionHistory$1;
        int i;
        try {
            if (nv0Var instanceof TranscribeRepository$getAllTranscriptionHistory$1) {
                transcribeRepository$getAllTranscriptionHistory$1 = (TranscribeRepository$getAllTranscriptionHistory$1) nv0Var;
                int i2 = transcribeRepository$getAllTranscriptionHistory$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$getAllTranscriptionHistory$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$getAllTranscriptionHistory$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$getAllTranscriptionHistory$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                        transcribeRepository$getAllTranscriptionHistory$1.label = 1;
                        obj = transcriptionHistoryDao.getAll(transcribeRepository$getAllTranscriptionHistory$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                    }
                    return (List) obj;
                }
            }
            if (i != 0) {
            }
            return (List) obj;
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to get transcription history", (Throwable) e);
            return EmptyList.f27311d;
        }
        transcribeRepository$getAllTranscriptionHistory$1 = new TranscribeRepository$getAllTranscriptionHistory$1(this, nv0Var);
        Object obj2 = transcribeRepository$getAllTranscriptionHistory$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$getAllTranscriptionHistory$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLatestTranscribedText(nv0<? super String> nv0Var) {
        TranscribeRepository$getLatestTranscribedText$1 transcribeRepository$getLatestTranscribedText$1;
        int i;
        try {
            if (nv0Var instanceof TranscribeRepository$getLatestTranscribedText$1) {
                transcribeRepository$getLatestTranscribedText$1 = (TranscribeRepository$getLatestTranscribedText$1) nv0Var;
                int i2 = transcribeRepository$getLatestTranscribedText$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$getLatestTranscribedText$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$getLatestTranscribedText$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$getLatestTranscribedText$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                        transcribeRepository$getLatestTranscribedText$1.label = 1;
                        obj = transcriptionHistoryDao.getLatestTranscriptionText(transcribeRepository$getLatestTranscribedText$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                    }
                    return (String) obj;
                }
            }
            if (i != 0) {
            }
            return (String) obj;
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to get latest transcription text", (Throwable) e);
            return null;
        }
        transcribeRepository$getLatestTranscribedText$1 = new TranscribeRepository$getLatestTranscribedText$1(this, nv0Var);
        Object obj2 = transcribeRepository$getLatestTranscribedText$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$getLatestTranscribedText$1.label;
    }

    public final StateFlow<MobileWordsSnapshot> getMobileWordsFlow() {
        return this.mobileWordsFlow;
    }

    public final List<String> getPreferredLanguageCodes() {
        return effectiveLanguages().getCodes();
    }

    public final List<LanguageOuterClass.Language> getPreferredLanguages() {
        return effectiveLanguages().getProtoLanguages();
    }

    public final StateFlow<Boolean> getStatsFetchedStateFlow() {
        return this.statsFetchedStateFlow;
    }

    public final StateFlow<List<String>> getTotalAppsFlow() {
        return this.totalAppsFlow;
    }

    public final StateFlow<Integer> getTotalWordCountFlow() {
        return this.totalWordCountFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTranscriptionById(String str, nv0<? super TranscriptionHistoryEntity> nv0Var) {
        TranscribeRepository$getTranscriptionById$1 transcribeRepository$getTranscriptionById$1;
        int i;
        try {
            if (nv0Var instanceof TranscribeRepository$getTranscriptionById$1) {
                transcribeRepository$getTranscriptionById$1 = (TranscribeRepository$getTranscriptionById$1) nv0Var;
                int i2 = transcribeRepository$getTranscriptionById$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$getTranscriptionById$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$getTranscriptionById$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$getTranscriptionById$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                        transcribeRepository$getTranscriptionById$1.L$0 = str;
                        transcribeRepository$getTranscriptionById$1.label = 1;
                        obj = transcriptionHistoryDao.getById(str, transcribeRepository$getTranscriptionById$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = (String) transcribeRepository$getTranscriptionById$1.L$0;
                        AbstractC3244b.m14748b(obj);
                    }
                    return (TranscriptionHistoryEntity) obj;
                }
            }
            if (i != 0) {
            }
            return (TranscriptionHistoryEntity) obj;
        } catch (Exception e) {
            db0.m9174x("Failed to get transcription by id: ", str, KotlinExtensionKt.tag(this), e);
            return null;
        }
        transcribeRepository$getTranscriptionById$1 = new TranscribeRepository$getTranscriptionById$1(this, nv0Var);
        Object obj2 = transcribeRepository$getTranscriptionById$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$getTranscriptionById$1.label;
    }

    public final StateFlow<Integer> getWeekStreakFlow() {
        return this.weekStreakFlow;
    }

    public final StateFlow<Float> getWordsPerMinuteFlow() {
        return this.wordsPerMinuteFlow;
    }

    public final void incrementLocalWordCount(int words) {
        Object value;
        Object value2;
        MobileWordsSnapshot mobileWordsSnapshot;
        MutableStateFlow<Integer> mutableStateFlow = this._totalWordCount;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, Integer.valueOf(((Number) value).intValue() + words)));
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_TOTAL_WORD_COUNT, ((Number) this._totalWordCount.getValue()).intValue());
        synchronized (this.statsWriteLock) {
            this.sessionWordCount.addAndGet(words);
            MutableStateFlow<MobileWordsSnapshot> mutableStateFlow2 = this._mobileWords;
            do {
                value2 = mutableStateFlow2.getValue();
                mobileWordsSnapshot = (MobileWordsSnapshot) value2;
            } while (!mutableStateFlow2.mo15491d(value2, MobileWordsSnapshot.copy$default(mobileWordsSnapshot, null, mobileWordsSnapshot.getPending() + words, 0L, 0, 13, null)));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|(1:(1:(1:(1:(1:(5:14|15|16|17|18)(2:21|22))(7:23|24|25|26|27|28|29))(8:40|41|42|43|44|(3:46|(3:48|26|27)|31)|28|29))(5:54|55|56|(5:58|44|(0)|28|29)|31))(3:64|65|66))(3:67|(1:69)(1:71)|31)))|75|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0159, code lost:
    
        if (r6.insertWithCapacity(r1, r4, r2) == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r14, r0, r2) == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e2, code lost:
    
        if (r14.mo15604g(r2) == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0044, code lost:
    
        r14 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0109 A[Catch: all -> 0x0041, Exception -> 0x0044, TRY_LEAVE, TryCatch #2 {all -> 0x0041, blocks: (B:15:0x003c, B:16:0x015c, B:35:0x017b, B:29:0x0149, B:44:0x0101, B:46:0x0109), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.wispr.data.transcription.TranscriptionHistoryEntity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object insertTranscriptionHistory(TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super Unit> nv0Var) {
        TranscribeRepository$insertTranscriptionHistory$1 transcribeRepository$insertTranscriptionHistory$1;
        int i;
        Mutex mutex;
        Mutex mutex2;
        TranscriptionHistoryEntity transcriptionHistoryEntity2;
        TranscriptionHistoryEntity transcriptionHistoryEntity3;
        int maxEntries;
        TranscriptionHistoryEntity transcriptionHistoryEntity4;
        Mutex mutex3;
        int intValue;
        Mutex mutex4;
        int i2;
        int i3;
        int i4;
        Mutex mutex5;
        TranscriptionHistoryEntity transcriptionHistoryEntity5;
        try {
            if (nv0Var instanceof TranscribeRepository$insertTranscriptionHistory$1) {
                transcribeRepository$insertTranscriptionHistory$1 = (TranscribeRepository$insertTranscriptionHistory$1) nv0Var;
                int i5 = transcribeRepository$insertTranscriptionHistory$1.label;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$insertTranscriptionHistory$1.label = i5 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$insertTranscriptionHistory$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$insertTranscriptionHistory$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        if (shouldSuppressLocalWrite()) {
                            CoroutineDispatcher coroutineDispatcher = this.io;
                            TranscribeRepository$insertTranscriptionHistory$2 transcribeRepository$insertTranscriptionHistory$2 = new TranscribeRepository$insertTranscriptionHistory$2(this, transcriptionHistoryEntity, null);
                            transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity;
                            transcribeRepository$insertTranscriptionHistory$1.label = 1;
                            transcriptionHistoryEntity2 = transcriptionHistoryEntity;
                        } else {
                            mutex2 = this.historyMutex;
                            transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity;
                            transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex2;
                            transcribeRepository$insertTranscriptionHistory$1.label = 2;
                            transcriptionHistoryEntity3 = transcriptionHistoryEntity;
                        }
                        return coroutineSingletons;
                    }
                    if (i == 1) {
                        TranscriptionHistoryEntity transcriptionHistoryEntity6 = (TranscriptionHistoryEntity) transcribeRepository$insertTranscriptionHistory$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        transcriptionHistoryEntity2 = transcriptionHistoryEntity6;
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipped storing dictation " + transcriptionHistoryEntity2.getId() + " — NeverStore policy");
                        return Unit.f27308a;
                    }
                    if (i == 2) {
                        Mutex mutex6 = (Mutex) transcribeRepository$insertTranscriptionHistory$1.L$1;
                        TranscriptionHistoryEntity transcriptionHistoryEntity7 = (TranscriptionHistoryEntity) transcribeRepository$insertTranscriptionHistory$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex2 = mutex6;
                        transcriptionHistoryEntity3 = transcriptionHistoryEntity7;
                        try {
                            maxEntries = this.historyLimitProvider.getMaxEntries();
                            TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                            transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity3;
                            transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex2;
                            transcribeRepository$insertTranscriptionHistory$1.I$0 = maxEntries;
                            transcribeRepository$insertTranscriptionHistory$1.label = 3;
                            Object count = transcriptionHistoryDao.getCount(transcribeRepository$insertTranscriptionHistory$1);
                            if (count != coroutineSingletons) {
                                transcriptionHistoryEntity4 = transcriptionHistoryEntity3;
                                mutex3 = mutex2;
                                obj = count;
                                intValue = ((Number) obj).intValue();
                                mutex5 = mutex3;
                                if (intValue >= maxEntries) {
                                }
                                transcriptionHistoryEntity5 = transcriptionHistoryEntity4;
                                TranscriptionHistoryDao transcriptionHistoryDao2 = this.transcriptionHistoryDao;
                                transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity5;
                                transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex5;
                                transcribeRepository$insertTranscriptionHistory$1.I$0 = maxEntries;
                                transcribeRepository$insertTranscriptionHistory$1.I$1 = intValue;
                                transcribeRepository$insertTranscriptionHistory$1.label = 5;
                                transcriptionHistoryEntity = mutex5;
                            }
                            return coroutineSingletons;
                        } catch (Exception e) {
                            Mutex mutex7 = mutex2;
                            e = e;
                            transcriptionHistoryEntity = mutex7;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to insert transcription history", (Throwable) e);
                            mutex = transcriptionHistoryEntity;
                            mutex.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th) {
                            th = th;
                            transcriptionHistoryEntity = mutex2;
                            transcriptionHistoryEntity.mo15605p(null);
                            throw th;
                        }
                    }
                    if (i == 3) {
                        int i6 = transcribeRepository$insertTranscriptionHistory$1.I$0;
                        Mutex mutex8 = (Mutex) transcribeRepository$insertTranscriptionHistory$1.L$1;
                        TranscriptionHistoryEntity transcriptionHistoryEntity8 = (TranscriptionHistoryEntity) transcribeRepository$insertTranscriptionHistory$1.L$0;
                        try {
                            AbstractC3244b.m14748b(obj);
                            maxEntries = i6;
                            mutex3 = mutex8;
                            transcriptionHistoryEntity4 = transcriptionHistoryEntity8;
                            intValue = ((Number) obj).intValue();
                            mutex5 = mutex3;
                            if (intValue >= maxEntries) {
                                int i7 = (intValue - maxEntries) + 1;
                                TranscriptionHistoryDao transcriptionHistoryDao3 = this.transcriptionHistoryDao;
                                transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity4;
                                transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex3;
                                transcribeRepository$insertTranscriptionHistory$1.I$0 = maxEntries;
                                transcribeRepository$insertTranscriptionHistory$1.I$1 = intValue;
                                transcribeRepository$insertTranscriptionHistory$1.I$2 = i7;
                                transcribeRepository$insertTranscriptionHistory$1.label = 4;
                                Object oldestAudioFileNames = transcriptionHistoryDao3.getOldestAudioFileNames(i7, transcribeRepository$insertTranscriptionHistory$1);
                                if (oldestAudioFileNames != coroutineSingletons) {
                                    mutex4 = mutex3;
                                    i2 = i7;
                                    int i8 = maxEntries;
                                    i3 = intValue;
                                    obj = oldestAudioFileNames;
                                    i4 = i8;
                                    deleteAudioFiles((List) obj);
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Purged " + i2 + " oldest transcription history entries");
                                    intValue = i3;
                                    maxEntries = i4;
                                    mutex5 = mutex4;
                                }
                                return coroutineSingletons;
                            }
                            transcriptionHistoryEntity5 = transcriptionHistoryEntity4;
                            TranscriptionHistoryDao transcriptionHistoryDao22 = this.transcriptionHistoryDao;
                            transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity5;
                            transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex5;
                            transcribeRepository$insertTranscriptionHistory$1.I$0 = maxEntries;
                            transcribeRepository$insertTranscriptionHistory$1.I$1 = intValue;
                            transcribeRepository$insertTranscriptionHistory$1.label = 5;
                            transcriptionHistoryEntity = mutex5;
                        } catch (Exception e2) {
                            e = e2;
                            transcriptionHistoryEntity = mutex8;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to insert transcription history", (Throwable) e);
                            mutex = transcriptionHistoryEntity;
                            mutex.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th2) {
                            th = th2;
                            transcriptionHistoryEntity = mutex8;
                            transcriptionHistoryEntity.mo15605p(null);
                            throw th;
                        }
                    } else {
                        if (i != 4) {
                            if (i != 5) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Mutex mutex9 = (Mutex) transcribeRepository$insertTranscriptionHistory$1.L$1;
                            transcriptionHistoryEntity5 = (TranscriptionHistoryEntity) transcribeRepository$insertTranscriptionHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            transcriptionHistoryEntity = mutex9;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Inserted transcription history entry: " + transcriptionHistoryEntity5.getId());
                            mutex = transcriptionHistoryEntity;
                            mutex.mo15605p(null);
                            return Unit.f27308a;
                        }
                        i2 = transcribeRepository$insertTranscriptionHistory$1.I$2;
                        i3 = transcribeRepository$insertTranscriptionHistory$1.I$1;
                        i4 = transcribeRepository$insertTranscriptionHistory$1.I$0;
                        mutex4 = (Mutex) transcribeRepository$insertTranscriptionHistory$1.L$1;
                        transcriptionHistoryEntity4 = (TranscriptionHistoryEntity) transcribeRepository$insertTranscriptionHistory$1.L$0;
                        try {
                            AbstractC3244b.m14748b(obj);
                            deleteAudioFiles((List) obj);
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Purged " + i2 + " oldest transcription history entries");
                            intValue = i3;
                            maxEntries = i4;
                            mutex5 = mutex4;
                            transcriptionHistoryEntity5 = transcriptionHistoryEntity4;
                            TranscriptionHistoryDao transcriptionHistoryDao222 = this.transcriptionHistoryDao;
                            transcribeRepository$insertTranscriptionHistory$1.L$0 = transcriptionHistoryEntity5;
                            transcribeRepository$insertTranscriptionHistory$1.L$1 = mutex5;
                            transcribeRepository$insertTranscriptionHistory$1.I$0 = maxEntries;
                            transcribeRepository$insertTranscriptionHistory$1.I$1 = intValue;
                            transcribeRepository$insertTranscriptionHistory$1.label = 5;
                            transcriptionHistoryEntity = mutex5;
                        } catch (Exception e3) {
                            e = e3;
                            transcriptionHistoryEntity = mutex4;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to insert transcription history", (Throwable) e);
                            mutex = transcriptionHistoryEntity;
                            mutex.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th3) {
                            th = th3;
                            transcriptionHistoryEntity = mutex4;
                            transcriptionHistoryEntity.mo15605p(null);
                            throw th;
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        transcribeRepository$insertTranscriptionHistory$1 = new TranscribeRepository$insertTranscriptionHistory$1(this, nv0Var);
        Object obj2 = transcribeRepository$insertTranscriptionHistory$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$insertTranscriptionHistory$1.label;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(1:(1:(1:(6:11|12|13|14|15|16)(2:25|26))(6:27|28|29|30|(4:33|14|15|16)|32))(1:39))(1:49)|40|41|(3:43|30|(0))|32))|51|6|(0)(0)|40|41|(0)|32|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c2, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c0, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0071, code lost:
    
        if (r11.mo15604g(r1) == r2) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object purgeOldestEntries(int i, nv0<? super Unit> nv0Var) {
        TranscribeRepository$purgeOldestEntries$1 transcribeRepository$purgeOldestEntries$1;
        CoroutineSingletons coroutineSingletons;
        int i2;
        Mutex mutex;
        Mutex mutex2;
        Object oldestAudioFileNames;
        Mutex mutex3;
        List<String> list;
        TranscriptionHistoryDao transcriptionHistoryDao;
        int size;
        List<String> list2;
        if (nv0Var instanceof TranscribeRepository$purgeOldestEntries$1) {
            transcribeRepository$purgeOldestEntries$1 = (TranscribeRepository$purgeOldestEntries$1) nv0Var;
            int i3 = transcribeRepository$purgeOldestEntries$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$purgeOldestEntries$1.label = i3 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$purgeOldestEntries$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i2 = transcribeRepository$purgeOldestEntries$1.label;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    mutex = this.historyMutex;
                    transcribeRepository$purgeOldestEntries$1.L$0 = mutex;
                    transcribeRepository$purgeOldestEntries$1.I$0 = i;
                    transcribeRepository$purgeOldestEntries$1.label = 1;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            list2 = (List) transcribeRepository$purgeOldestEntries$1.L$1;
                            mutex2 = (Mutex) transcribeRepository$purgeOldestEntries$1.L$0;
                            try {
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Purged " + list2.size() + " oldest transcription history entries");
                                } catch (Exception e) {
                                    e = e;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to purge oldest entries", (Throwable) e);
                                    mutex2.mo15605p(null);
                                    return Unit.f27308a;
                                }
                                mutex2.mo15605p(null);
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        i = transcribeRepository$purgeOldestEntries$1.I$0;
                        mutex3 = (Mutex) transcribeRepository$purgeOldestEntries$1.L$0;
                        try {
                            AbstractC3244b.m14748b(obj);
                            list = (List) obj;
                            deleteAudioFiles(list);
                            transcriptionHistoryDao = this.transcriptionHistoryDao;
                            size = list.size();
                            transcribeRepository$purgeOldestEntries$1.L$0 = mutex3;
                            transcribeRepository$purgeOldestEntries$1.L$1 = list;
                            transcribeRepository$purgeOldestEntries$1.I$0 = i;
                            transcribeRepository$purgeOldestEntries$1.label = 3;
                        } catch (Exception e2) {
                            e = e2;
                            mutex2 = mutex3;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to purge oldest entries", (Throwable) e);
                            mutex2.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2 = mutex3;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                        if (transcriptionHistoryDao.purgeOldest(size, transcribeRepository$purgeOldestEntries$1) != coroutineSingletons) {
                            list2 = list;
                            mutex2 = mutex3;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Purged " + list2.size() + " oldest transcription history entries");
                            mutex2.mo15605p(null);
                            return Unit.f27308a;
                        }
                        return coroutineSingletons;
                    }
                    i = transcribeRepository$purgeOldestEntries$1.I$0;
                    Mutex mutex4 = (Mutex) transcribeRepository$purgeOldestEntries$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    mutex = mutex4;
                }
                TranscriptionHistoryDao transcriptionHistoryDao2 = this.transcriptionHistoryDao;
                transcribeRepository$purgeOldestEntries$1.L$0 = mutex;
                transcribeRepository$purgeOldestEntries$1.I$0 = i;
                transcribeRepository$purgeOldestEntries$1.label = 2;
                oldestAudioFileNames = transcriptionHistoryDao2.getOldestAudioFileNames(i, transcribeRepository$purgeOldestEntries$1);
                if (oldestAudioFileNames != coroutineSingletons) {
                    mutex3 = mutex;
                    obj = oldestAudioFileNames;
                    list = (List) obj;
                    deleteAudioFiles(list);
                    transcriptionHistoryDao = this.transcriptionHistoryDao;
                    size = list.size();
                    transcribeRepository$purgeOldestEntries$1.L$0 = mutex3;
                    transcribeRepository$purgeOldestEntries$1.L$1 = list;
                    transcribeRepository$purgeOldestEntries$1.I$0 = i;
                    transcribeRepository$purgeOldestEntries$1.label = 3;
                    if (transcriptionHistoryDao.purgeOldest(size, transcribeRepository$purgeOldestEntries$1) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        }
        transcribeRepository$purgeOldestEntries$1 = new TranscribeRepository$purgeOldestEntries$1(this, nv0Var);
        Object obj2 = transcribeRepository$purgeOldestEntries$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i2 = transcribeRepository$purgeOldestEntries$1.label;
        if (i2 != 0) {
        }
        TranscriptionHistoryDao transcriptionHistoryDao22 = this.transcriptionHistoryDao;
        transcribeRepository$purgeOldestEntries$1.L$0 = mutex;
        transcribeRepository$purgeOldestEntries$1.I$0 = i;
        transcribeRepository$purgeOldestEntries$1.label = 2;
        oldestAudioFileNames = transcriptionHistoryDao22.getOldestAudioFileNames(i, transcribeRepository$purgeOldestEntries$1);
        if (oldestAudioFileNames != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    public final List<String> sessionLanguageOverrideCodes$Flow_App_shared() {
        LanguageSelection languageSelection = this.sessionLanguageOverride;
        if (languageSelection != null) {
            return languageSelection.getCodes();
        }
        return null;
    }

    public final void setSessionLanguageOverride(List<String> languageCodes) {
        languageCodes.getClass();
        LanguageSelection m6784of = LanguageSelection.INSTANCE.m6784of(languageCodes);
        if (!m6784of.getCodes().isEmpty()) {
            this.sessionLanguageOverride = m6784of;
        } else {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), xp5.m20981m("setSessionLanguageOverride: no mappable codes in ", "; override cleared", languageCodes), (Throwable) null, 4, (Object) null);
            this.sessionLanguageOverride = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009b A[Catch: all -> 0x0038, TryCatch #4 {all -> 0x0038, blocks: (B:12:0x0034, B:13:0x0095, B:14:0x0097, B:16:0x009b, B:17:0x009d, B:22:0x00b0, B:23:0x012d, B:44:0x010d, B:45:0x010e, B:46:0x010f, B:48:0x0117, B:49:0x011b, B:50:0x0120, B:53:0x0128, B:54:0x012b, B:19:0x009e, B:21:0x00a6, B:27:0x00b5, B:28:0x00b7, B:30:0x00c7, B:31:0x00cb, B:34:0x00d3, B:36:0x00dc, B:37:0x00e5, B:40:0x00f4, B:42:0x00e1), top: B:11:0x0034, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f A[Catch: all -> 0x0038, TryCatch #4 {all -> 0x0038, blocks: (B:12:0x0034, B:13:0x0095, B:14:0x0097, B:16:0x009b, B:17:0x009d, B:22:0x00b0, B:23:0x012d, B:44:0x010d, B:45:0x010e, B:46:0x010f, B:48:0x0117, B:49:0x011b, B:50:0x0120, B:53:0x0128, B:54:0x012b, B:19:0x009e, B:21:0x00a6, B:27:0x00b5, B:28:0x00b7, B:30:0x00c7, B:31:0x00cb, B:34:0x00d3, B:36:0x00dc, B:37:0x00e5, B:40:0x00f4, B:42:0x00e1), top: B:11:0x0034, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncMobileWordsThisWeek(nv0<? super Unit> nv0Var) {
        TranscribeRepository$syncMobileWordsThisWeek$1 transcribeRepository$syncMobileWordsThisWeek$1;
        int i;
        Mutex mutex;
        Mutex mutex2;
        Integer num;
        Integer num2;
        int i2;
        int i3;
        MobileWordsWriteResult mobileWordsWriteResult;
        Object value;
        MobileWordsSnapshot mobileWordsSnapshot;
        Integer serverTotal;
        int pending;
        try {
            if (nv0Var instanceof TranscribeRepository$syncMobileWordsThisWeek$1) {
                transcribeRepository$syncMobileWordsThisWeek$1 = (TranscribeRepository$syncMobileWordsThisWeek$1) nv0Var;
                int i4 = transcribeRepository$syncMobileWordsThisWeek$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$syncMobileWordsThisWeek$1.label = i4 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$syncMobileWordsThisWeek$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = transcribeRepository$syncMobileWordsThisWeek$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        Mutex mutex3 = this.mobileWordsSyncMutex;
                        transcribeRepository$syncMobileWordsThisWeek$1.L$0 = mutex3;
                        transcribeRepository$syncMobileWordsThisWeek$1.label = 1;
                        if (mutex3.mo15604g(transcribeRepository$syncMobileWordsThisWeek$1) != coroutineSingletons) {
                            mutex = mutex3;
                        }
                        return coroutineSingletons;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i3 = transcribeRepository$syncMobileWordsThisWeek$1.I$1;
                        i2 = transcribeRepository$syncMobileWordsThisWeek$1.I$0;
                        mutex2 = (Mutex) transcribeRepository$syncMobileWordsThisWeek$1.L$0;
                        try {
                            try {
                                AbstractC3244b.m14748b(obj);
                                mobileWordsWriteResult = (MobileWordsWriteResult) obj;
                                if (!(mobileWordsWriteResult instanceof MobileWordsWriteResult.Success)) {
                                    synchronized (this.statsWriteLock) {
                                        if (i3 != this.statsGeneration.get()) {
                                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Dropping mobile-words ack that crossed an account boundary", (Throwable) null, 4, (Object) null);
                                        } else {
                                            MutableStateFlow<MobileWordsSnapshot> mutableStateFlow = this._mobileWords;
                                            do {
                                                value = mutableStateFlow.getValue();
                                                mobileWordsSnapshot = (MobileWordsSnapshot) value;
                                                serverTotal = ((MobileWordsWriteResult.Success) mobileWordsWriteResult).getServerTotal();
                                                if (serverTotal == null) {
                                                    serverTotal = mobileWordsSnapshot.getServerTotal();
                                                }
                                                pending = mobileWordsSnapshot.getPending() - i2;
                                                if (pending < 0) {
                                                    pending = 0;
                                                }
                                            } while (!mutableStateFlow.mo15491d(value, MobileWordsSnapshot.copy$default(mobileWordsSnapshot, serverTotal, pending, ((MobileWordsWriteResult.Success) mobileWordsWriteResult).getServerTotal() != null ? System.currentTimeMillis() : mobileWordsSnapshot.getServerAtMillis(), 0, 8, null)));
                                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Synced mobile words this week: " + i2);
                                        }
                                    }
                                } else {
                                    if (!Intrinsics.m14858c(mobileWordsWriteResult, MobileWordsWriteResult.Failure.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    restoreDrainedWords(i2, i3);
                                }
                                Unit unit = Unit.f27308a;
                                mutex2.mo15605p(null);
                                return unit;
                            } catch (CancellationException e) {
                                e = e;
                                restoreDrainedWords(i2, i3);
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    mutex = (Mutex) transcribeRepository$syncMobileWordsThisWeek$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    synchronized (this.statsWriteLock) {
                        num = new Integer(this.sessionWordCount.getAndSet(0));
                        num2 = new Integer(this.statsGeneration.get());
                    }
                    int intValue = num.intValue();
                    int intValue2 = num2.intValue();
                    if (intValue <= 0) {
                        mutex2 = mutex;
                        Unit unit2 = Unit.f27308a;
                        mutex2.mo15605p(null);
                        return unit2;
                    }
                    try {
                        HistoryRepository historyRepository = this.historyRepository;
                        transcribeRepository$syncMobileWordsThisWeek$1.L$0 = mutex;
                        transcribeRepository$syncMobileWordsThisWeek$1.I$0 = intValue;
                        transcribeRepository$syncMobileWordsThisWeek$1.I$1 = intValue2;
                        transcribeRepository$syncMobileWordsThisWeek$1.label = 2;
                        obj = historyRepository.writeMobileWordsThisWeek(intValue, transcribeRepository$syncMobileWordsThisWeek$1);
                        if (obj != coroutineSingletons) {
                            mutex2 = mutex;
                            i2 = intValue;
                            i3 = intValue2;
                            mobileWordsWriteResult = (MobileWordsWriteResult) obj;
                            if (!(mobileWordsWriteResult instanceof MobileWordsWriteResult.Success)) {
                            }
                            Unit unit22 = Unit.f27308a;
                            mutex2.mo15605p(null);
                            return unit22;
                        }
                        return coroutineSingletons;
                    } catch (CancellationException e2) {
                        e = e2;
                        i2 = intValue;
                        i3 = intValue2;
                        restoreDrainedWords(i2, i3);
                        throw e;
                    }
                }
            }
            synchronized (this.statsWriteLock) {
            }
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        transcribeRepository$syncMobileWordsThisWeek$1 = new TranscribeRepository$syncMobileWordsThisWeek$1(this, nv0Var);
        Object obj2 = transcribeRepository$syncMobileWordsThisWeek$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$syncMobileWordsThisWeek$1.label;
        if (i != 0) {
        }
    }

    public final AbstractC0558o transcriptionPagingSource() {
        return this.transcriptionHistoryDao.pagingSource();
    }

    public final void updatePreferredLanguages(Set<String> languageCodes) {
        languageCodes.getClass();
        synchronized (this.languageLock) {
            this.cachedLanguages = LanguageSelection.INSTANCE.m6784of(languageCodes);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateTranscriptionResult(String str, String str2, String str3, String str4, String str5, String str6, Double d, String str7, ServerTranscriptionStats serverTranscriptionStats, nv0<? super Unit> nv0Var) {
        TranscribeRepository$updateTranscriptionResult$1 transcribeRepository$updateTranscriptionResult$1;
        int i;
        String str8;
        if (nv0Var instanceof TranscribeRepository$updateTranscriptionResult$1) {
            transcribeRepository$updateTranscriptionResult$1 = (TranscribeRepository$updateTranscriptionResult$1) nv0Var;
            int i2 = transcribeRepository$updateTranscriptionResult$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$updateTranscriptionResult$1.label = i2 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$updateTranscriptionResult$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = transcribeRepository$updateTranscriptionResult$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    try {
                        TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                        String transcriptOrigin = serverTranscriptionStats != null ? serverTranscriptionStats.getTranscriptOrigin() : null;
                        Boolean calledExternalAsr = serverTranscriptionStats != null ? serverTranscriptionStats.getCalledExternalAsr() : null;
                        Integer numWordsCorrected = serverTranscriptionStats != null ? serverTranscriptionStats.getNumWordsCorrected() : null;
                        Integer numDictionaryReplacements = serverTranscriptionStats != null ? serverTranscriptionStats.getNumDictionaryReplacements() : null;
                        transcribeRepository$updateTranscriptionResult$1.L$0 = str;
                        transcribeRepository$updateTranscriptionResult$1.L$1 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$2 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$3 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$4 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$5 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$6 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$7 = null;
                        transcribeRepository$updateTranscriptionResult$1.L$8 = null;
                        transcribeRepository$updateTranscriptionResult$1.label = 1;
                        if (transcriptionHistoryDao.updateTranscriptionResult(str, str2, str3, str4, str5, str6, d, str7, transcriptOrigin, calledExternalAsr, numWordsCorrected, numDictionaryReplacements, transcribeRepository$updateTranscriptionResult$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str8 = str;
                    } catch (Exception e) {
                        e = e;
                        str8 = str;
                        db0.m9174x("Failed to update transcription result for id: ", str8, KotlinExtensionKt.tag(this), e);
                        throw e;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str8 = (String) transcribeRepository$updateTranscriptionResult$1.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                    } catch (Exception e2) {
                        e = e2;
                        db0.m9174x("Failed to update transcription result for id: ", str8, KotlinExtensionKt.tag(this), e);
                        throw e;
                    }
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Updated transcription result for id: " + str8);
                return Unit.f27308a;
            }
        }
        transcribeRepository$updateTranscriptionResult$1 = new TranscribeRepository$updateTranscriptionResult$1(this, nv0Var);
        Object obj2 = transcribeRepository$updateTranscriptionResult$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = transcribeRepository$updateTranscriptionResult$1.label;
        if (i != 0) {
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Updated transcription result for id: " + str8);
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        if (uploadPendingHistory(r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0042, code lost:
    
        if (r13 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadIfNeeded(nv0<? super Unit> nv0Var) {
        TranscribeRepository$uploadIfNeeded$1 transcribeRepository$uploadIfNeeded$1;
        int i;
        int intValue;
        if (nv0Var instanceof TranscribeRepository$uploadIfNeeded$1) {
            transcribeRepository$uploadIfNeeded$1 = (TranscribeRepository$uploadIfNeeded$1) nv0Var;
            int i2 = transcribeRepository$uploadIfNeeded$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                transcribeRepository$uploadIfNeeded$1.label = i2 - Integer.MIN_VALUE;
                Object obj = transcribeRepository$uploadIfNeeded$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = transcribeRepository$uploadIfNeeded$1.label;
                int i3 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                    transcribeRepository$uploadIfNeeded$1.label = 1;
                    obj = transcriptionHistoryDao.getUnuploadedCount(5, transcribeRepository$uploadIfNeeded$1);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                intValue = ((Number) obj).intValue();
                if (intValue != 0) {
                    return Unit.f27308a;
                }
                long currentTimeMillis = System.currentTimeMillis() - this.lastUploadTime;
                int i4 = intValue >= 10 ? 1 : 0;
                if (this.lastUploadTime != 0 && currentTimeMillis < 3600000) {
                    i3 = 0;
                }
                if (i4 == 0 && i3 == 0) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping upload: " + intValue + " pending, " + (currentTimeMillis / 1000) + "s since last upload");
                    return Unit.f27308a;
                }
                transcribeRepository$uploadIfNeeded$1.I$0 = intValue;
                transcribeRepository$uploadIfNeeded$1.J$0 = currentTimeMillis;
                transcribeRepository$uploadIfNeeded$1.I$1 = i4;
                transcribeRepository$uploadIfNeeded$1.I$2 = i3;
                transcribeRepository$uploadIfNeeded$1.label = 2;
            }
        }
        transcribeRepository$uploadIfNeeded$1 = new TranscribeRepository$uploadIfNeeded$1(this, nv0Var);
        Object obj3 = transcribeRepository$uploadIfNeeded$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = transcribeRepository$uploadIfNeeded$1.label;
        int i32 = 1;
        if (i != 0) {
        }
        intValue = ((Number) obj3).intValue();
        if (intValue != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(2:3|(4:5|6|7|8))|7|8) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|93|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0052, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0078, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0079, code lost:
    
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0074, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0075, code lost:
    
        r13 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0150 A[Catch: all -> 0x015d, Exception -> 0x0161, TryCatch #5 {Exception -> 0x0161, all -> 0x015d, blocks: (B:23:0x0146, B:25:0x0150, B:27:0x0165, B:28:0x017a, B:30:0x0180, B:32:0x018e), top: B:22:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0165 A[Catch: all -> 0x015d, Exception -> 0x0161, TryCatch #5 {Exception -> 0x0161, all -> 0x015d, blocks: (B:23:0x0146, B:25:0x0150, B:27:0x0165, B:28:0x017a, B:30:0x0180, B:32:0x018e), top: B:22:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d2 A[Catch: all -> 0x0074, Exception -> 0x0078, TRY_LEAVE, TryCatch #6 {Exception -> 0x0078, all -> 0x0074, blocks: (B:38:0x01ca, B:40:0x01d2, B:44:0x01f5, B:60:0x006f, B:62:0x0096), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f5 A[Catch: all -> 0x0074, Exception -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0078, all -> 0x0074, blocks: (B:38:0x01ca, B:40:0x01d2, B:44:0x01f5, B:60:0x006f, B:62:0x0096), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0113 A[Catch: all -> 0x004f, Exception -> 0x0052, TRY_LEAVE, TryCatch #3 {Exception -> 0x0052, blocks: (B:13:0x004a, B:14:0x0213, B:15:0x011a, B:19:0x0125, B:35:0x01aa, B:58:0x0228, B:65:0x00b0, B:68:0x00c4, B:69:0x010b, B:71:0x0113, B:81:0x00fa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #5 {all -> 0x004f, blocks: (B:13:0x004a, B:14:0x0213, B:15:0x011a, B:19:0x0125, B:35:0x01aa, B:49:0x024c, B:58:0x0228, B:65:0x00b0, B:68:0x00c4, B:69:0x010b, B:71:0x0113, B:76:0x00e3, B:78:0x00eb, B:81:0x00fa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa A[Catch: all -> 0x004f, Exception -> 0x0052, TRY_ENTER, TryCatch #3 {Exception -> 0x0052, blocks: (B:13:0x004a, B:14:0x0213, B:15:0x011a, B:19:0x0125, B:35:0x01aa, B:58:0x0228, B:65:0x00b0, B:68:0x00c4, B:69:0x010b, B:71:0x0113, B:81:0x00fa), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x020f -> B:14:0x0213). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadPendingHistory(nv0<? super Unit> nv0Var) {
        TranscribeRepository$uploadPendingHistory$1 transcribeRepository$uploadPendingHistory$1;
        Mutex mutex;
        String m5142q0;
        List<TranscriptionHistoryEntity> list;
        int i;
        int i2;
        String str;
        Mutex mutex2;
        List<TranscriptionHistoryEntity> list2;
        List<String> list3;
        HistoryChunk historyChunk;
        List<TranscriptionHistoryEntity> list4;
        Mutex mutex3;
        List<TranscriptionHistoryEntity> list5;
        Mutex mutex4;
        String str2;
        HistoryChunk historyChunk2;
        List<TranscriptionHistoryEntity> list6;
        Object uploadHistory;
        try {
            if (nv0Var instanceof TranscribeRepository$uploadPendingHistory$1) {
                transcribeRepository$uploadPendingHistory$1 = (TranscribeRepository$uploadPendingHistory$1) nv0Var;
                int i3 = transcribeRepository$uploadPendingHistory$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    transcribeRepository$uploadPendingHistory$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = transcribeRepository$uploadPendingHistory$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    switch (transcribeRepository$uploadPendingHistory$1.label) {
                        case 0:
                            AbstractC3244b.m14748b(obj);
                            Mutex mutex5 = this.uploadMutex;
                            transcribeRepository$uploadPendingHistory$1.L$0 = mutex5;
                            transcribeRepository$uploadPendingHistory$1.label = 1;
                            if (mutex5.mo15604g(transcribeRepository$uploadPendingHistory$1) != obj2) {
                                mutex = mutex5;
                                m5142q0 = this.authenticatorRepository.m5142q0();
                                if (m5142q0 != null) {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "No user session, skipping history upload");
                                    Unit unit = Unit.f27308a;
                                    mutex.mo15605p(null);
                                    return unit;
                                }
                                TranscriptionHistoryDao transcriptionHistoryDao = this.transcriptionHistoryDao;
                                transcribeRepository$uploadPendingHistory$1.L$0 = mutex;
                                transcribeRepository$uploadPendingHistory$1.L$1 = m5142q0;
                                transcribeRepository$uploadPendingHistory$1.label = 2;
                                obj = transcriptionHistoryDao.getUnuploaded(10, 5, transcribeRepository$uploadPendingHistory$1);
                                if (obj == obj2) {
                                }
                                list = (List) obj;
                                if (!list.isEmpty()) {
                                    Unit unit2 = Unit.f27308a;
                                    mutex.mo15605p(null);
                                    return unit2;
                                }
                                i = 0;
                                int i4 = i;
                                if (!list.isEmpty()) {
                                    boolean z = i == 0;
                                    transcribeRepository$uploadPendingHistory$1.L$0 = mutex;
                                    transcribeRepository$uploadPendingHistory$1.L$1 = null;
                                    transcribeRepository$uploadPendingHistory$1.L$2 = list;
                                    transcribeRepository$uploadPendingHistory$1.L$3 = m5142q0;
                                    transcribeRepository$uploadPendingHistory$1.L$4 = null;
                                    transcribeRepository$uploadPendingHistory$1.L$5 = null;
                                    transcribeRepository$uploadPendingHistory$1.I$0 = i;
                                    transcribeRepository$uploadPendingHistory$1.label = 3;
                                    Object buildHistoryChunk = buildHistoryChunk(list, z, transcribeRepository$uploadPendingHistory$1);
                                    if (buildHistoryChunk != obj2) {
                                        Mutex mutex6 = mutex;
                                        list2 = list;
                                        obj = buildHistoryChunk;
                                        str = m5142q0;
                                        i2 = i;
                                        mutex2 = mutex6;
                                        try {
                                            historyChunk = (HistoryChunk) obj;
                                            if (historyChunk.getConsumed() != 0) {
                                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Upload chunk consumed no records; stopping to avoid a spin", (Throwable) null, 4, (Object) null);
                                                mutex = mutex2;
                                                mutex2 = i2;
                                                i4 = mutex2;
                                            } else {
                                                List m14779j0 = CollectionsKt.m14779j0(list2, historyChunk.getConsumed());
                                                ArrayList arrayList = new ArrayList(ok0.m17613p(m14779j0, 10));
                                                Iterator it = m14779j0.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(((TranscriptionHistoryEntity) it.next()).getId());
                                                }
                                                TranscriptionHistoryDao transcriptionHistoryDao2 = this.transcriptionHistoryDao;
                                                transcribeRepository$uploadPendingHistory$1.L$0 = mutex2;
                                                transcribeRepository$uploadPendingHistory$1.L$1 = null;
                                                transcribeRepository$uploadPendingHistory$1.L$2 = list2;
                                                transcribeRepository$uploadPendingHistory$1.L$3 = historyChunk;
                                                transcribeRepository$uploadPendingHistory$1.L$4 = str;
                                                transcribeRepository$uploadPendingHistory$1.L$5 = arrayList;
                                                transcribeRepository$uploadPendingHistory$1.I$0 = i2;
                                                transcribeRepository$uploadPendingHistory$1.label = 4;
                                                if (transcriptionHistoryDao2.incrementUploadAttempts(arrayList, transcribeRepository$uploadPendingHistory$1) != obj2) {
                                                    list4 = list2;
                                                    mutex3 = mutex2;
                                                    list3 = arrayList;
                                                    HistoryRepository historyRepository = this.historyRepository;
                                                    List<Record> records = historyChunk.getRecords();
                                                    transcribeRepository$uploadPendingHistory$1.L$0 = mutex3;
                                                    transcribeRepository$uploadPendingHistory$1.L$1 = null;
                                                    transcribeRepository$uploadPendingHistory$1.L$2 = list4;
                                                    transcribeRepository$uploadPendingHistory$1.L$3 = historyChunk;
                                                    transcribeRepository$uploadPendingHistory$1.L$4 = str;
                                                    transcribeRepository$uploadPendingHistory$1.L$5 = list3;
                                                    transcribeRepository$uploadPendingHistory$1.I$0 = i2;
                                                    transcribeRepository$uploadPendingHistory$1.label = 5;
                                                    uploadHistory = historyRepository.uploadHistory(str, records, transcribeRepository$uploadPendingHistory$1);
                                                    if (uploadHistory != obj2) {
                                                        mutex4 = mutex3;
                                                        list5 = list4;
                                                        obj = uploadHistory;
                                                        if (((Boolean) obj).booleanValue()) {
                                                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Upload failed after " + i2 + " records, attempts incremented");
                                                            Unit unit3 = Unit.f27308a;
                                                            mutex4.mo15605p(null);
                                                            return unit3;
                                                        }
                                                        TranscriptionHistoryDao transcriptionHistoryDao3 = this.transcriptionHistoryDao;
                                                        transcribeRepository$uploadPendingHistory$1.L$0 = mutex4;
                                                        transcribeRepository$uploadPendingHistory$1.L$1 = null;
                                                        transcribeRepository$uploadPendingHistory$1.L$2 = list5;
                                                        transcribeRepository$uploadPendingHistory$1.L$3 = historyChunk;
                                                        transcribeRepository$uploadPendingHistory$1.L$4 = str;
                                                        transcribeRepository$uploadPendingHistory$1.L$5 = null;
                                                        transcribeRepository$uploadPendingHistory$1.I$0 = i2;
                                                        transcribeRepository$uploadPendingHistory$1.label = 6;
                                                        if (transcriptionHistoryDao3.markUploaded(list3, transcribeRepository$uploadPendingHistory$1) != obj2) {
                                                            str2 = str;
                                                            historyChunk2 = historyChunk;
                                                            list6 = list5;
                                                            mutex = mutex4;
                                                            String str3 = str2;
                                                            i = historyChunk2.getConsumed() + i2;
                                                            list = CollectionsKt.m14752I(historyChunk2.getConsumed(), list6);
                                                            m5142q0 = str3;
                                                            int i42 = i;
                                                            if (!list.isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            mutex = mutex2;
                                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to upload pending history", (Throwable) e);
                                            mutex.mo15605p(null);
                                            return Unit.f27308a;
                                        } catch (Throwable th) {
                                            th = th;
                                            Mutex mutex7 = mutex2;
                                            mutex7.mo15605p(null);
                                            throw th;
                                        }
                                    }
                                }
                                this.lastUploadTime = System.currentTimeMillis();
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Uploaded " + i42 + " history records");
                                mutex.mo15605p(null);
                                return Unit.f27308a;
                            }
                            return obj2;
                        case 1:
                            Mutex mutex8 = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            mutex = mutex8;
                            m5142q0 = this.authenticatorRepository.m5142q0();
                            if (m5142q0 != null) {
                            }
                            break;
                        case 2:
                            m5142q0 = (String) transcribeRepository$uploadPendingHistory$1.L$1;
                            mutex = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            list = (List) obj;
                            if (!list.isEmpty()) {
                            }
                            break;
                        case 3:
                            i2 = transcribeRepository$uploadPendingHistory$1.I$0;
                            String str4 = (String) transcribeRepository$uploadPendingHistory$1.L$3;
                            List<TranscriptionHistoryEntity> list7 = (List) transcribeRepository$uploadPendingHistory$1.L$2;
                            Mutex mutex9 = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            str = str4;
                            mutex2 = mutex9;
                            list2 = list7;
                            historyChunk = (HistoryChunk) obj;
                            if (historyChunk.getConsumed() != 0) {
                            }
                            break;
                        case 4:
                            i2 = transcribeRepository$uploadPendingHistory$1.I$0;
                            list3 = (List) transcribeRepository$uploadPendingHistory$1.L$5;
                            str = (String) transcribeRepository$uploadPendingHistory$1.L$4;
                            historyChunk = (HistoryChunk) transcribeRepository$uploadPendingHistory$1.L$3;
                            List<TranscriptionHistoryEntity> list8 = (List) transcribeRepository$uploadPendingHistory$1.L$2;
                            Mutex mutex10 = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            list4 = list8;
                            mutex3 = mutex10;
                            HistoryRepository historyRepository2 = this.historyRepository;
                            List<Record> records2 = historyChunk.getRecords();
                            transcribeRepository$uploadPendingHistory$1.L$0 = mutex3;
                            transcribeRepository$uploadPendingHistory$1.L$1 = null;
                            transcribeRepository$uploadPendingHistory$1.L$2 = list4;
                            transcribeRepository$uploadPendingHistory$1.L$3 = historyChunk;
                            transcribeRepository$uploadPendingHistory$1.L$4 = str;
                            transcribeRepository$uploadPendingHistory$1.L$5 = list3;
                            transcribeRepository$uploadPendingHistory$1.I$0 = i2;
                            transcribeRepository$uploadPendingHistory$1.label = 5;
                            uploadHistory = historyRepository2.uploadHistory(str, records2, transcribeRepository$uploadPendingHistory$1);
                            if (uploadHistory != obj2) {
                            }
                            return obj2;
                        case 5:
                            i2 = transcribeRepository$uploadPendingHistory$1.I$0;
                            list3 = (List) transcribeRepository$uploadPendingHistory$1.L$5;
                            str = (String) transcribeRepository$uploadPendingHistory$1.L$4;
                            historyChunk = (HistoryChunk) transcribeRepository$uploadPendingHistory$1.L$3;
                            list5 = (List) transcribeRepository$uploadPendingHistory$1.L$2;
                            mutex4 = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            if (((Boolean) obj).booleanValue()) {
                            }
                            break;
                        case 6:
                            i2 = transcribeRepository$uploadPendingHistory$1.I$0;
                            str2 = (String) transcribeRepository$uploadPendingHistory$1.L$4;
                            historyChunk2 = (HistoryChunk) transcribeRepository$uploadPendingHistory$1.L$3;
                            list6 = (List) transcribeRepository$uploadPendingHistory$1.L$2;
                            mutex = (Mutex) transcribeRepository$uploadPendingHistory$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            String str32 = str2;
                            i = historyChunk2.getConsumed() + i2;
                            list = CollectionsKt.m14752I(historyChunk2.getConsumed(), list6);
                            m5142q0 = str32;
                            int i422 = i;
                            if (!list.isEmpty()) {
                            }
                            this.lastUploadTime = System.currentTimeMillis();
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Uploaded " + i422 + " history records");
                            mutex.mo15605p(null);
                            return Unit.f27308a;
                        default:
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                }
            }
            switch (transcribeRepository$uploadPendingHistory$1.label) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        transcribeRepository$uploadPendingHistory$1 = new TranscribeRepository$uploadPendingHistory$1(this, nv0Var);
        Object obj3 = transcribeRepository$uploadPendingHistory$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\r"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$LanguageSelection;", "", "codes", "", "", "protoLanguages", "Lflow_api/v1/LanguageOuterClass$Language;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCodes", "()Ljava/util/List;", "getProtoLanguages", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class LanguageSelection {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<String> codes;
        private final List<LanguageOuterClass.Language> protoLanguages;

        /* JADX WARN: Multi-variable type inference failed */
        public LanguageSelection(List<String> list, List<? extends LanguageOuterClass.Language> list2) {
            list.getClass();
            list2.getClass();
            this.codes = list;
            this.protoLanguages = list2;
        }

        public final List<String> getCodes() {
            return this.codes;
        }

        public final List<LanguageOuterClass.Language> getProtoLanguages() {
            return this.protoLanguages;
        }

        @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$LanguageSelection$Companion;", "", "<init>", "()V", "of", "Lcom/wispr/transcription/TranscribeRepository$LanguageSelection;", "languageCodes", "", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: of */
            public final LanguageSelection m6784of(Collection<String> languageCodes) {
                languageCodes.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : languageCodes) {
                    if (TranscribeRepository.INSTANCE.getCODE_TO_PROTO_LANGUAGE().containsKey((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ok0.m17613p(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((LanguageOuterClass.Language) C3248c.m14836d(TranscribeRepository.INSTANCE.getCODE_TO_PROTO_LANGUAGE(), (String) it.next()));
                }
                return new LanguageSelection(arrayList, arrayList2);
            }

            private Companion() {
            }
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/transcription/TranscribeRepository$Companion;", "", "<init>", "()V", "MAX_UPLOAD_ATTEMPTS", "", "UPLOAD_BATCH_SIZE", "UPLOAD_INTERVAL_MS", "", "SHARE_TYPE_NO", "", "SHARE_TYPE_YES", "PLATFORM_ANDROID", "AUDIO_ENCODING_WAV", "FAILED_TRANSCRIPTION_STATUS", "EMPTY_TRANSCRIPTION_STATUS", "NO_AUDIO_STATUS", "toUploadStatus", "status", "isFailureFunnelStatus", "", "CODE_TO_PROTO_LANGUAGE", "", "Lflow_api/v1/LanguageOuterClass$Language;", "getCODE_TO_PROTO_LANGUAGE", "()Ljava/util/Map;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, LanguageOuterClass.Language> getCODE_TO_PROTO_LANGUAGE() {
            return TranscribeRepository.CODE_TO_PROTO_LANGUAGE;
        }

        public final boolean isFailureFunnelStatus(String status) {
            return Intrinsics.m14858c(status, TranscribeRepository.FAILED_TRANSCRIPTION_STATUS) || Intrinsics.m14858c(status, TranscribeRepository.EMPTY_TRANSCRIPTION_STATUS);
        }

        public final String toUploadStatus(String status) {
            return Intrinsics.m14858c(status, TranscribeRepository.FAILED_TRANSCRIPTION_STATUS) ? PasteTextStatus.ERROR.getValue() : Intrinsics.m14858c(status, TranscribeRepository.EMPTY_TRANSCRIPTION_STATUS) ? PasteTextStatus.EMPTY.getValue() : status;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TranscribeRepository(SharedPrefsManager sharedPrefsManager, TranscriptionHistoryDao transcriptionHistoryDao, TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider, HistoryRepository historyRepository, AuthenticatorRepository authenticatorRepository, AudioSharingGate audioSharingGate, AudioSharingVariantResolver audioSharingVariantResolver, HistoryUploadBudget historyUploadBudget, HistoryTextUploadGate historyTextUploadGate, HipaaBaaRepository hipaaBaaRepository, DictationReliabilityGate dictationReliabilityGate, InstantStartGate instantStartGate, SignInGate signInGate, LocalDataRetentionGate localDataRetentionGate, UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository) {
        this(sharedPrefsManager, transcriptionHistoryDao, transcriptionHistoryLimitProvider, historyRepository, authenticatorRepository, audioSharingGate, audioSharingVariantResolver, historyUploadBudget, historyTextUploadGate, hipaaBaaRepository, dictationReliabilityGate, instantStartGate, signInGate, localDataRetentionGate, userPreferencesRepository, enterpriseRepository, DefaultIoScheduler.f29260e);
        sharedPrefsManager.getClass();
        transcriptionHistoryDao.getClass();
        transcriptionHistoryLimitProvider.getClass();
        historyRepository.getClass();
        authenticatorRepository.getClass();
        audioSharingGate.getClass();
        audioSharingVariantResolver.getClass();
        historyUploadBudget.getClass();
        historyTextUploadGate.getClass();
        hipaaBaaRepository.getClass();
        dictationReliabilityGate.getClass();
        instantStartGate.getClass();
        signInGate.getClass();
        localDataRetentionGate.getClass();
        userPreferencesRepository.getClass();
        enterpriseRepository.getClass();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.transcription.TranscribeRepository$1", m19201f = "TranscribeRepository.kt", m19202l = {206}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.transcription.TranscribeRepository$1 */
    public static final class C19641 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19641(nv0<? super C19641> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return TranscribeRepository.this.new C19641(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19641) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = TranscribeRepository.this.authenticatorRepository.m5132g0();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TranscribeRepository.this);
                this.label = 1;
                if (m5132g0.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.transcription.TranscribeRepository$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ TranscribeRepository this$0;

            public AnonymousClass1(TranscribeRepository transcribeRepository) {
                this.this$0 = transcribeRepository;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0136, code lost:
            
                if (r13.fetchAndCacheStats(r0) != r1) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0138, code lost:
            
                return r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0116, code lost:
            
                if (com.wispr.transcription.TranscribeRepository.deleteAllTranscriptionHistory$default(r15, false, r0, 1, null) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x0104, code lost:
            
                if (r15.invalidateLocalDataFloor(r0) == r1) goto L40;
             */
            /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                TranscribeRepository$1$1$emit$1 transcribeRepository$1$1$emit$1;
                int i;
                String m5142q0;
                if (nv0Var instanceof TranscribeRepository$1$1$emit$1) {
                    transcribeRepository$1$1$emit$1 = (TranscribeRepository$1$1$emit$1) nv0Var;
                    int i2 = transcribeRepository$1$1$emit$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        transcribeRepository$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = transcribeRepository$1$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = transcribeRepository$1$1$emit$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            boolean z = interfaceC3808vu instanceof InterfaceC3808vu.a;
                            TranscribeRepository transcribeRepository = this.this$0;
                            if (!z) {
                                transcribeRepository.lastAuthenticatedUserId = null;
                                this.this$0.resetWordCounts();
                                return Unit.f27308a;
                            }
                            m5142q0 = transcribeRepository.authenticatorRepository.m5142q0();
                            if (this.this$0.lastAuthenticatedUserId != null && !Intrinsics.m14858c(this.this$0.lastAuthenticatedUserId, m5142q0)) {
                                this.this$0.resetWordCounts();
                            }
                            this.this$0.lastAuthenticatedUserId = m5142q0;
                            if (m5142q0 != null) {
                                String string = this.this$0.sharedPrefsManager.getString(PreferenceKeys.KEY_TRANSCRIPTION_LAST_USER_ID, null);
                                if (string != null && !string.equals(m5142q0)) {
                                    this.this$0.resetWordCounts();
                                    this.this$0.clearCache();
                                    this.this$0.clearSessionLanguageOverride();
                                    this.this$0.audioSharingGate.invalidate();
                                    this.this$0.hipaaBaaRepository.invalidate();
                                    this.this$0.audioSharingVariantResolver.invalidate();
                                    this.this$0.dictationReliabilityGate.invalidate();
                                    this.this$0.instantStartGate.invalidate();
                                    this.this$0.signInGate.invalidate();
                                    this.this$0.localDataRetentionGate.invalidate();
                                    EnterpriseRepository enterpriseRepository = this.this$0.enterpriseRepository;
                                    transcribeRepository$1$1$emit$1.L$0 = null;
                                    transcribeRepository$1$1$emit$1.L$1 = m5142q0;
                                    transcribeRepository$1$1$emit$1.L$2 = null;
                                    transcribeRepository$1$1$emit$1.label = 1;
                                }
                                SharedPrefsManager.putString$default(this.this$0.sharedPrefsManager, PreferenceKeys.KEY_TRANSCRIPTION_LAST_USER_ID, m5142q0, false, 4, null);
                            }
                            TranscribeRepository transcribeRepository2 = this.this$0;
                            transcribeRepository$1$1$emit$1.L$0 = null;
                            transcribeRepository$1$1$emit$1.L$1 = null;
                            transcribeRepository$1$1$emit$1.L$2 = null;
                            transcribeRepository$1$1$emit$1.label = 3;
                        } else if (i == 1) {
                            m5142q0 = (String) transcribeRepository$1$1$emit$1.L$1;
                            AbstractC3244b.m14748b(obj);
                            TranscribeRepository transcribeRepository3 = this.this$0;
                            transcribeRepository$1$1$emit$1.L$0 = null;
                            transcribeRepository$1$1$emit$1.L$1 = m5142q0;
                            transcribeRepository$1$1$emit$1.L$2 = null;
                            transcribeRepository$1$1$emit$1.label = 2;
                        } else if (i == 2) {
                            m5142q0 = (String) transcribeRepository$1$1$emit$1.L$1;
                            AbstractC3244b.m14748b(obj);
                            SharedPrefsManager.putString$default(this.this$0.sharedPrefsManager, PreferenceKeys.KEY_TRANSCRIPTION_LAST_USER_ID, m5142q0, false, 4, null);
                            TranscribeRepository transcribeRepository22 = this.this$0;
                            transcribeRepository$1$1$emit$1.L$0 = null;
                            transcribeRepository$1$1$emit$1.L$1 = null;
                            transcribeRepository$1$1$emit$1.L$2 = null;
                            transcribeRepository$1$1$emit$1.label = 3;
                        } else {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                        }
                        return Unit.f27308a;
                    }
                }
                transcribeRepository$1$1$emit$1 = new TranscribeRepository$1$1$emit$1(this, nv0Var);
                Object obj2 = transcribeRepository$1$1$emit$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = transcribeRepository$1$1$emit$1.label;
                if (i != 0) {
                }
                return Unit.f27308a;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
                return emit((InterfaceC3808vu) obj, (nv0<? super Unit>) nv0Var);
            }
        }
    }
}

// ===== FILE: com/wispr/transcription/TranscribeRepository_Factory.java =====
package com.wispr.transcription;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.data.privacy.AudioSharingGate;
import com.wispr.data.privacy.AudioSharingVariantResolver;
import com.wispr.data.privacy.HipaaBaaRepository;
import com.wispr.data.privacy.HistoryTextUploadGate;
import com.wispr.data.privacy.HistoryUploadBudget;
import com.wispr.data.retention.LocalDataRetentionGate;
import com.wispr.data.transcription.TranscriptionHistoryDao;
import com.wispr.history.HistoryRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class TranscribeRepository_Factory implements xw4 {
    private final xw4 audioSharingGateProvider;
    private final xw4 audioSharingVariantResolverProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 dictationReliabilityGateProvider;
    private final xw4 enterpriseRepositoryProvider;
    private final xw4 hipaaBaaRepositoryProvider;
    private final xw4 historyLimitProvider;
    private final xw4 historyRepositoryProvider;
    private final xw4 historyTextUploadGateProvider;
    private final xw4 historyUploadBudgetProvider;
    private final xw4 instantStartGateProvider;
    private final xw4 localDataRetentionGateProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 signInGateProvider;
    private final xw4 transcriptionHistoryDaoProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private TranscribeRepository_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12, xw4 xw4Var13, xw4 xw4Var14, xw4 xw4Var15, xw4 xw4Var16) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.transcriptionHistoryDaoProvider = xw4Var2;
        this.historyLimitProvider = xw4Var3;
        this.historyRepositoryProvider = xw4Var4;
        this.authenticatorRepositoryProvider = xw4Var5;
        this.audioSharingGateProvider = xw4Var6;
        this.audioSharingVariantResolverProvider = xw4Var7;
        this.historyUploadBudgetProvider = xw4Var8;
        this.historyTextUploadGateProvider = xw4Var9;
        this.hipaaBaaRepositoryProvider = xw4Var10;
        this.dictationReliabilityGateProvider = xw4Var11;
        this.instantStartGateProvider = xw4Var12;
        this.signInGateProvider = xw4Var13;
        this.localDataRetentionGateProvider = xw4Var14;
        this.userPreferencesRepositoryProvider = xw4Var15;
        this.enterpriseRepositoryProvider = xw4Var16;
    }

    public static TranscribeRepository_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12, xw4 xw4Var13, xw4 xw4Var14, xw4 xw4Var15, xw4 xw4Var16) {
        return new TranscribeRepository_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10, xw4Var11, xw4Var12, xw4Var13, xw4Var14, xw4Var15, xw4Var16);
    }

    public static TranscribeRepository newInstance(SharedPrefsManager sharedPrefsManager, TranscriptionHistoryDao transcriptionHistoryDao, TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider, HistoryRepository historyRepository, AuthenticatorRepository authenticatorRepository, AudioSharingGate audioSharingGate, AudioSharingVariantResolver audioSharingVariantResolver, HistoryUploadBudget historyUploadBudget, HistoryTextUploadGate historyTextUploadGate, HipaaBaaRepository hipaaBaaRepository, DictationReliabilityGate dictationReliabilityGate, InstantStartGate instantStartGate, SignInGate signInGate, LocalDataRetentionGate localDataRetentionGate, UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository) {
        return new TranscribeRepository(sharedPrefsManager, transcriptionHistoryDao, transcriptionHistoryLimitProvider, historyRepository, authenticatorRepository, audioSharingGate, audioSharingVariantResolver, historyUploadBudget, historyTextUploadGate, hipaaBaaRepository, dictationReliabilityGate, instantStartGate, signInGate, localDataRetentionGate, userPreferencesRepository, enterpriseRepository);
    }

    @Override // p000.yw4
    public TranscribeRepository get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (TranscriptionHistoryDao) this.transcriptionHistoryDaoProvider.get(), (TranscriptionHistoryLimitProvider) this.historyLimitProvider.get(), (HistoryRepository) this.historyRepositoryProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (AudioSharingGate) this.audioSharingGateProvider.get(), (AudioSharingVariantResolver) this.audioSharingVariantResolverProvider.get(), (HistoryUploadBudget) this.historyUploadBudgetProvider.get(), (HistoryTextUploadGate) this.historyTextUploadGateProvider.get(), (HipaaBaaRepository) this.hipaaBaaRepositoryProvider.get(), (DictationReliabilityGate) this.dictationReliabilityGateProvider.get(), (InstantStartGate) this.instantStartGateProvider.get(), (SignInGate) this.signInGateProvider.get(), (LocalDataRetentionGate) this.localDataRetentionGateProvider.get(), (UserPreferencesRepository) this.userPreferencesRepositoryProvider.get(), (EnterpriseRepository) this.enterpriseRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/TranscriptionContractKt.java =====
package com.wispr.transcription;

import com.google.protobuf.Duration;
import com.wispr.shared.analytics.PasteTextStatus;
import flow_api.p014v1.LanguageOuterClass;
import flow_api.p014v1.ResponseOuterClass;
import flow_api.p014v1.StateOuterClass;
import flow_api.p014v1.TextOuterClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000¨\u0006\u0006"}, m14736d2 = {"toPasteTextStatus", "Lcom/wispr/shared/analytics/PasteTextStatus;", "Lflow_api/v1/ResponseOuterClass$ResultStatus;", "toStreamResponse", "Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "Lflow_api/v1/ResponseOuterClass$Response;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscriptionContractKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResponseOuterClass.ResultStatus.values().length];
            try {
                iArr[ResponseOuterClass.ResultStatus.RESULT_STATUS_RAW_TRANSCRIPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResponseOuterClass.ResultStatus.RESULT_STATUS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final PasteTextStatus toPasteTextStatus(ResponseOuterClass.ResultStatus resultStatus) {
        int i = resultStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[resultStatus.ordinal()];
        return i != 1 ? i != 2 ? PasteTextStatus.FORMATTED : PasteTextStatus.ERROR : PasteTextStatus.RAW_TRANSCRIPT;
    }

    public static final TranscribeGrpcStreamResponse toStreamResponse(ResponseOuterClass.Response response) {
        TextOuterClass.Text formattedText;
        String content;
        TextOuterClass.Text rawText;
        String content2;
        response.getClass();
        ResponseOuterClass.Result result = response.getResult();
        boolean hasResult = response.hasResult();
        ResponseOuterClass.Transcription output = result.getOutput();
        Duration audioDuration = result.getAudioDuration();
        double nanos = (audioDuration.getNanos() / 1.0E9d) + audioDuration.getSeconds();
        ResponseOuterClass.Response response2 = response.hasState() ? response : null;
        StateOuterClass.State state = response2 != null ? response2.getState() : null;
        String plaintext = output.getPlaintext();
        plaintext.getClass();
        String str = (state == null || (rawText = state.getRawText()) == null || (content2 = rawText.getContent()) == null || StringsKt.m15169N(content2)) ? null : content2;
        String str2 = (state == null || (formattedText = state.getFormattedText()) == null || (content = formattedText.getContent()) == null || StringsKt.m15169N(content)) ? null : content;
        List<LanguageOuterClass.Language> languagesList = output.getLanguagesList();
        languagesList.getClass();
        String detectedLanguageCode = com.wispr.data.transcription.TranscriptionContractKt.toDetectedLanguageCode(languagesList);
        Double valueOf = hasResult ? Double.valueOf(nanos) : null;
        PasteTextStatus pasteTextStatus = hasResult ? toPasteTextStatus(result.getStatus()) : null;
        if (!hasResult) {
            result = null;
        }
        return new TranscribeGrpcStreamResponse(plaintext, str, str2, detectedLanguageCode, valueOf, pasteTextStatus, result != null ? com.wispr.data.transcription.TranscriptionContractKt.toServerStats(result) : null);
    }
}

// ===== FILE: com/wispr/transcription/TranscriptionHistoryLimitProvider.java =====
package com.wispr.transcription;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function1;
import p000.db0;
import p000.qm1;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u001b\b\u0007\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u001a\u0002\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0015\u001a\u00020\u0010J\u0017\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014Ê\u0001\u0002\b ¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "", "context", "Landroid/content/Context;", "Ldagger/hilt/android/qualifiers/ApplicationContext;", "<init>", "(Landroid/content/Context;)V", "Ljavax/inject/Inject;", "value", "", "maxEntries", "getMaxEntries", "()I", "onStorageWarning", "Lkotlin/Function1;", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider$StorageLevel;", "", "getOnStorageWarning", "()Lkotlin/jvm/functions/Function1;", "setOnStorageWarning", "(Lkotlin/jvm/functions/Function1;)V", "evaluate", "limitForBytes", "availableBytes", "", "(Ljava/lang/Long;)I", "getTotalAvailableBytesOrNull", "()Ljava/lang/Long;", "getTotalAvailableBytes", "StorageLevel", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscriptionHistoryLimitProvider {
    public static final int DEFAULT_LIMIT = 100000;
    public static final int LOW_LIMIT = 25000;
    public static final int MEDIUM_LIMIT = 50000;
    private static final long THRESHOLD_1_GB = 1073741824;
    private static final long THRESHOLD_500_MB = 524288000;
    private final Context context;
    private volatile int maxEntries;
    private Function1<? super StorageLevel, Unit> onStorageWarning;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/transcription/TranscriptionHistoryLimitProvider$StorageLevel;", "", "<init>", "(Ljava/lang/String;I)V", "LOW", "CRITICAL", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StorageLevel {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ StorageLevel[] $VALUES;
        public static final StorageLevel LOW = new StorageLevel("LOW", 0);
        public static final StorageLevel CRITICAL = new StorageLevel("CRITICAL", 1);

        private static final /* synthetic */ StorageLevel[] $values() {
            return new StorageLevel[]{LOW, CRITICAL};
        }

        static {
            StorageLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private StorageLevel(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static StorageLevel valueOf(String str) {
            return (StorageLevel) Enum.valueOf(StorageLevel.class, str);
        }

        public static StorageLevel[] values() {
            return (StorageLevel[]) $VALUES.clone();
        }
    }

    public TranscriptionHistoryLimitProvider(Context context) {
        context.getClass();
        this.context = context;
        this.maxEntries = 100000;
    }

    private final long getTotalAvailableBytes() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        File[] externalFilesDirs = this.context.getExternalFilesDirs(null);
        externalFilesDirs.getClass();
        for (File file : externalFilesDirs) {
            if (file != null && !Environment.isExternalStorageEmulated(file)) {
                try {
                    StatFs statFs2 = new StatFs(file.getPath());
                    blockSizeLong = (statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong()) + blockSizeLong;
                } catch (Exception e) {
                    db0.m9174x("Failed to check external storage free space: ", file.getPath(), KotlinExtensionKt.tag(this), e);
                }
            }
        }
        return blockSizeLong;
    }

    private final Long getTotalAvailableBytesOrNull() {
        try {
            return Long.valueOf(getTotalAvailableBytes());
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to check free space, using default limit", (Throwable) e);
            return null;
        }
    }

    private final int limitForBytes(Long availableBytes) {
        if (availableBytes == null) {
            return 100000;
        }
        if (availableBytes.longValue() < THRESHOLD_500_MB) {
            return LOW_LIMIT;
        }
        if (availableBytes.longValue() < THRESHOLD_1_GB) {
            return MEDIUM_LIMIT;
        }
        return 100000;
    }

    public final void evaluate() {
        Function1<? super StorageLevel, Unit> function1;
        Long totalAvailableBytesOrNull = getTotalAvailableBytesOrNull();
        int limitForBytes = limitForBytes(totalAvailableBytesOrNull);
        this.maxEntries = limitForBytes;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "TranscriptionHistoryLimit evaluated: " + limitForBytes);
        if (totalAvailableBytesOrNull != null) {
            StorageLevel storageLevel = totalAvailableBytesOrNull.longValue() < THRESHOLD_500_MB ? StorageLevel.CRITICAL : totalAvailableBytesOrNull.longValue() < THRESHOLD_1_GB ? StorageLevel.LOW : null;
            if (storageLevel == null || (function1 = this.onStorageWarning) == null) {
                return;
            }
            function1.invoke(storageLevel);
        }
    }

    public final int getMaxEntries() {
        return this.maxEntries;
    }

    public final Function1<StorageLevel, Unit> getOnStorageWarning() {
        return this.onStorageWarning;
    }

    public final void setOnStorageWarning(Function1<? super StorageLevel, Unit> function1) {
        this.onStorageWarning = function1;
    }
}

// ===== FILE: com/wispr/transcription/TranscriptionHistoryLimitProvider_Factory.java =====
package com.wispr.transcription;

import android.content.Context;
import p000.xw4;

/* loaded from: classes3.dex */
public final class TranscriptionHistoryLimitProvider_Factory implements xw4 {
    private final xw4 contextProvider;

    private TranscriptionHistoryLimitProvider_Factory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static TranscriptionHistoryLimitProvider_Factory create(xw4 xw4Var) {
        return new TranscriptionHistoryLimitProvider_Factory(xw4Var);
    }

    public static TranscriptionHistoryLimitProvider newInstance(Context context) {
        return new TranscriptionHistoryLimitProvider(context);
    }

    @Override // p000.yw4
    public TranscriptionHistoryLimitProvider get() {
        return newInstance((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/transcription/VoiceRecorder.java =====
package com.wispr.transcription;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.wispr.transcription.AudioRouteChangeEvent;
import com.wispr.transcription.AudioStorageManager;
import com.wispr.transcription.StorageError;
import com.wispr.transcription.VoiceRecorder;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.config.AbstractC2843a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.db0;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000ù\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n*\u0001T\u0018\u0000 \u007f2\u00020\u0001:\u0003\u007f\u0080\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010V\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020@J.\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020@H\u0007b\u0010\b\\\u0012\f\bF\u0012\b\b\fJ\u0004\b\b(]J\b\u0010^\u001a\u00020_H\u0002J\u0019\u0010`\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010bJ\u0010\u0010c\u001a\u00020_2\u0006\u0010d\u001a\u00020\u0013H\u0002J\b\u0010e\u001a\u00020_H\u0002J@\u0010f\u001a\u00020_2\u0006\u0010g\u001a\u00020\r2\u0006\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\u00132\u000e\u0010j\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u0006\u0010Y\u001a\u00020@2\u0006\u0010k\u001a\u00020\u0013H\u0002J@\u0010l\u001a\u00020m2\u0006\u0010h\u001a\u00020\t2\u0006\u0010n\u001a\u0002072\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00132\u000e\u0010t\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0002J\u0010\u0010u\u001a\u00020\u001a2\u0006\u0010v\u001a\u00020wH\u0002J\u0018\u0010x\u001a\u00020_2\u0006\u0010y\u001a\u00020p2\u0006\u0010z\u001a\u00020\u0013H\u0002J\u0018\u0010{\u001a\u00020_2\u0006\u0010g\u001a\u00020\r2\u0006\u0010z\u001a\u00020\u0013H\u0002J\u0018\u0010|\u001a\u00020,2\u0006\u0010}\u001a\u0002072\u0006\u0010~\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020,00X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020,02¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u000e\u0010<\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010C\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\"\u0010H\u001a\u0004\u0018\u00010G2\b\u0010F\u001a\u0004\u0018\u00010G@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020L0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020L0(¢\u0006\b\n\u0000\u001a\u0004\bN\u0010*R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0004\n\u0002\u0010U¨\u0006\u0081\u0001"}, m14736d2 = {"Lcom/wispr/transcription/VoiceRecorder;", "", "historyLimitProvider", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "<init>", "(Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;)V", "audioFormat", "", "audioRecord", "Landroid/media/AudioRecord;", "bufferSizeInBytes", "channelConfig", "file", "Ljava/io/File;", "currentRecordingFilePath", "", "getCurrentRecordingFilePath", "()Ljava/lang/String;", "currentRecordingGeneration", "", "getCurrentRecordingGeneration", "()J", "finalFileName", "storageManager", "Lcom/wispr/transcription/AudioStorageManager;", "isRecording", "", "()Z", "setRecording", "(Z)V", "recordingThread", "Ljava/lang/Thread;", "sampleRate", "recordingMutex", "Ljava/util/concurrent/locks/ReentrantLock;", "needsReset", "_storageErrorFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/transcription/StorageError;", "storageErrorFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getStorageErrorFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "noiseFloorDB", "", "targetSNR", "backgroundAudioLevelDB", "_levelStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "levelStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLevelStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_audioChunkChannel", "Lkotlinx/coroutines/channels/Channel;", "", "audioChunkFlow", "Lkotlinx/coroutines/flow/Flow;", "getAudioChunkFlow", "()Lkotlinx/coroutines/flow/Flow;", "levelCalculationCounter", "levelCalculationInterval", "consecutiveZeroReads", "reliabilitySnapshot", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "recordingGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "latchedReliability", "getLatchedReliability", "()Lcom/wispr/transcription/DictationReliabilitySnapshot;", "value", "Lcom/wispr/transcription/RecordingStats;", "lastRecordingStats", "getLastRecordingStats", "()Lcom/wispr/transcription/RecordingStats;", "_audioRouteChangeFlow", "Lcom/wispr/transcription/AudioRouteChangeEvent;", "audioRouteChangeFlow", "getAudioRouteChangeFlow", "audioManager", "Landroid/media/AudioManager;", "mainHandler", "Landroid/os/Handler;", "audioDeviceCallback", "com/wispr/transcription/VoiceRecorder$audioDeviceCallback$1", "Lcom/wispr/transcription/VoiceRecorder$audioDeviceCallback$1;", "startRecording", "context", "Landroid/content/Context;", "reliability", "startRecordingOwned", "Lcom/wispr/transcription/RecordingOwnership;", "Landroid/annotation/SuppressLint;", "MissingPermission", "cleanupOnFailureLocked", "", "stopRecording", "expectedGeneration", "(Ljava/lang/Long;)Ljava/io/File;", "stampStopRequested", "atMs", "resetLocked", "writeAudioDataToFile", "outputFile", "recorder", "generation", "sessionChunkChannel", "micLiveAtMs", "drainRemainingAudio", "Lcom/wispr/transcription/VoiceRecorder$DrainResult;", "data", "os", "Ljava/io/FileOutputStream;", "head", "Lcom/wispr/transcription/HeadSilenceTracker;", "budgetMs", "chunkChannel", "isStorageFullError", "e", "Ljava/io/IOException;", "writeWavHeader", "out", "totalAudioLen", "updateWavHeader", "meterValue", "buffer", "bytesRead", "Companion", "DrainResult", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class VoiceRecorder {
    private static final long INTERRUPT_GRACE_MS = 500;
    private static final long MAX_TAIL_DRAIN_BUDGET_MS = 1000;
    public static final int PCM_BYTES_PER_MS = 32;
    public static final int SAMPLE_RATE_HZ = 16000;
    private static final long START_SLOW_THRESHOLD_MS = 2000;
    private static final long STOP_TIMEOUT_MS = 2000;
    private static final int ZERO_READ_RECOVERY_THRESHOLD = 50;
    private Channel<byte[]> _audioChunkChannel;
    private final MutableSharedFlow<AudioRouteChangeEvent> _audioRouteChangeFlow;
    private final MutableStateFlow<Float> _levelStateFlow;
    private final MutableSharedFlow<StorageError> _storageErrorFlow;
    private final VoiceRecorder$audioDeviceCallback$1 audioDeviceCallback;
    private final int audioFormat;
    private AudioManager audioManager;
    private volatile AudioRecord audioRecord;
    private final SharedFlow<AudioRouteChangeEvent> audioRouteChangeFlow;
    private volatile float backgroundAudioLevelDB;
    private int bufferSizeInBytes;
    private final int channelConfig;
    private int consecutiveZeroReads;
    private File file;
    private String finalFileName;
    private volatile boolean isRecording;
    private volatile RecordingStats lastRecordingStats;
    private int levelCalculationCounter;
    private final int levelCalculationInterval;
    private final StateFlow<Float> levelStateFlow;
    private final Handler mainHandler;
    private volatile boolean needsReset;
    private final float noiseFloorDB;
    private final AtomicLong recordingGeneration;
    private final ReentrantLock recordingMutex;
    private Thread recordingThread;
    private volatile DictationReliabilitySnapshot reliabilitySnapshot;
    private final int sampleRate;
    private final SharedFlow<StorageError> storageErrorFlow;
    private final AudioStorageManager storageManager;
    private final float targetSNR;

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/transcription/VoiceRecorder$DrainResult;", "", "drained", "", "unsent", "lastAudioAtMs", "<init>", "(JJLjava/lang/Long;)V", "getDrained", "()J", "getUnsent", "getLastAudioAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(JJLjava/lang/Long;)Lcom/wispr/transcription/VoiceRecorder$DrainResult;", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DrainResult {
        private final long drained;
        private final Long lastAudioAtMs;
        private final long unsent;

        public DrainResult(long j, long j2, Long l) {
            this.drained = j;
            this.unsent = j2;
            this.lastAudioAtMs = l;
        }

        public static /* synthetic */ DrainResult copy$default(DrainResult drainResult, long j, long j2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                j = drainResult.drained;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = drainResult.unsent;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                l = drainResult.lastAudioAtMs;
            }
            return drainResult.copy(j3, j4, l);
        }

        /* renamed from: component1, reason: from getter */
        public final long getDrained() {
            return this.drained;
        }

        /* renamed from: component2, reason: from getter */
        public final long getUnsent() {
            return this.unsent;
        }

        /* renamed from: component3, reason: from getter */
        public final Long getLastAudioAtMs() {
            return this.lastAudioAtMs;
        }

        public final DrainResult copy(long drained, long unsent, Long lastAudioAtMs) {
            return new DrainResult(drained, unsent, lastAudioAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrainResult)) {
                return false;
            }
            DrainResult drainResult = (DrainResult) other;
            return this.drained == drainResult.drained && this.unsent == drainResult.unsent && Intrinsics.m14858c(this.lastAudioAtMs, drainResult.lastAudioAtMs);
        }

        public final long getDrained() {
            return this.drained;
        }

        public final Long getLastAudioAtMs() {
            return this.lastAudioAtMs;
        }

        public final long getUnsent() {
            return this.unsent;
        }

        public int hashCode() {
            int m19170b = sx2.m19170b(Long.hashCode(this.drained) * 31, 31, this.unsent);
            Long l = this.lastAudioAtMs;
            return m19170b + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            long j = this.drained;
            long j2 = this.unsent;
            Long l = this.lastAudioAtMs;
            StringBuilder m20984p = xp5.m20984p(j, "DrainResult(drained=", ", unsent=");
            m20984p.append(j2);
            m20984p.append(", lastAudioAtMs=");
            m20984p.append(l);
            m20984p.append(")");
            return m20984p.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.wispr.transcription.VoiceRecorder$audioDeviceCallback$1] */
    public VoiceRecorder(TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider) {
        transcriptionHistoryLimitProvider.getClass();
        this.audioFormat = 2;
        this.channelConfig = 16;
        this.storageManager = new AudioStorageManager(transcriptionHistoryLimitProvider);
        this.sampleRate = SAMPLE_RATE_HZ;
        this.recordingMutex = new ReentrantLock();
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._storageErrorFlow = m15509b;
        this.storageErrorFlow = FlowKt.m15458a(m15509b);
        this.noiseFloorDB = -50.0f;
        this.targetSNR = 30.0f;
        MutableStateFlow<Float> m15518a = StateFlowKt.m15518a(Float.valueOf(0.0f));
        this._levelStateFlow = m15518a;
        this.levelStateFlow = FlowKt.m15459b(m15518a);
        this.levelCalculationInterval = 2;
        this.reliabilitySnapshot = DictationReliabilitySnapshot.INSTANCE.getUNRESOLVED();
        this.recordingGeneration = new AtomicLong(0L);
        SharedFlowImpl m15509b2 = SharedFlowKt.m15509b(0, 1, null, 5);
        this._audioRouteChangeFlow = m15509b2;
        this.audioRouteChangeFlow = FlowKt.m15458a(m15509b2);
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.audioDeviceCallback = new AudioDeviceCallback() { // from class: com.wispr.transcription.VoiceRecorder$audioDeviceCallback$1
            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
                AudioDeviceInfo audioDeviceInfo;
                MutableSharedFlow mutableSharedFlow;
                if (VoiceRecorder.this.getIsRecording() && addedDevices != null) {
                    int length = addedDevices.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            audioDeviceInfo = null;
                            break;
                        }
                        audioDeviceInfo = addedDevices[i];
                        if (audioDeviceInfo.isSource()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (audioDeviceInfo != null) {
                        VoiceRecorder voiceRecorder = VoiceRecorder.this;
                        String tag = KotlinExtensionKt.tag(this);
                        CharSequence productName = audioDeviceInfo.getProductName();
                        FlowLoggerKt.logd(tag, "Audio input device added during recording: " + ((Object) productName) + " (type=" + audioDeviceInfo.getType() + ")");
                        mutableSharedFlow = voiceRecorder._audioRouteChangeFlow;
                        mutableSharedFlow.mo15489b(new AudioRouteChangeEvent.InputDeviceChanged(audioDeviceInfo.getType(), audioDeviceInfo.getProductName().toString()));
                    }
                }
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
                MutableSharedFlow mutableSharedFlow;
                if (VoiceRecorder.this.getIsRecording() && removedDevices != null) {
                    for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                        if (audioDeviceInfo.isSource()) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Audio input device removed during recording", (Throwable) null, 4, (Object) null);
                            mutableSharedFlow = VoiceRecorder.this._audioRouteChangeFlow;
                            mutableSharedFlow.mo15489b(AudioRouteChangeEvent.InputDeviceRemoved.INSTANCE);
                            return;
                        }
                    }
                }
            }
        };
        this.bufferSizeInBytes = AudioRecord.getMinBufferSize(SAMPLE_RATE_HZ, 16, 2);
    }

    private final void cleanupOnFailureLocked() {
        this.isRecording = false;
        this.levelCalculationCounter = 0;
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            audioManager.unregisterAudioDeviceCallback(this.audioDeviceCallback);
        }
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null) {
                audioRecord.stop();
            }
        } catch (Exception unused) {
        }
        try {
            AudioRecord audioRecord2 = this.audioRecord;
            if (audioRecord2 != null) {
                audioRecord2.release();
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error releasing AudioRecord: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
        this.audioRecord = null;
        this.file = null;
        this.finalFileName = null;
        Channel<byte[]> channel = this._audioChunkChannel;
        if (channel != null) {
            channel.mo12713k(null);
        }
        this._audioChunkChannel = null;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Cleanup completed after startRecording failure");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final DrainResult drainRemainingAudio(AudioRecord recorder, byte[] data, FileOutputStream os, HeadSilenceTracker head, long budgetMs, Channel<byte[]> chunkChannel) {
        long j;
        long elapsedRealtime = SystemClock.elapsedRealtime() + budgetMs;
        long j2 = 0;
        long j3 = 0;
        Long l = null;
        while (true) {
            if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                j = 0;
                break;
            }
            try {
                j = 0;
            } catch (Exception e) {
                e = e;
                j = 0;
            }
            try {
                int read = recorder.read(data, 0, this.bufferSizeInBytes, 1);
                if (read <= 0) {
                    break;
                }
                l = Long.valueOf(SystemClock.elapsedRealtime());
                head.observe(data, read);
                try {
                    os.write(data, 0, read);
                    long j4 = read;
                    j2 += j4;
                    ChannelResult m15429a = chunkChannel != null ? ChannelResult.m15429a(chunkChannel.mo12711d(Arrays.copyOf(data, read))) : null;
                    if (m15429a != null && (m15429a.f28729a instanceof ChannelResult.Failed)) {
                        j3 += j4;
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Drained tail chunk did not reach the stream (channel closed or full)", (Throwable) null, 4, (Object) null);
                    }
                } catch (IOException e2) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error writing drained audio tail: ", e2.getMessage()), (Throwable) null, 4, (Object) null);
                }
            } catch (Exception e3) {
                e = e3;
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error draining audio tail: ", e.getMessage()), (Throwable) null, 4, (Object) null);
                if (j2 > j) {
                }
                return new DrainResult(j2, j3, l);
            }
        }
        if (j2 > j) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Drained " + j2 + " bytes of audio tail after stop");
        }
        return new DrainResult(j2, j3, l);
    }

    private final boolean isStorageFullError(IOException e) {
        String message = e.getMessage();
        if (message != null) {
            String lowerCase = message.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (StringsKt.m15161F(lowerCase, "no space left", false) || StringsKt.m15161F(lowerCase, "enospc", false) || StringsKt.m15161F(lowerCase, "disk full", false) || StringsKt.m15161F(lowerCase, "storage full", false)) {
                return true;
            }
        }
        return false;
    }

    private final float meterValue(byte[] buffer, int bytesRead) {
        if (bytesRead <= 0) {
            return 0.0f;
        }
        int i = bytesRead / 2;
        ByteBuffer order = ByteBuffer.wrap(buffer, 0, bytesRead).order(ByteOrder.LITTLE_ENDIAN);
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            double d2 = order.getShort() / 32767.0d;
            d += d2 * d2;
        }
        double log10 = Math.log10(Math.sqrt(d / i) + 1.0E-9d) * 20.0d;
        if (log10 < this.backgroundAudioLevelDB) {
            this.backgroundAudioLevelDB = (float) Math.max(this.noiseFloorDB, log10);
        }
        return Math.max(0.0f, Math.min(1.0f, (float) ((log10 - this.backgroundAudioLevelDB) / this.targetSNR)));
    }

    private final void resetLocked() {
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Performing full recorder reset");
        this.audioRecord = null;
        this.recordingThread = null;
        this.isRecording = false;
        this.file = null;
        this.finalFileName = null;
        Channel<byte[]> channel = this._audioChunkChannel;
        if (channel != null) {
            channel.mo12713k(null);
        }
        this._audioChunkChannel = null;
        this.levelCalculationCounter = 0;
        this.consecutiveZeroReads = 0;
        this.backgroundAudioLevelDB = 0.0f;
        this._levelStateFlow.setValue(Float.valueOf(0.0f));
        this.needsReset = false;
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            audioManager.unregisterAudioDeviceCallback(this.audioDeviceCallback);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Full recorder reset completed");
    }

    private final void stampStopRequested(long atMs) {
        RecordingStats copy;
        RecordingStats recordingStats = this.lastRecordingStats;
        if (recordingStats != null && recordingStats.getStopRequestedAtMs() == null) {
            copy = recordingStats.copy((r32 & 1) != 0 ? recordingStats.armTag : null, (r32 & 2) != 0 ? recordingStats.tailDroppedBytes : 0, (r32 & 4) != 0 ? recordingStats.recordedBytes : 0L, (r32 & 8) != 0 ? recordingStats.unsentBytes : 0L, (r32 & 16) != 0 ? recordingStats.postStopQueuedBytes : 0L, (r32 & 32) != 0 ? recordingStats.headSilenceMs : 0L, (r32 & 64) != 0 ? recordingStats.micLiveAtMs : 0L, (r32 & 128) != 0 ? recordingStats.lastAudioAtMs : 0L, (r32 & y13.f42929j) != 0 ? recordingStats.stopRequestedAtMs : Long.valueOf(atMs));
            this.lastRecordingStats = copy;
        }
    }

    public static /* synthetic */ boolean startRecording$default(VoiceRecorder voiceRecorder, Context context, DictationReliabilitySnapshot dictationReliabilitySnapshot, int i, Object obj) {
        if ((i & 2) != 0) {
            dictationReliabilitySnapshot = DictationReliabilitySnapshot.INSTANCE.getUNRESOLVED();
        }
        return voiceRecorder.startRecording(context, dictationReliabilitySnapshot);
    }

    public static /* synthetic */ RecordingOwnership startRecordingOwned$default(VoiceRecorder voiceRecorder, Context context, DictationReliabilitySnapshot dictationReliabilitySnapshot, int i, Object obj) {
        if ((i & 2) != 0) {
            dictationReliabilitySnapshot = DictationReliabilitySnapshot.INSTANCE.getUNRESOLVED();
        }
        return voiceRecorder.startRecordingOwned(context, dictationReliabilitySnapshot);
    }

    public static /* synthetic */ File stopRecording$default(VoiceRecorder voiceRecorder, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        return voiceRecorder.stopRecording(l);
    }

    private final void updateWavHeader(File outputFile, long totalAudioLen) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(outputFile, "rw");
            randomAccessFile.seek(4L);
            ByteBuffer allocate = ByteBuffer.allocate(4);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            randomAccessFile.write(allocate.order(byteOrder).putInt((int) (36 + totalAudioLen)).array());
            randomAccessFile.seek(40L);
            randomAccessFile.write(ByteBuffer.allocate(4).order(byteOrder).putInt((int) totalAudioLen).array());
            randomAccessFile.close();
        } catch (IOException e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error updating WAV header: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(23:0|1|(2:2|3)|(3:5|6|7)|(5:11|12|(11:14|15|16|17|18|19|20|(2:328|329)|(1:25)|(2:296|(3:315|316|(2:318|(2:320|321)(1:322))(1:323))(18:298|(3:311|312|(1:314))(2:300|(2:305|(1:307))(1:309))|308|(3:176|177|(33:179|180|(1:182)(1:257)|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|(1:199)|201|202|203|204|205|206|207|(1:209)|210|211|(1:213)|215|(1:217)|(3:219|91|92)(1:220)))|263|202|203|204|205|206|207|(0)|210|211|(0)|215|(0)|(0)(0)))(13:29|(2:31|32)(1:295)|33|(6:278|279|280|281|282|(1:284))(1:35)|36|37|38|39|40|41|(2:147|148)(1:43)|(4:45|46|47|(1:49))(1:146)|(4:51|52|53|(2:56|57))(1:138))|58)(1:377)|8|9)|384|378|353|(3:176|177|(0))|263|202|203|204|205|206|207|(0)|210|211|(0)|215|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x040d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x040e, code lost:
    
        com.wispr.util.FlowLoggerKt.loge$default(com.wispr.util.KotlinExtensionKt.tag(r53), p000.db0.m9159i(r16, r0.getMessage()), (java.lang.Throwable) r12, r9, (java.lang.Object) r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03e5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03e6, code lost:
    
        com.wispr.util.FlowLoggerKt.loge$default(com.wispr.util.KotlinExtensionKt.tag(r53), p000.db0.m9159i("Error releasing AudioRecord on recording thread: ", r0.getMessage()), (java.lang.Throwable) r12, r9, (java.lang.Object) r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03d1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03d2, code lost:
    
        com.wispr.util.FlowLoggerKt.loge$default(com.wispr.util.KotlinExtensionKt.tag(r53), p000.db0.m9159i("Error stopping AudioRecord on recording thread: ", r0.getMessage()), (java.lang.Throwable) r12, r9, (java.lang.Object) r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05cc A[Catch: IOException -> 0x05c6, TRY_LEAVE, TryCatch #42 {IOException -> 0x05c6, blocks: (B:131:0x05c2, B:118:0x05cc), top: B:130:0x05c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02e0 A[Catch: all -> 0x03af, IOException -> 0x03b7, TRY_LEAVE, TryCatch #58 {IOException -> 0x03b7, all -> 0x03af, blocks: (B:177:0x02da, B:179:0x02e0), top: B:176:0x02da }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0407 A[Catch: IOException -> 0x040d, TRY_LEAVE, TryCatch #19 {IOException -> 0x040d, blocks: (B:211:0x0400, B:213:0x0407), top: B:210:0x0400 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0584 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0539 A[Catch: IOException -> 0x0533, TRY_LEAVE, TryCatch #36 {IOException -> 0x0533, blocks: (B:96:0x052f, B:81:0x0539), top: B:95:0x052f }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x052f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.Object, java.lang.String, java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeAudioDataToFile(File outputFile, AudioRecord recorder, long generation, Channel<byte[]> sessionChunkChannel, DictationReliabilitySnapshot reliability, long micLiveAtMs) {
        HeadSilenceTracker headSilenceTracker;
        long j;
        File file;
        String str;
        long j2;
        boolean z;
        int i;
        FileOutputStream fileOutputStream;
        boolean z2;
        long j3;
        long j4;
        Throwable th;
        int i2;
        Throwable th2;
        StorageError.StorageFull storageFull;
        MutableSharedFlow<StorageError> mutableSharedFlow;
        int i3;
        Throwable th3;
        FileOutputStream m13408j;
        long j5;
        long j6;
        AudioRecord audioRecord;
        boolean z3;
        int i4;
        Object obj;
        boolean z4;
        int i5;
        int i6;
        String str2;
        ?? r12;
        long j7;
        long j8;
        long j9;
        Object obj2;
        long j10;
        DrainResult drainRemainingAudio;
        boolean z5;
        int read;
        boolean z6;
        ChannelResult m15429a;
        Float valueOf = Float.valueOf(0.0f);
        byte[] bArr = new byte[this.bufferSizeInBytes];
        boolean isEnabled = reliability.isEnabled();
        HeadSilenceTracker headSilenceTracker2 = new HeadSilenceTracker(this.sampleRate);
        long j11 = 0;
        boolean z7 = true;
        try {
            m13408j = AbstractC2843a.m13408j(new FileOutputStream(outputFile), outputFile);
        } catch (IOException e) {
            e = e;
            headSilenceTracker = headSilenceTracker2;
            j = 0;
            file = outputFile;
            str = "Error closing output stream: ";
            z2 = false;
            j2 = micLiveAtMs;
            i = 0;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            headSilenceTracker = headSilenceTracker2;
            j = 0;
            file = outputFile;
            str = "Error closing output stream: ";
            j2 = micLiveAtMs;
            z = false;
            i = 0;
            fileOutputStream = null;
        }
        try {
            writeWavHeader(m13408j, 0L);
            j2 = micLiveAtMs;
            j5 = 0;
            j6 = 0;
            j4 = 0;
            i = 0;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = m13408j;
            headSilenceTracker = headSilenceTracker2;
            j = 0;
            file = outputFile;
            str = "Error closing output stream: ";
            z2 = false;
            j2 = micLiveAtMs;
            i = 0;
            j3 = 0;
            j4 = 0;
            try {
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                if (isStorageFullError(e)) {
                }
                try {
                    recorder.stop();
                    i3 = 4;
                    th3 = null;
                } catch (Exception e3) {
                    i3 = 4;
                    th3 = null;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error stopping AudioRecord on recording thread: ", e3.getMessage()), (Throwable) null, 4, (Object) null);
                }
                try {
                    recorder.release();
                } catch (Exception e4) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error releasing AudioRecord on recording thread: ", e4.getMessage()), th3, i3, (Object) th3);
                }
                if (writeAudioDataToFile$ownsSession(this, generation)) {
                }
                if (fileOutputStream != null) {
                }
                if (j11 > j) {
                }
                if (this.recordingGeneration.get() == generation) {
                }
                if (z2) {
                }
            } catch (Throwable th5) {
                th = th5;
                z = z2;
                th = th;
                try {
                    recorder.stop();
                    i2 = 4;
                    th2 = null;
                } catch (Exception e5) {
                    i2 = 4;
                    th2 = null;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error stopping AudioRecord on recording thread: ", e5.getMessage()), (Throwable) null, 4, (Object) null);
                }
                try {
                    recorder.release();
                } catch (Exception e6) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Error releasing AudioRecord on recording thread: ", e6.getMessage()), th2, i2, (Object) th2);
                }
                if (writeAudioDataToFile$ownsSession(this, generation)) {
                }
                if (fileOutputStream != null) {
                }
                if (j11 > j) {
                }
                if (this.recordingGeneration.get() == generation) {
                }
                if (!z) {
                }
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = m13408j;
            headSilenceTracker = headSilenceTracker2;
            j = 0;
            file = outputFile;
            str = "Error closing output stream: ";
            j2 = micLiveAtMs;
            z = false;
            i = 0;
            j3 = 0;
            j4 = 0;
            th = th;
            recorder.stop();
            i2 = 4;
            th2 = null;
            recorder.release();
            if (writeAudioDataToFile$ownsSession(this, generation)) {
            }
            if (fileOutputStream != null) {
            }
            if (j11 > j) {
            }
            if (this.recordingGeneration.get() == generation) {
            }
            if (!z) {
            }
        }
        while (this.isRecording) {
            try {
                try {
                } catch (IOException e7) {
                    e = e7;
                    fileOutputStream = m13408j;
                    headSilenceTracker = headSilenceTracker2;
                    z5 = z7;
                    z2 = false;
                } catch (Throwable th7) {
                    th = th7;
                    fileOutputStream = m13408j;
                    headSilenceTracker = headSilenceTracker2;
                    z2 = false;
                }
            } catch (IOException e8) {
                e = e8;
                fileOutputStream = m13408j;
                headSilenceTracker = headSilenceTracker2;
                j = j11;
                file = outputFile;
                str = "Error closing output stream: ";
                z2 = false;
                j11 = j5;
                j3 = j6;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = m13408j;
                headSilenceTracker = headSilenceTracker2;
                j = j11;
                file = outputFile;
                str = "Error closing output stream: ";
                z = false;
                j11 = j5;
            }
            if (!writeAudioDataToFile$ownsSession(this, generation)) {
                break;
            }
            try {
                audioRecord = recorder;
            } catch (Exception e9) {
                e = e9;
                audioRecord = recorder;
                z3 = isEnabled;
                z2 = false;
            } catch (Throwable th9) {
                th = th9;
            }
            try {
                read = audioRecord.read(bArr, 0, this.bufferSizeInBytes);
                try {
                    z6 = this.isRecording;
                    if (read > 0) {
                        try {
                            j2 = SystemClock.elapsedRealtime();
                        } catch (IOException e10) {
                            e = e10;
                            fileOutputStream = m13408j;
                            headSilenceTracker = headSilenceTracker2;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z2 = false;
                            j = 0;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                            if (isStorageFullError(e)) {
                            }
                            recorder.stop();
                            i3 = 4;
                            th3 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (z2) {
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            fileOutputStream = m13408j;
                            headSilenceTracker = headSilenceTracker2;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z = false;
                            j = 0;
                            recorder.stop();
                            i2 = 4;
                            th2 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (!z) {
                            }
                        }
                    }
                    if (read > 0 && !z6 && !isEnabled) {
                        i += read;
                    }
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = m13408j;
                    headSilenceTracker = headSilenceTracker2;
                } catch (Throwable th11) {
                    th = th11;
                    fileOutputStream = m13408j;
                    headSilenceTracker = headSilenceTracker2;
                    z2 = false;
                    z = z2;
                    file = outputFile;
                    str = "Error closing output stream: ";
                    j11 = j5;
                    j3 = j6;
                    j = 0;
                    th = th;
                    recorder.stop();
                    i2 = 4;
                    th2 = null;
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (j11 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (!z) {
                    }
                }
            } catch (Exception e12) {
                e = e12;
                z3 = isEnabled;
                z2 = false;
                fileOutputStream = m13408j;
                headSilenceTracker = headSilenceTracker2;
                try {
                    i4 = 4;
                    obj = null;
                } catch (IOException e13) {
                    e = e13;
                    z5 = true;
                    i4 = 4;
                    obj = null;
                    file = outputFile;
                    j3 = j6;
                    j = 0;
                    str = "Error closing output stream: ";
                    j11 = j5;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                    if (isStorageFullError(e)) {
                    }
                    recorder.stop();
                    i3 = 4;
                    th3 = null;
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (j11 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (z2) {
                    }
                } catch (Throwable th12) {
                    th = th12;
                    z = z2;
                    file = outputFile;
                    str = "Error closing output stream: ";
                    j11 = j5;
                    j3 = j6;
                    j = 0;
                    th = th;
                    recorder.stop();
                    i2 = 4;
                    th2 = null;
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (j11 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (!z) {
                    }
                }
                try {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error reading audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                        z5 = true;
                        try {
                            this.needsReset = true;
                        } catch (IOException e14) {
                            e = e14;
                            file = outputFile;
                            j3 = j6;
                            j = 0;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                            if (isStorageFullError(e)) {
                            }
                            recorder.stop();
                            i3 = 4;
                            th3 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (z2) {
                            }
                        }
                    }
                    z4 = z2;
                    i5 = i;
                    if (z3) {
                    }
                    i6 = i4;
                    str2 = "Error closing output stream: ";
                    j = 0;
                    r12 = obj;
                    j7 = j5;
                    j8 = j6;
                    j9 = j4;
                    long j12 = j2;
                    recorder.stop();
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    fileOutputStream.close();
                    if (j7 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (z4) {
                    }
                } catch (IOException e15) {
                    e = e15;
                    z5 = true;
                } catch (Throwable th13) {
                    th = th13;
                    z = z2;
                    file = outputFile;
                    str = "Error closing output stream: ";
                    j11 = j5;
                    j3 = j6;
                    j = 0;
                    th = th;
                    recorder.stop();
                    i2 = 4;
                    th2 = null;
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (j11 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (!z) {
                    }
                }
            } catch (Throwable th14) {
                th = th14;
                fileOutputStream = m13408j;
                headSilenceTracker = headSilenceTracker2;
                z2 = false;
            }
            if (read <= 0 || !(z6 || isEnabled)) {
                z3 = isEnabled;
                fileOutputStream = m13408j;
                headSilenceTracker = headSilenceTracker2;
                z2 = false;
                if (read == 0) {
                    try {
                        try {
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                                int i7 = this.consecutiveZeroReads + 1;
                                this.consecutiveZeroReads = i7;
                                if (i7 == 50) {
                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Detected " + this.consecutiveZeroReads + " consecutive zero-byte reads — mic may be interrupted", (Throwable) null, 4, (Object) null);
                                }
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            z = z2;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            j = 0;
                            th = th;
                            recorder.stop();
                            i2 = 4;
                            th2 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                                this._levelStateFlow.setValue(valueOf);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e16) {
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i(str, e16.getMessage()), (Throwable) null, 4, (Object) null);
                                    if (this.recordingGeneration.get() == generation) {
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            if (j11 > j) {
                                updateWavHeader(file, j11);
                            }
                            if (this.recordingGeneration.get() == generation) {
                                this.lastRecordingStats = new RecordingStats(reliability.getArmTag(), i, j11, j3, j4, headSilenceTracker.silenceMs(), micLiveAtMs, j2, null, y13.f42929j, null);
                            }
                            if (!z) {
                                throw th;
                            }
                            this._storageErrorFlow.mo15489b(new StorageError.StorageFull(null, 1, false ? 1 : 0));
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        file = outputFile;
                        str = "Error closing output stream: ";
                        j11 = j5;
                        j3 = j6;
                        j = 0;
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                        if (isStorageFullError(e)) {
                        }
                        recorder.stop();
                        i3 = 4;
                        th3 = null;
                        recorder.release();
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (j11 > j) {
                        }
                        if (this.recordingGeneration.get() == generation) {
                        }
                        if (z2) {
                        }
                    }
                } else {
                    if (read == -3) {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "AudioRecord invalid operation", (Throwable) null, 4, (Object) null);
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                            this.needsReset = true;
                        }
                    } else if (read == -2 || read == -6) {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "AudioRecord error: " + read, (Throwable) null, 4, (Object) null);
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                            this.needsReset = true;
                        }
                    }
                    z4 = false;
                    i5 = i;
                    i4 = 4;
                    obj = null;
                    if (z3 && !z4) {
                        try {
                        } catch (IOException e18) {
                            e = e18;
                            str2 = "Error closing output stream: ";
                            j = 0;
                        } catch (Throwable th16) {
                            th = th16;
                            str2 = "Error closing output stream: ";
                            j = 0;
                        }
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                            long tailDrainBudgetMs = reliability.getConfig().getTailDrainBudgetMs();
                            AudioRecord audioRecord2 = audioRecord;
                            if (tailDrainBudgetMs > 1000) {
                                str2 = "Error closing output stream: ";
                                obj2 = obj;
                                j10 = 1000;
                            } else {
                                obj2 = obj;
                                j10 = tailDrainBudgetMs;
                                str2 = "Error closing output stream: ";
                            }
                            i6 = i4;
                            HeadSilenceTracker headSilenceTracker3 = headSilenceTracker;
                            FileOutputStream fileOutputStream2 = fileOutputStream;
                            j = 0;
                            try {
                                drainRemainingAudio = drainRemainingAudio(audioRecord2, bArr, fileOutputStream2, headSilenceTracker3, j10, sessionChunkChannel);
                                fileOutputStream = fileOutputStream2;
                                headSilenceTracker = headSilenceTracker3;
                            } catch (IOException e19) {
                                e = e19;
                                fileOutputStream = fileOutputStream2;
                                headSilenceTracker = headSilenceTracker3;
                            } catch (Throwable th17) {
                                th = th17;
                                fileOutputStream = fileOutputStream2;
                                headSilenceTracker = headSilenceTracker3;
                            }
                            try {
                                long drained = (drainRemainingAudio.getDrained() - drainRemainingAudio.getUnsent()) + j4;
                                try {
                                    j7 = j5 + drainRemainingAudio.getDrained();
                                } catch (IOException e20) {
                                    e = e20;
                                    file = outputFile;
                                    j4 = drained;
                                    str = str2;
                                    z2 = z4;
                                    j11 = j5;
                                    j3 = j6;
                                    i = i5;
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                    if (isStorageFullError(e)) {
                                    }
                                    recorder.stop();
                                    i3 = 4;
                                    th3 = null;
                                    recorder.release();
                                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    if (j11 > j) {
                                    }
                                    if (this.recordingGeneration.get() == generation) {
                                    }
                                    if (z2) {
                                    }
                                } catch (Throwable th18) {
                                    file = outputFile;
                                    th = th18;
                                    j4 = drained;
                                    str = str2;
                                    z = z4;
                                    j11 = j5;
                                    j3 = j6;
                                    i = i5;
                                    recorder.stop();
                                    i2 = 4;
                                    th2 = null;
                                    recorder.release();
                                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    if (j11 > j) {
                                    }
                                    if (this.recordingGeneration.get() == generation) {
                                    }
                                    if (!z) {
                                    }
                                }
                                try {
                                    long unsent = j6 + drainRemainingAudio.getUnsent();
                                    try {
                                        Long lastAudioAtMs = drainRemainingAudio.getLastAudioAtMs();
                                        if (lastAudioAtMs != null) {
                                            j2 = lastAudioAtMs.longValue();
                                        }
                                        j8 = unsent;
                                        j9 = drained;
                                        r12 = obj2;
                                        long j122 = j2;
                                        recorder.stop();
                                        recorder.release();
                                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                                            this._levelStateFlow.setValue(valueOf);
                                        }
                                        fileOutputStream.close();
                                        if (j7 > j) {
                                            updateWavHeader(outputFile, j7);
                                        }
                                        if (this.recordingGeneration.get() == generation) {
                                            this.lastRecordingStats = new RecordingStats(reliability.getArmTag(), i5, j7, j8, j9, headSilenceTracker.silenceMs(), micLiveAtMs, j122, null, y13.f42929j, null);
                                        }
                                    } catch (IOException e21) {
                                        e = e21;
                                        j4 = drained;
                                        i = i5;
                                        j11 = j7;
                                        z2 = z4;
                                        j3 = unsent;
                                        str = str2;
                                        file = outputFile;
                                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                        if (isStorageFullError(e)) {
                                        }
                                        recorder.stop();
                                        i3 = 4;
                                        th3 = null;
                                        recorder.release();
                                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                                        }
                                        if (fileOutputStream != null) {
                                        }
                                        if (j11 > j) {
                                        }
                                        if (this.recordingGeneration.get() == generation) {
                                        }
                                        if (z2) {
                                        }
                                    } catch (Throwable th19) {
                                        j4 = drained;
                                        i = i5;
                                        j11 = j7;
                                        z = z4;
                                        th = th19;
                                        j3 = unsent;
                                        str = str2;
                                        file = outputFile;
                                        recorder.stop();
                                        i2 = 4;
                                        th2 = null;
                                        recorder.release();
                                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                                        }
                                        if (fileOutputStream != null) {
                                        }
                                        if (j11 > j) {
                                        }
                                        if (this.recordingGeneration.get() == generation) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                } catch (IOException e22) {
                                    e = e22;
                                    file = outputFile;
                                    j4 = drained;
                                    str = str2;
                                    i = i5;
                                    j11 = j7;
                                    z2 = z4;
                                    j3 = j6;
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                    if (isStorageFullError(e)) {
                                    }
                                    recorder.stop();
                                    i3 = 4;
                                    th3 = null;
                                    recorder.release();
                                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    if (j11 > j) {
                                    }
                                    if (this.recordingGeneration.get() == generation) {
                                    }
                                    if (z2) {
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                    file = outputFile;
                                    j4 = drained;
                                    str = str2;
                                    i = i5;
                                    j11 = j7;
                                    z = z4;
                                    j3 = j6;
                                    th = th;
                                    recorder.stop();
                                    i2 = 4;
                                    th2 = null;
                                    recorder.release();
                                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    if (j11 > j) {
                                    }
                                    if (this.recordingGeneration.get() == generation) {
                                    }
                                    if (!z) {
                                    }
                                }
                            } catch (IOException e23) {
                                e = e23;
                                file = outputFile;
                                str = str2;
                                z2 = z4;
                                j11 = j5;
                                j3 = j6;
                                i = i5;
                                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                if (isStorageFullError(e)) {
                                }
                                recorder.stop();
                                i3 = 4;
                                th3 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (z2) {
                                }
                            } catch (Throwable th21) {
                                th = th21;
                                file = outputFile;
                                th = th;
                                str = str2;
                                z = z4;
                                j11 = j5;
                                j3 = j6;
                                i = i5;
                                recorder.stop();
                                i2 = 4;
                                th2 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (!z) {
                                }
                            }
                            if (z4) {
                                return;
                            }
                            mutableSharedFlow = this._storageErrorFlow;
                            storageFull = new StorageError.StorageFull(r12, 1, r12);
                            mutableSharedFlow.mo15489b(storageFull);
                            return;
                        }
                    }
                    i6 = i4;
                    str2 = "Error closing output stream: ";
                    j = 0;
                    r12 = obj;
                    j7 = j5;
                    j8 = j6;
                    j9 = j4;
                    long j1222 = j2;
                    recorder.stop();
                    recorder.release();
                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                    }
                    fileOutputStream.close();
                    if (j7 > j) {
                    }
                    if (this.recordingGeneration.get() == generation) {
                    }
                    if (z4) {
                    }
                }
            } else {
                if (writeAudioDataToFile$ownsSession(this, generation)) {
                    z3 = isEnabled;
                    this.consecutiveZeroReads = 0;
                } else {
                    z3 = isEnabled;
                }
                headSilenceTracker2.observe(bArr, read);
                if (writeAudioDataToFile$ownsSession(this, generation)) {
                    try {
                        int i8 = this.levelCalculationCounter + 1;
                        this.levelCalculationCounter = i8;
                        headSilenceTracker = headSilenceTracker2;
                        try {
                            if (i8 >= this.levelCalculationInterval) {
                                this._levelStateFlow.setValue(Float.valueOf(meterValue(bArr, read)));
                                this.levelCalculationCounter = 0;
                            }
                        } catch (IOException e24) {
                            e = e24;
                            fileOutputStream = m13408j;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z2 = false;
                            j = 0;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                            if (isStorageFullError(e)) {
                            }
                            recorder.stop();
                            i3 = 4;
                            th3 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (z2) {
                            }
                        } catch (Throwable th22) {
                            th = th22;
                            th = th;
                            fileOutputStream = m13408j;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z = false;
                            j = 0;
                            recorder.stop();
                            i2 = 4;
                            th2 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (!z) {
                            }
                        }
                    } catch (IOException e25) {
                        e = e25;
                        headSilenceTracker = headSilenceTracker2;
                    } catch (Throwable th23) {
                        th = th23;
                        headSilenceTracker = headSilenceTracker2;
                    }
                } else {
                    headSilenceTracker = headSilenceTracker2;
                }
                try {
                    m13408j.write(bArr, 0, read);
                    FileOutputStream fileOutputStream3 = m13408j;
                    long j13 = read;
                    j5 += j13;
                    try {
                        byte[] copyOf = Arrays.copyOf(bArr, read);
                        if (sessionChunkChannel != null) {
                            try {
                                m15429a = ChannelResult.m15429a(sessionChunkChannel.mo12711d(copyOf));
                            } catch (IOException e26) {
                                e = e26;
                                fileOutputStream = fileOutputStream3;
                                file = outputFile;
                                str = "Error closing output stream: ";
                                j11 = j5;
                                j3 = j6;
                                z2 = false;
                                j = 0;
                                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                if (isStorageFullError(e)) {
                                }
                                recorder.stop();
                                i3 = 4;
                                th3 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (z2) {
                                }
                            } catch (Throwable th24) {
                                th = th24;
                                fileOutputStream = fileOutputStream3;
                                file = outputFile;
                                str = "Error closing output stream: ";
                                j11 = j5;
                                j3 = j6;
                                z = false;
                                j = 0;
                                th = th;
                                recorder.stop();
                                i2 = 4;
                                th2 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (!z) {
                                }
                            }
                        } else {
                            m15429a = null;
                        }
                        if (m15429a != null) {
                            fileOutputStream = fileOutputStream3;
                            try {
                                try {
                                    if (m15429a.f28729a instanceof ChannelResult.Failed) {
                                        j6 += j13;
                                    }
                                } catch (IOException e27) {
                                    e = e27;
                                    file = outputFile;
                                    str = "Error closing output stream: ";
                                    j11 = j5;
                                    j3 = j6;
                                    z2 = false;
                                    j = 0;
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                    if (isStorageFullError(e)) {
                                        z2 = true;
                                    }
                                    recorder.stop();
                                    i3 = 4;
                                    th3 = null;
                                    recorder.release();
                                    if (writeAudioDataToFile$ownsSession(this, generation)) {
                                        this._levelStateFlow.setValue(valueOf);
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException e28) {
                                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i(str, e28.getMessage()), (Throwable) null, 4, (Object) null);
                                            if (this.recordingGeneration.get() == generation) {
                                            }
                                            if (z2) {
                                            }
                                        }
                                    }
                                    if (j11 > j) {
                                        updateWavHeader(file, j11);
                                    }
                                    if (this.recordingGeneration.get() == generation) {
                                        this.lastRecordingStats = new RecordingStats(reliability.getArmTag(), i, j11, j3, j4, headSilenceTracker.silenceMs(), micLiveAtMs, j2, null, y13.f42929j, null);
                                    }
                                    if (z2) {
                                        return;
                                    }
                                    mutableSharedFlow = this._storageErrorFlow;
                                    storageFull = new StorageError.StorageFull(null, 1, false ? 1 : 0);
                                    mutableSharedFlow.mo15489b(storageFull);
                                    return;
                                }
                            } catch (Throwable th25) {
                                th = th25;
                                th = th;
                                file = outputFile;
                                str = "Error closing output stream: ";
                                j11 = j5;
                                j3 = j6;
                                z = false;
                                j = 0;
                                recorder.stop();
                                i2 = 4;
                                th2 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (!z) {
                                }
                            }
                        } else {
                            fileOutputStream = fileOutputStream3;
                        }
                        if (m15429a != null) {
                            try {
                                if ((!(m15429a.f28729a instanceof ChannelResult.Failed)) == z7 && !z6) {
                                    j4 += j13;
                                }
                            } catch (IOException e29) {
                                e = e29;
                                file = outputFile;
                                str = "Error closing output stream: ";
                                j11 = j5;
                                j3 = j6;
                                z2 = false;
                                j = 0;
                                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                                if (isStorageFullError(e)) {
                                }
                                recorder.stop();
                                i3 = 4;
                                th3 = null;
                                recorder.release();
                                if (writeAudioDataToFile$ownsSession(this, generation)) {
                                }
                                if (fileOutputStream != null) {
                                }
                                if (j11 > j) {
                                }
                                if (this.recordingGeneration.get() == generation) {
                                }
                                if (z2) {
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (IOException e30) {
                        e = e30;
                        fileOutputStream = fileOutputStream3;
                    } catch (Throwable th26) {
                        th = th26;
                        fileOutputStream = fileOutputStream3;
                    }
                } catch (IOException e31) {
                    fileOutputStream = m13408j;
                    try {
                        if (!isStorageFullError(e31)) {
                            throw e31;
                        }
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Storage full during recording: " + e31.getMessage(), (Throwable) null, 4, (Object) null);
                        try {
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                                this.isRecording = false;
                            }
                            i5 = i;
                            i4 = 4;
                            obj = null;
                            z4 = true;
                        } catch (IOException e32) {
                            e = e32;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z2 = true;
                            j = 0;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                            if (isStorageFullError(e)) {
                            }
                            recorder.stop();
                            i3 = 4;
                            th3 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (z2) {
                            }
                        } catch (Throwable th27) {
                            th = th27;
                            file = outputFile;
                            str = "Error closing output stream: ";
                            j11 = j5;
                            j3 = j6;
                            z = true;
                            j = 0;
                            recorder.stop();
                            i2 = 4;
                            th2 = null;
                            recorder.release();
                            if (writeAudioDataToFile$ownsSession(this, generation)) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (j11 > j) {
                            }
                            if (this.recordingGeneration.get() == generation) {
                            }
                            if (!z) {
                            }
                        }
                    } catch (IOException e33) {
                        e = e33;
                        z2 = false;
                        file = outputFile;
                        str = "Error closing output stream: ";
                        j11 = j5;
                        j3 = j6;
                        j = 0;
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error writing audio data: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                        if (isStorageFullError(e)) {
                        }
                        recorder.stop();
                        i3 = 4;
                        th3 = null;
                        recorder.release();
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (j11 > j) {
                        }
                        if (this.recordingGeneration.get() == generation) {
                        }
                        if (z2) {
                        }
                    } catch (Throwable th28) {
                        th = th28;
                        z2 = false;
                        z = z2;
                        file = outputFile;
                        str = "Error closing output stream: ";
                        j11 = j5;
                        j3 = j6;
                        j = 0;
                        th = th;
                        recorder.stop();
                        i2 = 4;
                        th2 = null;
                        recorder.release();
                        if (writeAudioDataToFile$ownsSession(this, generation)) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (j11 > j) {
                        }
                        if (this.recordingGeneration.get() == generation) {
                        }
                        if (!z) {
                        }
                    }
                } catch (Throwable th29) {
                    th = th29;
                    fileOutputStream = m13408j;
                }
            }
            isEnabled = z3;
            headSilenceTracker2 = headSilenceTracker;
            m13408j = fileOutputStream;
            j11 = 0;
            z7 = true;
        }
        audioRecord = recorder;
        z3 = isEnabled;
        fileOutputStream = m13408j;
        headSilenceTracker = headSilenceTracker2;
        z2 = false;
        i4 = 4;
        obj = null;
        z4 = z2;
        i5 = i;
        if (z3) {
            if (writeAudioDataToFile$ownsSession(this, generation)) {
            }
        }
        i6 = i4;
        str2 = "Error closing output stream: ";
        j = 0;
        r12 = obj;
        j7 = j5;
        j8 = j6;
        j9 = j4;
        long j12222 = j2;
        recorder.stop();
        recorder.release();
        if (writeAudioDataToFile$ownsSession(this, generation)) {
        }
        fileOutputStream.close();
        if (j7 > j) {
        }
        if (this.recordingGeneration.get() == generation) {
        }
        if (z4) {
        }
    }

    private static final boolean writeAudioDataToFile$ownsSession(VoiceRecorder voiceRecorder, long j) {
        return voiceRecorder.recordingGeneration.get() == j;
    }

    private final void writeWavHeader(FileOutputStream out, long totalAudioLen) {
        int i = this.sampleRate;
        ByteBuffer order = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(1179011410);
        order.putInt((int) (36 + totalAudioLen));
        order.putInt(1163280727);
        order.putInt(544501094);
        order.putInt(16);
        order.putShort((short) 1);
        order.putShort((short) 1);
        order.putInt(i);
        order.putInt((i * 16) / 8);
        order.putShort((short) 2);
        order.putShort((short) 16);
        order.putInt(1635017060);
        order.putInt((int) totalAudioLen);
        out.write(order.array(), 0, 44);
    }

    public final Flow<byte[]> getAudioChunkFlow() {
        Channel<byte[]> channel = this._audioChunkChannel;
        if (channel != null) {
            return FlowKt.m15452D(channel);
        }
        return null;
    }

    public final SharedFlow<AudioRouteChangeEvent> getAudioRouteChangeFlow() {
        return this.audioRouteChangeFlow;
    }

    public final String getCurrentRecordingFilePath() {
        File file = this.file;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final long getCurrentRecordingGeneration() {
        return this.recordingGeneration.get();
    }

    public final RecordingStats getLastRecordingStats() {
        return this.lastRecordingStats;
    }

    /* renamed from: getLatchedReliability, reason: from getter */
    public final DictationReliabilitySnapshot getReliabilitySnapshot() {
        return this.reliabilitySnapshot;
    }

    public final StateFlow<Float> getLevelStateFlow() {
        return this.levelStateFlow;
    }

    public final SharedFlow<StorageError> getStorageErrorFlow() {
        return this.storageErrorFlow;
    }

    /* renamed from: isRecording, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public final void setRecording(boolean z) {
        this.isRecording = z;
    }

    public final boolean startRecording(Context context, DictationReliabilitySnapshot reliability) {
        context.getClass();
        reliability.getClass();
        return startRecordingOwned(context, reliability) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public final RecordingOwnership startRecordingOwned(Context context, final DictationReliabilitySnapshot reliability) {
        ReentrantLock reentrantLock;
        ?? r14;
        ?? r142;
        RecordingOwnership recordingOwnership;
        final AudioRecord audioRecord;
        final long elapsedRealtime;
        final Channel<byte[]> channel;
        context.getClass();
        reliability.getClass();
        ReentrantLock reentrantLock2 = this.recordingMutex;
        reentrantLock2.lock();
        try {
            RecordingOwnership recordingOwnership2 = null;
            if (this.needsReset) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Performing deferred reset before starting new recording", (Throwable) null, 4, (Object) null);
                resetLocked();
            }
            long currentTimeMillis = System.currentTimeMillis();
            AudioStorageManager.FileResult nextFile = this.storageManager.getNextFile(context);
            Objects.checkIndex(0, 3);
            char c = nextFile == null ? (char) 65535 : nextFile instanceof AudioStorageManager.FileResult.Success ? (char) 0 : nextFile instanceof AudioStorageManager.FileResult.Error ? (char) 1 : (char) 65534;
            if (c == 0) {
                final File file = ((AudioStorageManager.FileResult.Success) nextFile).getFile();
                String finalName = ((AudioStorageManager.FileResult.Success) nextFile).getFinalName();
                final long incrementAndGet = this.recordingGeneration.incrementAndGet();
                this._audioChunkChannel = ChannelKt.m15428a(Integer.MAX_VALUE, 6, null);
                this.file = file;
                this.finalFileName = finalName;
                this.consecutiveZeroReads = 0;
                this.reliabilitySnapshot = reliability;
                this.lastRecordingStats = null;
                if (this.audioManager == null) {
                    Object systemService = context.getSystemService("audio");
                    this.audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                }
                try {
                    try {
                        try {
                            audioRecord = new AudioRecord(1, this.sampleRate, this.channelConfig, this.audioFormat, this.bufferSizeInBytes);
                            this.audioRecord = audioRecord;
                            AudioManager audioManager = this.audioManager;
                            if (audioManager != null) {
                                audioManager.registerAudioDeviceCallback(this.audioDeviceCallback, this.mainHandler);
                            }
                            audioRecord.startRecording();
                            elapsedRealtime = SystemClock.elapsedRealtime();
                            this.isRecording = true;
                            channel = this._audioChunkChannel;
                            reentrantLock = reentrantLock2;
                            r14 = 0;
                            r142 = 0;
                        } catch (IllegalArgumentException e) {
                            e = e;
                            reentrantLock = reentrantLock2;
                            r142 = 0;
                        } catch (IllegalStateException e2) {
                            e = e2;
                            reentrantLock = reentrantLock2;
                            r14 = 0;
                        }
                    } catch (Throwable th) {
                        th = th;
                        reentrantLock2.unlock();
                        throw th;
                    }
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    reentrantLock = reentrantLock2;
                    r142 = 0;
                } catch (IllegalStateException e4) {
                    e = e4;
                    reentrantLock = reentrantLock2;
                    r14 = 0;
                }
                try {
                    Thread thread = new Thread(new Runnable() { // from class: oq6
                        @Override // java.lang.Runnable
                        public final void run() {
                            VoiceRecorder.this.writeAudioDataToFile(file, audioRecord, incrementAndGet, channel, reliability, elapsedRealtime);
                        }
                    });
                    this.recordingThread = thread;
                    thread.start();
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (currentTimeMillis2 > 2000) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "startRecording took " + currentTimeMillis2 + "ms (threshold: 2000ms), flagging for reset after next stop", (Throwable) null, 4, (Object) null);
                        this.needsReset = true;
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Recording started in " + currentTimeMillis2 + "ms: " + file.getAbsolutePath());
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    String absolutePath2 = new File(file.getParentFile(), finalName).getAbsolutePath();
                    absolutePath2.getClass();
                    recordingOwnership2 = new RecordingOwnership(incrementAndGet, absolutePath, absolutePath2);
                } catch (IllegalArgumentException e5) {
                    e = e5;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error creating AudioRecord: " + e.getMessage(), (Throwable) r142, 4, (Object) r142);
                    cleanupOnFailureLocked();
                    recordingOwnership = r142;
                    recordingOwnership2 = recordingOwnership;
                    reentrantLock.unlock();
                    return recordingOwnership2;
                } catch (IllegalStateException e6) {
                    e = e6;
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Error starting recording: " + e.getMessage(), (Throwable) r14, 4, (Object) r14);
                    cleanupOnFailureLocked();
                    recordingOwnership = r14;
                    recordingOwnership2 = recordingOwnership;
                    reentrantLock.unlock();
                    return recordingOwnership2;
                }
            } else {
                if (c != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Storage error: " + ((AudioStorageManager.FileResult.Error) nextFile).getStorageError().getMessage(), (Throwable) null, 4, (Object) null);
                this._storageErrorFlow.mo15489b(((AudioStorageManager.FileResult.Error) nextFile).getStorageError());
                reentrantLock = reentrantLock2;
            }
            reentrantLock.unlock();
            return recordingOwnership2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final File stopRecording(Long expectedGeneration) {
        File finalizeTempFile;
        ReentrantLock reentrantLock = this.recordingMutex;
        reentrantLock.lock();
        File file = null;
        if (expectedGeneration != null) {
            try {
                if (this.recordingGeneration.get() != expectedGeneration.longValue()) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "stopRecording skipped: gen " + this.recordingGeneration.get() + " != expected " + expectedGeneration);
                    reentrantLock.unlock();
                    return file;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.isRecording) {
            this.isRecording = false;
            this.levelCalculationCounter = 0;
            AudioManager audioManager = this.audioManager;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback(this.audioDeviceCallback);
            }
            File file2 = this.file;
            String str = this.finalFileName;
            Thread thread = this.recordingThread;
            if (thread != null) {
                thread.join(2000L);
            }
            Thread thread2 = this.recordingThread;
            if (thread2 != null && thread2.isAlive()) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Recording thread did not stop within 2000ms, forcing cleanup", (Throwable) null, 4, (Object) null);
                Thread thread3 = this.recordingThread;
                if (thread3 != null) {
                    thread3.interrupt();
                }
                Thread thread4 = this.recordingThread;
                if (thread4 != null) {
                    thread4.join(500L);
                }
                Thread thread5 = this.recordingThread;
                if (thread5 != null && thread5.isAlive()) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Recording thread still alive after interrupt, abandoning and flagging for reset", (Throwable) null, 4, (Object) null);
                }
                this.needsReset = true;
                Thread thread6 = this.recordingThread;
                if (thread6 != null && thread6.isAlive()) {
                    this.lastRecordingStats = null;
                }
            }
            this.recordingThread = null;
            stampStopRequested(elapsedRealtime);
            this.audioRecord = null;
            Channel<byte[]> channel = this._audioChunkChannel;
            if (channel != null) {
                channel.mo12713k(null);
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Recording stopped and audio channel closed.");
            if (file2 != null) {
                file = (str == null || (finalizeTempFile = this.storageManager.finalizeTempFile(file2, str)) == null) ? file2 : finalizeTempFile;
            }
        } else {
            stampStopRequested(elapsedRealtime);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Recording already stopped");
            file = this.file;
        }
        reentrantLock.unlock();
        return file;
    }
}
