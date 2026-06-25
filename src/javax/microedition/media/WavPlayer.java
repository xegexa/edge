package javax.microedition.media;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.microedition.media.control.VolumeControl;

final class WavPlayer implements Player {
  private final byte[] data;
  private Clip clip;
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

  WavPlayer(byte[] data) {
    this.data = data;
  }

  @Override
  public void realize() throws MediaException {
    if (state == CLOSED) {
      return;
    }
    try {
      if (clip == null) {
        clip = AudioSystem.getClip();
        clip.open(AudioSystem.getAudioInputStream(new ByteArrayInputStream(data)));
      }
      state = REALIZED;
    } catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
      throw new MediaException(e.getMessage());
    }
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
    if (clip == null) {
      realize();
    }
    try {
      clip.setFramePosition(0);
      if (loopCount == -1 || loopCount >= 999) {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
      } else if (loopCount > 1) {
        clip.loop(loopCount - 1);
      }
      clip.start();
      state = STARTED;
    } catch (Exception e) {
      throw new MediaException(e.getMessage());
    }
  }

  @Override
  public void stop() throws MediaException {
    if (clip != null && clip.isRunning()) {
      clip.stop();
      clip.setFramePosition(0);
    }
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
    if (clip != null && clip.isOpen()) {
      clip.close();
      clip = null;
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
    if (controlType != null && controlType.endsWith("VolumeControl")) {
      return volumeControl;
    }
    return null;
  }
}
