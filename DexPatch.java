import java.io.File;
import com.android.tools.smali.baksmali.*;
import com.android.tools.smali.dexlib2.*;
import com.android.tools.smali.smali.*;
public class DexPatch {
 public static void main(String[] args) throws Exception {
   if(args[0].equals("disassemble")){
     BaksmaliOptions o=new BaksmaliOptions(); o.apiLevel=30;
     if(!Baksmali.disassembleDexFile(DexFileFactory.loadDexFile(new File(args[1]),Opcodes.forApi(30)),new File(args[2]),4,o)) throw new Exception("disassembly failed");
   }else{
     SmaliOptions o=new SmaliOptions();o.apiLevel=30;o.jobs=4;o.outputDexFile=args[2];
     if(!Smali.assemble(o,args[1]))throw new Exception("assembly failed");
   }
 }
}