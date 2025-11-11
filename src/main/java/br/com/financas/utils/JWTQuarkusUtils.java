package br.com.financas.utils;

public class JWTQuarkusUtils {

	/*
	 * private JWTQuarkusUtils() {
	 * 
	 * }
	 * 
	 * public static String generateTokenString(String jsonResName, Map<String,
	 * Long> timeClaims) throws Exception { // Use the test private key associated
	 * with the test public key for a valid // signature PrivateKey pk =
	 * readPrivateKey("/privateKey.pem"); return generateTokenString(pk,
	 * "/privateKey.pem", jsonResName, timeClaims); }
	 * 
	 * public static String generateTokenString(PrivateKey privateKey, String kid,
	 * String jsonResName, Map<String, Long> timeClaims) throws Exception {
	 * 
	 * 
	 * JwtClaims claims = JwtClaims.parse(readTokenContent(jsonResName)); long
	 * currentTimeInSecs = currentTimeInSecs(); long exp = timeClaims != null &&
	 * timeClaims.containsKey(Claims.exp.name()) ? timeClaims.get(Claims.exp.name())
	 * : currentTimeInSecs + 300;
	 * 
	 * claims.setIssuedAt(NumericDate.fromSeconds(currentTimeInSecs));
	 * claims.setClaim(Claims.auth_time.name(),
	 * NumericDate.fromSeconds(currentTimeInSecs));
	 * claims.setExpirationTime(NumericDate.fromSeconds(exp));
	 * 
	 * for (Map.Entry<String, Object> entry : claims.getClaimsMap().entrySet()) {
	 * System.out.printf("\tAdded claim: %s, value: %s\n", entry.getKey(),
	 * entry.getValue()); }
	 * 
	 * JsonWebSignature jws = new JsonWebSignature();
	 * jws.setPayload(claims.toJson()); jws.setKey(privateKey);
	 * jws.setKeyIdHeaderValue(kid); jws.setHeader("typ", "JWT");
	 * jws.setAlgorithmHeaderValue(AlgorithmIdentifiers.RSA_USING_SHA256);
	 * 
	 * 
	 * return jws.getCompactSerialization() ; }
	 * 
	 * private static String readTokenContent(String jsonResName) throws IOException
	 * { InputStream contentIS =
	 * JWTQuarkusUtils.class.getResourceAsStream(jsonResName); try (BufferedReader
	 * buffer = new BufferedReader(new InputStreamReader(contentIS))) { return
	 * buffer.lines().collect(Collectors.joining("\n")); } }
	 * 
	 *//**
		 * Read a PEM encoded private key from the classpath
		 *
		 * @param pemResName - key file resource name
		 * @return PrivateKey
		 * @throws Exception on decode failure
		 */
	/*
	 * public static PrivateKey readPrivateKey(final String pemResName) throws
	 * Exception { InputStream contentIS =
	 * JWTQuarkusUtils.class.getResourceAsStream(pemResName); byte[] tmp = new
	 * byte[4096]; int length = contentIS.read(tmp); return decodePrivateKey(new
	 * String(tmp, 0, length, "UTF-8")); }
	 * 
	 *//**
		 * Decode a PEM encoded private key string to an RSA PrivateKey
		 *
		 * @param pemEncoded - PEM string for private key
		 * @return PrivateKey
		 * @throws Exception on decode failure
		 */
	/*
	 * public static PrivateKey decodePrivateKey(final String pemEncoded) throws
	 * Exception { byte[] encodedBytes = toEncodedBytes(pemEncoded);
	 * 
	 * PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(encodedBytes);
	 * KeyFactory kf = KeyFactory.getInstance("RSA"); return
	 * kf.generatePrivate(keySpec); }
	 * 
	 * private static byte[] toEncodedBytes(final String pemEncoded) { final String
	 * normalizedPem = removeBeginEnd(pemEncoded); return
	 * Base64.getDecoder().decode(normalizedPem); }
	 * 
	 * private static String removeBeginEnd(String pem) { pem =
	 * pem.replaceAll("-----BEGIN (.*)-----", ""); pem =
	 * pem.replaceAll("-----END (.*)----", ""); pem = pem.replaceAll("\r\n", "");
	 * pem = pem.replaceAll("\n", ""); return pem.trim(); }
	 * 
	 *//**
		 * @return the current time in seconds since epoch
		 *//*
			 * public static int currentTimeInSecs() { long currentTimeMS =
			 * System.currentTimeMillis(); return (int) (currentTimeMS / 1000); }
			 */

}
