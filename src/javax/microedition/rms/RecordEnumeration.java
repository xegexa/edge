package javax.microedition.rms;

public interface RecordEnumeration {
  void destroy();

  boolean hasNextElement();

  int nextRecordId();
}
