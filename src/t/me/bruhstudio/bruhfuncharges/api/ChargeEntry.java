package t.me.bruhstudio.bruhfuncharges.api;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ChargeEntry(long time, long delta, String kind, String source, long balanceAfter) {
   private static String[] _c_de2dd6;
   private static byte[][] _b_886e8;

   @Override
   public final String toString() {
      return this._native_api_13();
   }

   @Override
   public final int hashCode() {
      return this._native_api_14();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_15(var1);
   }

   public long time() {
      return this._native_api_16();
   }

   public long delta() {
      return this._native_api_17();
   }

   public String kind() {
      return this._native_api_18();
   }

   public String source() {
      return this._native_api_19();
   }

   public long balanceAfter() {
      return this._native_api_20();
   }

   private static void _sec_5dc46() {
   }

   static {
      _native_clinit_21();
   }

   private static String _str_3e58c(int var0, int var1) {
      String var2 = _c_de2dd6[var0];
      switch (var2 != null ? 777242020 : 810811196) {
         case 777242020:
            return var2;
         case 810811196:
            byte[] var3 = _b_886e8[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               99,
               -71,
               70,
               72,
               59,
               -8,
               34,
               -95,
               57,
               37,
               85,
               108,
               -111,
               94,
               -30,
               108,
               85,
               -47,
               19,
               -31,
               -83,
               -43,
               -111,
               -48,
               111,
               39,
               107,
               122,
               96,
               -89,
               -81,
               112
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1993410570 : -2062744418) {
                  case -2062744418:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_de2dd6[var0] = var7;
                     return var7;
                  case -1993410570:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (826985623) {
                        case 826985623:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_886e8[0] = new byte[]{-17, -110, 17, 80, -12, -58, 126, -75, -6, 85, 15, 117, 71, 100};
      _b_886e8[1] = new byte[]{0, -53, 58, -62, 64, -114, 10, 43, 90, 66, 56, -24, -18, 36, -98, -10, 120, -92, 122, 107, -52, -77, -21, 86};
      _b_886e8[2] = new byte[]{25, -17, 107, 124, 2, -68, 25, -105, 30};
      _b_886e8[3] = new byte[]{41, 41, -76, -118, 62, 101, -45};
      _b_886e8[4] = new byte[]{-72, 89, -53, 44, -12};
      _b_886e8[5] = new byte[]{73, 49, 23, 74, 17, 113};
   }

   private String _native_api_13() {
      switch ((702 * 703 & 1) != 0 ? 254708769 : -999617200) {
         case -999617200:
            return _jvm_bridge_22(this);
         case 254708769:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_14() {
      switch ((3920 * 3921 & 1) != 0 ? -547270037 : 1483115916) {
         case -547270037:
            throw null;
         case 1483115916:
            return _jvm_bridge_23(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_15(Object var1) {
      switch ((1247 * 1248 & 1) != 0 ? -1386422627 : -1987688831) {
         case -1987688831:
            return _jvm_bridge_24(this, var1);
         case -1386422627:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_16() {
      switch ((4907 * 4908 & 1) != 0 ? 585969221 : 261622278) {
         case 261622278:
            return this.time;
         case 585969221:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_17() {
      switch ((9436 * 9437 & 1) != 0 ? -333516143 : -278016110) {
         case -333516143:
            throw null;
         case -278016110:
            return this.delta;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((7014 * 7015 & 1) != 0 ? 1666613503 : 1014756027) {
         case 1014756027:
            return this.kind;
         case 1666613503:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_19() {
      switch ((7842 * 7843 & 1) != 0 ? 250486894 : 1895130080) {
         case 250486894:
            throw null;
         case 1895130080:
            return this.source;
         default:
            throw null;
      }
   }

   private long _native_api_20() {
      switch ((2230 * 2231 & 1) != 0 ? -505055946 : -288343639) {
         case -505055946:
            throw null;
         case -288343639:
            return this.balanceAfter;
         default:
            throw null;
      }
   }

   private static void _native_clinit_21() {
      _c_de2dd6 = new String[6];
      _b_886e8 = new byte[6][];
      _str_chunk_0();
      _sec_5dc46();
   }

   private static String _jvm_bridge_22(ChargeEntry var0) {
      return ("ChargeEntry[time=" + (var0).time() + ", delta=" + (var0).delta() + ", kind=" + (var0).kind() + ", source=" + (var0).source() + ", balanceAfter=" + (var0).balanceAfter() + "]");
   }

   private static int _jvm_bridge_23(ChargeEntry var0) {
      return java.util.Objects.hash((var0).time(), (var0).delta(), (var0).kind(), (var0).source(), (var0).balanceAfter());
   }

   private static boolean _jvm_bridge_24(ChargeEntry var0, Object var1) {
      return ((var1) instanceof ChargeEntry _o && java.util.Objects.equals((var0).time(), _o.time()) && java.util.Objects.equals((var0).delta(), _o.delta()) && java.util.Objects.equals((var0).kind(), _o.kind()) && java.util.Objects.equals((var0).source(), _o.source()) && java.util.Objects.equals((var0).balanceAfter(), _o.balanceAfter()));
   }
}
