package t.me.bruhstudio.bruhfuncharges.db;

import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.UUID;
import t.me.bruhstudio.bruhfuncharges.config.Settings;

final class ChargesServiceBalances {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private final ChargesService owner;
   private static String[] _c_731bca;
   private static byte[][] _b_f28d0a;

   ChargesServiceBalances(ChargesService var1) {
      this.owner = var1;
   }

   long balance(UUID var1) {
      return this._native_api_16(var1);
   }

   boolean canAfford(UUID var1, long var2) {
      return this._native_api_17(var1, var2);
   }

   void give(UUID var1, long var2, String var4) {
      this._native_api_18(var1, var2, var4);
   }

   void give(UUID var1, long var2, String var4, long var5) {
      this._native_api_19(var1, var2, var4, var5);
   }

   boolean take(UUID var1, long var2, String var4) {
      return this._native_api_20(var1, var2, var4);
   }

   boolean spend(UUID var1, long var2, String var4, String var5) {
      return this._native_api_21(var1, var2, var4, var5);
   }

   void set(UUID var1, long var2) {
      this._native_api_22(var1, var2);
   }

   private static ChargesService.Reader _lambda_bridge_9() {
      return _jvm_bridge_24();
   }

   private static void _sec_4c7360() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_7123dd(int var0, int var1) {
      String var2 = _c_731bca[var0];
      switch (var2 != null ? 1497206998 : 810580191) {
         case 810580191:
            byte[] var3 = _b_f28d0a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               45, 122, -116, 106, 90, -36, -118, 81, -9, 38, -77, 88, 121, 46, 17, 114, 28, -27, -7, -19, -7, 15, 121, -1, 93, 21, 108, -95, -38, 75, 48, 7
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -688547217 : 1867497326) {
                  case -688547217:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1078096586) {
                        case 1078096586:
                           continue;
                        default:
                           throw null;
                     }
                  case 1867497326:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_731bca[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1497206998:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_f28d0a[0] = new byte[]{
         10,
         -84,
         115,
         51,
         109,
         27,
         25,
         14,
         -52,
         -12,
         76,
         1,
         94,
         -2,
         -25,
         70,
         59,
         35,
         7,
         -39,
         -20,
         -15,
         -91,
         -106,
         71,
         -14,
         -10,
         -111,
         -98,
         -15,
         -93,
         93,
         11,
         -90,
         114,
         86,
         76,
         46,
         77,
         46,
         -21,
         -48,
         115,
         100,
         90,
         -11,
         -25,
         60,
         45,
         86,
         63,
         -124,
         -28,
         -8,
         -9,
         -36,
         9,
         -57,
         -111,
         -7,
         -114,
         -16,
         -26,
         99,
         41,
         -128,
         77,
         19,
         93,
         16,
         88,
         57,
         -66,
         -123,
         32,
         11,
         95,
         -99,
         -57,
         22,
         24,
         31,
         56,
         -108,
         -2,
         -61,
         -85,
         -105,
         23,
         -71,
         -10
      };
      _b_f28d0a[1] = new byte[]{
         68,
         107,
         89,
         -83,
         40,
         -41,
         44,
         -102,
         -103,
         45,
         122,
         -6,
         59,
         16,
         -29,
         -109,
         84,
         -33,
         12,
         71,
         -84,
         37,
         -106,
         25,
         81,
         106,
         -117,
         78,
         -107,
         97,
         -40,
         -15,
         33,
         5,
         111,
         -112,
         10,
         -22,
         126,
         -74,
         -92,
         38,
         84,
         -82,
         117,
         81,
         -28,
         -97,
         73,
         -56,
         28,
         10,
         -11,
         112,
         -100,
         15,
         24,
         43,
         -98,
         70,
         -98,
         75,
         -41,
         -15,
         36,
         5,
         92,
         -87,
         54,
         -42,
         73,
         -128,
         -1,
         70,
         25,
         -27,
         117,
         78,
         -69,
         -49,
         16,
         -123,
         86
      };
   }

   private static void _str_chunk_1() {
      _b_f28d0a[2] = new byte[]{
         61,
         -106,
         28,
         15,
         90,
         33,
         118,
         24,
         -48,
         -93,
         79,
         25,
         87,
         -24,
         -72,
         60,
         43,
         108,
         99,
         -97,
         -11,
         -21,
         -123,
         -67,
         127,
         -56,
         -45,
         -23,
         -4,
         -111,
         -52,
         112,
         38,
         -106,
         2,
         15,
         57,
         0,
         35,
         24,
         -48,
         -78,
         80,
         88,
         123,
         -55,
         -119,
         114,
         119,
         41,
         93,
         -67,
         -45,
         -44,
         -64,
         -84,
         65,
         -35,
         -60,
         -68,
         -87,
         -62,
         -93,
         117,
         78,
         -74,
         40,
         58,
         112,
         7,
         51,
         2,
         -21,
         -18,
         27,
         70,
         5,
         -82,
         -19,
         29,
         13,
         8,
         96,
         -97,
         -102,
         -28,
         -4,
         -1,
         93,
         -3,
         -29,
         -60,
         -71,
         -75,
         -92,
         98,
         32,
         -13,
         53,
         50,
         105,
         28,
         36,
         20,
         -57,
         -48,
         14,
         12,
         7,
         -73,
         -19,
         6,
         23,
         9,
         107,
         -19,
         -117,
         -122,
         -32,
         -109,
         77,
         -7,
         -112,
         -79,
         -71,
         -89,
         -94,
         99,
         66,
         -13,
         53,
         50,
         105,
         28,
         36,
         20,
         -57,
         -48,
         14,
         12,
         22,
         -89,
         -92,
         54
      };
      _b_f28d0a[3] = new byte[]{
         -15, -126, -44, -23, -106, 36, -66, -47, 61, -44, -22, -66, -125, -14, 113, -41, -20, 61, -98, 11, 54, -6, 40, 107, -128, -120, 17, 3, 127, -55
      };
      _b_f28d0a[4] = new byte[]{
         -89,
         15,
         -89,
         79,
         -47,
         -68,
         -59,
         87,
         73,
         119,
         -65,
         84,
         -61,
         120,
         94,
         69,
         -122,
         -108,
         -74,
         -24,
         75,
         69,
         99,
         -11,
         -10,
         13,
         98,
         -88,
         106,
         27,
         49,
         23,
         -33,
         96,
         -61,
         89,
         -51,
         -68,
         -73,
         112,
         8,
         106,
         -72,
         1,
         -103
      };
      _b_f28d0a[5] = new byte[]{93, -108, 73, 8, 37};
      _b_f28d0a[6] = new byte[]{-74, 36, 39};
      _b_f28d0a[7] = new byte[]{60, -2, -35, 64, 8, 77, -48, 119, -87, -7, -17, 115, 50, -69};
      _b_f28d0a[8] = new byte[]{-50, 10, -14, -18, -95, -88, -96, -43, 20, 67, -36, -46, -122, 86, 111, -26, -79, -110, -110, 105, 24, 107, 1, 119};
      _b_f28d0a[9] = new byte[]{-76, -128, -68, -116, -128, 52, -84, -75, 51};
      _b_f28d0a[10] = new byte[]{-3, 81, 112, 61, -59, -6, 117};
      _b_f28d0a[11] = new byte[]{-3, -7, 63, -37, -98};
      _b_f28d0a[12] = new byte[]{-80, -35, -45, 116, -57, 122};
   }

   private long _native_api_16(UUID var1) {
      if ((8173 * 8174 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            long var3 = System.currentTimeMillis();
            ChargesService.Cached var5 = this.owner.cache.get(var1);
            if (var5 != null && var3 - _jvm_bridge_26(var5) < (-3413839567282294084L ^ -3413839567282293396L)) {
               return _jvm_bridge_27(var5);
            } else {
               ChargesServiceSql var10000 = this.owner.chargesServiceSql;
               String var10001 = _str_7123dd(0, 481530740);
               ChargesService.Reader var10002 = _jvm_bridge_28();
               Long var10003 = 0L;
               Object[] var10004 = new Object[695915586 ^ 695915584];
               var10004[-172563748 + 172563748] = var1.toString();
               var10004[-74161094 + 74161095] = var3;
               long var6 = (Long)_jvm_bridge_29(var10000, var10001, var10002, var10003, var10004);
               this.owner.cache.put(var1, new ChargesService.Cached(var6, var3));
               return var6;
            }
         }
      }
   }

   private boolean _native_api_17(UUID var1, long var2) {
      switch ((9205 * 9206 & 1) != 0 ? -212945315 : 1906566229) {
         case -212945315:
            throw null;
         case 1906566229:
            return ((switch (_jvm_bridge_30(this, var1) >= var2 ? 610260156 : 1907424403) {
               case 610260156 -> {
                  yield -91976115 + 91976116;
                  switch (-1739503706) {
                     case -1739503706:
                     default:
                        throw null;
                  }
               }
               case 1907424403 -> 1500634593 ^ 1500634593;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_18(UUID var1, long var2, String var4) {
      switch ((2493 * 2494 & 1) != 0 ? 508034122 : 256643410) {
         case 256643410:
            _jvm_bridge_32(this, var1, var2, var4, _jvm_bridge_31(this.owner.settings, var4));
            return;
         case 508034122:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19(UUID var1, long var2, String var4, long var5) {
      if ((4925 * 4926 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            if (var2 > 0L) {
               long var8 = System.currentTimeMillis();
               ChargesServiceSql var10000 = this.owner.chargesServiceSql;
               String var10001 = _str_7123dd(1, -2105123040);
               Object[] var10002 = new Object[-37273647 + 37273652];
               var10002[-641751115 ^ -641751115] = var1.toString();
               var10002[(93998420 ^ -93998419) + ((93998420 & -93998419) << 1)] = var2;
               var10002[(230655501 ^ -230655499) + ((230655501 & -230655499) << 1)] = var5 > 0L ? var8 + var5 : 0L;
               var10002[-77984486 + 77984489] = var4;
               var10002[-156052409 + 156052413] = var8;
               _jvm_bridge_33(var10000, var10001, var10002);
               _jvm_bridge_34(
                  this.owner.chargesServiceExpiry,
                  var1,
                  var2,
                  new String(new char[]{(char)(12208 ^ 12279), (char)(31145 ^ 31200), (char)(21032 ^ 21118), (char)(25726 ^ 25659)}),
                  var4
               );
               _jvm_bridge_35(
                  this.owner.chargesServiceExpiry,
                  var1,
                  var2,
                  new String(new char[]{(char)(23707 ^ 23772), (char)(11513 ^ 11440), (char)('횈' ^ '훞'), (char)('\uec93' ^ '\uecd6')}),
                  var4
               );
            }
         }
      }
   }

   private boolean _native_api_20(UUID var1, long var2, String var4) {
      if ((8307 * 8308 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            return _jvm_bridge_36(
               this, var1, var2, new String(new char[]{(char)('骤' ^ '髰'), (char)(24123 ^ 24186), (char)('螧' ^ '蟬'), (char)(27169 ^ 27236)}), var4
            );
         }
      }
   }

   private boolean _native_api_21(UUID var1, long var2, String var4, String var5) {
      if ((4 * 5 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            if (var2 <= 0L) {
               return (((125442488 ^ -125442487) + ((125442488 & -125442487) << 1)) != 0);
            } else if (_jvm_bridge_37(this, var1) < var2) {
               return (((173386039 ^ -173386039) + ((173386039 & -173386039) << 1)) != 0);
            } else {
               long var7 = System.currentTimeMillis();
               long var9 = var2;
               ArrayList var11 = new ArrayList();

               try (PreparedStatement var12 = this.owner.db.prepareStatement(_str_7123dd(2, 551332163))) {
                  var12.setString((26771219 ^ -26771218) + ((26771219 & -26771218) << 1), var1.toString());
                  var12.setLong(-2818556 + 2818558, var7);

                  try (ResultSet var13 = var12.executeQuery()) {
                     while (var13.next()) {
                        long[] var10001 = new long[-227577594 + 227577596];
                        var10001[-771787898 ^ -771787898] = var13.getLong((98615609 ^ -98615608) + ((98615609 & -98615608) << 1));
                        var10001[1599718039 ^ 1599718038] = var13.getLong((18989100 ^ -18989098) + ((18989100 & -18989098) << 1));
                        var11.add(var10001);
                     }
                  }
               } catch (SQLException var21) {
                  throw _jvm_bridge_38(var21);
               }

               for (long[] var24 : var11) {
                  if (var9 <= 0L) {
                     break;
                  }

                  long var14 = Math.min(var9, var24[-223963489 + 223963490]);
                  var9 -= var14;
                  if (var14 == var24[-196560386 + 196560387]) {
                     ChargesServiceSql var10000 = this.owner.chargesServiceSql;
                     String var26 = _str_7123dd(3, -971719272);
                     Object[] var10002 = new Object[-161227195 + 161227196];
                     var10002[(126608002 ^ -126608002) + ((126608002 & -126608002) << 1)] = var24[(3982982 ^ -3982982) + ((3982982 & -3982982) << 1)];
                     _jvm_bridge_39(var10000, var26, var10002);
                  } else {
                     ChargesServiceSql var25 = this.owner.chargesServiceSql;
                     String var27 = _str_7123dd(4, 1685005791);
                     Object[] var28 = new Object[1089904971 ^ 1089904969];
                     var28[-370564858 ^ -370564858] = var14;
                     var28[1850737736 ^ 1850737737] = var24[(258694586 ^ -258694586) + ((258694586 & -258694586) << 1)];
                     _jvm_bridge_40(var25, var27, var28);
                  }
               }

               _jvm_bridge_41(this.owner.chargesServiceExpiry, var1, -var2, var4, var5);
               _jvm_bridge_42(this.owner.chargesServiceExpiry, var1, -var2, var4, var5);
               return ((-1458232885 ^ -1458232886) != 0);
            }
         }
      }
   }

   private void _native_api_22(UUID var1, long var2) {
      if ((3747 * 3748 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            ChargesServiceSql var10000 = this.owner.chargesServiceSql;
            String var10001 = new String(
               new char[]{
                  (char)('챲' ^ '찶'),
                  (char)(5073 ^ 5012),
                  (char)(22946 ^ 23022),
                  (char)(25267 ^ 25334),
                  (char)('꣪' ^ 'ꢾ'),
                  (char)(21915 ^ 21982),
                  (char)('쉛' ^ '쉻'),
                  (char)('豊' ^ '谌'),
                  (char)(10515 ^ 10561),
                  (char)('뾫' ^ '뿤'),
                  (char)('\udf1f' ^ '\udf52'),
                  (char)('鼱' ^ '鼑'),
                  (char)(8013 ^ 7983),
                  (char)(5711 ^ 5678),
                  (char)('ꦁ' ^ '꧵'),
                  (char)('駬' ^ '馏'),
                  (char)(15427 ^ 15403),
                  (char)(14987 ^ 15086),
                  (char)(12972 ^ 13023),
                  (char)(15894 ^ 15926),
                  (char)('ꭵ' ^ 'ꬢ'),
                  (char)('ꞈ' ^ 'Ꟁ'),
                  (char)('캓' ^ '컖'),
                  (char)(7194 ^ 7240),
                  (char)('팑' ^ '퍔'),
                  (char)('\ue0b6' ^ '\ue096'),
                  (char)('\ue5e1' ^ '\ue594'),
                  (char)('迶' ^ '较'),
                  (char)('\ue664' ^ '\ue60d'),
                  (char)(12990 ^ 13018),
                  (char)(28108 ^ 28145),
                  (char)(19125 ^ 19082)
               }
            );
            Object[] var10002 = new Object[(142790372 ^ -142790371) + ((142790372 & -142790371) << 1)];
            var10002[1296572495 ^ 1296572495] = var1.toString();
            _jvm_bridge_43(var10000, var10001, var10002);
            long var5 = System.currentTimeMillis();
            long var7 = _jvm_bridge_44(this.owner.settings, _str_7123dd(5, 195594769));
            if (var2 > 0L) {
               var10000 = this.owner.chargesServiceSql;
               var10001 = _str_7123dd(1, -2105123040);
               var10002 = new Object[460027034 ^ 460027039];
               var10002[(181428115 ^ -181428115) + ((181428115 & -181428115) << 1)] = var1.toString();
               var10002[-232100179 + 232100180] = var2;
               var10002[(54009693 ^ -54009691) + ((54009693 & -54009691) << 1)] = var7 > 0L ? var5 + var7 : 0L;
               var10002[-184998139 + 184998142] = _str_7123dd(5, 195594769);
               var10002[(202762041 ^ -202762037) + ((202762041 & -202762037) << 1)] = var5;
               _jvm_bridge_45(var10000, var10001, var10002);
            }

            _jvm_bridge_46(this.owner.chargesServiceExpiry, var1, var2, _str_7123dd(6, -1442899000), _str_7123dd(5, 195594769));
            _jvm_bridge_47(this.owner.chargesServiceExpiry, var1, var2, _str_7123dd(6, -1442899000), _str_7123dd(5, 195594769));
         }
      }
   }

   private static Long _native_api_23(ResultSet var0) {
      switch ((2177 * 2178 & 1) != 0 ? -2035349596 : -1008404113) {
         case -2035349596:
            throw null;
         case -1008404113:
            return var0.getLong((77200515 ^ -77200514) + ((77200515 & -77200514) << 1));
         default:
            throw null;
      }
   }

   private static ChargesService.Reader _jvm_bridge_24() {
      return var0 -> _native_api_23(var0);
   }

   private static void _native_clinit_25() {
      _c_731bca = new String[13];
      _b_f28d0a = new byte[13][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_4c7360();
   }

   private static long _jvm_bridge_26(ChargesService.Cached var0) {
      return var0.at();
   }

   private static long _jvm_bridge_27(ChargesService.Cached var0) {
      return var0.value();
   }

   private static ChargesService.Reader _jvm_bridge_28() {
      return _lambda_bridge_9();
   }

   private static Object _jvm_bridge_29(ChargesServiceSql var0, String var1, ChargesService.Reader var2, Object var3, Object[] var4) {
      return var0.query(var1, var2, var3, var4);
   }

   private static long _jvm_bridge_30(ChargesServiceBalances var0, UUID var1) {
      return var0.balance(var1);
   }

   private static long _jvm_bridge_31(Settings var0, String var1) {
      return var0.lifetime(var1);
   }

   private static void _jvm_bridge_32(ChargesServiceBalances var0, UUID var1, long var2, String var4, long var5) {
      var0.give(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_33(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_34(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.record(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_35(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.touched(var1, var2, var4, var5);
   }

   private static boolean _jvm_bridge_36(ChargesServiceBalances var0, UUID var1, long var2, String var4, String var5) {
      return var0.spend(var1, var2, var4, var5);
   }

   private static long _jvm_bridge_37(ChargesServiceBalances var0, UUID var1) {
      return var0.balance(var1);
   }

   private static IllegalStateException _jvm_bridge_38(SQLException var0) {
      return ChargesServiceSql.fail(var0);
   }

   private static void _jvm_bridge_39(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_40(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_41(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.record(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_42(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.touched(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_43(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static long _jvm_bridge_44(Settings var0, String var1) {
      return var0.lifetime(var1);
   }

   private static void _jvm_bridge_45(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_46(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.record(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_47(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.touched(var1, var2, var4, var5);
   }
}
