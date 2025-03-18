package symboltable;

import java.util.*;

import ast.errorhandler.ErrorHandler;
import ast.program.Definition;
import ast.type.ErrorType;

public class SymbolTable {
	
	private int scope=0;
	private List<Map<String,Definition>> table;
	public SymbolTable()  {
		table = new ArrayList<>();
		table.add(new HashMap<>());
	}

	public void set() {
		table.add(new HashMap<String, Definition>() );
		scope++;
	}
	
	public void reset() {
		table.remove(scope);
		scope--;
	}
	
	public boolean insert(Definition definition) {
		if(table.get(scope).containsKey(definition.getName())) {
			new ErrorType(definition.getLine(),definition.getColumn(),"Definition of variable \""+definition.getName()+"\" is duplicated in the scope");
			return false;
		}

		//set scope
		definition.setScope(scope);
		table.get(scope).put(definition.getName(),definition);
		return true;

	}
	
	public Definition find(String id) {
		for(int i = scope;i>=0;i--){
			if(table.get(i).containsKey(id))
				return table.get(i).get(id);
		}
		return null;
	}

	public Definition findInCurrentScope(String id) {
		return table.get(scope).getOrDefault(id, null);
	}
}
