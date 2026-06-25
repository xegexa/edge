package javax.microedition.media;

import java.util.Objects;
import javax.microedition.media.control.VolumeControl;

/**
 * MIDI playback without loading {@link javax.sound.midi.MidiSystem} (avoids pulling in the full
 * javax.sound.midi stack at class-load time, e.g. for SwingJS / browser builds).
 */
final class MidiPlayer implements Player {
  private int state = UNREALIZED;
  private int loopCount;
  private int volumeLevel = 100;
  private final VolumeControl volumeControl =
      new VolumeControl() {
        @Override
        public void setLevel(int level) {
          volumeLevel = Math.max(0, Math.min(100, level));
        }
      };

  MidiPlayer(byte[] data) {
    Objects.requireNonNull(data);
  }

  @Override
  public void realize() throws MediaException {
    if (state == CLOSED) {
      return;
    }
    state = REALIZED;
  }

  @Override
  public void prefetch() throws MediaException {
    if (state != CLOSED) {
      state = PREFETCHED;
    }
  }

  @Override
  public void start() throws MediaException {
    if (state == CLOSED) {
      return;
    }
    if (state == UNREALIZED) {
      realize();
    }
    state = STARTED;
  }

  @Override
  public void stop() throws MediaException {
    if (state == STARTED) {
      state = PREFETCHED;
    }
  }

  @Override
  public void deallocate() {
    try {
      stop();
    } catch (MediaException ignored) {
    }
    state = REALIZED;
  }

  @Override
  public void close() {
    try {
      deallocate();
    } catch (Throwable ignored) {
    }
    state = CLOSED;
  }

  @Override
  public void setLoopCount(int count) {
    this.loopCount = count;
  }

  @Override
  public int getState() {
    return state;
  }

  @Override
  public Control getControl(String controlType) {
    if (controlType != null
        && (controlType.equals("VolumeControl")
            || controlType.endsWith(".VolumeControl"))) {
      return volumeControl;
    }
    return null;
  }
}
