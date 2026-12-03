package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public final class SqlFiles {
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
   private static String[] _c_98b97d;
   private static byte[][] _b_dc77b2;

   private SqlFiles() {
   }

   public static boolean exists(File var0) {
      return _native_api_34(var0);
   }

   public static boolean isFile(File var0) {
      return _native_api_35(var0);
   }

   public static boolean delete(File var0) {
      return _native_api_36(var0);
   }

   public static boolean createNewFile(File var0) throws IOException {
      return _native_api_37(var0);
   }

   public static File[] listFiles(File var0) {
      return _native_api_38(var0);
   }

   public static File[] listFiles(File var0, FileFilter var1) {
      return _native_api_39(var0, var1);
   }

   public static File[] listFiles(File var0, FilenameFilter var1) {
      return _native_api_40(var0, var1);
   }

   public static boolean exists(Path var0, LinkOption... var1) {
      return _native_api_41(var0, var1);
   }

   public static boolean isRegularFile(Path var0, LinkOption... var1) {
      return _native_api_42(var0, var1);
   }

   public static Path createDirectories(Path var0, FileAttribute<?>... var1) throws IOException {
      return _native_api_43(var0, var1);
   }

   public static boolean deleteIfExists(Path var0) throws IOException {
      return _native_api_44(var0);
   }

   public static void delete(Path var0) throws IOException {
      _native_api_45(var0);
   }

   public static byte[] readAllBytes(Path var0) throws IOException {
      return _native_api_46(var0);
   }

   public static String readString(Path var0, Charset var1) throws IOException {
      return _native_api_47(var0, var1);
   }

   public static String readString(Path var0) throws IOException {
      return _native_api_48(var0);
   }

   public static List<String> readAllLines(Path var0, Charset var1) throws IOException {
      return _native_api_49(var0, var1);
   }

   public static List<String> readAllLines(Path var0) throws IOException {
      return _native_api_50(var0);
   }

   public static Path write(Path var0, byte[] var1, OpenOption... var2) throws IOException {
      return _native_api_51(var0, var1, var2);
   }

   public static Path write(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_52(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_53(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, OpenOption... var2) throws IOException {
      return _native_api_54(var0, var1, var2);
   }

   public static InputStream newInputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_55(var0, var1);
   }

   public static OutputStream newOutputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_56(var0, var1);
   }

   public static Path move(Path var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_57(var0, var1, var2);
   }

   public static long copy(InputStream var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_58(var0, var1, var2);
   }

   private static Predicate _lambda_bridge_31(FileFilter var0) {
      return _jvm_bridge_64(var0);
   }

   private static IntFunction _lambda_bridge_32() {
      return _jvm_bridge_65();
   }

   private static Predicate _lambda_bridge_33(FilenameFilter var0, File var1) {
      switch ((8241 * 8242 & 1) != 0 ? -1190682698 : 1431004853) {
         case -1190682698:
            throw null;
         case 1431004853:
            return _jvm_bridge_66(var0, var1);
         default:
            throw null;
      }
   }

   private static IntFunction _lambda_bridge_34() {
      return _jvm_bridge_67();
   }

   private static UnaryOperator _lambda_bridge_35(byte[] var0) {
      return _jvm_bridge_68(var0);
   }

   private static void _sec_991eb5() {
   }

   static {
      _native_clinit_69();
   }

   private static String _str_4f40bf(int var0, int var1) {
      String var2 = _c_98b97d[var0];
      switch (var2 != null ? 1193828734 : -1639675702) {
         case -1639675702:
            byte[] var3 = _b_dc77b2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -75,
               65,
               -55,
               -105,
               -54,
               92,
               -125,
               60,
               -98,
               -79,
               46,
               94,
               34,
               -95,
               -47,
               108,
               -4,
               -60,
               69,
               -67,
               -11,
               -96,
               -32,
               -83,
               -37,
               -5,
               87,
               -86,
               -89,
               98,
               -63,
               -12
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -978206331 : 1444873134) {
                  case -978206331:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-505237704) {
                        case -505237704:
                           continue;
                        default:
                           throw null;
                     }
                  case 1444873134:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_98b97d[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1193828734:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_dc77b2[0] = new byte[]{
         100,
         17,
         121,
         -48,
         55,
         25,
         125,
         120,
         99,
         -10,
         -107,
         87,
         -41,
         -15,
         98,
         32,
         30,
         -103,
         -6,
         -19,
         71,
         -11,
         95,
         -16,
         40,
         -22,
         -32,
         -19,
         65,
         60,
         63,
         -66,
         72,
         30,
         113,
         -41,
         63,
         24,
         47,
         116,
         120,
         -23,
         -97,
         25,
         -112,
         -29,
         123,
         42,
         28,
         -108,
         -4,
         -15
      };
      _b_dc77b2[1] = new byte[]{106, -81, 71, 69, 86, -89, 6, -30, 14, 4, -83, -115, -89, 94};
      _b_dc77b2[2] = new byte[]{-20, -3, 13, -21, -117, -28, 19, 64, -57, 24, -5, 44, 103, 21, 21, 0, -21, 127, -108, -63, -82, 8, 34, -35};
      _b_dc77b2[3] = new byte[]{64, -102, -61, 17, 124, -107, -97, -72, 54};
      _b_dc77b2[4] = new byte[]{72, -106, -87, -93, 120, -122, -32};
      _b_dc77b2[5] = new byte[]{122, 92, 97, -56, 17};
      _b_dc77b2[6] = new byte[]{-26, -119, 46, 99, -103, -107};
   }

   private static boolean _native_api_34(File var0) {
      switch ((7877 * 7878 & 1) != 0 ? 1757604488 : 1304708432) {
         case 1304708432:
            return switch (_jvm_bridge_70(var0) ? 891415534 : 1661382647) {
               case 891415534 -> {
                  yield _jvm_bridge_71(var0);
                  switch (-2025910339) {
                     case -2025910339:
                     default:
                        throw null;
                  }
               }
               case 1661382647 -> var0.exists();
               default -> throw null;
            };
         case 1757604488:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_35(File var0) {
      switch ((3435 * 3436 & 1) != 0 ? 846471352 : -1095518035) {
         case -1095518035:
            return switch (_jvm_bridge_72(var0) ? -1048528761 : -14004023) {
               case -1048528761 -> {
                  yield _jvm_bridge_73(var0);
                  switch (-1537464380) {
                     case -1537464380:
                     default:
                        throw null;
                  }
               }
               case -14004023 -> var0.isFile();
               default -> throw null;
            };
         case 846471352:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_36(File var0) {
      switch ((8003 * 8004 & 1) != 0 ? 1922141421 : -64121659) {
         case -64121659:
            switch (!_jvm_bridge_74(var0) ? -393510793 : -1136278099) {
               case -1136278099:
                  boolean var1 = _jvm_bridge_75(var0);
                  _jvm_bridge_77(_jvm_bridge_76(var0));
                  return var1;
               case -393510793:
                  return var0.delete();
               default:
                  throw null;
            }
         case 1922141421:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_37(File var0) {
      switch ((6132 * 6133 & 1) != 0 ? -647509441 : -381504561) {
         case -647509441:
            throw null;
         case -381504561:
            switch (!_jvm_bridge_78(var0) ? -1377389452 : 351152831) {
               case -1377389452:
                  return var0.createNewFile();
               case 351152831:
                  switch (_jvm_bridge_79(var0) ? -2010847962 : -1844668406) {
                     case -2010847962:
                        return ((-37536175 + 37536175) != 0);
                     case -1844668406:
                        _jvm_bridge_80(var0, new byte[1998269749 ^ 1998269749]);
                        return ((-1135814878 ^ -1135814877) != 0);
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static File[] _native_api_38(File var0) {
      switch ((2565 * 2566 & 1) != 0 ? -1552740404 : 882064053) {
         case -1552740404:
            throw null;
         case 882064053:
            return _jvm_bridge_81(var0, (FilenameFilter)null);
         default:
            throw null;
      }
   }

   private static File[] _native_api_39(File var0, FileFilter var1) {
      switch ((2753 * 2754 & 1) != 0 ? 682741532 : -1740059239) {
         case -1740059239:
            return Arrays.stream(_jvm_bridge_82(var0)).filter(_jvm_bridge_83(var1)).toArray(_jvm_bridge_84());
         case 682741532:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_40(File var0, FilenameFilter var1) {
      if ((3999 * 4000 & 1) != 0) {
         throw null;
      } else {
         TreeMap var2 = new TreeMap();
         File[] var3 = var0.listFiles();
         if (var3 != null) {
            File[] var4 = var3;
            int var5 = var3.length;

            for (int var6 = (78382099 ^ -78382099) + ((78382099 & -78382099) << 1); var6 < var5; var6++) {
               File var7 = var4[var6];
               if (!_jvm_bridge_85(var7) || _jvm_bridge_86(var7)) {
                  var2.put(var7.getName(), var7);
               }
            }
         }

         try {
            String var8 = _jvm_bridge_87(var0);
            String var10 = var8 + new String(new char[]{(char)(23377 ^ 23422)});

            for (String var12 : _jvm_bridge_88(var10)) {
               String var13 = var12.substring(var10.length());
               if (!var13.contains(new String(new char[]{(char)('셿' ^ '셐')}))) {
                  var2.put(var13, new File(var0, var13));
               }
            }
         } catch (IllegalArgumentException var9) {
         }

         return var2.values().stream().filter(_jvm_bridge_89(var1, var0)).toArray(_jvm_bridge_90());
      }
   }

   private static boolean _native_api_41(Path var0, LinkOption[] var1) {
      switch ((1271 * 1272 & 1) != 0 ? 1761388467 : -855267694) {
         case -855267694:
            return _jvm_bridge_91(var0.toFile());
         case 1761388467:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_42(Path var0, LinkOption[] var1) {
      switch ((4387 * 4388 & 1) != 0 ? -1926260853 : 1527711897) {
         case -1926260853:
            throw null;
         case 1527711897:
            return _jvm_bridge_92(var0.toFile());
         default:
            throw null;
      }
   }

   private static Path _native_api_43(Path var0, FileAttribute<?>[] var1) {
      switch ((8821 * 8822 & 1) != 0 ? -1552413992 : -1948364968) {
         case -1948364968:
            return Files.createDirectories(var0, var1);
         case -1552413992:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_44(Path var0) {
      switch ((327 * 328 & 1) != 0 ? 1699786649 : 1621372467) {
         case 1621372467:
            switch (!_jvm_bridge_93(var0.toFile()) ? 506649858 : 719624712) {
               case 506649858:
                  return Files.deleteIfExists(var0);
               case 719624712:
                  return _jvm_bridge_94(var0.toFile());
               default:
                  throw null;
            }
         case 1699786649:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_45(Path var0) {
      switch ((2848 * 2849 & 1) != 0 ? -1320045592 : 936421673) {
         case -1320045592:
            throw null;
         case 936421673:
            switch (!_jvm_bridge_95(var0) ? -958087677 : 924356330) {
               case -958087677:
                  throw new NoSuchFileException(var0.toString());
               case 924356330:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static byte[] _native_api_46(Path var0) {
      switch ((5742 * 5743 & 1) != 0 ? 1462313462 : -1591955401) {
         case -1591955401:
            switch (!_jvm_bridge_96(var0.toFile()) ? 397824170 : -1220891602) {
               case -1220891602:
                  byte[] var1 = _jvm_bridge_97(var0.toFile());
                  switch (var1 == null ? 1543932575 : 684601943) {
                     case 684601943:
                        return var1;
                     case 1543932575:
                        throw new NoSuchFileException(var0.toString());
                     default:
                        throw null;
                  }
               case 397824170:
                  return Files.readAllBytes(var0);
               default:
                  throw null;
            }
         case 1462313462:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_47(Path var0, Charset var1) {
      switch ((9916 * 9917 & 1) != 0 ? 688539888 : -901738109) {
         case -901738109:
            return new String(_jvm_bridge_98(var0), var1);
         case 688539888:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_48(Path var0) {
      switch ((6634 * 6635 & 1) != 0 ? 3185186 : -1201962610) {
         case -1201962610:
            return _jvm_bridge_99(var0, StandardCharsets.UTF_8);
         case 3185186:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_49(Path var0, Charset var1) {
      switch ((8759 * 8760 & 1) != 0 ? 1842941479 : 368278890) {
         case 368278890:
            return _jvm_bridge_100(var0, var1).lines().toList();
         case 1842941479:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_50(Path var0) {
      switch ((2105 * 2106 & 1) != 0 ? -1943159439 : -1706943019) {
         case -1943159439:
            throw null;
         case -1706943019:
            return _jvm_bridge_101(var0, StandardCharsets.UTF_8);
         default:
            throw null;
      }
   }

   private static Path _native_api_51(Path var0, byte[] var1, OpenOption[] var2) {
      switch ((6887 * 6888 & 1) != 0 ? 632979430 : -113362747) {
         case -113362747:
            switch (!_jvm_bridge_102(var0.toFile()) ? 1449819712 : -1608795247) {
               case -1608795247:
                  HashSet var3 = new HashSet<>(Arrays.asList(var2));
                  switch (var3.contains(StandardOpenOption.CREATE_NEW) ? -920626379 : 2050803642) {
                     case -920626379:
                        switch (_jvm_bridge_103(var0, new LinkOption[-570448946 ^ -570448946]) ? -1184089213 : 1344690060) {
                           case -1184089213:
                              throw new FileAlreadyExistsException(var0.toString());
                           case 1344690060:
                              break;
                           default:
                              throw null;
                        }
                     case 2050803642:
                        switch (var3.contains(StandardOpenOption.APPEND) ? -637367238 : -2003414113) {
                           case -2003414113:
                              _jvm_bridge_108(var0.toFile(), var1);
                              return var0;
                           case -637367238:
                              _jvm_bridge_104(var0.toFile());
                              _jvm_bridge_107(_jvm_bridge_105(var0.toFile()), _jvm_bridge_106(var1));
                              switch (-1164179093) {
                                 case -1164179093:
                                    return var0;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1449819712:
                  return Files.write(var0, var1, var2);
               default:
                  throw null;
            }
         case 632979430:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_52(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption[] var3) {
      switch ((1369 * 1370 & 1) != 0 ? 1250213414 : -518876880) {
         case -518876880:
            StringBuilder var4 = new StringBuilder();
            Iterator var5 = var1.iterator();

            while (true) {
               switch (var5.hasNext() ? 306701379 : -1572511539) {
                  case -1572511539:
                     return _jvm_bridge_109(var0, var4.toString().getBytes(var2), var3);
                  case 306701379:
                     CharSequence var6 = (CharSequence)var5.next();
                     var4.append(var6).append(System.lineSeparator());
                     switch (-1856330074) {
                        case -1856330074:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1250213414:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_53(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      switch ((2625 * 2626 & 1) != 0 ? 386459456 : -1423331508) {
         case -1423331508:
            return _jvm_bridge_110(var0, var1.toString().getBytes(var2), var3);
         case 386459456:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_54(Path var0, CharSequence var1, OpenOption[] var2) {
      switch ((3252 * 3253 & 1) != 0 ? -634678741 : 1992316852) {
         case -634678741:
            throw null;
         case 1992316852:
            return _jvm_bridge_111(var0, var1, StandardCharsets.UTF_8, var2);
         default:
            throw null;
      }
   }

   private static InputStream _native_api_55(Path var0, OpenOption[] var1) {
      switch ((7874 * 7875 & 1) != 0 ? 488094925 : -1718228778) {
         case -1718228778:
            return (InputStream)(switch (_jvm_bridge_112(var0.toFile()) ? -1210278210 : 2107635535) {
               case -1210278210 -> {
                  yield new ByteArrayInputStream(_jvm_bridge_113(var0));
                  switch (584874967) {
                     case 584874967:
                     default:
                        throw null;
                  }
               }
               case 2107635535 -> Files.newInputStream(var0, var1);
               default -> throw null;
            });
         case 488094925:
            throw null;
         default:
            throw null;
      }
   }

   private static OutputStream _native_api_56(final Path var0, final OpenOption[] var1) {
      switch ((6451 * 6452 & 1) != 0 ? -1198671744 : 2147187983) {
         case -1198671744:
            throw null;
         case 2147187983:
            switch (!_jvm_bridge_114(var0.toFile()) ? -1194380598 : 1520915955) {
               case -1194380598:
                  return Files.newOutputStream(var0, var1);
               case 1520915955:
                  return new ByteArrayOutputStream() {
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
                     private boolean saved;
                     private static String[] _c_53f56;
                     private static byte[][] _b_be8cd9;

                     @Override
                     public void close() throws IOException {
                        this._native_api_8();
                     }

                     private static void _sec_ff15ec() {
                     }

                     static {
                        _native_clinit_9();
                     }

                     private static String _str_84a138(int var0x, int var1x) {
                        String var2 = _c_53f56[var0x];
                        switch (var2 != null ? -1410733714 : 31654515) {
                           case -1410733714:
                              return var2;
                           case 31654515:
                              byte[] var3 = _b_be8cd9[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 10,
                                 64,
                                 123,
                                 -79,
                                 54,
                                 -38,
                                 -116,
                                 -68,
                                 79,
                                 41,
                                 60,
                                 10,
                                 -12,
                                 -36,
                                 116,
                                 68,
                                 35,
                                 -55,
                                 -100,
                                 104,
                                 -70,
                                 -115,
                                 118,
                                 63,
                                 19,
                                 96,
                                 91,
                                 -48,
                                 19,
                                 -45,
                                 -47,
                                 127
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? 431137923 : -954086496) {
                                    case -954086496:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_53f56[var0x] = var7;
                                       return var7;
                                    case 431137923:
                                       var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (-875083199) {
                                          case -875083199:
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
                        _b_be8cd9[0] = new byte[]{82, 113, 124, -118, 45, -2, -128, -117, 88, 67, 54, 48, -10, -4};
                        _b_be8cd9[1] = new byte[]{
                           -44, -16, 103, 24, -16, 110, -60, 21, -111, -116, 49, -83, 54, 100, 104, -3, -77, 126, -107, -63, 102, 41, 108, -102
                        };
                        _b_be8cd9[2] = new byte[]{123, -83, 59, -90, 4, 37, -38, -87, 99};
                        _b_be8cd9[3] = new byte[]{-62, 47, -27, 80, -79, -72, 17};
                        _b_be8cd9[4] = new byte[]{77, 22, -101, -10, 101};
                        _b_be8cd9[5] = new byte[]{10, -115, 69, -112, 54, 22};
                     }

                     private void _native_api_8() {
                        switch ((5850 * 5851 & 1) != 0 ? -1404003493 : -152443160) {
                           case -1404003493:
                              throw null;
                           case -152443160:
                              switch (!this.saved ? 477509157 : 2006677519) {
                                 case 477509157:
                                    _jvm_bridge_11(var0, _jvm_bridge_10(this), var1);
                                    this.saved = (((14423596 ^ -14423595) + ((14423596 & -14423595) << 1)) != 0);
                                 case 2006677519:
                                    super.close();
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_9() {
                        _c_53f56 = new String[6];
                        _b_be8cd9 = new byte[6][];
                        _str_chunk_0();
                        _sec_ff15ec();
                     }

                     private static byte[] _jvm_bridge_10(ByteArrayOutputStream var0x) {
                        return var0x.toByteArray();
                     }

                     private static Path _jvm_bridge_11(Path var0x, byte[] var1x, OpenOption[] var2) {
                        return SqlFiles.write(var0x, var1x, var2);
                     }
                  };
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Path _native_api_57(Path var0, Path var1, CopyOption[] var2) {
      switch ((9259 * 9260 & 1) != 0 ? 42647189 : -1984622500) {
         case -1984622500:
            switch (!_jvm_bridge_115(var0.toFile()) ? 1827072277 : 952482059) {
               case 1827072277:
                  switch (!_jvm_bridge_116(var1.toFile()) ? -1911676318 : 2057904016) {
                     case -1911676318:
                        return Files.move(var0, var1, var2);
                     case 2057904016:
                        break;
                     default:
                        throw null;
                  }
               case 952482059:
                  switch (_jvm_bridge_117(var0.toFile()) ? -447607074 : 864491239) {
                     case -447607074:
                        switch (!_jvm_bridge_118(var1.toFile()) ? 1949172439 : -1336911924) {
                           case -1336911924:
                              byte[] var3 = _jvm_bridge_119(var0);
                              String var4 = _jvm_bridge_120(var0.toFile());
                              String var5 = _jvm_bridge_121(var1.toFile());
                              _jvm_bridge_122(var4, var5, var3, Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING));
                              return var1;
                           case 1949172439:
                              break;
                           default:
                              throw null;
                        }
                     case 864491239:
                        throw new IOException(_str_4f40bf(0, 702427538));
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 42647189:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_58(InputStream var0, Path var1, CopyOption[] var2) {
      switch ((9692 * 9693 & 1) != 0 ? 1729004165 : -1639220764) {
         case -1639220764:
            byte[] var3;
            OpenOption[] var10002;
            var3 = var0.readAllBytes();
            label21:
            switch (Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING) ? 1575808717 : 58654436) {
               case 58654436:
                  var10002 = new OpenOption[-106529610 + 106529611];
                  var10002[1754042463 ^ 1754042463] = StandardOpenOption.CREATE_NEW;
                  break;
               case 1575808717:
                  var10002 = new OpenOption[-900833974 ^ -900833974];
                  switch (1387577797) {
                     case 1387577797:
                        break label21;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            _jvm_bridge_123(var1, var3, var10002);
            return (long)var3.length;
         case 1729004165:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_59(byte[] var0, String var1) {
      switch ((825 * 826 & 1) != 0 ? -1700671417 : -146819987) {
         case -1700671417:
            throw null;
         case -146819987:
            String var10000 = Objects.toString(var1, "");
            String var3 = new String(var0, StandardCharsets.UTF_8);
            String var2 = var10000;
            return var2 + var3;
         default:
            throw null;
      }
   }

   private static File[] _native_api_60(int var0) {
      switch ((6492 * 6493 & 1) != 0 ? -1101875138 : 1016160368) {
         case -1101875138:
            throw null;
         case 1016160368:
            return new File[var0];
         default:
            throw null;
      }
   }

   private static boolean _native_api_61(FilenameFilter var0, File var1, File var2) {
      switch ((6865 * 6866 & 1) != 0 ? -2068219695 : -41092024) {
         case -2068219695:
            throw null;
         case -41092024:
            return ((switch (var0 != null ? 1931060652 : -332841082) {
               case 1931060652 -> {
                  switch (var0.accept(var1, var2.getName()) ? -522525472 : 1595211109) {
                     case -522525472:
                        break;
                     case 1595211109:
                        yield -56575184 + 56575184;
                     default:
                        throw null;
                  }
               }
               case -332841082 -> {
                  yield -91161386 + 91161387;
                  switch (-655321177) {
                     case -655321177:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static File[] _native_api_62(int var0) {
      switch ((4129 * 4130 & 1) != 0 ? -1332791755 : -305791055) {
         case -1332791755:
            throw null;
         case -305791055:
            return new File[var0];
         default:
            throw null;
      }
   }

   private static boolean _native_api_63(FileFilter var0, File var1) {
      switch ((1374 * 1375 & 1) != 0 ? 1980431644 : -1902680347) {
         case -1902680347:
            return ((switch (var0 != null ? -1664369585 : 198024237) {
               case -1664369585 -> {
                  switch (var0.accept(var1) ? -1005030395 : -145963982) {
                     case -1005030395:
                        break;
                     case -145963982:
                        yield (12825535 ^ -12825535) + ((12825535 & -12825535) << 1);
                     default:
                        throw null;
                  }
               }
               case 198024237 -> {
                  yield (236488120 ^ -236488119) + ((236488120 & -236488119) << 1);
                  switch (-2110442989) {
                     case -2110442989:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1980431644:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_64(FileFilter var0) {
      return var1 -> _native_api_63(var0, var1);
   }

   private static IntFunction _jvm_bridge_65() {
      return var0 -> _native_api_62(var0);
   }

   private static Predicate _jvm_bridge_66(FilenameFilter var0, File var1) {
      return var2 -> _native_api_61(var0, var1, var2);
   }

   private static IntFunction _jvm_bridge_67() {
      return var0 -> _native_api_60(var0);
   }

   private static UnaryOperator _jvm_bridge_68(byte[] var0) {
      return var1 -> _native_api_59(var0, var1);
   }

   private static void _native_clinit_69() {
      _c_98b97d = new String[7];
      _b_dc77b2 = new byte[7][];
      _str_chunk_0();
      _sec_991eb5();
   }

   private static boolean _jvm_bridge_70(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_71(File var0) {
      return SqlDocuments.fileExists(var0);
   }

   private static boolean _jvm_bridge_72(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_73(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_74(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_75(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_76(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      SqlDocuments.delete(var0);
   }

   private static boolean _jvm_bridge_78(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_79(File var0) {
      return exists(var0);
   }

   private static void _jvm_bridge_80(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static File[] _jvm_bridge_81(File var0, FilenameFilter var1) {
      return listFiles(var0, var1);
   }

   private static File[] _jvm_bridge_82(File var0) {
      return listFiles(var0);
   }

   private static Predicate _jvm_bridge_83(FileFilter var0) {
      return _lambda_bridge_31(var0);
   }

   private static IntFunction _jvm_bridge_84() {
      return _lambda_bridge_32();
   }

   private static boolean _jvm_bridge_85(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_86(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_87(File var0) {
      return SqlDocuments.key(var0);
   }

   private static Set _jvm_bridge_88(String var0) {
      return SqlDocuments.list(var0);
   }

   private static Predicate _jvm_bridge_89(FilenameFilter var0, File var1) {
      return _lambda_bridge_33(var0, var1);
   }

   private static IntFunction _jvm_bridge_90() {
      return _lambda_bridge_34();
   }

   private static boolean _jvm_bridge_91(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_92(File var0) {
      return isFile(var0);
   }

   private static boolean _jvm_bridge_93(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_94(File var0) {
      return delete(var0);
   }

   private static boolean _jvm_bridge_95(Path var0) {
      return deleteIfExists(var0);
   }

   private static boolean _jvm_bridge_96(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_97(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static byte[] _jvm_bridge_98(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_99(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static String _jvm_bridge_100(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static List _jvm_bridge_101(Path var0, Charset var1) {
      return readAllLines(var0, var1);
   }

   private static boolean _jvm_bridge_102(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_103(Path var0, LinkOption[] var1) {
      return exists(var0, var1);
   }

   private static byte[] _jvm_bridge_104(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static String _jvm_bridge_105(File var0) {
      return SqlDocuments.key(var0);
   }

   private static UnaryOperator _jvm_bridge_106(byte[] var0) {
      return _lambda_bridge_35(var0);
   }

   private static String _jvm_bridge_107(String var0, UnaryOperator var1) {
      return SqlDocuments.update(var0, var1);
   }

   private static void _jvm_bridge_108(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static Path _jvm_bridge_109(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_110(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_111(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      return writeString(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_112(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_113(Path var0) {
      return readAllBytes(var0);
   }

   private static boolean _jvm_bridge_114(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_115(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_116(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_117(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_118(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_119(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_120(File var0) {
      return SqlDocuments.key(var0);
   }

   private static String _jvm_bridge_121(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_122(String var0, String var1, byte[] var2, boolean var3) {
      SqlDocuments.move(var0, var1, var2, var3);
   }

   private static Path _jvm_bridge_123(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }
}
