package olivecrypto.imps.filter;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

/**
 * Class which is used to wrap a request in order that the wrapped request's
 * input stream can be read once and later be read again in a pseudo fashion by
 * virtue of keeping the original payload as a string which is actually what is
 * returned by subsequent calls to getInputStream().
 */
public class RequestWrapper extends HttpServletRequestWrapper {

	private final String xmlPayload;

	public RequestWrapper(HttpServletRequest request) throws IOException {

		super(request);

		// read the original payload into the xmlPayload variable
		StringBuilder stringBuilder = new StringBuilder();
		BufferedReader bufferedReader = null;
		try {
			// read the payload into the StringBuilder.
			InputStream inputStream = request.getInputStream();
			if (inputStream != null) {
				bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
				char[] charBuffer = new char[128];
				int bytesRead = -1;
				while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
					stringBuilder.append(charBuffer, 0, bytesRead);
				}
			} else {
				// make an empty string since there is no payload
				stringBuilder.append("");
			}
		} finally {
			if (bufferedReader != null) {
				try {
					bufferedReader.close();
				} catch (IOException iox) {
					// ignore
				}
			}
		}
		xmlPayload = stringBuilder.toString();
	}

	public String getPayload() {
		return xmlPayload;
	}

	/**
	 * Override of the getInputStream() method which returns an InputStream that
	 * reads from the stored XML payload string instead of from the request's actual
	 * InputStream.
	 */
	@Override
	public ServletInputStream getInputStream() throws IOException {

		final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(xmlPayload.getBytes());
		ServletInputStream inputStream = new ServletInputStream() {
			public int read() throws IOException {
				return byteArrayInputStream.read();
			}

			@Override
			public boolean isFinished() {
				return !(byteArrayInputStream.available() > 0);
			}

			@Override
			public boolean isReady() {
				return true;
			}

			@Override
			public void setReadListener(ReadListener readListener) {

			}
		};
		return inputStream;
	}
}
