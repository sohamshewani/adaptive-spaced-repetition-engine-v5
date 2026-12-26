clean:
	rm -rf build/
	find . -name '*.class' | xargs rm -f
	find . -name '__pycache__' | xargs rm -rf
build:
	python3 -m pytest --cov=src/
	mv .coverage coverage.xml
	mkdir -p build/
clean_build: clean
	rm -rf build/
test: 
	python3 -m pytest