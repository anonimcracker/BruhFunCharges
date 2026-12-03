package t.me.bruhstudio.bruhfuncharges.api;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ChargeBurn(long amount, long expiresAt, String source) {
   private static String[] _c_3ba3cd;
   private static byte[][] _b_9e6ef9;

   @Override
   public final String toString() {
      return this._native_api_11();
   }

   @Override
   public final int hashCode() {
      return this._native_api_12();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_13(var1);
   }

   public long amount() {
      return this._native_api_14();
   }

   public long expiresAt() {
      return this._native_api_15();
   }

   public String source() {
      return this._native_api_16();
   }

   private static void _sec_e7be88() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_799f9c(int var0, int var1) {
      String var2 = _c_3ba3cd[var0];
      switch (var2 != null ? -504148700 : -1219347428) {
         case -1219347428:
            byte[] var3 = _b_9e6ef9[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -82,
               57,
               -95,
               -99,
               -64,
               -98,
               103,
               9,
               50,
               -76,
               79,
               -39,
               51,
               13,
               -27,
               -107,
               3,
               -97,
               -55,
               39,
               -70,
               12,
               31,
               -120,
               -38,
               -40,
               16,
               -128,
               60,
               -82,
               -116,
               41
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1611896316 : -2092542097) {
                  case -2092542097:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3ba3cd[var0] = var7;
                     return var7;
                  case 1611896316:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-709833379) {
                        case -709833379:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -504148700:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_9e6ef9[0] = new byte[]{-32, 126, -67, -24, -51, -52, 112, 112, 51, -88, 94, -83, 39, 91};
      _b_9e6ef9[1] = new byte[]{-104, -14, -104, 122, -18, 81, 10, -18, 4, 106, 103, 48, 25, -50, -36, 98, 123, 83, -27, -64, -114, -45, 32, 99};
      _b_9e6ef9[2] = new byte[]{-126, 20, -58, -60, -81, -95, 22, 82, 67};
      _b_9e6ef9[3] = new byte[]{-103, 51, 25, 50, -72, -103, -36};
      _b_9e6ef9[4] = new byte[]{66, 62, 106, -108, 56};
      _b_9e6ef9[5] = new byte[]{22, -63, -70, -14, 120, 103};
   }

   private String _native_api_11() {
      switch ((9928 * 9929 & 1) != 0 ? 182011521 : 520264187) {
         case 182011521:
            throw null;
         case 520264187:
            return _jvm_bridge_18(this);
         default:
            throw null;
      }
   }

   private int _native_api_12() {
      switch ((9453 * 9454 & 1) != 0 ? 123101840 : 434795497) {
         case 123101840:
            throw null;
         case 434795497:
            return _jvm_bridge_19(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_13(Object var1) {
      switch ((2472 * 2473 & 1) != 0 ? -703235871 : -701370672) {
         case -703235871:
            throw null;
         case -701370672:
            return _jvm_bridge_20(this, var1);
         default:
            throw null;
      }
   }

   private long _native_api_14() {
      switch ((9594 * 9595 & 1) != 0 ? -1250614531 : -1947259424) {
         case -1947259424:
            return this.amount;
         case -1250614531:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_15() {
      switch ((6583 * 6584 & 1) != 0 ? 1215811572 : -1486792658) {
         case -1486792658:
            return this.expiresAt;
         case 1215811572:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16() {
      switch ((7329 * 7330 & 1) != 0 ? -306673905 : -1312427187) {
         case -1312427187:
            return this.source;
         case -306673905:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_3ba3cd = new String[6];
      _b_9e6ef9 = new byte[6][];
      _str_chunk_0();
      _sec_e7be88();
   }

   private static String _jvm_bridge_18(ChargeBurn var0) {
      return ("ChargeBurn[amount=" + (var0).amount() + ", expiresAt=" + (var0).expiresAt() + ", source=" + (var0).source() + "]");
   }

   private static int _jvm_bridge_19(ChargeBurn var0) {
      return java.util.Objects.hash((var0).amount(), (var0).expiresAt(), (var0).source());
   }

   private static boolean _jvm_bridge_20(ChargeBurn var0, Object var1) {
      return ((var1) instanceof ChargeBurn _o && java.util.Objects.equals((var0).amount(), _o.amount()) && java.util.Objects.equals((var0).expiresAt(), _o.expiresAt()) && java.util.Objects.equals((var0).source(), _o.source()));
   }
}
