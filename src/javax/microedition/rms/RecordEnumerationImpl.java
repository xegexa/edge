package javax.microedition.rms;

final class RecordEnumerationImpl implements RecordEnumeration {
  private final RecordStore store;
  private int nextIndex;

  RecordEnumerationImpl(RecordStore store) {
    this.store = store;
    this.nextIndex = 0;
  }

  @Override
  public void destroy() {
    nextIndex = store.getNumRecords();
  }

  @Override
  public boolean hasNextElement() {
    return nextIndex < store.getNumRecords();
  }

  @Override
  public int nextRecordId() {
    if (!hasNextElement()) {
      throw new IllegalStateException();
    }
    nextIndex++;
    return nextIndex;
  }
}
