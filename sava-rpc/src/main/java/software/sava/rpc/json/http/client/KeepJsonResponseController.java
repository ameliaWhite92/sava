package software.sava.rpc.json.http.client;

import systems.comodal.jsoniter.JsonIterator;

import java.net.http.HttpResponse;
import java.util.function.BiFunction;

final class KeepJsonResponseController<B, R> extends JsonResponseController<B, R> {

  private final BiFunction<byte[], JsonIterator, R> parser;

  KeepJsonResponseController(final BiFunction<byte[], JsonIterator, R> parser) {
    this.parser = parser;
  }

  @Override
  protected R parseResponse(final HttpResponse<?> httpResponse, final byte[] body, final JsonIterator ji) {
    return parser.apply(body, ji);
  }
}
